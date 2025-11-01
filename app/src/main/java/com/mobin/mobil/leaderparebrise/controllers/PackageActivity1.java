package com.mobin.mobil.leaderparebrise.controllers;

import android.app.Activity;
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
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.DataBase.DatabaseHandler;
import com.mobin.mobil.leaderparebrise.gallaryclasses.CustomGallery;
import com.mobin.mobil.leaderparebrise.model.beanJobs;
import com.mobin.mobil.leaderparebrise.utils.SLeekUI;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;


public class PackageActivity1 extends BaseActivity {

    private static final String TAG = PackageActivity1.class.getSimpleName();
    public static Activity packageAct1;

    EditText /*fuel,*/ slope, km, comment;
    Spinner spinMonth, spinYear;
    public static ImageView imgSelectedCarImage;
    public static ArrayList<CustomGallery> arrPhotoList=null;
    public static CheckBox checkBoxSkipimage,checkboxIsDateRequired;
    Button send,cancel;
    TextView textDateLable;
    LinearLayout linDateView;

    String isSkipImage="0",isDateRequird="0";
    public static String SelectedImageURI="";

    private Calendar calendar;
    private int year, month, day;
    DatabaseHandler db;
    public static beanJobs plumberJobsSession;

    String[] arrMonth = { "MM", "01", "02", "03", "04","05","06","07","08","09","10","11","12" };
    String[] arrYear=null;

//    SharedPreferences prefs;
//    SharedPreferences.Editor editor;
//    String strSpinnerMonth = "", strSpinnerYear = "";

    @Override
    void initViews() {

    }


    @Override
    void setEvents() {

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_package);

        db= new DatabaseHandler(PackageActivity1.this);

        packageAct1=this;
        arrPhotoList = new ArrayList<CustomGallery>();

        //prefs = PreferenceManager.getDefaultSharedPreferences(this);

        calendar = Calendar.getInstance();
        year = calendar.get(Calendar.YEAR);
        month = calendar.get(Calendar.MONTH);
        day = calendar.get(Calendar.DAY_OF_MONTH);

        ArrayList<String> arrYearTemp = new ArrayList<String>();
        arrYearTemp.add(String.valueOf("YYYY"));
        arrYearTemp.add(String.valueOf(year));
        for(int i=1; i<6; i++)
        {
            arrYearTemp.add(String.valueOf(year+i));
        }
        arrYear = arrYearTemp.toArray(new String[arrYearTemp.size()]);

        km =(EditText) findViewById(R.id.km);
        slope =(EditText) findViewById(R.id.slope);
        comment =(EditText) findViewById(R.id.comment);

        spinMonth=(Spinner) findViewById(R.id.spinMonth);
        spinYear=(Spinner) findViewById(R.id.spinYear);

        send=(Button) findViewById(R.id.send);
        cancel=(Button) findViewById(R.id.cancel);

        textDateLable=(TextView) findViewById(R.id.textDateLable);
        linDateView=(LinearLayout) findViewById(R.id.linDateView);

        imgSelectedCarImage=(ImageView) findViewById(R.id.imgSelectedCarImage);
        checkBoxSkipimage=(CheckBox)findViewById(R.id.checkBoxSkipimage);
        checkboxIsDateRequired=(CheckBox)findViewById(R.id.checkboxIsDateRequired);

        slope.setVisibility(View.GONE);
        checkBoxSkipimage.setClickable(true);



