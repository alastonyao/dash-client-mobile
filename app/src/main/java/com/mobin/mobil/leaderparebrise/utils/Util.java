package com.mobin.mobil.leaderparebrise.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.api.APIMobil;
import com.mobin.mobil.leaderparebrise.controllers.DocumentsSubmitActivity;
import com.mobin.mobil.leaderparebrise.helpers.AppPersistence;
import com.mobin.mobil.leaderparebrise.interfaces.OnStepCompleteListener;
import com.mobin.mobil.leaderparebrise.model.Contact;
import com.mobin.mobil.leaderparebrise.model.beanJobs;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class Util
{

     static boolean gps_enabled = false;

    public static Toast toast;
    public static boolean isAPIRefreshHomePage=false;
    public static String GCM_ID="";

    public static final String TEMP_PHOTO_FILE_NAME = "temp_photo.jpg";

    public static LayoutInflater li;
    public static WindowManager wm;
    public static WindowManager.LayoutParams params;

    public static LinearLayout linToastView;
    public static View myview;
    public static double currentLatitude=0.0;
    public static double currentLongitude=0.0;
    public static String selectedDate="";
    public static int screenWidth=0;

    public static void checkLocation(final Activity activity) {
        LocationManager lm = (LocationManager) activity.getSystemService(Context.LOCATION_SERVICE);
        try {

            gps_enabled = lm.isProviderEnabled(LocationManager.GPS_PROVIDER);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getdateyyyyMMdd(String strDate)
    {
        String finalDate="";
        try
        {
            SimpleDateFormat spf=new SimpleDateFormat("dd MMMM yyyy", Locale.FRANCE);//yyyy-MM-dd hh:mm:ss
            Date newDate=spf.parse(strDate);
            spf= new SimpleDateFormat("yyyy/MM/dd");
            finalDate = spf.format(newDate);

        }catch (Exception e)
        {
            e.printStackTrace();
        }
        return finalDate;
    }

    public static String getdateyyyyMMddhhmmss(String strDate)
    {
        String finalDate="";
        try
        {
            SimpleDateFormat spf = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy", Locale.US);
            //SimpleDateFormat spf=new SimpleDateFormat("dd MMMM yyyy", Locale.FRANCE);//yyyy-MM-dd hh:mm:ss
            Date newDate=spf.parse(strDate);
            spf= new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            finalDate = spf.format(newDate);

        }catch (Exception e)
        {
            e.printStackTrace();
        }
        return finalDate;
    }

    public static boolean isNetworkAvailable(Context context)
    {
        boolean isNetworkStatus=false;
        ConnectivityManager cm = (ConnectivityManager) context.getApplicationContext().getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        if (null != activeNetwork) {
            if(activeNetwork.getType() == ConnectivityManager.TYPE_WIFI)
            {
                isNetworkStatus = true;
                //answer="You are connected to a WiFi Network";
            }
            if(activeNetwork.getType() == ConnectivityManager.TYPE_MOBILE)
            {
                isNetworkStatus=true;
                //answer = "You are connected to a Mobile Network";
            }
        }
        else {
            isNetworkStatus=false;
            //answer = "No internet Connectivity";
        }

        return isNetworkStatus;
    }



    public static void saveBitmapToJPG(Bitmap bitmap, File photo) throws IOException {
        Bitmap newBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(newBitmap);
        canvas.drawColor(Color.WHITE);
        canvas.drawBitmap(bitmap, 0, 0, null);
        OutputStream stream = new FileOutputStream(photo);
        newBitmap.compress(Bitmap.CompressFormat.PNG, 80, stream);
        stream.close();
    }

    public static Uri scanMediaFile(File photo) {
        Uri signatureURI = Uri.fromFile(photo);
        return  signatureURI;
    }



    public static String getFileExtension(File file) {
        String fileName = file.getName();
        if(fileName.lastIndexOf(".") != -1 && fileName.lastIndexOf(".") != 0)
            return fileName.substring(fileName.lastIndexOf(".")+1);
        else return "";
    }


}
