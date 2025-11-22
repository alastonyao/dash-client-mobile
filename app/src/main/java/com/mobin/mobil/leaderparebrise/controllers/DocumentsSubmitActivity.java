package com.mobin.mobil.leaderparebrise.controllers;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.google.android.material.snackbar.Snackbar;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.fxn.pix.Pix;
import com.fxn.utility.PermUtil;
import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.DataBase.DatabaseHandler;
import com.mobin.mobil.leaderparebrise.adapters.SelecectedPhotoAdaper;
import com.mobin.mobil.leaderparebrise.api.APIMobil;
import com.mobin.mobil.leaderparebrise.gallaryclasses.CustomGallery;
import com.mobin.mobil.leaderparebrise.helpers.AppPersistence;
import com.mobin.mobil.leaderparebrise.interfaces.OnStepCompleteListener;
import com.mobin.mobil.leaderparebrise.model.UploadStatus;
import com.mobin.mobil.leaderparebrise.model.User;
import com.mobin.mobil.leaderparebrise.utils.Util;
//import com.theartofdev.edmodo.cropper.CropImage;
//import com.theartofdev.edmodo.cropper.CropImageView;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.SocketTimeoutException;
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


public class DocumentsSubmitActivity extends BaseActivity  implements OnStepCompleteListener {

    private static final String TAG = DocumentsSubmitActivity.class.getSimpleName();

    LinearLayout linDoc1,linDoc2,linDoc3,linDoc4,linDoc5;
    ImageView imgDocImage1,imgDocImage2,imgDocImage3,imgDocImage4;
    Button btnDocImage1,btnDocImage2,btnDocImage3,btnDocImage4;
    TextView textDoc3,textDoc4,textDoc5,textPaymentDetails,textAssuranceDesc;
    Button btnCall,btnPrevious,btnSubmit;
    CheckBox checkBoxPayment;

    String FilePath1="",FilePath2="",FilePath3="",FilePath4="";
    String Doc1="",Doc2="",Doc3="",Doc4="",Doc5="";
    String isPamentReceived="0";
    ProgressDialog progresDialog;
    DatabaseHandler db;
    @Override
    void initViews() {

    }

    @Override
    void setEvents() {

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_document_submit);

        db=new DatabaseHandler(DocumentsSubmitActivity.this);

        linDoc1=(LinearLayout) findViewById(R.id.linDoc1);
        linDoc2=(LinearLayout) findViewById(R.id.linDoc2);
        linDoc3=(LinearLayout) findViewById(R.id.linDoc3);
        linDoc4=(LinearLayout) findViewById(R.id.linDoc4);
        linDoc5=(LinearLayout) findViewById(R.id.linDoc5);

        imgDocImage1=(ImageView) findViewById(R.id.imgDocImage1);
        imgDocImage2=(ImageView) findViewById(R.id.imgDocImage2);
        imgDocImage3=(ImageView) findViewById(R.id.imgDocImage3);
        imgDocImage4=(ImageView) findViewById(R.id.imgDocImage4);

        btnDocImage1=(Button) findViewById(R.id.btnDocImage1);
        btnDocImage2=(Button) findViewById(R.id.btnDocImage2);
        btnDocImage3=(Button) findViewById(R.id.btnDocImage3);
        btnDocImage4=(Button) findViewById(R.id.btnDocImage4);

        textDoc3=(TextView) findViewById(R.id.textDoc3);
        textDoc4=(TextView) findViewById(R.id.textDoc4);
        textDoc5=(TextView) findViewById(R.id.textDoc5);
        textPaymentDetails=(TextView) findViewById(R.id.textPaymentDetails);
        textAssuranceDesc=(TextView) findViewById(R.id.textAssuranceDesc);

        btnCall=(Button) findViewById(R.id.btnCall);
        btnPrevious =(Button) findViewById(R.id.btnPrevious);
        btnSubmit =(Button) findViewById(R.id.btnSubmit);