        checkBoxSkipimage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                if(SelectedImageURI.equalsIgnoreCase(""))
                {
                    checkBoxSkipimage.setClickable(true);
                    if (isSkipImage.equalsIgnoreCase("1")) {
                        isSkipImage = "0";
                        checkBoxSkipimage.setChecked(false);
                    } else {
                        isSkipImage = "1";
                        checkBoxSkipimage.setChecked(true);
                    }
                }else
                {
                    isSkipImage = "0";
                    checkBoxSkipimage.setChecked(false);
                    checkBoxSkipimage.setClickable(false);
                }
            }
        });

        checkboxIsDateRequired.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if (isDateRequird.equalsIgnoreCase("1"))
                {
                    isDateRequird = "0";
                    textDateLable.setVisibility(View.VISIBLE);
                    linDateView.setVisibility(View.VISIBLE);
                    checkboxIsDateRequired.setChecked(false);
                } else {
                    isDateRequird = "1";
                    textDateLable.setVisibility(View.GONE);
                    linDateView.setVisibility(View.GONE);
                    checkboxIsDateRequired.setChecked(true);

                }
            }
        });


        imgSelectedCarImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                if(! isSkipImage.equalsIgnoreCase("1"))
                {
                    Intent pack=new Intent(PackageActivity1.this, EditImageActivity.class);
                    startActivity(pack);
                }
            }
        });

        final ArrayAdapter<String> spinnerArrayAdapter = new ArrayAdapter<String>(this,R.layout.item_spinner,arrMonth)
        {
            @Override
            public boolean isEnabled(int position){
                if(position == 0)
                {
                    // Disable the first item from Spinner
                    // First item will be use for hint
                    return false;
                }
                else
                {
                    return true;
                }
            }
            @Override
            public View getDropDownView(int position, View convertView,ViewGroup parent) {
                View view = super.getDropDownView(position, convertView, parent);
                TextView tv = (TextView) view.findViewById(R.id.textTitle);
                if(position == 0){
                    // Set the hint text color gray
                    tv.setTextColor(getResources().getColor(R.color.red_transperant));
                }
                else {
                    tv.setTextColor(getResources().getColor(R.color.black));
                }
                return view;
            }
        };
        spinnerArrayAdapter.setDropDownViewResource(R.layout.item_spinner);
        spinMonth.setAdapter(spinnerArrayAdapter);


        final ArrayAdapter<String> spinnerYearArrayAdapter = new ArrayAdapter<String>(this,R.layout.item_spinner,arrYear)
        {
            @Override
            public boolean isEnabled(int position){
                if(position == 0)
                {
                    return false;
                }
                else
                {
                    return true;
                }
            }
            @Override
            public View getDropDownView(int position, View convertView,ViewGroup parent) {
                View view = super.getDropDownView(position, convertView, parent);
                TextView tv = (TextView) view.findViewById(R.id.textTitle);
                if(position == 0){
                    // Set the hint text color gray
                    tv.setTextColor(getResources().getColor(R.color.red_transperant));
                }
                else {
                    tv.setTextColor(getResources().getColor(R.color.black));
                }
                return view;
            }
        };

        spinnerYearArrayAdapter.setDropDownViewResource(R.layout.item_spinner);
        spinYear.setAdapter(spinnerYearArrayAdapter);

        send.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String Mileage = km.getText().toString();
                String rep = slope.getText().toString();
                String strMonth=spinMonth.getSelectedItem().toString();
                String strYear=spinYear.getSelectedItem().toString();
                String strComment = comment.getText().toString();

                if(isSkipImage.equalsIgnoreCase("1"))
                {
                    if(isDateRequird.equalsIgnoreCase("1"))
                    {
                        if (!Mileage.equalsIgnoreCase(""))
                        {
                            SelectedImageURI="";
                            String strFilePath="";
                            Bitmap carIcon = BitmapFactory.decodeResource(getResources(), R.drawable.car_no_options);
                            try {
                                File file = new File(Environment.getExternalStorageDirectory() + File.separator + ""+ System.currentTimeMillis() + ".png");
                                file.createNewFile();
                                saveBitmapToJPG(carIcon, file);
                                strFilePath=String.valueOf(scanMediaFile(file));
                                strFilePath=strFilePath.replace("file://", "" );

                            } catch (IOException e) {
                                e.printStackTrace();
                            }

                            String date1 ="";// strYear+"-"+strMonth+"-"+"00";//2018-05-00


//                            JobDetailActivity.jobPackage = new JobPackage(JobDetailActivity.plumberJobs.getId(),JobDetailActivity.plumberJobs.getDossier_id(),
//                                    JobDetailActivity.plumberJobs.getTechnician_id(),/*fule*/"", Mileage, rep, date1,strComment, System.currentTimeMillis() / 1000,
//                                    ""/*strFilePath*/,"");

                            Log.e("job_id=",JobDetailActivity.plumberJobs.getId());
                            Log.e("technician_id=",JobDetailActivity.plumberJobs.getTechnician_id());
                            Log.e("Dossier_id=",JobDetailActivity.plumberJobs.getDossier_id());

                            JobDetailActivity.plumberJobs.setKm(Mileage);
                            JobDetailActivity.plumberJobs.setMonth("");
                            JobDetailActivity.plumberJobs.setYear("");
                            JobDetailActivity.plumberJobs.setSarvay_date(date1);
                            JobDetailActivity.plumberJobs.setComment(strComment);
                            JobDetailActivity.plumberJobs.setDamge_image(strFilePath);
                            JobDetailActivity.plumberJobs.setDamge_image_arr("");
                            //JobDetailActivity.plumberJobs.setIs_updatable("update");
                            db.updateJobs(JobDetailActivity.plumberJobs);

                            //Update data in temp tabme
                            plumberJobsSession.setKm(Mileage);
                            plumberJobsSession.setKm(Mileage);
                            plumberJobsSession.setMonth(strMonth);
                            plumberJobsSession.setYear(strYear);
                            plumberJobsSession.setSarvay_date(date1);
                            plumberJobsSession.setComment(strComment);
                            plumberJobsSession.setDamge_image(strFilePath);
                            plumberJobsSession.setDamge_image_arr("");
                            db.updateSessionJobs(plumberJobsSession);

                            SLeekUI.updateUI(send, R.string.success, R.string.send);
                            setResult(RESULT_OK);
                            Intent newIntent= new Intent(PackageActivity1.this,SignatureBoardActivity.class);
                            startActivity(newIntent);
                        } else {
                            SLeekUI.updateUI(send, "Remplir manquant", R.string.send);
                            setResult(RESULT_CANCELED);
                        }
                    }
                    else
                    {
                        if (!Mileage.equalsIgnoreCase("") && ! strMonth.equalsIgnoreCase("MM") && ! strYear.equalsIgnoreCase("YYYY") )
                        {

                            SelectedImageURI="";
                            String strFilePath="";

                            Bitmap carIcon = BitmapFactory.decodeResource(getResources(), R.drawable.car_no_options);
                            try {
                                File file = new File(Environment.getExternalStorageDirectory() + File.separator + ""+ System.currentTimeMillis() + ".png");
                                file.createNewFile();
                                saveBitmapToJPG(carIcon, file);
                                strFilePath=String.valueOf(scanMediaFile(file));
                                strFilePath=strFilePath.replace("file://", "" );

                            } catch (IOException e) {
                                e.printStackTrace();
                            }

                            String date1 = strYear+"-"+strMonth+"-"+"00";//2018-05-00
//                            JobDetailActivity.jobPackage = new JobPackage(JobDetailActivity.plumberJobs.getId(),JobDetailActivity.plumberJobs.getDossier_id(),
//                                    JobDetailActivity.plumberJobs.getTechnician_id(),/*fule*/"", Mileage, rep, date1,strComment, System.currentTimeMillis() / 1000,
//                                    ""/*strFilePath*/,"");

                            Log.e("job_id=",JobDetailActivity.plumberJobs.getId());
                            Log.e("technician_id=",JobDetailActivity.plumberJobs.getTechnician_id());
                            Log.e("Dossier_id=",JobDetailActivity.plumberJobs.getDossier_id());

                            JobDetailActivity.plumberJobs.setKm(Mileage);
                            JobDetailActivity.plumberJobs.setMonth(strMonth);
                            JobDetailActivity.plumberJobs.setYear(strYear);
                            JobDetailActivity.plumberJobs.setSarvay_date(date1);
                            JobDetailActivity.plumberJobs.setComment(strComment);
                            JobDetailActivity.plumberJobs.setDamge_image(strFilePath);
                            JobDetailActivity.plumberJobs.setDamge_image_arr("");
                            //JobDetailActivity.plumberJobs.setIs_updatable("update");
                            db.updateJobs(JobDetailActivity.plumberJobs);

                            //Update data in temp tabme
                            plumberJobsSession.setKm(Mileage);
                            plumberJobsSession.setKm(Mileage);
                            plumberJobsSession.setMonth(strMonth);
                            plumberJobsSession.setYear(strYear);
                            plumberJobsSession.setSarvay_date(date1);
                            plumberJobsSession.setComment(strComment);
                            plumberJobsSession.setDamge_image(strFilePath);
                            plumberJobsSession.setDamge_image_arr("");
                            db.updateSessionJobs(plumberJobsSession);

                            SLeekUI.updateUI(send, R.string.success, R.string.send);
                            setResult(RESULT_OK);
                            Intent newIntent= new Intent(PackageActivity1.this,SignatureBoardActivity.class);
                            startActivity(newIntent);
                        } else {
                            SLeekUI.updateUI(send, "Remplir manquant", R.string.send);
                            setResult(RESULT_CANCELED);
                        }
                    }
                }
                else
                {
                    if(isDateRequird.equalsIgnoreCase("1"))
                    {
                        if (!Mileage.equalsIgnoreCase("") && !SelectedImageURI.equalsIgnoreCase(""))
                        {
                            String strFilePath  = SelectedImageURI.replace("file://", "" );
                            String date1 ="";// strYear+"-"+strMonth+"-"+"00";//2018-05-00

//                            JobDetailActivity.jobPackage = new JobPackage(JobDetailActivity.plumberJobs.getId(),JobDetailActivity.plumberJobs.getDossier_id(),
//                                    JobDetailActivity.plumberJobs.getTechnician_id(),/*fule*/"", Mileage, rep, date1,strComment, System.currentTimeMillis() / 1000,
//                                    strFilePath,"");

                            Log.e("job_id=",JobDetailActivity.plumberJobs.getId());
                            Log.e("technician_id=",JobDetailActivity.plumberJobs.getTechnician_id());
                            Log.e("Dossier_id=",JobDetailActivity.plumberJobs.getDossier_id());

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

                            JobDetailActivity.plumberJobs.setKm(Mileage);
                            JobDetailActivity.plumberJobs.setMonth("");
                            JobDetailActivity.plumberJobs.setYear("");
                            JobDetailActivity.plumberJobs.setSarvay_date(date1);
                            JobDetailActivity.plumberJobs.setComment(strComment);
                            JobDetailActivity.plumberJobs.setDamge_image(strFilePath);
                            JobDetailActivity.plumberJobs.setDamge_image_arr(strDamageImagesArray);
                            //JobDetailActivity.plumberJobs.setIs_updatable("update");
                            db.updateJobs(JobDetailActivity.plumberJobs);

                            //Update data in temp tabme
                            plumberJobsSession.setKm(Mileage);
                            plumberJobsSession.setKm(Mileage);
                            plumberJobsSession.setMonth(strMonth);
                            plumberJobsSession.setYear(strYear);
                            plumberJobsSession.setSarvay_date(date1);
                            plumberJobsSession.setComment(strComment);
                            plumberJobsSession.setDamge_image(strFilePath);
                            plumberJobsSession.setDamge_image_arr(strDamageImagesArray);
                            db.updateSessionJobs(plumberJobsSession);

                            SLeekUI.updateUI(send, R.string.success, R.string.send);
                            setResult(RESULT_OK);
                            SelectedImageURI="";
                            Intent newIntent= new Intent(PackageActivity1.this,SignatureBoardActivity.class);
                            startActivity(newIntent);
                        } else {
                            SLeekUI.updateUI(send, "Remplir manquant", R.string.send);
                            setResult(RESULT_CANCELED);
                        }
                    }
                    else
                    {
                        if (!Mileage.equalsIgnoreCase("") && ! strMonth.equalsIgnoreCase("MM") && ! strYear.equalsIgnoreCase("YYYY") && !SelectedImageURI.equalsIgnoreCase(""))
                        {
                            String strFilePath  = SelectedImageURI.replace("file://", "" );
                            String date1 = strYear+"-"+strMonth+"-"+"00";//2018-05-00

//                            JobDetailActivity.jobPackage = new JobPackage(JobDetailActivity.plumberJobs.getId(),JobDetailActivity.plumberJobs.getDossier_id(),
//                                    JobDetailActivity.plumberJobs.getTechnician_id(),/*fule*/"", Mileage, rep, date1,strComment, System.currentTimeMillis() / 1000,
//                                    strFilePath,"");

                            Log.e("job_id=",JobDetailActivity.plumberJobs.getId());
                            Log.e("technician_id=",JobDetailActivity.plumberJobs.getTechnician_id());
                            Log.e("Dossier_id=",JobDetailActivity.plumberJobs.getDossier_id());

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

                            JobDetailActivity.plumberJobs.setKm(Mileage);
                            JobDetailActivity.plumberJobs.setMonth(strMonth);
                            JobDetailActivity.plumberJobs.setYear(strYear);
                            JobDetailActivity.plumberJobs.setSarvay_date(date1);
                            JobDetailActivity.plumberJobs.setComment(strComment);
                            JobDetailActivity.plumberJobs.setDamge_image(strFilePath);
                            JobDetailActivity.plumberJobs.setDamge_image_arr(strDamageImagesArray);
                            //JobDetailActivity.plumberJobs.setIs_updatable("update");
                            db.updateJobs(JobDetailActivity.plumberJobs);

                            //Update data in temp tabme
                            plumberJobsSession.setKm(Mileage);
                            plumberJobsSession.setKm(Mileage);
                            plumberJobsSession.setMonth(strMonth);
                            plumberJobsSession.setYear(strYear);
                            plumberJobsSession.setSarvay_date(date1);
                            plumberJobsSession.setComment(strComment);
                            plumberJobsSession.setDamge_image(strFilePath);
                            plumberJobsSession.setDamge_image_arr(strDamageImagesArray);
                            db.updateSessionJobs(plumberJobsSession);

                            SLeekUI.updateUI(send, R.string.success, R.string.send);
                            setResult(RESULT_OK);
                            SelectedImageURI="";
                            Intent newIntent= new Intent(PackageActivity1.this,SignatureBoardActivity.class);
                            startActivity(newIntent);
                        } else {
                            SLeekUI.updateUI(send, "Remplir manquant", R.string.send);
                            setResult(RESULT_CANCELED);
                        }
                    }
                }

            }
        });

        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        setPrefData();

    }


    public void setPrefData()
    {

        List<beanJobs> arrplumberJobsSession=db.getSessionJobsByJOBId(JobDetailActivity.plumberJobs.getId());

        if(arrplumberJobsSession.size() >0)
        {
            plumberJobsSession =arrplumberJobsSession.get(0);
            km.setText(plumberJobsSession.getKm());

            String strMonth=plumberJobsSession.getMonth();
            for(int i=0; i < arrMonth.length;i++)
            {
                String mm=arrMonth[i].toString().trim();
                if(mm.equalsIgnoreCase(strMonth))
                {
                    spinMonth.setSelection(i);
                    break;
                }
            }
            String strYear=plumberJobsSession.getYear();
            for(int i=0; i < arrYear.length;i++)
            {
                String yyyy=arrYear[i].toString().trim();
                if(yyyy.equalsIgnoreCase(strYear))
                {
                    spinYear.setSelection(i);
                    break;
                }
            }

            comment.setText(plumberJobsSession.getComment());

            if(plumberJobsSession.getIs_ras().equalsIgnoreCase("1")) {
                checkBoxSkipimage.setChecked(true);
                isSkipImage = "1";
            }else {
                checkBoxSkipimage.setChecked(false);
                isSkipImage = "0";
            }

            String DamgeImage=plumberJobsSession.getDamge_image();

            if(!DamgeImage.equalsIgnoreCase(""))
            {
                SelectedImageURI  = DamgeImage.replace("file://", "" );
                File imgFile = new  File(SelectedImageURI);
                if (imgFile.exists())
                {
                    Bitmap myBitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                    imgSelectedCarImage.setImageBitmap(myBitmap);
                }
            }

            if(plumberJobsSession.getIs_date_requird().equalsIgnoreCase("1"))
            {
                checkboxIsDateRequired.setChecked(true);
                textDateLable.setVisibility(View.GONE);
                linDateView.setVisibility(View.GONE);
                isDateRequird = "1";
            }else {
                checkboxIsDateRequired.setChecked(false);
                textDateLable.setVisibility(View.VISIBLE);
                linDateView.setVisibility(View.VISIBLE);
                isDateRequird = "0";
            }

            if(plumberJobsSession.getDamge_image_arr() != null && !plumberJobsSession.getDamge_image_arr().equalsIgnoreCase(""))
            {
                String strImageArray=plumberJobsSession.getDamge_image_arr().trim();

                List<String> elephantList = Arrays.asList(strImageArray.split(","));

                for (int i = 0; i < elephantList.size(); i++)
                {
                    String filePath=elephantList.get(i);
                    String strFilePath  = filePath.replace("file://", "" );
                    CustomGallery item = new CustomGallery();
                    item.sdcardPath = strFilePath;
                    arrPhotoList.add(item);
                }
            }
        }else
        {


            db.addSessionJobs(new beanJobs(JobDetailActivity.plumberJobs.getId(), "" /*km*/,"" /*month*/, "" /*year*/, "" /*comment*/, "" /*damge_image*/,
                ""/*damge_image_arr*/, "" /*is_ras*/, ""/*is_date_requird*/,""/*is_signature_image*/, ""/*survey_date*/,""/*doc1_image*/,""/*doc2_image*/,""/*doc3_image*/,""/*doc4_image*/,""/*mission_image*/));


            List<beanJobs> arrplumberJobsS1=db.getSessionJobsByJOBId(JobDetailActivity.plumberJobs.getId());
            if(arrplumberJobsS1.size() >0)
            {
                plumberJobsSession=arrplumberJobsS1.get(0);
            }


            /*km.setText(JobDetailActivity.plumberJobs.getKm());

            String strMonth=JobDetailActivity.plumberJobs.getMonth();
            for(int i=0; i < arrMonth.length;i++)
            {
                String mm=arrMonth[i].toString().trim();
                if(mm.equalsIgnoreCase(strMonth))
                {
                    spinMonth.setSelection(i);
                    break;
                }
            }
            String strYear=JobDetailActivity.plumberJobs.getYear();
            for(int i=0; i < arrYear.length;i++)
            {
                String yyyy=arrYear[i].toString().trim();
                if(yyyy.equalsIgnoreCase(strYear))
                {
                    spinYear.setSelection(i);
                    break;
                }
            }

            comment.setText(JobDetailActivity.plumberJobs.getComment());

            if(JobDetailActivity.plumberJobs.getIs_ras().equalsIgnoreCase("1")) {
                checkBoxSkipimage.setChecked(true);
                isSkipImage = "1";
            }else {
                checkBoxSkipimage.setChecked(false);
                isSkipImage = "0";
            }

            String DamgeImage=JobDetailActivity.plumberJobs.getDamge_image();

            if(!DamgeImage.equalsIgnoreCase(""))
            {
                SelectedImageURI  = DamgeImage.replace("file://", "" );
                File imgFile = new  File(SelectedImageURI);
                if (imgFile.exists())
                {
                    Bitmap myBitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                    imgSelectedCarImage.setImageBitmap(myBitmap);
                }
            }

            if(JobDetailActivity.plumberJobs.getIs_date_requird().equalsIgnoreCase("1"))
            {
                checkboxIsDateRequired.setChecked(true);
                textDateLable.setVisibility(View.GONE);
                linDateView.setVisibility(View.GONE);
                isDateRequird = "1";
            }else {
                checkboxIsDateRequired.setChecked(false);
                textDateLable.setVisibility(View.VISIBLE);
                linDateView.setVisibility(View.VISIBLE);
                isDateRequird = "0";
            }

            if(JobDetailActivity.plumberJobs.getDamge_image_arr() != null && !JobDetailActivity.plumberJobs.getDamge_image_arr().equalsIgnoreCase(""))
            {
                String strImageArray=JobDetailActivity.plumberJobs.getDamge_image_arr().trim();

                List<String> elephantList = Arrays.asList(strImageArray.split(","));

                for (int i = 0; i < elephantList.size(); i++)
                {
                    String filePath=elephantList.get(i);
                    String strFilePath  = filePath.replace("file://", "" );
                    CustomGallery item = new CustomGallery();
                    item.sdcardPath = strFilePath;
                    arrPhotoList.add(item);
                }
            }*/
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


    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 0 && resultCode == RESULT_OK) {
            imgSelectedCarImage.setImageBitmap(SLeekUI.getBitmapFromList(0));
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.e("PackageActivity1", "OnResume");

        List<beanJobs> arrplumberJobsSession = db.getSessionJobsByJOBId(JobDetailActivity.plumberJobs.getId());

        if (arrplumberJobsSession.size() > 0) {
            plumberJobsSession = arrplumberJobsSession.get(0);

            String DamgeImage = plumberJobsSession.getDamge_image();
            if (!DamgeImage.equalsIgnoreCase("")) {
                SelectedImageURI = DamgeImage.replace("file://", "");
                File imgFile = new File(SelectedImageURI);
                if (imgFile.exists()) {
                    Bitmap myBitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                    imgSelectedCarImage.setImageBitmap(myBitmap);
                }
            }


        }
    }
}
