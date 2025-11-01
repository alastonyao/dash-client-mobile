package com.mobin.mobil.leaderparebrise.controllers;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.preference.PreferenceManager;
import android.support.annotation.NonNull;
import android.support.design.widget.Snackbar;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import com.github.gcacace.signaturepad.views.SignaturePad;
import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.DataBase.DatabaseHandler;
import com.mobin.mobil.leaderparebrise.api.APIMobil;
import com.mobin.mobil.leaderparebrise.gallaryclasses.CustomGallery;
import com.mobin.mobil.leaderparebrise.helpers.AppPersistence;
import com.mobin.mobil.leaderparebrise.interfaces.OnStep3PackageListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnStepCompleteListener;
import com.mobin.mobil.leaderparebrise.model.AsBeforeDocListItem;
import com.mobin.mobil.leaderparebrise.model.JobPackage;
import com.mobin.mobil.leaderparebrise.model.UploadStatus;
import com.mobin.mobil.leaderparebrise.model.User;
import com.mobin.mobil.leaderparebrise.utils.Util;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;


public class SignatureBoardActivity extends BaseActivity implements OnStep3PackageListener,OnStepCompleteListener {

    private static final String TAG = SignatureBoardActivity.class.getSimpleName();
    public static Activity signatureBoardAct;

    private SignaturePad mSignaturePad;
    Button btnPrevious,btnClear,btnNext,btnDocuments;
    CheckBox checkBoxDocuments;
    TextView textTearmsConditions;

    String isVerification="0";
    Uri signatureURI=null;
    ProgressDialog progresDialog;
    DatabaseHandler db;
    String strSigneaturePath="";

    @Override
    void initViews() {

    }

    @Override
    void setEvents() {

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signature_board);

        db=new DatabaseHandler(SignatureBoardActivity.this);

        signatureBoardAct=this;

        mSignaturePad =(SignaturePad) findViewById(R.id.mSignaturePad);
        btnPrevious =(Button) findViewById(R.id.btnPrevious);
        btnClear=(Button) findViewById(R.id.btnClear);
        btnNext =(Button) findViewById(R.id.btnNext);
        btnNext.setEnabled(false);
        btnDocuments=(Button) findViewById(R.id.btnDocuments);

        checkBoxDocuments=(CheckBox)findViewById(R.id.checkBoxDocuments);
        textTearmsConditions=(TextView) findViewById(R.id.textTearmsConditions);
        //textTearmsConditions.setMovementMethod(LinkMovementMethod.getInstance());


        String strGreenCard=JobDetailActivity.plumberJobs.getGreen_card();
        String strGrayCard=JobDetailActivity.plumberJobs.getGray_card();
        String strAnoutherDoc=JobDetailActivity.plumberJobs.getAnother_document();
        String strGetCheck=JobDetailActivity.plumberJobs.getGet_check();
        String strInsuranceNumber=JobDetailActivity.plumberJobs.getInsurance_number();

        if(strGreenCard.equalsIgnoreCase("1") || strGrayCard.equalsIgnoreCase("1") || strAnoutherDoc.equalsIgnoreCase("1") || strGetCheck.equalsIgnoreCase("1") ||strInsuranceNumber.equalsIgnoreCase("1"))
        {
            isVerification="1";
            checkBoxDocuments.setChecked(true);
            checkBoxDocuments.setClickable(false);
        }else
        {
            isVerification="0";
            checkBoxDocuments.setChecked(false);
            checkBoxDocuments.setClickable(false);
        }