        checkBoxPayment=(CheckBox)findViewById(R.id.checkBoxPayment);

        btnPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });


        checkBoxPayment.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v)
            {
                if(isPamentReceived.equalsIgnoreCase("1"))
                {
                    isPamentReceived="0";
                    checkBoxPayment.setChecked(false);
                }else
                {
                    isPamentReceived="1";
                    checkBoxPayment.setChecked(true);
                }
            }
        });


        if(JobDetailActivity.plumberJobs!= null)
        {
            Doc1=JobDetailActivity.plumberJobs.getGreen_card();
            Doc2=JobDetailActivity.plumberJobs.getGray_card();
            Doc3=JobDetailActivity.plumberJobs.getAnother_document();
            Doc4=JobDetailActivity.plumberJobs.getGet_check();
            Doc5=JobDetailActivity.plumberJobs.getInsurance_number();

            String DocValue3=JobDetailActivity.plumberJobs.getAnother_document_value();
            String DocValue4=JobDetailActivity.plumberJobs.getGet_check_value();
            String DocValue5=JobDetailActivity.plumberJobs.getInsurance_number_value();
            String DocCheckDisc=JobDetailActivity.plumberJobs.getCheck_desc();
            String strAnssuranceDesc=JobDetailActivity.plumberJobs.getAssurance_desc();

            if(Doc1.equalsIgnoreCase("1"))
            {
                linDoc1.setVisibility(View.VISIBLE);
            }else
            {
                linDoc1.setVisibility(View.GONE);
            }

            if(Doc2.equalsIgnoreCase("1"))
            {
                linDoc2.setVisibility(View.VISIBLE);
            }else
            {
                linDoc2.setVisibility(View.GONE);
            }

            if(Doc3.equalsIgnoreCase("1"))
            {
                linDoc3.setVisibility(View.VISIBLE);
                textDoc3.setText(DocValue3);
                if(! Doc3.equalsIgnoreCase(""))
                {
                    textDoc3.setVisibility(View.VISIBLE);
                }
            }else
            {
                linDoc3.setVisibility(View.GONE);
            }

            if(Doc4.equalsIgnoreCase("1"))
            {
                linDoc4.setVisibility(View.VISIBLE);
                textDoc4.setText(DocValue4+"€");
                textPaymentDetails.setVisibility(View.VISIBLE);
                checkBoxPayment.setVisibility(View.VISIBLE);
                textPaymentDetails.setText(DocCheckDisc);
                if(! Doc4.equalsIgnoreCase(""))
                {
                    textDoc4.setVisibility(View.VISIBLE);
                }

            }else
            {
                linDoc4.setVisibility(View.GONE);
            }

            if(Doc5.equalsIgnoreCase("1"))
            {
                linDoc5.setVisibility(View.VISIBLE);
                textAssuranceDesc.setVisibility(View.VISIBLE);
                textDoc5.setText(DocValue5);
                textAssuranceDesc.setText(""+strAnssuranceDesc);
                if(! Doc5.equalsIgnoreCase(""))
                {
                    textDoc5.setVisibility(View.VISIBLE);
                }
            }else
            {
                linDoc5.setVisibility(View.GONE);
            }
        }

        btnCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                try {
                    Intent intent1 = getPackageManager().getLaunchIntentForPackage("com.tcx.sipphone14");
                    if (intent1 != null) {

                        Intent intent2 = getPackageManager().getLaunchIntentForPackage("com.tcx.sipphone14");
                        intent2 = new Intent(Intent.ACTION_VIEW);
                        intent2.setPackage("com.tcx.sipphone14");
                        intent2.setData(Uri.parse("tel:" + JobDetailActivity.plumberJobs.getInsurance_number_value()));
                        Log.d("jobdetailactivity", "phone_no = " + JobDetailActivity.plumberJobs.getInsurance_number_value());
                        startActivity(intent2);

                        final Handler handler = new Handler();
                        handler.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                Intent intent3 = new Intent(Intent.ACTION_VIEW);
                                intent3.setPackage("com.tcx.sipphone14");
                                intent3.setData(Uri.parse("tel:" + JobDetailActivity.plumberJobs.getInsurance_number_value()));
                                Log.d("job deley", "phone_no = " + JobDetailActivity.plumberJobs.getInsurance_number_value());
                                startActivity(intent3);

                            }
                        }, 7000);

                    } else {
                        // Bring user to the market or let them choose an app?
                        intent1 = new Intent(Intent.ACTION_VIEW);

                        intent1.setData(Uri.parse("market://details?id=com.tcx.sipphone14"));
                        startActivity(intent1);
                    }
                    //intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent1);
                }catch (Exception e)
                {
                    Toast.makeText(DocumentsSubmitActivity.this,"Permissions denied",Toast.LENGTH_LONG).show();
                }
            }
        });


        btnDocImage1.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Pix.start(DocumentsSubmitActivity.this, 1, 1);
            }
        });


        btnDocImage2.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Pix.start(DocumentsSubmitActivity.this, 2, 1);
            }
        });

        btnDocImage3.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Pix.start(DocumentsSubmitActivity.this, 3, 1);
            }
        });

        btnDocImage4.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Pix.start(DocumentsSubmitActivity.this, 4, 1);
            }
        });



        imgDocImage1.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Pix.start(DocumentsSubmitActivity.this, 1, 1);
            }
        });

        imgDocImage2.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Pix.start(DocumentsSubmitActivity.this, 2, 1);
            }
        });

        imgDocImage3.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Pix.start(DocumentsSubmitActivity.this, 3, 1);
            }
        });

        imgDocImage4.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Pix.start(DocumentsSubmitActivity.this, 4, 1);
            }
        });



        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                if(Doc1.equalsIgnoreCase("1") && FilePath1.equalsIgnoreCase(""))
                {
                        showSnackbar("Veuillez vérifier carte verte");//Please check the green card
                }else if(Doc2.equalsIgnoreCase("1") && FilePath2.equalsIgnoreCase(""))
                {
                        showSnackbar("Veuillez vérifier carte grise");//Please check the gray card
                }else if(Doc3.equalsIgnoreCase("1") && FilePath3.equalsIgnoreCase(""))
                {
                        showSnackbar("Veuillez vérifier [document name]");//Please check the other document
                }else if(Doc4.equalsIgnoreCase("1") && FilePath4.equalsIgnoreCase(""))
                {
                    showSnackbar("Veuillez vérifier le paiement");//Please select check.
                }else
                 {
                     if(Doc4.equalsIgnoreCase("1"))
                     {
                         if(isPamentReceived.equalsIgnoreCase("1"))
                         {
                             if(Util.isNetworkAvailable(DocumentsSubmitActivity.this))
                             {
                                 JobDetailActivity.plumberJobs.setDoc_image1(FilePath1);
                                 JobDetailActivity.plumberJobs.setDoc_image2(FilePath2);
                                 JobDetailActivity.plumberJobs.setDoc_image3(FilePath3);
                                 JobDetailActivity.plumberJobs.setDoc_image4(FilePath4);
                                 uploadMultiFile();
                             }else
                             {
                                 Calendar cDate = Calendar.getInstance();
                                 String currentTime = Util.getdateyyyyMMddhhmmss(String.valueOf(cDate.getTime()));//2018-07-03 06:25:44

                                 JobDetailActivity.plumberJobs.setDoc_image1(FilePath1);
                                 JobDetailActivity.plumberJobs.setDoc_image2(FilePath2);
                                 JobDetailActivity.plumberJobs.setDoc_image3(FilePath3);
                                 JobDetailActivity.plumberJobs.setDoc_image4(FilePath4);
                                 JobDetailActivity.plumberJobs.setCurrent_steps("3");
                                 JobDetailActivity.plumberJobs.setStep3(Util.currentLatitude +","+Util.currentLongitude);
                                 JobDetailActivity.plumberJobs.setSteps3_times(currentTime);
                                 JobDetailActivity.plumberJobs.setIs_updatable("update");
                                 db.updateJobs(JobDetailActivity.plumberJobs);

                                 Util.isAPIRefreshHomePage=true;
                                 PackageActivity1.packageAct1.finish();
                                 SignatureBoardActivity.signatureBoardAct.finish();
                                 JobDetailActivity.pageStaus="FinishAll";

                                 Intent detail = new Intent(DocumentsSubmitActivity.this, JobDetailActivity.class);
                                 startActivity(detail);
                                 finish();
                             }

                         }else {
                             showSnackbar("Veuillez vérifier le paiement");
                         }
                     }else
                     {
                         if(Util.isNetworkAvailable(DocumentsSubmitActivity.this))
                         {
                             JobDetailActivity.plumberJobs.setDoc_image1(FilePath1);
                             JobDetailActivity.plumberJobs.setDoc_image2(FilePath2);
                             JobDetailActivity.plumberJobs.setDoc_image3(FilePath3);
                             JobDetailActivity.plumberJobs.setDoc_image4(FilePath4);

                             uploadMultiFile();
                         }else
                         {
                             Calendar cDate = Calendar.getInstance();
                             String currentTime = Util.getdateyyyyMMddhhmmss(String.valueOf(cDate.getTime()));//2018-07-03 06:25:44

                             JobDetailActivity.plumberJobs.setDoc_image1(FilePath1);
                             JobDetailActivity.plumberJobs.setDoc_image2(FilePath2);
                             JobDetailActivity.plumberJobs.setDoc_image3(FilePath3);
                             JobDetailActivity.plumberJobs.setDoc_image4(FilePath4);
                             JobDetailActivity.plumberJobs.setCurrent_steps("3");
                             JobDetailActivity.plumberJobs.setStep3(Util.currentLatitude +","+Util.currentLongitude);
                             JobDetailActivity.plumberJobs.setSteps3_times(currentTime);
                             JobDetailActivity.plumberJobs.setIs_updatable("update");
                             db.updateJobs(JobDetailActivity.plumberJobs);

                             Util.isAPIRefreshHomePage=true;
                             PackageActivity1.packageAct1.finish();
                             SignatureBoardActivity.signatureBoardAct.finish();
                             JobDetailActivity.pageStaus="FinishAll";

                             Intent detail = new Intent(DocumentsSubmitActivity.this, JobDetailActivity.class);
                             startActivity(detail);
                             finish();

                         }
                     }

                }

            }
        });


        FilePath1= PackageActivity1.plumberJobsSession.getDoc_image1();
        if (!FilePath1.equalsIgnoreCase(""))
        {
            File imgFile = new  File(FilePath1);
            Bitmap myBitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
            btnDocImage1.setVisibility(View.GONE);
            imgDocImage1.setVisibility(View.VISIBLE);
            imgDocImage1.setImageBitmap(myBitmap);
        }

        FilePath2= PackageActivity1.plumberJobsSession.getDoc_image2();
        if (!FilePath2.equalsIgnoreCase("")) {
            File imgFile2 = new  File(FilePath2);
            Bitmap myBitmap = BitmapFactory.decodeFile(imgFile2.getAbsolutePath());
            btnDocImage2.setVisibility(View.GONE);
            imgDocImage2.setVisibility(View.VISIBLE);
            imgDocImage2.setImageBitmap(myBitmap);
        }

        FilePath3= PackageActivity1.plumberJobsSession.getDoc_image3();
        if (!FilePath3.equalsIgnoreCase(""))
        {
            File imgFile3 = new  File(FilePath3);
            Bitmap myBitmap = BitmapFactory.decodeFile(imgFile3.getAbsolutePath());
            btnDocImage3.setVisibility(View.GONE);
            imgDocImage3.setVisibility(View.VISIBLE);
            imgDocImage3.setImageBitmap(myBitmap);
        }

        FilePath4= PackageActivity1.plumberJobsSession.getDoc_image4();
        if (!FilePath4.equalsIgnoreCase(""))
        {
            File imgFile4 = new  File(FilePath4);
            Bitmap myBitmap = BitmapFactory.decodeFile(imgFile4.getAbsolutePath());
            btnDocImage4.setVisibility(View.GONE);
            imgDocImage4.setVisibility(View.VISIBLE);
            imgDocImage4.setImageBitmap(myBitmap);
        }

    }



    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        //Log.e("val", "requestCode ->  " + requestCode+"  resultCode "+resultCode);
        switch (requestCode) {
            case (1):
                if (resultCode == Activity.RESULT_OK)
                {
                    ArrayList<String> returnValue = data.getStringArrayListExtra(Pix.IMAGE_RESULTS);

                    for (String string : returnValue)
                    {
                        CustomGallery item = new CustomGallery();
                        item.sdcardPath = string;

                        imgDocImage1.setImageURI(Uri.parse("file://"+item.sdcardPath ));
                        imgDocImage1.setVisibility(View.VISIBLE);
                        btnDocImage1.setVisibility(View.GONE);
                        FilePath1  = item.sdcardPath.replace("file://", "" );
                        Log.e("Selected FilePath1=","="+FilePath1);

                        JobDetailActivity.plumberJobs.setDoc_image1(FilePath1);
                        PackageActivity1.plumberJobsSession.setDoc_image1(FilePath1);
                        db.updateJobs(JobDetailActivity.plumberJobs);
                        db.updateSessionJobs(PackageActivity1.plumberJobsSession);

                    }
                }
                break;

            case (2):
                if (resultCode == Activity.RESULT_OK)
                {
                    ArrayList<String> returnValue = data.getStringArrayListExtra(Pix.IMAGE_RESULTS);

                    for (String string : returnValue)
                    {
                        CustomGallery item = new CustomGallery();
                        item.sdcardPath = string;

                        imgDocImage2.setImageURI(Uri.parse("file://"+item.sdcardPath ));
                        imgDocImage2.setVisibility(View.VISIBLE);
                        btnDocImage2.setVisibility(View.GONE);
                        FilePath2  = item.sdcardPath.replace("file://", "" );
                        Log.e("Selected FilePath3=","="+FilePath2);
                        JobDetailActivity.plumberJobs.setDoc_image2(FilePath2);
                        PackageActivity1.plumberJobsSession.setDoc_image2(FilePath2);
                        db.updateJobs(JobDetailActivity.plumberJobs);
                        db.updateSessionJobs(PackageActivity1.plumberJobsSession);
                    }
                }
                break;
            case (3):
                if (resultCode == Activity.RESULT_OK)
                {
                    ArrayList<String> returnValue = data.getStringArrayListExtra(Pix.IMAGE_RESULTS);

                    for (String string : returnValue)
                    {
                        CustomGallery item = new CustomGallery();
                        item.sdcardPath = string;

                        imgDocImage3.setImageURI(Uri.parse("file://"+item.sdcardPath ));
                        imgDocImage3.setVisibility(View.VISIBLE);
                        btnDocImage3.setVisibility(View.GONE);
                        FilePath3  = item.sdcardPath.replace("file://", "" );
                        Log.e("Selected FilePath3=","="+FilePath3);

                        JobDetailActivity.plumberJobs.setDoc_image3(FilePath3);
                        PackageActivity1.plumberJobsSession.setDoc_image3(FilePath3);
                        db.updateJobs(JobDetailActivity.plumberJobs);
                        db.updateSessionJobs(PackageActivity1.plumberJobsSession);

                    }
                }
                break;
            case (4):
                if (resultCode == Activity.RESULT_OK)
                {
                    ArrayList<String> returnValue = data.getStringArrayListExtra(Pix.IMAGE_RESULTS);
                    for (String string : returnValue)
                    {
                        CustomGallery item = new CustomGallery();
                        item.sdcardPath = string;

                        imgDocImage4.setImageURI(Uri.parse("file://"+item.sdcardPath ));
                        imgDocImage4.setVisibility(View.VISIBLE);
                        btnDocImage4.setVisibility(View.GONE);
                        FilePath4  = item.sdcardPath.replace("file://", "" );
                        Log.e("Selected FilePath4=","="+FilePath4);

                        JobDetailActivity.plumberJobs.setDoc_image4(FilePath4);
                        PackageActivity1.plumberJobsSession.setDoc_image4(FilePath4);
                        db.updateJobs(JobDetailActivity.plumberJobs);
                        db.updateSessionJobs(PackageActivity1.plumberJobsSession);
                    }
                }
                break;
        }
    }



    @Override
    public void onRequestPermissionsResult(int requestCode, String permissions[], int[] grantResults) {
        switch (requestCode) {
            case PermUtil.REQUEST_CODE_ASK_MULTIPLE_PERMISSIONS: {
                // If request is cancelled, the result arrays are empty.
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    Pix.start(DocumentsSubmitActivity.this, 100, 10);
                } else {
                    Toast.makeText(DocumentsSubmitActivity.this, "Approve permissions to open Pix ImagePicker", Toast.LENGTH_LONG).show();
                }
                return;
            }

        }
    }



