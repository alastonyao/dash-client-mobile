package com.mobin.mobil.leaderparebrise.controllers;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import android.support.annotation.NonNull;
import android.support.v7.app.AlertDialog;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import com.fxn.pix.Pix;
import com.fxn.utility.PermUtil;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;
import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.DataBase.DatabaseHandler;
import com.mobin.mobil.leaderparebrise.adapters.SelecectedMissionPhotoAdaper;
import com.mobin.mobil.leaderparebrise.adapters.SelecectedPhotoAdaper;
import com.mobin.mobil.leaderparebrise.adapters.StepsPagerAdapter;
import com.mobin.mobil.leaderparebrise.adapters.StepsPagerMissonAdapter;
import com.mobin.mobil.leaderparebrise.api.APIMobil;
import com.mobin.mobil.leaderparebrise.gallaryclasses.Action;
import com.mobin.mobil.leaderparebrise.gallaryclasses.CustomGallery;
import com.mobin.mobil.leaderparebrise.helpers.AppPersistence;
import com.mobin.mobil.leaderparebrise.helpers.VerticalViewPager;
import com.mobin.mobil.leaderparebrise.interfaces.OnMissionStepCompleteListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnStepCompleteListener;
import com.mobin.mobil.leaderparebrise.model.Contact;
import com.mobin.mobil.leaderparebrise.model.JobPackage;
import com.mobin.mobil.leaderparebrise.model.PlumberJobs;
import com.mobin.mobil.leaderparebrise.model.UploadStatus;
import com.mobin.mobil.leaderparebrise.model.User;
import com.mobin.mobil.leaderparebrise.model.beanJobs;
import com.mobin.mobil.leaderparebrise.utils.SLeekUI;
import com.mobin.mobil.leaderparebrise.utils.Util;
import com.nostra13.universalimageloader.cache.memory.impl.WeakMemoryCache;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.ImageLoaderConfiguration;
import com.nostra13.universalimageloader.core.assist.ImageScaleType;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;

public class JobDetailActivityMission extends BaseActivity implements OnMissionStepCompleteListener{

    private static final String TAG = JobDetailActivityMission.class.getSimpleName();
    public static Activity jobDetailAct;

    public static beanJobs plumberJobs;
    DatabaseHandler db;

    ImageView img_call, msg, img_waze, img_help,ivTakePhotos;
    TextView loc,tvStartTime,tvEndTime;
    RecyclerView recyclerImageGallery;

    String CurrentDAte = "";
    String SelectedDAte = "";

    public static boolean isbuttonClickable=false;
    private FusedLocationProviderClient mFusedLocationClient;
    ImageLoader imageLoader;
    VerticalViewPager verticalStepsPager;

    ProgressDialog progresDialog;

    public ArrayList<CustomGallery> arrPhotoList=null;


    @SuppressLint("MissingPermission")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setContentView(R.layout.activity_job_detail_mission);
        super.onCreate(savedInstanceState);
        jobDetailAct=this;
        db=new DatabaseHandler(JobDetailActivityMission.this);
        arrPhotoList = new ArrayList<CustomGallery>();

        mFusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        img_call = findViewById(R.id.img_call);
        msg = findViewById(R.id.msg);
        img_waze = findViewById(R.id.img_waze);
        img_help = findViewById(R.id.img_help);
        loc = findViewById(R.id.loc);
        tvStartTime = findViewById(R.id.tvStartTime);
        tvEndTime = findViewById(R.id.tvEndTime);


        if (!CurrentDAte.equalsIgnoreCase(SelectedDAte)) {

            loc.setOnClickListener(null);

        } else {
            Log.d(TAG, "Current date not equal select date");
        }

        mFusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, new OnSuccessListener<Location>() {
                    @Override
                    public void onSuccess(Location location) {
                        // Got last known location. In some rare situations this can be null.
                        if (location != null) {
                            // Logic to handle location object

                            Double lat = location.getLatitude();
                            Double lng = location.getLongitude();

                            Log.d("JobDetailActivity1","lat="+lat+" lng="+lng);
                        } else {
                            Log.d("JobDetailActivity1","Location null");
                        }
                    }
                });

        img_call.setOnClickListener(new View.OnClickListener()
                {
                    @Override
                    public void onClick(View v)
                    {

                        if (!CurrentDAte.equalsIgnoreCase(SelectedDAte))
                        {
                            Toast.makeText(JobDetailActivityMission.this,"Les actions sur ce bouton ne sont disponibles que le jour de l'intervention",Toast.LENGTH_LONG).show();
                        } else {
                            try {
                                if(!plumberJobs.getPhone().equalsIgnoreCase("")) {
                                    Intent intent1 = getPackageManager().getLaunchIntentForPackage("com.tcx.sipphone14");
                                    if (intent1 != null) {

                                        Intent intent2 = getPackageManager().getLaunchIntentForPackage("com.tcx.sipphone14");
                                        intent2 = new Intent(Intent.ACTION_VIEW);
                                        intent2.setPackage("com.tcx.sipphone14");
                                        intent2.setData(Uri.parse("tel:" + plumberJobs.getPhone()));
                                        Log.d("JobDetailActivity1","phone_no = "+plumberJobs.getPhone());
                                        startActivity(intent2);

                                        final Handler handler = new Handler();
                                        handler.postDelayed(new Runnable() {
                                            @Override
                                            public void run() {
                                                Intent intent3 = new Intent(Intent.ACTION_VIEW);
                                                intent3.setPackage("com.tcx.sipphone14");
                                                intent3.setData(Uri.parse("tel:" + plumberJobs.getPhone()));
                                                Log.d("job deley","phone_no = "+plumberJobs.getPhone());
                                                startActivity(intent3);
                                            }
                                        }, 9000);

                                    } else {
                                        // Bring user to the market or let them choose an app?
                                        intent1 = new Intent(Intent.ACTION_VIEW);

                                        intent1.setData(Uri.parse("market://details?id=com.tcx.sipphone14"));
                                        startActivity(intent1);
                                    }
                                    //intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                                    startActivity(intent1);

                                }else {
                                    Toast.makeText(JobDetailActivityMission.this,"Numéro de contact non disponible",Toast.LENGTH_LONG).show();
                                }

                            } catch (Exception e)
                            {
                                Toast.makeText(JobDetailActivityMission.this,"Permissions denied",Toast.LENGTH_LONG).show();
                            }

                        }

                    }
                });


        msg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                if (!CurrentDAte.equalsIgnoreCase(SelectedDAte))
                {

                    Toast.makeText(JobDetailActivityMission.this,"Les actions sur ce bouton ne sont disponibles que le jour de l'intervention",Toast.LENGTH_LONG).show();

                }else
                {
                    if(!plumberJobs.getPhone().equalsIgnoreCase("")) {
                        String number = plumberJobs.getPhone();  // The number on which you want to send SMS
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.fromParts("sms", number, null)));
                    }else
                    {
                        Toast.makeText(JobDetailActivityMission.this,"Numéro de contact non disponible",Toast.LENGTH_LONG).show();
                    }
                }

            }
        });


        img_waze.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                if (!CurrentDAte.equalsIgnoreCase(SelectedDAte))
                {

                    Toast.makeText(JobDetailActivityMission.this,"Les actions sur ce bouton ne sont disponibles que le jour de l'intervention",Toast.LENGTH_LONG).show();

                }else
                {
                    try {
                        if(!plumberJobs.getLat().equalsIgnoreCase("") && !plumberJobs.getLng().equalsIgnoreCase("")) {
                            Intent intent = getPackageManager().getLaunchIntentForPackage("com.waze");
                            if (intent != null) {


                                String geoUri = "http://maps.google.com/maps?q=loc:" + plumberJobs.getLat() + "," + plumberJobs.getLng() + " (" + plumberJobs.getSchedule_title() + ")";
                                //String geoUri = "http://maps.google.com/maps?q=loc:" + 22.258129 + "," + 70.778661 + " (" + plumberJobs.getExtra().getSchedule_title() + ")";
                                intent = new Intent(Intent.ACTION_VIEW);
                                intent.setPackage("com.waze");
                                intent.setData(Uri.parse(geoUri));
                                Log.d("JobDetailActivity1", "phone_no = " + plumberJobs.getPhone());

                            } else {
                                // Bring user to the market or let them choose an app?
                                intent = new Intent(Intent.ACTION_VIEW);

                                intent.setData(Uri.parse("market://details?id=com.waze"));
                                startActivity(intent);
                            }
                            //intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                            startActivity(intent);
                        }else
                        {
                            Toast.makeText(JobDetailActivityMission.this,"Emplacement non trouvé",Toast.LENGTH_LONG).show();
                        }

                    }catch (Exception e)
                    {
                        Toast.makeText(JobDetailActivityMission.this,"Permissions denied",Toast.LENGTH_LONG).show();
                    }

                }


            }
        });

        img_help.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v) {
                Toast.makeText(JobDetailActivityMission.this, "Comming Soon", Toast.LENGTH_SHORT).show();
            }
        });

        ivTakePhotos.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(arrPhotoList.size() >= 10)
                {
                    Toast.makeText(JobDetailActivityMission.this,"Vous pouvez sélectionner 10 photos maximum.",Toast.LENGTH_LONG).show();
                }else
                {
                    if(arrPhotoList.size() ==0)
                    {
                        Pix.start(JobDetailActivityMission.this, 100, 10);
                    }else if(arrPhotoList.size() ==1)
                    {
                        Pix.start(JobDetailActivityMission.this, 100, 9);
                    }else if(arrPhotoList.size() ==2)
                    {
                        Pix.start(JobDetailActivityMission.this, 100, 8);
                    }else if(arrPhotoList.size() ==3)
                    {
                        Pix.start(JobDetailActivityMission.this, 100, 7);
                    }else if(arrPhotoList.size() ==4)
                    {
                        Pix.start(JobDetailActivityMission.this, 100, 6);
                    }else if(arrPhotoList.size() ==5)
                    {
                        Pix.start(JobDetailActivityMission.this, 100, 5);
                    }else if(arrPhotoList.size() ==6)
                    {
                        Pix.start(JobDetailActivityMission.this, 100, 4);
                    }else if(arrPhotoList.size() ==7)
                    {
                        Pix.start(JobDetailActivityMission.this, 100, 3);
                    }else if(arrPhotoList.size() ==8)
                    {
                        Pix.start(JobDetailActivityMission.this, 100, 2);
                    }else if(arrPhotoList.size() ==9)
                    {
                        Pix.start(JobDetailActivityMission.this, 100, 1);
                    }


                }
            }
        });



        setPrefData();

    }


    public void setPrefData()
    {

        List<beanJobs> arrplumberJobsSession=db.getSessionJobsByJOBId(JobDetailActivityMission.plumberJobs.getId());

        if(arrplumberJobsSession.size() > 0)
        {
            beanJobs plumberJobsSession  =arrplumberJobsSession.get(0);

            if(plumberJobsSession.getMission_images() != null && !plumberJobsSession.getMission_images().equalsIgnoreCase(""))
            {
                String strImageArray=plumberJobsSession.getMission_images().trim();

                List<String> elephantList = Arrays.asList(strImageArray.split(","));

                for (int i = 0; i < elephantList.size(); i++)
                {
                    String filePath=elephantList.get(i);
                    String strFilePath  = filePath.replace("file://", "" );
                    CustomGallery item = new CustomGallery();
                    item.sdcardPath = strFilePath;
                    arrPhotoList.add(item);
                }

                if(arrPhotoList.size() >0)
                {
                    recyclerImageGallery.setVisibility(View.VISIBLE);
                    SelecectedMissionPhotoAdaper adapter = new SelecectedMissionPhotoAdaper(getApplicationContext(), arrPhotoList);
                    recyclerImageGallery.setAdapter(adapter);
                }

            }
        }else
        {
            db.addSessionJobs(new beanJobs(JobDetailActivityMission.plumberJobs.getId(), "" /*km*/,"" /*month*/, "" /*year*/, "" /*comment*/, "" /*damge_image*/,
                    ""/*damge_image_arr*/, "" /*is_ras*/, ""/*is_date_requird*/,""/*is_signature_image*/, ""/*survey_date*/,""/*doc1_image*/,""/*doc2_image*/,""/*doc3_image*/,""/*doc4_image*/,""/*mission_image*/));

        }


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

                    String strDamageImagesArray="";
                    if(arrPhotoList.size()> 0)
                    {
                        for (int i =0; i< arrPhotoList.size();i++)
                        {
                            if(i == 0)
                            {
                                strDamageImagesArray=arrPhotoList.get(i).sdcardPath.toString();
                            }else
                            {
                                strDamageImagesArray=strDamageImagesArray+","+arrPhotoList.get(i).sdcardPath.toString();
                            }
                        }
                    }

                    plumberJobs.setMission_images(strDamageImagesArray);
                    db.updateJobs(plumberJobs);
                    db.updateSessionJobs(plumberJobs);

                    recyclerImageGallery.setVisibility(View.VISIBLE);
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
                    Pix.start(JobDetailActivityMission.this, 100, 10);
                } else {
                    Toast.makeText(JobDetailActivityMission.this, "Approve permissions to open Pix ImagePicker", Toast.LENGTH_LONG).show();
                }
                return;
            }

            // other 'case' lines to check for other
            // permissions this app might request.
        }
    }



    public void backPressed(View v)
    {
        onBackPressed();
        finish();
    }

    @Override
    protected void initViews()
    {
        verticalStepsPager = findViewById(R.id.pager);
        verticalStepsPager.setAdapter(new StepsPagerMissonAdapter(getSupportFragmentManager()));

        //Contact contact = plumberJobs.getContact();
        //getLabelView(R.id.header).setText("Dossier n°: "+plumberJobs.getExtra().getDossier_id().trim());
        getLabelView(R.id.header).setText(plumberJobs.getSchedule_title().trim());
        getLabelView(R.id.title).setVisibility(View.GONE);

        ivTakePhotos=(ImageView)findViewById(R.id.ivTakePhotos);

        recyclerImageGallery =(RecyclerView) findViewById(R.id.recyclerImageGallery);
        recyclerImageGallery.setHasFixedSize(true);

        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(getApplicationContext(),2);
        recyclerImageGallery.setLayoutManager(layoutManager);
        recyclerImageGallery.setVisibility(View.GONE);

        //getLabelView(R.id.loc).setText(plumberJobs.getAdresse_intervention());
        //getLabelView(R.id.loc).setText(String.format("%s %s %s %s", plumberJobs.getStreet_1().trim(), plumberJobs.getCity().trim(), plumberJobs.getState().trim(), plumberJobs.getCountry().trim()));
        getLabelView(R.id.loc).setText(plumberJobs.getAdresse_intervention()+", "+plumberJobs.getPostal_code()+", "+plumberJobs.getCity());
        getLabelView(R.id.tvStartTime).setText(SLeekUI.stripHtml(SLeekUI.formattedFrenchDate(plumberJobs.getStart_date())));
        getLabelView(R.id.tvEndTime).setText(SLeekUI.formattedFrenchDate(plumberJobs.getEnd_date()));
        getLabelView(R.id.notes).setText(SLeekUI.stripHtml(plumberJobs.getMessage()));

        checkJobTimeValidity();

    }


    private void checkJobTimeValidity() {
        Date jobStartDate = SLeekUI.getFrenchTimeFromString(plumberJobs.getStart_date());
        Date jobEndDate = SLeekUI.getFrenchTimeFromString(plumberJobs.getEnd_date());
        Calendar cDate = Calendar.getInstance();
        Calendar jobStart = Calendar.getInstance();
        jobStart.setTime(jobStartDate);
        jobStart.set(Calendar.MONTH, cDate.get(Calendar.MONTH));
        Calendar jobEnd = Calendar.getInstance();
        jobEnd.setTime(jobEndDate);
        jobEnd.set(Calendar.MONTH, cDate.get(Calendar.MONTH));


        DateFormat outputFormat = new SimpleDateFormat("dd MM yyyy", Locale.US);
        DateFormat inputFormat = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy", Locale.US);

        //String inputText = "Sat Apr 28 19:10:51 GMT+05:30 2018";
        String inputText = String.valueOf(cDate.getTime());
        String inputText1 = String.valueOf(jobStart.getTime());

        Date date = null;
        Date date1 = null;
        try {
            date = inputFormat.parse(inputText);
            date1 = inputFormat.parse(inputText1);

        } catch (ParseException e) {
            e.printStackTrace();
        }

        CurrentDAte = outputFormat.format(date);
        SelectedDAte = outputFormat.format(date1);
        Log.d("Current Date = ", "0 = "+String.valueOf(CurrentDAte));
        Log.d("Selected Date = ", "1 = "+String.valueOf(SelectedDAte));

        if (CurrentDAte.equalsIgnoreCase(SelectedDAte))
        {
            isbuttonClickable=true;
        }else {
            isbuttonClickable=false;//false
        }

        long remainderTime;
        if (cDate.getTime().after(jobStart.getTime())) {
            remainderTime = 0;
        } else {
            //  remainderTime = Integer.parseInt(minutesFormatter.format(new Date(jobEndDate.getTime() - jobStartDate.getTime())));
            long diff = jobEnd.getTime().getTime() - cDate.getTime().getTime();
            remainderTime = (diff / 1000) / 60;
            if (remainderTime < 0)
                remainderTime = 0;
        }

    }

    public void hitStepsApi(final int stepNo)
    {
        if(Util.isNetworkAvailable(JobDetailActivityMission.this))
        {
            APIMobil.stepsApiMission(plumberJobs.getId(), stepNo, JobDetailActivityMission.this);
        }else
        {
            Calendar cDate = Calendar.getInstance();
            String currentTime = Util.getdateyyyyMMddhhmmss(String.valueOf(cDate.getTime()));//2018-07-03 06:25:44
            plumberJobs.setCurrent_steps("1");
            plumberJobs.setIs_updatable("update");
            plumberJobs.setStep1(Util.currentLatitude +","+Util.currentLongitude);
            plumberJobs.setSteps1_times(currentTime);
            db.updateJobs(plumberJobs);
            Util.isAPIRefreshHomePage=true;
            moveToStep(2);
        }

    }

    public void hitSteps2FinishApi(final int stepNo)
    {
        if(Util.isNetworkAvailable(JobDetailActivityMission.this))
        {
            if(arrPhotoList.size()> 0)
            {
                uploadMultiFile();
            }else
            {
                APIMobil.stepsApiMission(plumberJobs.getId(), stepNo, JobDetailActivityMission.this);
            }

        }else
        {
            String strDamageImagesArray="";
            if(arrPhotoList.size()> 0)
            {
                for (int i =0; i< arrPhotoList.size();i++)
                {
                    if(i == 0)
                    {
                        strDamageImagesArray=arrPhotoList.get(i).sdcardPath.toString();
                    }else
                    {
                        strDamageImagesArray=strDamageImagesArray+","+arrPhotoList.get(i).sdcardPath.toString();
                    }
                }


            }

            Calendar cDate = Calendar.getInstance();
            String currentTime = Util.getdateyyyyMMddhhmmss(String.valueOf(cDate.getTime()));//2018-07-03 06:25:44
            plumberJobs.setCurrent_steps("2");
            plumberJobs.setIs_updatable("update");
            plumberJobs.setStep2(Util.currentLatitude +","+Util.currentLongitude);
            plumberJobs.setSteps2_times(currentTime);
            plumberJobs.setMission_images(strDamageImagesArray);
            db.updateJobs(plumberJobs);
            Util.isAPIRefreshHomePage=true;
            moveToStep(3);
        }

        //Toast.makeText(JobDetailActivityMission.this,""+getResources().getString(R.string.Step2Mission_message),Toast.LENGTH_LONG).show();
    }

    public void hitSteps3FinishApi(final int stepNo)
    {
        Toast.makeText(JobDetailActivityMission.this,""+getResources().getString(R.string.Step2Mission_message),Toast.LENGTH_LONG).show();
    }

    @Override
    protected void setEvents() {

        setLastStep();
    }

    private void setLastStep()
    {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

                String currentStep=plumberJobs.getCurrent_steps();

                if(currentStep.equalsIgnoreCase("") || currentStep.equalsIgnoreCase("0"))
                {
                    moveToStep(1);
                }else if(currentStep.equalsIgnoreCase("1"))
                {
                    moveToStep(2);
                }else if(currentStep.equalsIgnoreCase("2"))
                {
                    moveToStep(3);
                }
            }
        }, 300);
    }

    private void moveToStep(int stepNo)
    {
        Log.d("moveToStep","CALL MOVE STEP");

        switch (stepNo) {
            case 1:
                verticalStepsPager.setCurrentItem(0, true);
                ivTakePhotos.setVisibility(View.GONE);
                recyclerImageGallery.setVisibility(View.GONE);
                break;
            case 2:
                verticalStepsPager.setCurrentItem(1, true);
                ivTakePhotos.setVisibility(View.VISIBLE);
                recyclerImageGallery.setVisibility(View.VISIBLE);

                break;
            case 3:
                verticalStepsPager.setCurrentItem(2, true);
                ivTakePhotos.setVisibility(View.GONE);
                recyclerImageGallery.setVisibility(View.GONE);
                try {
                    img_call.setOnClickListener(null);
                    msg.setOnClickListener(null);
                    img_waze.setOnClickListener(null);
                    //img_help.setOnClickListener(null);
                }catch (Exception e)
                {

                }

                break;

        }
    }


    private void uploadMultiFile()
    {

        progresDialog=new ProgressDialog(JobDetailActivityMission.this);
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

        builder.addFormDataPart("appointment_id", plumberJobs.getId());
        builder.addFormDataPart("technician_id", plumberJobs.getTechnician_id());


        for (int i = 0; i < filePaths.size(); i++)
        {
            File file = new File(filePaths.get(i));
            builder.addFormDataPart("mission_images[]", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
        }

        MultipartBody requestBody = builder.build();
        Call<UploadStatus> call = APIMobil.getAPI().steps2MissionAPI(requestBody);
        call.enqueue(new Callback<UploadStatus>() {
            @Override
            public void onResponse(@NonNull Call<UploadStatus> call, @NonNull retrofit2.Response<UploadStatus> response) {

                UploadStatus ResponseStatus = response.body();
                Log.e("Steps2 Mission Responc=",""+ResponseStatus);
                Log.e("Responce Status=","= "+ResponseStatus.isStatus());

                if(ResponseStatus.isStatus())
                {
                    try {
                        AppPersistence.saveInt(JobDetailActivityMission.this, plumberJobs.getId(), 2);
                        APIMobil.stepsApiMission(plumberJobs.getId(), 2, JobDetailActivityMission.this);

                    }catch (Exception e)
                    {
                        if (progresDialog != null && progresDialog.isShowing()) {
                            progresDialog.dismiss();
                        }
                    }

                }else
                {
                    Toast.makeText(JobDetailActivityMission.this,""+ResponseStatus.getMsg() ,Toast.LENGTH_LONG).show();
                    if (progresDialog != null && progresDialog.isShowing()) {
                        progresDialog.dismiss();
                    }
                }
            }
            @Override
            public void onFailure(@NonNull Call<UploadStatus> call, @NonNull Throwable t)
            {
                Log.d(TAG, "Error " + t.getMessage());
                if (progresDialog != null && progresDialog.isShowing()) {
                    progresDialog.dismiss();
                }
            }
        });

    }


    @Override
    public void OnMissionStepCompleted(int stepNo)
    {
        if (progresDialog != null && progresDialog.isShowing()) {
            progresDialog.dismiss();
        }
        if (stepNo == 1)
        {

            moveToStep(2);
            plumberJobs.setCurrent_steps("2");
            AppPersistence.saveInt(this, plumberJobs.getId(), 2);
        } else if (stepNo == 2)
        {
            moveToStep(3);
            plumberJobs.setCurrent_steps("3");
            AppPersistence.saveInt(this, plumberJobs.getId(), 3);
        }
        Util.isAPIRefreshHomePage=true;
    }

    @Override
    public void OnMissionStepFailed(int step, String error)
    {
        if (progresDialog != null && progresDialog.isShowing()) {
            progresDialog.dismiss();
        }
    }




}
