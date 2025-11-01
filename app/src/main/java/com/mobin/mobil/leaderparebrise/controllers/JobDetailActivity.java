package com.mobin.mobil.leaderparebrise.controllers;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.text.Html;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;
import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.DataBase.DatabaseHandler;
import com.mobin.mobil.leaderparebrise.adapters.StepsPagerAdapter;
import com.mobin.mobil.leaderparebrise.api.APIMobil;
import com.mobin.mobil.leaderparebrise.helpers.AppPersistence;
import com.mobin.mobil.leaderparebrise.helpers.VerticalViewPager;
import com.mobin.mobil.leaderparebrise.interfaces.OnStepCompleteListener;
import com.mobin.mobil.leaderparebrise.model.AsBeforeDocListItem;
import com.mobin.mobil.leaderparebrise.model.Contact;
import com.mobin.mobil.leaderparebrise.model.JobPackage;
import com.mobin.mobil.leaderparebrise.model.PlumberJobs;
import com.mobin.mobil.leaderparebrise.model.User;
import com.mobin.mobil.leaderparebrise.model.beanJobs;
import com.mobin.mobil.leaderparebrise.utils.SLeekUI;
import com.mobin.mobil.leaderparebrise.utils.Util;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class JobDetailActivity extends BaseActivity implements OnStepCompleteListener {

    private static final String TAG = JobDetailActivity.class.getSimpleName();
    public static Activity jobDetailAct;
    public static String pageStaus="";

    public static beanJobs plumberJobs;
    //public static JobPackage jobPackage;

    VerticalViewPager verticalStepsPager;
    ScrollView root;

    ImageView imgBack,img_call, msg, img_waze, img_help;
    TextView loc,tvStartTime,tvEndTime,textMarque,textModel,textImamtriculation,textPieces;
    TextView textVerificationSteps/*,textAmount*/;
    LinearLayout linVerificationSteps/*,linAmount*/;

    String CurrentDAte = "";
    String SelectedDAte = "";

    public static boolean isbuttonClickable=false;
    private FusedLocationProviderClient mFusedLocationClient;
    public static SharedPreferences prefUpdate;
    DatabaseHandler db;


    @SuppressLint("MissingPermission")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setContentView(R.layout.activity_job_detail);
        super.onCreate(savedInstanceState);
        jobDetailAct=this;
        prefUpdate= PreferenceManager.getDefaultSharedPreferences(JobDetailActivity.this);
        db=new DatabaseHandler(JobDetailActivity.this);

        mFusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        img_call = findViewById(R.id.img_call);
        msg = findViewById(R.id.msg);
        img_waze = findViewById(R.id.img_waze);
        img_help = findViewById(R.id.img_help);
        loc = findViewById(R.id.loc);
        tvStartTime = findViewById(R.id.tvStartTime);
        tvEndTime = findViewById(R.id.tvEndTime);
        textMarque = findViewById(R.id.textMarque);
        textModel = findViewById(R.id.textModel);
        textImamtriculation = findViewById(R.id.textImamtriculation);
        textPieces = findViewById(R.id.textPieces);

        textVerificationSteps = findViewById(R.id.textVerificationSteps);
        //textAmount = findViewById(R.id.textAmount);
        linVerificationSteps =findViewById(R.id.linVerificationSteps);
       // linAmount = findViewById(R.id.linAmount);

        if (!CurrentDAte.equalsIgnoreCase(SelectedDAte)) {
//            img_call.setOnClickListener(null);
//            msg.setOnClickListener(null);
//            img_waze.setOnClickListener(null);
//            img_help.setOnClickListener(null);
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

                            Log.d("JobDetailActivity","lat="+lat+" lng="+lng);
                        } else {
                            Log.d("JobDetailActivity","Location null");
                        }
                    }
                });

        img_call.setOnClickListener(
                new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                if (!CurrentDAte.equalsIgnoreCase(SelectedDAte))
                {
                    Toast.makeText(JobDetailActivity.this,"Les actions sur ce bouton ne sont disponibles que le jour de l'intervention",Toast.LENGTH_LONG).show();
                } else {
                    try {
                        if(!plumberJobs.getPhone().equalsIgnoreCase("")) {
                            Intent intent1 = getPackageManager().getLaunchIntentForPackage("com.tcx.sipphone14");
                            if (intent1 != null) {

                                Intent intent2 = getPackageManager().getLaunchIntentForPackage("com.tcx.sipphone14");
                                intent2 = new Intent(Intent.ACTION_VIEW);
                                intent2.setPackage("com.tcx.sipphone14");
                                intent2.setData(Uri.parse("tel:" + plumberJobs.getPhone()));
                                Log.d("jobdetailactivity", "phone_no = " + plumberJobs.getPhone());
                                startActivity(intent2);

                                final Handler handler = new Handler();
                                handler.postDelayed(new Runnable() {
                                    @Override
                                    public void run() {
                                        Intent intent3 = new Intent(Intent.ACTION_VIEW);
                                        intent3.setPackage("com.tcx.sipphone14");
                                        intent3.setData(Uri.parse("tel:" + plumberJobs.getPhone()));
                                        Log.d("job deley", "phone_no = " + plumberJobs.getPhone());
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
                        }else
                        {
                            Toast.makeText(JobDetailActivity.this,"Numéro de contact non disponible",Toast.LENGTH_LONG).show();
                        }

                    } catch (Exception e)
                    {
                        Toast.makeText(JobDetailActivity.this,"Permissions denied",Toast.LENGTH_LONG).show();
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

                    Toast.makeText(JobDetailActivity.this,"Les actions sur ce bouton ne sont disponibles que le jour de l'intervention",Toast.LENGTH_LONG).show();

                }else
                {
                    if(!plumberJobs.getPhone().equalsIgnoreCase(""))
                    {
                        String number = plumberJobs.getPhone();  // The number on which you want to send SMS
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.fromParts("sms", number, null)));
                    }else
                    {
                        Toast.makeText(JobDetailActivity.this,"Numéro de contact non disponible",Toast.LENGTH_LONG).show();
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

                    Toast.makeText(JobDetailActivity.this,"Les actions sur ce bouton ne sont disponibles que le jour de l'intervention",Toast.LENGTH_LONG).show();

                }else
                {
                    try {
                        if(!plumberJobs.getLat().equalsIgnoreCase("") && !plumberJobs.getLng().equalsIgnoreCase(""))
                        {
                            Intent intent = getPackageManager().getLaunchIntentForPackage("com.waze");
                            if (intent != null) {


                                String geoUri = "http://maps.google.com/maps?q=loc:" + plumberJobs.getLat() + "," + plumberJobs.getLng() + " (" + plumberJobs.getSchedule_title() + ")";
                                //String geoUri = "http://maps.google.com/maps?q=loc:" + 22.258129 + "," + 70.778661 + " (" + plumberJobs.getExtra().getSchedule_title() + ")";
                                intent = new Intent(Intent.ACTION_VIEW);
                                intent.setPackage("com.waze");
                                intent.setData(Uri.parse(geoUri));
                                Log.d("jobdetailactivity","phone_no = "+plumberJobs.getPhone());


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
                            Toast.makeText(JobDetailActivity.this,"Emplacement non trouvé",Toast.LENGTH_LONG).show();
                        }
                    }catch (Exception e)
                    {
                        Toast.makeText(JobDetailActivity.this,"Permissions denied",Toast.LENGTH_LONG).show();
                    }

                }


            }
        });

        img_help.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v) {
                Toast.makeText(JobDetailActivity.this, "Comming Soon", Toast.LENGTH_SHORT).show();
            }
        });