//    @Override
//    protected void onActivityResult(int requestCode, int resultCode, Intent data)
//    {
//        if (requestCode == CropImage.CROP_IMAGE_ACTIVITY_REQUEST_CODE)
//        {
//            CropImage.ActivityResult result = CropImage.getActivityResult(data);
//            if (resultCode == RESULT_OK)
//            {
//                if(ImagePick==1)
//                {
//                    imgDocImage1.setImageURI(result.getUri());
//                    imgDocImage1.setVisibility(View.VISIBLE);
//                    btnDocImage1.setVisibility(View.GONE);
//                    FilePath1  = result.getUri().toString().replace("file://", "" );
//                    Log.e("Selected FilePath1=","="+FilePath1);
//
//                }else if(ImagePick==2)
//                {
//                    imgDocImage2.setImageURI(result.getUri());
//                    imgDocImage2.setVisibility(View.VISIBLE);
//                    btnDocImage2.setVisibility(View.GONE);
//                    FilePath2  = result.getUri().toString().replace("file://", "" );
//                    Log.e("Selected FilePath2=","="+FilePath2);
//
//                }else if(ImagePick==3)
//                {
//                    imgDocImage3.setImageURI(result.getUri());
//                    imgDocImage3.setVisibility(View.VISIBLE);
//                    btnDocImage3.setVisibility(View.GONE);
//                    FilePath3  = result.getUri().toString().replace("file://", "" );
//
//                }else if(ImagePick==4)
//                {
//                    imgDocImage4.setImageURI(result.getUri());
//                    imgDocImage4.setVisibility(View.VISIBLE);
//                    btnDocImage4.setVisibility(View.GONE);
//                    FilePath4  = result.getUri().toString().replace("file://", "" );
//                    Log.e("Selected FilePath4=","="+FilePath4);
//                }
//
//
//            } else if (resultCode == CropImage.CROP_IMAGE_ACTIVITY_RESULT_ERROR_CODE)
//            {
//                Toast.makeText(this, "Cropping failed: " + result.getError(), Toast.LENGTH_LONG).show();
//            }
//        }
//    }

    @Override
    protected void onResume()
    {
        super.onResume();
    }


    private void uploadMultiFile()
    {
        progresDialog=new ProgressDialog(DocumentsSubmitActivity.this);
        progresDialog.setCancelable(false);
        progresDialog.setMessage(getResources().getString(R.string.loading));
        progresDialog.setIndeterminate(true);
        progresDialog.show();

        MultipartBody.Builder builder = new MultipartBody.Builder();
        builder.setType(MultipartBody.FORM);


        //ArrayList<String> filePaths = new ArrayList<>();

        if(JobDetailActivity.plumberJobs.getDamge_image().equalsIgnoreCase(""))
        {
            Bitmap carIcon = BitmapFactory.decodeResource(getResources(), R.drawable.car_no_options);
            try {
                File file = new File(Environment.getExternalStorageDirectory() + File.separator + ""+ System.currentTimeMillis() + ".png");
                file.createNewFile();
                saveBitmapToJPG(carIcon, file);
                String SelectedImageURI=String.valueOf(scanMediaFile(file));

                String strFilePath  = SelectedImageURI.replace("file://", "" );
                //filePaths.add(strFilePath);
                File fff = new File(strFilePath);
                builder.addFormDataPart("repair_img", fff.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), fff));

            } catch (IOException e) {
                e.printStackTrace();
            }

        }else
        {
            //filePaths.add(JobDetailActivity.plumberJobs.getDamge_image());
            File file = new File(JobDetailActivity.plumberJobs.getDamge_image());
            builder.addFormDataPart("repair_img", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
        }

        File fffile = new File(JobDetailActivity.plumberJobs.getIs_signature_image());
        builder.addFormDataPart("signature_img", fffile.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), fffile));
        //filePaths.add(JobDetailActivity.plumberJobs.getIs_signature_image());

        if(!FilePath1.equalsIgnoreCase(""))
        {
            //filePaths.add(FilePath1);
            File file1 = new File(FilePath1);
            String strFileName = file1.getName();
            String strEextension = Util.getFileExtension(file1);
            String filename="Green_Card_"+System.currentTimeMillis()+"."+strEextension;
            builder.addFormDataPart("verification_images[]", filename, RequestBody.create(MediaType.parse("multipart/form-data"), file1));

        }
        if(!FilePath2.equalsIgnoreCase(""))
        {
            //filePaths.add(FilePath2);
            File file1 = new File(FilePath2);
            String strEextension = Util.getFileExtension(file1);
            String filename="Gray_Card_"+System.currentTimeMillis()+"."+strEextension;
            builder.addFormDataPart("verification_images[]", filename, RequestBody.create(MediaType.parse("multipart/form-data"), file1));

        }if(!FilePath3.equalsIgnoreCase(""))
        {
           // filePaths.add(FilePath3);
            File file1 = new File(FilePath3);
            String strEextension = Util.getFileExtension(file1);
            String filename="Another_Document_"+System.currentTimeMillis()+"."+strEextension;
            builder.addFormDataPart("verification_images[]", filename, RequestBody.create(MediaType.parse("multipart/form-data"), file1));

        }if(!FilePath4.equalsIgnoreCase(""))
        {
            //filePaths.add(FilePath4);
            File file1 = new File(FilePath4);
            String strEextension = Util.getFileExtension(file1);
            String filename="Payment_"+System.currentTimeMillis()+"."+strEextension;
            builder.addFormDataPart("verification_images[]", filename, RequestBody.create(MediaType.parse("multipart/form-data"), file1));
        }


