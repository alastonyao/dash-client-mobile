package com.mobin.mobil.leaderparebrise.controllers;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import androidx.annotation.NonNull;
import com.google.android.material.snackbar.Snackbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.fxn.pix.Pix;
import com.fxn.utility.PermUtil;
import com.github.gcacace.signaturepad.views.SignaturePad;
import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.DataBase.DatabaseHandler;
import com.mobin.mobil.leaderparebrise.adapters.SelecectedPhotoAdaper;
import com.mobin.mobil.leaderparebrise.api.APIMobil;
import com.mobin.mobil.leaderparebrise.gallaryclasses.CustomGallery;
import com.mobin.mobil.leaderparebrise.helpers.AppPersistence;
import com.mobin.mobil.leaderparebrise.interfaces.OnSendReviewsListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnStep3PackageListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnStepCompleteListener;
import com.mobin.mobil.leaderparebrise.model.JobPackage;
import com.mobin.mobil.leaderparebrise.model.UploadStatus;
import com.mobin.mobil.leaderparebrise.model.User;
import com.mobin.mobil.leaderparebrise.utils.Util;
//import com.theartofdev.edmodo.cropper.CropImage;
//import com.theartofdev.edmodo.cropper.CropImageView;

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

public class Step4ConformationActivity extends BaseActivity implements OnStepCompleteListener,OnSendReviewsListener {

    private static final String TAG = Step4ConformationActivity.class.getSimpleName();
   // public static Activity signatureBoardAct;

    EditText edtComment;
    ImageView imgDocImage1;
    Button btnDocImage1,btnSubmit;

    ProgressDialog progresDialog;
    //String FilePath1="";
    DatabaseHandler db;

    RecyclerView recyclerImageGallery;
    public ArrayList<CustomGallery> arrPhotoList=null;


    LinearLayout linOrderReview;
    LinearLayout linSlidingOrderReview;
    ImageView imgRateReview1,imgRateReview2,imgRateReview3,imgRateReview4,imgRateReview5;
    EditText edtReviews;
    Button btnSubmitFeedback,btnCloseDialog;

    int StarRating=0;

    @Override
    void initViews() {

    }

    @Override
    void setEvents() {

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_step4_conformation);

        arrPhotoList = new ArrayList<CustomGallery>();

        edtComment =(EditText) findViewById(R.id.edtComment);
        imgDocImage1 =(ImageView) findViewById(R.id.imgDocImage1);
        btnDocImage1=(Button) findViewById(R.id.btnDocImage1);
        btnSubmit =(Button) findViewById(R.id.btnSubmit);

        recyclerImageGallery =(RecyclerView) findViewById(R.id.recyclerImageGallery);
        recyclerImageGallery.setHasFixedSize(true);

        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(getApplicationContext(),2);
        recyclerImageGallery.setLayoutManager(layoutManager);


        db=new DatabaseHandler(Step4ConformationActivity.this);