//
//        if(!hasPermissions(this, PERMISSIONS)){
//            ActivityCompat.requestPermissions(this, PERMISSIONS, PERMISSION_ALL);
//        }


    }

    @Override
    public void onBackPressed() {
        //super.onBackPressed();

        if(pageStaus.equalsIgnoreCase("FinishAll"))
        {
            pageStaus="";
            try {
                finishAffinity();
                Intent packageDetail = new Intent(JobDetailActivity.this, MainActivity.class);
                startActivity(packageDetail);
                finish();
            }catch (Exception e)
            {
                Intent packageDetail = new Intent(JobDetailActivity.this, MainActivity.class);
                startActivity(packageDetail);
                finish();
            }

        }else
        {
            pageStaus="";
            //onBackPressed();
            finish();
        }

    }

//    public void backPressed(View v)
//    {
//
//        if(pageStaus.equalsIgnoreCase("FinishAll"))
//        {
//            pageStaus="";
//            try {
//                finishAffinity();
//                Intent packageDetail = new Intent(JobDetailActivity.this, MainActivity.class);
//                startActivity(packageDetail);
//                finish();
//            }catch (Exception e)
//            {
//                Intent packageDetail = new Intent(JobDetailActivity.this, MainActivity.class);
//                startActivity(packageDetail);
//                finish();
//            }
//
//        }else
//        {
//            onBackPressed();
//            finish();
//        }
//
//    }

    @Override
    protected void initViews()
    {
        verticalStepsPager = findViewById(R.id.pager);
        verticalStepsPager.setAdapter(new StepsPagerAdapter(getSupportFragmentManager()));
        imgBack=(ImageView) findViewById(R.id.imgBack);
        //  setStepsRecycler();

       // plumberJobs = getIntent().getParcelableExtra("plumberJob");

        //Contact contact = plumberJobs.getContact();
        getLabelView(R.id.header).setText("Dossier n°: "+plumberJobs.getDossier_id().trim());
        getLabelView(R.id.title).setVisibility(View.GONE);


        String strLastname="";
        if(plumberJobs.getLast_name() != null && ! plumberJobs.getLast_name().equalsIgnoreCase(""))
        {
            strLastname=plumberJobs.getLast_name().trim();
        }else
        {
            strLastname="";
        }

        String strFirstname="";
        if(plumberJobs.getFirst_name() != null && !plumberJobs.getFirst_name().equalsIgnoreCase(""))
        {
            strFirstname=plumberJobs.getFirst_name().trim();
            StringBuilder builder = new StringBuilder();
            String cap = strFirstname.substring(0, 1).toUpperCase() + strFirstname.substring(1).toLowerCase();
            builder.append(cap);
            strFirstname=builder.toString();
        }else
        {
            strFirstname="";
        }

        String strCompanyName="";
        if(plumberJobs.getCompany() !=null)
        {
            strCompanyName=plumberJobs.getCompany();
        }else
        {
            strCompanyName="";
        }


        if(!strCompanyName.equalsIgnoreCase(""))
        {
            getLabelView(R.id.name).setText(Html.fromHtml("<B>Soc "+strCompanyName+" "+ strLastname.toUpperCase()+"</B> "+strFirstname));
        }else
        {
            if(plumberJobs.getGender().equalsIgnoreCase("Soc"))
            {
                getLabelView(R.id.name).setText(Html.fromHtml("<B>"+strLastname.toUpperCase()+"</B> "+strFirstname));
            }else
            {
                getLabelView(R.id.name).setText(Html.fromHtml("<B>"+plumberJobs.getGender()+" "+strLastname.toUpperCase()+"</B> "+strFirstname));
            }

        }

        imgBack.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(pageStaus.equalsIgnoreCase("FinishAll"))
                {
                    pageStaus="";
                    try {
                        finishAffinity();
                        Intent packageDetail = new Intent(JobDetailActivity.this, MainActivity.class);
                        startActivity(packageDetail);
                        finish();
                    }catch (Exception e)
                    {
                        Intent packageDetail = new Intent(JobDetailActivity.this, MainActivity.class);
                        startActivity(packageDetail);
                        finish();
                    }

                }else
                {
                    pageStaus="";
                    finish();
                }
            }
        });


        //getLabelView(R.id.loc).setText(String.format("%s %s %s %s %s", plumberJobs.getStreet_1().trim(), plumberJobs.getPostal_code().trim(), plumberJobs.getCity().trim(), plumberJobs.getState().trim(), plumberJobs.getCountry().trim()));
        getLabelView(R.id.loc).setText(plumberJobs.getAdresse_intervention()+", "+plumberJobs.getPostal_code()+", "+plumberJobs.getCity());

        if(!plumberJobs.getStart_date().equalsIgnoreCase(""))
        {
            getLabelView(R.id.tvStartTime).setText(SLeekUI.stripHtml(SLeekUI.formattedFrenchDate(plumberJobs.getStart_date())));
        }else
        {
            getLabelView(R.id.tvStartTime).setText("");
        }

        if(!plumberJobs.getEnd_date().equalsIgnoreCase(""))
        {
            getLabelView(R.id.tvEndTime).setText(SLeekUI.formattedFrenchDate(plumberJobs.getEnd_date()));
        }else
        {
            getLabelView(R.id.tvEndTime).setText("");
        }

        try
        {
            getLabelView(R.id.notes).setText(SLeekUI.stripHtml(plumberJobs.getMessage()));
            getLabelView(R.id.textMarque).setText(SLeekUI.stripHtml(plumberJobs.getMarque()));
            getLabelView(R.id.textModel).setText(SLeekUI.stripHtml(plumberJobs.getModele()));
            getLabelView(R.id.textImamtriculation).setText(SLeekUI.stripHtml(plumberJobs.getImmatriculation()));
        }catch (Exception e)
        {

        }

        //getLabelView(R.id.textPieces).setText(SLeekUI.stripHtml(plumberJobs.getExtra().getSchedule_title()));

        String strVitrageName=plumberJobs.getVitrage_name().trim();
        strVitrageName=strVitrageName.replace("|","\n");
        getLabelView(R.id.textPieces).setText(strVitrageName);

        String Doc1=plumberJobs.getGreen_card();
        String Doc2=plumberJobs.getGray_card();
        String Doc3=plumberJobs.getAnother_document();
        String Doc4=plumberJobs.getGet_check();
        String DocValue4= plumberJobs.getGet_check_value();
        String Doc5=plumberJobs.getInsurance_number();

        if(Doc1.equalsIgnoreCase("1") || Doc2.equalsIgnoreCase("1") || Doc3.equalsIgnoreCase("1") || Doc4.equalsIgnoreCase("1") || Doc5.equalsIgnoreCase("1"))
        {
            getLinToastView(R.id.linVerificationSteps).setVisibility(View.VISIBLE);

            String strVerificationSteps="";

            if(Doc1.equalsIgnoreCase("1"))
            {
                strVerificationSteps="Doit récupérer Carte verte";
            }

            if(Doc2.equalsIgnoreCase("1"))
            {
                if(!strVerificationSteps.equalsIgnoreCase(""))
                {
                    strVerificationSteps=strVerificationSteps+"\nDoit récupérer Carte grise";
                }else
                {
                    strVerificationSteps="Doit récupérer Carte grise";
                }

            }

            if(Doc3.equalsIgnoreCase("1"))
            {
                if(!strVerificationSteps.equalsIgnoreCase(""))
                {
                    strVerificationSteps=strVerificationSteps+"\nDoit récupérer un autre document";
                }else
                {
                    strVerificationSteps="Doit récupérer un autre document";
                }

            }

            if(Doc4.equalsIgnoreCase("1"))
            {
                if(!strVerificationSteps.equalsIgnoreCase(""))
                {
                    strVerificationSteps=strVerificationSteps+"\nDoit récupérer un Paiement "+DocValue4+"€";
                }else
                {
                    strVerificationSteps="Doit récupérer un Paiement "+DocValue4+"€";
                }
            }

            if(Doc5.equalsIgnoreCase("1"))
            {
                if(!strVerificationSteps.equalsIgnoreCase(""))
                {
                    strVerificationSteps=strVerificationSteps+"\nDoit appeller assurance";
                }else
                {
                    strVerificationSteps="Doit appeller assurance";
                }

            }



            getLabelView(R.id.textVerificationSteps).setText(""+strVerificationSteps);

//            if(Doc4.equalsIgnoreCase("1"))
//            {
//                getLinToastView(R.id.linAmount).setVisibility(View.VISIBLE);
//                getLabelView(R.id.textAmount).setText(DocValue4+"€");
//            }else
//            {
//                getLinToastView(R.id.linAmount).setVisibility(View.GONE);
//            }


        }else
        {
            getLinToastView(R.id.linVerificationSteps).setVisibility(View.GONE);
           // getLinToastView(R.id.linAmount).setVisibility(View.GONE);
        }


        checkJobTimeValidity();

    }


    private void checkJobTimeValidity()
    {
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
        //String time = getString(R.string.time) + ": " + remainderTime + " Min";
        //getLabelView(R.id.time).setText(time);

        if (System.currentTimeMillis() == jobStart.getTimeInMillis() + (24 * 60 * 60 * 1000))
        {
            findViewById(R.id.steps).setEnabled(false);
            Log.i("stepsDisabled", "disabled");
        }
    }

    public void hitStepsApi(final int stepNo)
    {
        if(stepNo == 1)
        {
            if(Util.isNetworkAvailable(JobDetailActivity.this))
            {
                APIMobil.stepsApi(plumberJobs.getId(), stepNo, JobDetailActivity.this);
            }else
            {

                Calendar cDate = Calendar.getInstance();
                String currentTime = Util.getdateyyyyMMddhhmmss(String.valueOf(cDate.getTime()));//2018-07-03 06:25:44

                plumberJobs.setCurrent_steps("1");
                plumberJobs.setIs_updatable("update");
                plumberJobs.setStep1(Util.currentLatitude +","+Util.currentLongitude);
                plumberJobs.setSteps1_times(currentTime);
                db.updateJobs(plumberJobs);
                moveToStep(2);
            }

        }else if(stepNo == 2)
        {
            if(Util.isNetworkAvailable(JobDetailActivity.this))
            {
                APIMobil.stepsApi(plumberJobs.getId(), stepNo, JobDetailActivity.this);
            }else
            {
                Calendar cDate = Calendar.getInstance();
                String currentTime = Util.getdateyyyyMMddhhmmss(String.valueOf(cDate.getTime()));//2018-07-03 06:25:44
                plumberJobs.setCurrent_steps("2");
                plumberJobs.setIs_updatable("update");
                plumberJobs.setStep2(Util.currentLatitude +","+Util.currentLongitude);
                plumberJobs.setSteps2_times(currentTime);
                db.updateJobs(plumberJobs);
                moveToStep(3);
            }

        }

        Util.isAPIRefreshHomePage=true;

    }

    public void openPackageUI(final int stepNo)
    {
        if(stepNo ==3)
        {
            Intent packageDetail = new Intent(JobDetailActivity.this, PackageActivity1.class);
            startActivityForResult(packageDetail, stepNo);
        }else if(stepNo ==4)
        {
            Intent packageDetail = new Intent(JobDetailActivity.this, Step4ConformationActivity.class);
            startActivityForResult(packageDetail, stepNo);

        }else if(stepNo ==5)
        {
            Toast.makeText(JobDetailActivity.this,""+getResources().getString(R.string.Step4_message),Toast.LENGTH_LONG).show();
        }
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
                //moveToStep(AppPersistence.getInt(JobDetailActivity.this, plumberJobs.getId()));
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
                }else if(currentStep.equalsIgnoreCase("3"))
                {
                    moveToStep(4);
                }else if(currentStep.equalsIgnoreCase("4"))
                {
                    moveToStep(5);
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
                break;
            case 2:
                verticalStepsPager.setCurrentItem(1, true);
                break;
            case 3:
                verticalStepsPager.setCurrentItem(2, true);
                break;
            case 4:
                verticalStepsPager.setCurrentItem(3, true);

                break;
            case 5:
                verticalStepsPager.setCurrentItem(4, true);
                try {
                    img_call.setOnClickListener(null);
                    msg.setOnClickListener(null);
                    img_waze.setOnClickListener(null);
                    //img_help.setOnClickListener(null);
                } catch (Exception e)
                {

                }
                break;

        }
    }

    @Override
    public void OnStepCompleted(int stepNo) {

        if (stepNo == 1) {
            moveToStep(2);
            //plumberJobs.setCurrent_steps("2");
            plumberJobs.setCurrent_steps("1");
            db.updateJobs(plumberJobs);
            AppPersistence.saveInt(this, plumberJobs.getId(), 2);
        } else if (stepNo == 2) {
            moveToStep(3);
            //plumberJobs.setCurrent_steps("3");
            plumberJobs.setCurrent_steps("2");
            db.updateJobs(plumberJobs);
            AppPersistence.saveInt(this, plumberJobs.getId(), 3);
        } else if (stepNo == 3) {
            moveToStep(4);
            //plumberJobs.setCurrent_steps("4");
            plumberJobs.setCurrent_steps("3");
            db.updateJobs(plumberJobs);
            AppPersistence.saveInt(this, plumberJobs.getId(), stepNo);

        } else if (stepNo == 4) {
            moveToStep(5);
            //plumberJobs.setCurrent_steps("5");
            plumberJobs.setCurrent_steps("4");
            db.updateJobs(plumberJobs);
            AppPersistence.saveInt(this, plumberJobs.getId(), stepNo);
        } else {
            Toast.makeText(this, R.string.success, Toast.LENGTH_SHORT).show();
            AppPersistence.saveInt(this, plumberJobs.getId(), stepNo);
            //onBackPressed();
        }
        Util.isAPIRefreshHomePage=true;
    }

    @Override
    public void OnStepFailed(int step, String error) {

    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {

        if (requestCode == 4 && resultCode == RESULT_OK) {
            Log.d("JobDetailActivity","Step 4");
            //hitStepsApi(4);
        } else if (requestCode == 3 && resultCode == RESULT_OK) {
            Log.d("JobDetailActivity","Step 3");
            //moveToStep(4);
            //hitStepsApi(3);
        }
    }



}