//        for (int i = 0; i < filePaths.size(); i++)
//        {
//            File file = new File(filePaths.get(i));
//
//            if(i==0)
//            {
//                builder.addFormDataPart("repair_img", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
//            }else if(i==1)
//            {
//                builder.addFormDataPart("signature_img", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
//            }else
//            {
//                ////
//                //filePaths.add(FilePath1);///storage/emulated/0/WhatsApp/Media/WhatsApp Images/IMG-20180703-WA0006.jpg
//                File file = new File(filePaths.get(0));
//
//                long time= System.currentTimeMillis();
//                String strFileName = file.getName();
//                String strEextension = Util.getFileExtension(file);
//
//                Log.e("File Name=","="+strFileName);//IMG-20180703-WA0006.jpg
//                Log.e("File Extantion=","="+strEextension);
//                //
//                builder.addFormDataPart("verification_images[]", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
//            }
//        }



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
        for (int i = 0; i < filePathRepair.size(); i++)
        {
            File file = new File(filePathRepair.get(i));

            builder.addFormDataPart("car_damage_images[]", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
        }

        builder.addFormDataPart("id_customer_activities", JobDetailActivity.plumberJobs.getId());
        builder.addFormDataPart("dossier_id", JobDetailActivity.plumberJobs.getDossier_id());
        builder.addFormDataPart("technician_id", JobDetailActivity.plumberJobs.getTechnician_id());
        builder.addFormDataPart("kilometre", JobDetailActivity.plumberJobs.getKm());
        builder.addFormDataPart("fuel", "");
        builder.addFormDataPart("ct_date", JobDetailActivity.plumberJobs.getSarvay_date());
        builder.addFormDataPart("comment", JobDetailActivity.plumberJobs.getComment());
        builder.addFormDataPart("is_payment_received", isPamentReceived);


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
                {
                    btnSubmit.setText(getResources().getString(R.string.success));
                    Log.d(TAG,"OnStep3PackageComplite => Success");
                    AppPersistence.saveInt(DocumentsSubmitActivity.this, JobDetailActivity.plumberJobs.getId(), 3);
                    APIMobil.stepsApi(JobDetailActivity.plumberJobs.getId(), 3, DocumentsSubmitActivity.this);

                }else
                {
                    Toast.makeText(DocumentsSubmitActivity.this,""+ResponseStatus.getMsg() ,Toast.LENGTH_LONG).show();
                    if (progresDialog != null && progresDialog.isShowing()) {
                        progresDialog.dismiss();
                    }
                }
            }
            @Override
            public void onFailure(@NonNull Call<UploadStatus> call, @NonNull Throwable t)
            {
                String message = "Délai d'attente de socket. Veuillez réessayer après un certain temps.";
                Toast.makeText(DocumentsSubmitActivity.this,""+message ,Toast.LENGTH_LONG).show();
                if (progresDialog != null && progresDialog.isShowing()) {
                    progresDialog.dismiss();
                }
            }
        });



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


    @Override
    public void OnStepCompleted(int step)
    {
        Util.isAPIRefreshHomePage=true;
        JobDetailActivity.plumberJobs.setCurrent_steps("3");
        db.updateJobs(JobDetailActivity.plumberJobs);

        if (progresDialog != null && progresDialog.isShowing()) {
            progresDialog.dismiss();
        }

        //JobDetailActivity.jobDetailAct.finish();
        PackageActivity1.packageAct1.finish();
        SignatureBoardActivity.signatureBoardAct.finish();
        JobDetailActivity.pageStaus="FinishAll";
        Log.d(TAG,"OnStep4Complite => Success");
        Intent detail = new Intent(DocumentsSubmitActivity.this, JobDetailActivity.class);
        //detail.putExtra("plumberJob", JobDetailActivity.plumberJobs);
        startActivity(detail);
        finish();

    }

    @Override
    public void OnStepFailed(int step, String error) {
        Log.d(TAG,"OnStep4Error => error");
        if (progresDialog != null && progresDialog.isShowing()) {
            progresDialog.dismiss();
        }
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

    private Uri scanMediaFile(File photo) {
        Intent mediaScanIntent = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE);
        Uri signatureURI = Uri.fromFile(photo);
        mediaScanIntent.setData(signatureURI);
        sendBroadcast(mediaScanIntent);
        return  signatureURI;
    }




}