        btnDocImage1.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(arrPhotoList.size() >= 10)
                {
                    Toast.makeText(Step4ConformationActivity.this,"Vous pouvez sélectionner 10 photos maximum.",Toast.LENGTH_LONG).show();
                }else
                {
                    if(arrPhotoList.size() ==0)
                    {
                        Pix.start(Step4ConformationActivity.this, 100, 10);
                    }else if(arrPhotoList.size() ==1)
                    {
                        Pix.start(Step4ConformationActivity.this, 100, 9);
                    }else if(arrPhotoList.size() ==2)
                    {
                        Pix.start(Step4ConformationActivity.this, 100, 8);
                    }else if(arrPhotoList.size() ==3)
                    {
                        Pix.start(Step4ConformationActivity.this, 100, 7);
                    }else if(arrPhotoList.size() ==4)
                    {
                        Pix.start(Step4ConformationActivity.this, 100, 6);
                    }else if(arrPhotoList.size() ==5)
                    {
                        Pix.start(Step4ConformationActivity.this, 100, 5);
                    }else if(arrPhotoList.size() ==6)
                    {
                        Pix.start(Step4ConformationActivity.this, 100, 4);
                    }else if(arrPhotoList.size() ==7)
                    {
                        Pix.start(Step4ConformationActivity.this, 100, 3);
                    }else if(arrPhotoList.size() ==8)
                    {
                        Pix.start(Step4ConformationActivity.this, 100, 2);
                    }else if(arrPhotoList.size() ==9)
                    {
                        Pix.start(Step4ConformationActivity.this, 100, 1);
                    }

                }

            }
        });



        btnSubmit.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                linOrderReview.setVisibility(View.VISIBLE);
                linSlidingOrderReview.setVisibility(View.VISIBLE);

                Animation bottomUp = AnimationUtils.loadAnimation(Step4ConformationActivity.this, R.anim.slide_up_dialog);
                linSlidingOrderReview.startAnimation(bottomUp);


  /*              String strComment=edtComment.getText().toString().trim();
                //btnSubmit.setText("Terminer l'intervention...");

                if (strComment.equalsIgnoreCase("") && arrPhotoList.size() <= 0)
                {
                    if (Util.isNetworkAvailable(Step4ConformationActivity.this)) {
                        Util.isAPIRefreshHomePage = true;

                        JobDetailActivity.plumberJobs.setCurrent_steps("4");
                        AppPersistence.saveInt(Step4ConformationActivity.this, JobDetailActivity.plumberJobs.getId(), 4);
                        APIMobil.stepsApi(JobDetailActivity.plumberJobs.getId(), 4, Step4ConformationActivity.this);
                    }else
                    {
                        Calendar cDate = Calendar.getInstance();
                        String currentTime = Util.getdateyyyyMMddhhmmss(String.valueOf(cDate.getTime()));//2018-07-03 06:25:44

                        JobDetailActivity.plumberJobs.setCurrent_steps("4");
                        JobDetailActivity.plumberJobs.setStep4(Util.currentLatitude +","+Util.currentLongitude);
                        JobDetailActivity.plumberJobs.setSteps4_times(currentTime);
                        //JobDetailActivity.plumberJobs.setLast_step_comment(strComment);
                        //JobDetailActivity.plumberJobs.setLast_step_image(FilePath1);
                        JobDetailActivity.plumberJobs.setIs_updatable("update");
                        db.updateJobs(JobDetailActivity.plumberJobs);

                        JobDetailActivity.pageStaus="FinishAll";
                        Util.isAPIRefreshHomePage=true;
                        Intent detail = new Intent(Step4ConformationActivity.this, JobDetailActivity.class);
                        startActivity(detail);
                        finish();
                    }

                }else
                {
                    if(Util.isNetworkAvailable(Step4ConformationActivity.this))
                    {
                        uploadMultiFile();
                    }else
                    {
                        String strSelectedImagesArray="";
                        if(arrPhotoList.size()> 0)
                        {
                            for (int i =0; i< arrPhotoList.size();i++)
                            {
                                if(i == 0)
                                {
                                    strSelectedImagesArray=arrPhotoList.get(i).sdcardPath.toString();
                                }else
                                {
                                    strSelectedImagesArray=strSelectedImagesArray+","+arrPhotoList.get(i).sdcardPath.toString();
                                }
                            }

                        }

                        Calendar cDate = Calendar.getInstance();
                        String currentTime = Util.getdateyyyyMMddhhmmss(String.valueOf(cDate.getTime()));//2018-07-03 06:25:44

                        JobDetailActivity.plumberJobs.setCurrent_steps("4");
                        JobDetailActivity.plumberJobs.setStep4(Util.currentLatitude +","+Util.currentLongitude);
                        JobDetailActivity.plumberJobs.setSteps4_times(currentTime);
                        JobDetailActivity.plumberJobs.setLast_step_comment(strComment);
                        JobDetailActivity.plumberJobs.setLast_step_image(strSelectedImagesArray);
                        JobDetailActivity.plumberJobs.setIs_updatable("update");
                        db.updateJobs(JobDetailActivity.plumberJobs);

                        JobDetailActivity.pageStaus="FinishAll";
                        Util.isAPIRefreshHomePage=true;
                        Intent detail = new Intent(Step4ConformationActivity.this, JobDetailActivity.class);
                        startActivity(detail);
                        finish();
                    }

                }*/
            }
        });

        MaidReviewDialog();
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        //Log.e("val", "requestCode ->  " + requestCode+"  resultCode "+resultCode);
        switch (requestCode) {
            case (100): {
                if (resultCode == Activity.RESULT_OK)
                {
                    ArrayList<String> returnValue = data.getStringArrayListExtra(Pix.IMAGE_RESULTS);

                    for (String string : returnValue) {
                        CustomGallery item = new CustomGallery();
                        item.sdcardPath = string;

                        arrPhotoList.add(item);
                        Log.d(TAG,"200 = "+item.sdcardPath);
                    }

                    SelecectedPhotoAdaper adapter = new SelecectedPhotoAdaper(getApplicationContext(), arrPhotoList);
                    recyclerImageGallery.setAdapter(adapter);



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
                    Pix.start(Step4ConformationActivity.this, 100, 10);
                } else {
                    Toast.makeText(Step4ConformationActivity.this, "Approve permissions to open Pix ImagePicker", Toast.LENGTH_LONG).show();
                }
                return;
            }

            // other 'case' lines to check for other
            // permissions this app might request.
        }
    }


    @Override
    protected void onResume() {
        super.onResume();
    }




    public void MaidReviewDialog()
    {
        linOrderReview=(LinearLayout) findViewById(R.id.linOrderReview);
        linSlidingOrderReview=(LinearLayout) findViewById(R.id.linSlidingOrderReview);

        imgRateReview1=(ImageView) findViewById(R.id.imgRateReview1);
        imgRateReview2=(ImageView) findViewById(R.id.imgRateReview2);
        imgRateReview3=(ImageView) findViewById(R.id.imgRateReview3);
        imgRateReview4=(ImageView) findViewById(R.id.imgRateReview4);
        imgRateReview5=(ImageView) findViewById(R.id.imgRateReview5);

        edtReviews=(EditText) findViewById(R.id.edtReviews);

        btnSubmitFeedback=(Button) findViewById(R.id.btnSubmitFeedback);
        btnCloseDialog=(Button) findViewById(R.id.btnCloseDialog);

        linOrderReview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

        btnCloseDialog.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                Animation bottomDown = AnimationUtils.loadAnimation(Step4ConformationActivity.this,  R.anim.slide_out_down);
                linSlidingOrderReview.startAnimation(bottomDown) ;
                linSlidingOrderReview.setVisibility(View.GONE);

                linOrderReview.startAnimation(bottomDown) ;
                linOrderReview.setVisibility(View.GONE);
            }
        });


        imgRateReview1.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {

                if(StarRating == 0)
                {
                    StarRating=1;
                    imgRateReview1.setImageResource(R.drawable.ic_star_h);
                    imgRateReview2.setImageResource(R.drawable.ic_star);
                    imgRateReview3.setImageResource(R.drawable.ic_star);
                    imgRateReview4.setImageResource(R.drawable.ic_star);
                    imgRateReview5.setImageResource(R.drawable.ic_star);
                }else
                {
                    StarRating=0;
                    imgRateReview1.setImageResource(R.drawable.ic_star);
                    imgRateReview2.setImageResource(R.drawable.ic_star);
                    imgRateReview3.setImageResource(R.drawable.ic_star);
                    imgRateReview4.setImageResource(R.drawable.ic_star);
                    imgRateReview5.setImageResource(R.drawable.ic_star);
                }
            }
        });

        imgRateReview2.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                if(StarRating == 0 || StarRating == 1)
                {
                    StarRating=2;
                    imgRateReview1.setImageResource(R.drawable.ic_star_h);
                    imgRateReview2.setImageResource(R.drawable.ic_star_h);
                    imgRateReview3.setImageResource(R.drawable.ic_star);
                    imgRateReview4.setImageResource(R.drawable.ic_star);
                    imgRateReview5.setImageResource(R.drawable.ic_star);
                }else
                {
                    StarRating=1;
                    imgRateReview1.setImageResource(R.drawable.ic_star_h);
                    imgRateReview2.setImageResource(R.drawable.ic_star);
                    imgRateReview3.setImageResource(R.drawable.ic_star);
                    imgRateReview4.setImageResource(R.drawable.ic_star);
                    imgRateReview5.setImageResource(R.drawable.ic_star);
                }
            }
        });

        imgRateReview3.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                if(StarRating == 0 || StarRating == 1 || StarRating == 2)
                {
                    StarRating=3;
                    imgRateReview1.setImageResource(R.drawable.ic_star_h);
                    imgRateReview2.setImageResource(R.drawable.ic_star_h);
                    imgRateReview3.setImageResource(R.drawable.ic_star_h);
                    imgRateReview4.setImageResource(R.drawable.ic_star);
                    imgRateReview5.setImageResource(R.drawable.ic_star);
                }else
                {
                    StarRating=2;
                    imgRateReview1.setImageResource(R.drawable.ic_star_h);
                    imgRateReview2.setImageResource(R.drawable.ic_star_h);
                    imgRateReview3.setImageResource(R.drawable.ic_star);
                    imgRateReview4.setImageResource(R.drawable.ic_star);
                    imgRateReview5.setImageResource(R.drawable.ic_star);
                }
            }
        });

        imgRateReview4.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                if(StarRating == 0 || StarRating == 1 || StarRating == 2 || StarRating == 3)
                {
                    StarRating=4;
                    imgRateReview1.setImageResource(R.drawable.ic_star_h);
                    imgRateReview2.setImageResource(R.drawable.ic_star_h);
                    imgRateReview3.setImageResource(R.drawable.ic_star_h);
                    imgRateReview4.setImageResource(R.drawable.ic_star_h);
                    imgRateReview5.setImageResource(R.drawable.ic_star);
                }else
                {
                    StarRating=3;
                    imgRateReview1.setImageResource(R.drawable.ic_star_h);
                    imgRateReview2.setImageResource(R.drawable.ic_star_h);
                    imgRateReview3.setImageResource(R.drawable.ic_star_h);
                    imgRateReview4.setImageResource(R.drawable.ic_star);
                    imgRateReview5.setImageResource(R.drawable.ic_star);
                }
            }
        });

        imgRateReview5.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                if(StarRating == 0 || StarRating == 1 || StarRating == 2 || StarRating == 3 || StarRating == 4)
                {
                    StarRating=5;
                    imgRateReview1.setImageResource(R.drawable.ic_star_h);
                    imgRateReview2.setImageResource(R.drawable.ic_star_h);
                    imgRateReview3.setImageResource(R.drawable.ic_star_h);
                    imgRateReview4.setImageResource(R.drawable.ic_star_h);
                    imgRateReview5.setImageResource(R.drawable.ic_star_h);
                }else
                {
                    StarRating=4;
                    imgRateReview1.setImageResource(R.drawable.ic_star_h);
                    imgRateReview2.setImageResource(R.drawable.ic_star_h);
                    imgRateReview3.setImageResource(R.drawable.ic_star_h);
                    imgRateReview4.setImageResource(R.drawable.ic_star_h);
                    imgRateReview5.setImageResource(R.drawable.ic_star);
                }
            }
        });



        btnSubmitFeedback.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                if(StarRating >0)
                {
                    btnSubmitFeedback.setText("Terminer l'intervention...");
                    //String stReviewText=edtReviews.getText().toString().trim();
//                    if(!stReviewText.equalsIgnoreCase(""))
//                    {
                        if (Util.isNetworkAvailable(Step4ConformationActivity.this))
                        {
                            MultipartBody.Builder builder = new MultipartBody.Builder();
                            builder.setType(MultipartBody.FORM);
                            builder.addFormDataPart("id_customer_activities",JobDetailActivity.plumberJobs.getId());
                            builder.addFormDataPart("review","");
                            builder.addFormDataPart("rating",String.valueOf(StarRating));
                            MultipartBody requestBody = builder.build();

                            APIMobil.submitRateReviews(requestBody, Step4ConformationActivity.this);
                        }else
                        {
                            String strComment=edtComment.getText().toString().trim();

                            if (strComment.equalsIgnoreCase("") && arrPhotoList.size() <= 0)
                            {
                                Calendar cDate = Calendar.getInstance();
                                String currentTime = Util.getdateyyyyMMddhhmmss(String.valueOf(cDate.getTime()));//2018-07-03 06:25:44

                                JobDetailActivity.plumberJobs.setCurrent_steps("4");
                                JobDetailActivity.plumberJobs.setStep4(Util.currentLatitude +","+Util.currentLongitude);
                                JobDetailActivity.plumberJobs.setSteps4_times(currentTime);
                                JobDetailActivity.plumberJobs.setSteps4_rate("");
                                JobDetailActivity.plumberJobs.setSteps4_reviews(String.valueOf(StarRating));

                                JobDetailActivity.plumberJobs.setIs_updatable("update");
                                db.updateJobs(JobDetailActivity.plumberJobs);

                                Animation bottomDown = AnimationUtils.loadAnimation(Step4ConformationActivity.this,  R.anim.slide_out_down);
                                linSlidingOrderReview.startAnimation(bottomDown) ;
                                linSlidingOrderReview.setVisibility(View.GONE);

                                linOrderReview.startAnimation(bottomDown) ;
                                linOrderReview.setVisibility(View.GONE);

                                JobDetailActivity.pageStaus="FinishAll";
                                Util.isAPIRefreshHomePage=true;
                                Intent detail = new Intent(Step4ConformationActivity.this, JobDetailActivity.class);
                                startActivity(detail);
                                finish();

                            }else
                            {

                                String strSelectedImagesArray="";
                                if(arrPhotoList.size()> 0)
                                {
                                    for (int i =0; i< arrPhotoList.size();i++)
                                    {
                                        if(i == 0)
                                        {
                                            strSelectedImagesArray=arrPhotoList.get(i).sdcardPath.toString();
                                        }else
                                        {
                                            strSelectedImagesArray=strSelectedImagesArray+","+arrPhotoList.get(i).sdcardPath.toString();
                                        }
                                    }

                                }

                                Calendar cDate = Calendar.getInstance();
                                String currentTime = Util.getdateyyyyMMddhhmmss(String.valueOf(cDate.getTime()));//2018-07-03 06:25:44

                                JobDetailActivity.plumberJobs.setCurrent_steps("4");
                                JobDetailActivity.plumberJobs.setStep4(Util.currentLatitude +","+Util.currentLongitude);
                                JobDetailActivity.plumberJobs.setSteps4_times(currentTime);
                                JobDetailActivity.plumberJobs.setLast_step_comment(strComment);
                                JobDetailActivity.plumberJobs.setLast_step_image(strSelectedImagesArray);
                                JobDetailActivity.plumberJobs.setSteps4_rate("");
                                JobDetailActivity.plumberJobs.setSteps4_reviews(String.valueOf(StarRating));

                                JobDetailActivity.plumberJobs.setIs_updatable("update");
                                db.updateJobs(JobDetailActivity.plumberJobs);


                                Animation bottomDown = AnimationUtils.loadAnimation(Step4ConformationActivity.this,  R.anim.slide_out_down);
                                linSlidingOrderReview.startAnimation(bottomDown) ;
                                linSlidingOrderReview.setVisibility(View.GONE);

                                linOrderReview.startAnimation(bottomDown) ;
                                linOrderReview.setVisibility(View.GONE);

                                JobDetailActivity.pageStaus="FinishAll";
                                Util.isAPIRefreshHomePage=true;
                                Intent detail = new Intent(Step4ConformationActivity.this, JobDetailActivity.class);
                                startActivity(detail);
                                finish();

                            }
                        }


                    /*}else
                    {
                        Toast.makeText(Step4ConformationActivity.this,"S'il vous plaît entrer les commentaires.",Toast.LENGTH_LONG).show();
                    }*/

                }else {
                    Toast.makeText(Step4ConformationActivity.this,"S'il vous plaît donner un taux d'abord.",Toast.LENGTH_LONG).show();
                }

            }
        });
    }

    @Override
    public void OnSendReviewsSuccess(String message)
    {
        String strComment=edtComment.getText().toString().trim();
        Log.e("SendReviews=","= "+message);
        if (strComment.equalsIgnoreCase("") && arrPhotoList.size() <= 0)
        {
            Util.isAPIRefreshHomePage = true;
            JobDetailActivity.plumberJobs.setCurrent_steps("4");
            AppPersistence.saveInt(Step4ConformationActivity.this, JobDetailActivity.plumberJobs.getId(), 4);
            APIMobil.stepsApi(JobDetailActivity.plumberJobs.getId(), 4, Step4ConformationActivity.this);
        }else
        {
            uploadMultiFile();
        }

    }

    @Override
    public void OnSendReviewsFail(String step, String error)
    {
        Log.d(TAG,"OnStep4Error => error");
        btnSubmitFeedback.setText(getResources().getString(R.string.Submit_Rates_Review));
    }




    private void uploadMultiFile()
    {

        progresDialog=new ProgressDialog(Step4ConformationActivity.this);
        progresDialog.setCancelable(false);
        progresDialog.setMessage(getResources().getString(R.string.loading));
        progresDialog.setIndeterminate(true);
        progresDialog.show();

        ArrayList<String> filePaths = new ArrayList<>();
        if(arrPhotoList.size() > 0)
        {
            for (int i =0; i< arrPhotoList.size();i++)
            {
                filePaths.add(arrPhotoList.get(i).sdcardPath.toString());

            }
        }

        MultipartBody.Builder builder = new MultipartBody.Builder();
        builder.setType(MultipartBody.FORM);

        builder.addFormDataPart("id_customer_activities", JobDetailActivity.plumberJobs.getId());
        builder.addFormDataPart("dossier_id", JobDetailActivity.plumberJobs.getDossier_id());
        builder.addFormDataPart("technician_id", JobDetailActivity.plumberJobs.getTechnician_id());
        builder.addFormDataPart("comment", edtComment.getText().toString());

        for (int i = 0; i < filePaths.size(); i++)
        {
            File file = new File(filePaths.get(i));
            builder.addFormDataPart("last_step_img[]", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
        }

        MultipartBody requestBody = builder.build();
        Call<UploadStatus> call = APIMobil.getAPI().steps4API1(requestBody);
        call.enqueue(new Callback<UploadStatus>() {
            @Override
            public void onResponse(@NonNull Call<UploadStatus> call, @NonNull retrofit2.Response<UploadStatus> response) {

                UploadStatus ResponseStatus = response.body();
                Log.e("Steps4 Part2 Response =",""+ResponseStatus);
                Log.e("Responce Status=","= "+ResponseStatus.isStatus());

                if(ResponseStatus.isStatus())
                //if (response.isSuccessful())
                {
                    try {
                        btnSubmit.setText(""+getResources().getString(R.string.success)+"...");
                        Util.isAPIRefreshHomePage=true;
                        JobDetailActivity.plumberJobs.setCurrent_steps("4");
                        AppPersistence.saveInt(Step4ConformationActivity.this, JobDetailActivity.plumberJobs.getId(), 4);
                        APIMobil.stepsApi(JobDetailActivity.plumberJobs.getId(), 4, Step4ConformationActivity.this);
                    }catch (Exception e)
                    {
                        if (progresDialog != null && progresDialog.isShowing()) {
                            progresDialog.dismiss();
                        }
                    }

                }else
                {
                    btnSubmit.setText("Terminer l'intervention");
                    Toast.makeText(Step4ConformationActivity.this,""+ResponseStatus.getMsg() ,Toast.LENGTH_LONG).show();
                    if (progresDialog != null && progresDialog.isShowing()) {
                        progresDialog.dismiss();
                    }
                }
            }
            @Override
            public void onFailure(@NonNull Call<UploadStatus> call, @NonNull Throwable t)
            {
                btnSubmit.setText("Terminer l'intervention");
                Log.d(TAG, "Error " + t.getMessage());
                if (progresDialog != null && progresDialog.isShowing()) {
                    progresDialog.dismiss();
                }
            }
        });

    }



    @Override
    public void OnStepCompleted(int step)
    {
        JobDetailActivity.plumberJobs.setCurrent_steps("4");
        db.updateJobs(JobDetailActivity.plumberJobs);

        if (progresDialog != null && progresDialog.isShowing()) {
            progresDialog.dismiss();
        }

        JobDetailActivity.pageStaus="FinishAll";
        Util.isAPIRefreshHomePage=true;


        Intent detail = new Intent(Step4ConformationActivity.this, JobDetailActivity.class);
        startActivity(detail);
        finish();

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