        textTearmsConditions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent newIntent= new Intent(SignatureBoardActivity.this,WebviewActivity.class);
                startActivity(newIntent);
            }
        });

        checkBoxDocuments.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v)
            {
               if(isVerification.equalsIgnoreCase("1"))
               {
                   isVerification="0";
                   checkBoxDocuments.setChecked(false);
               }else
               {
                   isVerification="1";
                   checkBoxDocuments.setChecked(true);
               }
            }
        });


        btnPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });

        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                mSignaturePad.clear();
                btnNext.setEnabled(false);
                btnClear.setEnabled(false);
                JobDetailActivity.plumberJobs.setIs_signature_image("");
                PackageActivity1.plumberJobsSession.setIs_signature_image("");
                db.updateJobs(JobDetailActivity.plumberJobs);
                db.updateSessionJobs(PackageActivity1.plumberJobsSession);

            }
        });

        mSignaturePad.setOnSignedListener(new SignaturePad.OnSignedListener() {
            @Override
            public void onStartSigning()
            {
                //Toast.makeText(SignatureBoardActivity.this, "OnStartSigning", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onSigned() {
                btnNext.setEnabled(true);
                btnClear.setEnabled(true);
            }

            @Override
            public void onClear() {
                btnNext.setEnabled(false);
                btnClear.setEnabled(false);
            }
        });

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                SaveImage();
            }
        });

        btnDocuments.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                //List<AsBeforeDocListItem> as_before_doc_list=JobDetailActivity.plumberJobs.getAsBeforeDocList();

                if(!JobDetailActivity.plumberJobs.getPdf_name().equalsIgnoreCase("") && !JobDetailActivity.plumberJobs.getPdf_url().equalsIgnoreCase("") &&
                        JobDetailActivity.plumberJobs.getPdf_name() !=null && JobDetailActivity.plumberJobs.getPdf_url() !=null)
                {
//                    WebviewPDFActivity.pdfPDFTitle=JobDetailActivity.plumberJobs.getPdf_name();
//                    WebviewPDFActivity.pdfURL=JobDetailActivity.plumberJobs.getPdf_url();
//                    Intent newintent= new Intent(SignatureBoardActivity.this,WebviewPDFActivity.class);
//                    startActivity(newintent);

                    ViewPDFActivity.pdfPDFTitle=JobDetailActivity.plumberJobs.getPdf_name();
                    ViewPDFActivity.pdfURL=JobDetailActivity.plumberJobs.getPdf_url();
                    Intent newintent= new Intent(SignatureBoardActivity.this,ViewPDFActivity.class);
                    startActivity(newintent);
                }else
                {
                    Toast.makeText(SignatureBoardActivity.this, "Désolé, nous n'avons pas pu retrouver le dossier lié à ce sinistre", Toast.LENGTH_SHORT).show();
                }

            }
        });


        strSigneaturePath= PackageActivity1.plumberJobsSession.getIs_signature_image();

        if(!strSigneaturePath.equalsIgnoreCase(""))
        {
            strSigneaturePath=strSigneaturePath.replace("file://", "" );
            File imgFile = new  File(strSigneaturePath);
            if (imgFile.exists())
            {
                Bitmap myBitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                mSignaturePad.setSignatureBitmap(myBitmap);
            }
        }

    }

    public void SaveImage()
    {
        Bitmap signatureBitmap = mSignaturePad.getTransparentSignatureBitmap();
        if (addJpgSignatureToGallery(signatureBitmap))
        {
            strSigneaturePath  = String.valueOf(signatureURI).replace("file://", "" );

            String strGreenCard=JobDetailActivity.plumberJobs.getGreen_card();
            String strGrayCard=JobDetailActivity.plumberJobs.getGray_card();
            String strAnoutherDoc=JobDetailActivity.plumberJobs.getAnother_document();
            String strGetCheck=JobDetailActivity.plumberJobs.getGet_check();
            String strInsuranceNumber=JobDetailActivity.plumberJobs.getInsurance_number();

            if(strGreenCard.equalsIgnoreCase("1") || strGrayCard.equalsIgnoreCase("1") || strAnoutherDoc.equalsIgnoreCase("1") || strGetCheck.equalsIgnoreCase("1") ||strInsuranceNumber.equalsIgnoreCase("1"))
            {
                if(isVerification.equalsIgnoreCase("1"))
                {
                    JobDetailActivity.plumberJobs.setIs_signature_image(strSigneaturePath);
                    PackageActivity1.plumberJobsSession.setIs_signature_image(strSigneaturePath);
                    db.updateJobs(JobDetailActivity.plumberJobs);
                    db.updateSessionJobs(PackageActivity1.plumberJobsSession);

                    Intent newIntent= new Intent(SignatureBoardActivity.this,DocumentsSubmitActivity.class);
                    startActivity(newIntent);
                }else
                {
                    showSnackbar("Veuillez accepter les termes et conditions.");//Please select check.
                }

            }else
            {
                if(isVerification.equalsIgnoreCase("1"))
                {
                    if(Util.isNetworkAvailable(SignatureBoardActivity.this))
                    {
                        JobDetailActivity.plumberJobs.setIs_signature_image(strSigneaturePath);
                        uploadMultiFile();
                    }else
                    {
                        Calendar cDate = Calendar.getInstance();
                        String currentTime = Util.getdateyyyyMMddhhmmss(String.valueOf(cDate.getTime()));//2018-07-03 06:25:44

                        JobDetailActivity.plumberJobs.setIs_signature_image(strSigneaturePath);
                        JobDetailActivity.plumberJobs.setCurrent_steps("3");
                        JobDetailActivity.plumberJobs.setStep3(Util.currentLatitude +","+Util.currentLongitude);
                        JobDetailActivity.plumberJobs.setSteps3_times(currentTime);
                        JobDetailActivity.plumberJobs.setIs_updatable("update");

                        db.updateJobs(JobDetailActivity.plumberJobs);

                        PackageActivity1.plumberJobsSession.setIs_signature_image(strSigneaturePath);
                        db.updateSessionJobs(PackageActivity1.plumberJobsSession);

                        Util.isAPIRefreshHomePage=true;
                        PackageActivity1.packageAct1.finish();
                        JobDetailActivity.pageStaus="FinishAll";

                        Intent detail = new Intent(SignatureBoardActivity.this, JobDetailActivity.class);
                        startActivity(detail);
                        finish();
                    }
                }else
                {
                    showSnackbar("Veuillez accepter les termes et conditions.");//Please select check.
                }


            }

        } else {
            Toast.makeText(SignatureBoardActivity.this, "Unable to store the signature", Toast.LENGTH_SHORT).show();
        }
    }


    public boolean addJpgSignatureToGallery(Bitmap signature) {
        boolean result = false;
        try {
            File file = new File(Environment.getExternalStorageDirectory()
                    + File.separator + ""
                    + System.currentTimeMillis() + ".png");
            file.createNewFile();
            saveBitmapToJPG(signature, file);
            scanMediaFileSign(file);
            result = true;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return result;
    }
    public void saveBitmapToJPG(Bitmap bitmap, File photo) throws IOException {
        Bitmap newBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(newBitmap);
        canvas.drawColor(Color.WHITE);
        canvas.drawBitmap(bitmap, 0, 0, null);
        OutputStream stream = new FileOutputStream(photo);
        newBitmap.compress(Bitmap.CompressFormat.PNG, 80, stream);
        stream.close();
    }

    private void scanMediaFileSign(File photo) {
        Intent mediaScanIntent = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE);
        signatureURI = Uri.fromFile(photo);
        mediaScanIntent.setData(signatureURI);
        SignatureBoardActivity.this.sendBroadcast(mediaScanIntent);
    }


    @Override
    protected void onResume() {
        super.onResume();
    }


    @Override
    public void OnStep3PackageComplite(int stepNo)
    {
        Log.d(TAG,"OnStep3PackageComplite => Success");
        AppPersistence.saveInt(this, JobDetailActivity.plumberJobs.getId(), 4);
        APIMobil.stepsApi(JobDetailActivity.plumberJobs.getId(), 4, SignatureBoardActivity.this);
    }

    @Override
    public void OnStep3Packageerror(int step, String error)
    {
        Log.d(TAG,"OnStep3Packageerror => error");
    }


    private void uploadMultiFile() {
        //progressDialog.show();

        progresDialog=new ProgressDialog(SignatureBoardActivity.this);
        progresDialog.setCancelable(false);
        progresDialog.setMessage(getResources().getString(R.string.loading));
        progresDialog.setIndeterminate(true);
        progresDialog.show();

        ArrayList<String> filePaths = new ArrayList<>();

        if(JobDetailActivity.plumberJobs.getDamge_image().equalsIgnoreCase(""))
        {
            Bitmap carIcon = BitmapFactory.decodeResource(getResources(), R.drawable.car_no_options);
            try {
                File file = new File(Environment.getExternalStorageDirectory() + File.separator + ""+ System.currentTimeMillis() + ".png");
                file.createNewFile();
                saveBitmapToJPG(carIcon, file);
                String SelectedImageURI=String.valueOf(scanMediaFile(file));

                String strFilePath  = SelectedImageURI.replace("file://", "" );
                filePaths.add(strFilePath);

            } catch (IOException e) {
                e.printStackTrace();
            }

        }else
        {
            filePaths.add(JobDetailActivity.plumberJobs.getDamge_image());
        }

        filePaths.add(JobDetailActivity.plumberJobs.getIs_signature_image());

        ArrayList<String> filePathRepair = new ArrayList<>();
        if(JobDetailActivity.plumberJobs.getDamge_image_arr() != null && !JobDetailActivity.plumberJobs.getDamge_image_arr().equalsIgnoreCase(""))
        {
            String strImageArray=JobDetailActivity.plumberJobs.getDamge_image_arr().trim();

            List<String> elephantList = Arrays.asList(strImageArray.split(","));

            for (int i = 0; i < elephantList.size(); i++)
            {
                String filePath=elephantList.get(i);
                String strFilePath  = filePath.replace("file://", "" );
                filePathRepair.add(strFilePath);
            }
        }

        MultipartBody.Builder builder = new MultipartBody.Builder();
        builder.setType(MultipartBody.FORM);

        builder.addFormDataPart("id_customer_activities", JobDetailActivity.plumberJobs.getId());
        builder.addFormDataPart("dossier_id", JobDetailActivity.plumberJobs.getDossier_id());
        builder.addFormDataPart("technician_id", JobDetailActivity.plumberJobs.getTechnician_id());
        builder.addFormDataPart("kilometre", JobDetailActivity.plumberJobs.getKm());
        builder.addFormDataPart("fuel", "");
        builder.addFormDataPart("ct_date", JobDetailActivity.plumberJobs.getSarvay_date());
        builder.addFormDataPart("comment", JobDetailActivity.plumberJobs.getComment());

        for (int i = 0; i < filePaths.size(); i++)
        {
            File file = new File(filePaths.get(i));

            if(i==0)
            {
                builder.addFormDataPart("repair_img", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
            }else if(i==1)
            {
                builder.addFormDataPart("signature_img", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
            }
        }

        for (int i = 0; i < filePathRepair.size(); i++)
        {
            File file = new File(filePathRepair.get(i));

            builder.addFormDataPart("car_damage_images[]", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));

        }


        //File file = new File("");
        MultipartBody requestBody = builder.build();
        Call<UploadStatus> call = APIMobil.getAPI().steps3API1(requestBody);
        call.enqueue(new Callback<UploadStatus>() {
            @Override
            public void onResponse(@NonNull Call<UploadStatus> call, @NonNull retrofit2.Response<UploadStatus> response) {
                Log.i("Steps3 Part2 Response", response + "");

                UploadStatus ResponseStatus = response.body();
                Log.e("Responce =",""+ResponseStatus);
                Log.e("Responce Status=","= "+ResponseStatus.isStatus());
                if(ResponseStatus.isStatus())
                //if (response.isSuccessful())
                {
                    Log.d(TAG,"OnStep3PackageComplite => Success");
                    btnNext.setText(getResources().getString(R.string.success));
                    AppPersistence.saveInt(SignatureBoardActivity.this, JobDetailActivity.plumberJobs.getId(), 3);
                    APIMobil.stepsApi(JobDetailActivity.plumberJobs.getId(), 3, SignatureBoardActivity.this);
                }else {
                    Toast.makeText(SignatureBoardActivity.this,""+ResponseStatus.getMsg() ,Toast.LENGTH_LONG).show();
                    if (progresDialog != null && progresDialog.isShowing()) {
                        progresDialog.dismiss();
                    }
                }
            }
            @Override
            public void onFailure(@NonNull Call<UploadStatus> call, @NonNull Throwable t)
            {
                String message = "Délai d'attente de socket. Veuillez réessayer après un certain temps.";
                Toast.makeText(SignatureBoardActivity.this,""+message ,Toast.LENGTH_LONG).show();
                if (progresDialog != null && progresDialog.isShowing()) {
                    progresDialog.dismiss();
                }

            }
        });

    }


    @Override
    public void OnStepCompleted(int step)
    {
        JobDetailActivity.plumberJobs.setCurrent_steps("3");
        db.updateJobs(JobDetailActivity.plumberJobs);
        if (progresDialog != null && progresDialog.isShowing()) {
            progresDialog.dismiss();
        }
        Util.isAPIRefreshHomePage=true;

        PackageActivity1.packageAct1.finish();
        JobDetailActivity.pageStaus="FinishAll";

        Intent detail = new Intent(SignatureBoardActivity.this, JobDetailActivity.class);
        startActivity(detail);
        finish();

    }

    private Uri scanMediaFile(File photo) {
        Intent mediaScanIntent = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE);
        Uri signatureURI = Uri.fromFile(photo);
        mediaScanIntent.setData(signatureURI);
        sendBroadcast(mediaScanIntent);
        return  signatureURI;
    }



    @Override
    public void OnStepFailed(int step, String error)
    {
        Log.d(TAG,"OnStep4Error => error");
        if (progresDialog != null && progresDialog.isShowing()) {
            progresDialog.dismiss();
        }
    }



    void showSnackbar(@NonNull String message)
    {
        View view = findViewById(android.R.id.content);
        if (view != null) {
            Snackbar.make(view, message, Snackbar.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        }
    }




}
