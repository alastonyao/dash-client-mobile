package com.mobin.mobil.leaderparebrise.controllers;

import android.Manifest;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.provider.Settings;

import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.core.content.FileProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.appcompat.app.AppCompatActivity;

import android.text.Html;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.firebase.messaging.FirebaseMessaging;
import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.api.APIMobil;
import com.mobin.mobil.leaderparebrise.interfaces.OnApplicationVersionListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnTermCondition1Listener;
import com.mobin.mobil.leaderparebrise.model.AppVersionResponse;
import com.mobin.mobil.leaderparebrise.model.TeamCondition1;
import com.mobin.mobil.leaderparebrise.notifications.Config;
import com.mobin.mobil.leaderparebrise.notifications.NotificationUtils;
import com.mobin.mobil.leaderparebrise.utils.ToastService;
import com.mobin.mobil.leaderparebrise.utils.Util;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

import retrofit2.Response;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * Created by macbook on 22/11/2017.
 */

public abstract class BaseActivity extends AppCompatActivity implements OnApplicationVersionListener, OnTermCondition1Listener {

    public static boolean isVisible = false;
    public final static int REQUEST_CODE = 1234;
    public static final int READ_WRITE_STORAGE = 52;
    private ProgressDialog mProgressDialog;
    // public static Activity basActivi;

    ProgressBar pb;
    Dialog dialog;
    int downloadedSize = 0;
    int totalSize = 0;
    int fileSizeInMB;
    TextView cur_val;

    private BroadcastReceiver mRegistrationBroadcastReceiver;


    // Progress Dialog
    private ProgressDialog pDialog;
    // Progress dialog type (0 - for Horizontal progress bar)
    public static final int progress_bar_type = 0;
    //public static int APPLICATION_VERSION_CODE = 2;
    File file;

    public SharedPreferences prefUpdate;

    private boolean overlayDialogShown = false;

    public static synchronized GoogleApiClient buildGoogleApiClient(Context context, GoogleApiClient.ConnectionCallbacks callbacks, GoogleApiClient.OnConnectionFailedListener connectionFailedListener) {
        //   Toast.makeText(this,"buildGoogleApiClient",Toast.LENGTH_SHORT).show();
        //   pGoogleApiClient = new GoogleApiClient.Builder(this).addApi(Places.GEO_DATA_API).addApi(Places.PLACE_DETECTION_API).enableAutoManage(this,this).build();

        return new GoogleApiClient.Builder(context).addConnectionCallbacks(callbacks).addOnConnectionFailedListener(connectionFailedListener).addApi(LocationServices.API).build();
    }

//    public static LocationRequest getLocationRequest() {
//        Log.d("BaseActivity","getLocationRequest");
//        LocationRequest locationRequest = new LocationRequest();
//        //locationRequest.setInterval(300000); //5 minutes
//        locationRequest.setInterval(10000); //10 seconds
//        //locationRequest.setFastestInterval(300000); //5 minutes
//        locationRequest.setFastestInterval(10000); //10 seconds
//        locationRequest.setPriority(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
//        locationRequest.setSmallestDisplacement(0.1F); //1/10 meter
//
//        return locationRequest;
//    }

    public static boolean hasLocationPermission(BaseActivity baseActivity) {
        boolean permission = true;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            permission = ActivityCompat.checkSelfPermission(baseActivity, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
                    && ActivityCompat.checkSelfPermission(baseActivity, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED;
            if (!permission) {
                baseActivity.requestPermissions(new String[]{Manifest.permission.ACCESS_COARSE_LOCATION, Manifest.permission.ACCESS_FINE_LOCATION}, 3);
            }
        }
        return permission;
    }

    public static boolean hasPermissions(Context context, String... permissions) {
        if (context != null && permissions != null) {
            for (String permission : permissions) {
                if (ActivityCompat.checkSelfPermission(context, permission) != PackageManager.PERMISSION_GRANTED) {
                    return false;
                }
            }
        }
        return true;
    }

    public void call(String number) {
        startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + number)));
    }

    abstract void initViews();

    abstract void setEvents();

    public void setMapUI(OnMapReadyCallback callback, int containerID) {
        SupportMapFragment supportMapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(containerID);
        supportMapFragment.getMapAsync(callback);
    }

    public void setMapUI(Fragment fragment, OnMapReadyCallback onMapReadyCallback) {
        SupportMapFragment supportMapFragment = (SupportMapFragment) fragment.getChildFragmentManager().findFragmentById(R.id.map);
        supportMapFragment.getMapAsync(onMapReadyCallback);
    }

    public void setMapUI(Fragment fragment, OnMapReadyCallback onMapReadyCallback, int fragmentContainerID) {
        SupportMapFragment supportMapFragment = (SupportMapFragment) fragment.getChildFragmentManager().findFragmentById(fragmentContainerID);
        supportMapFragment.getMapAsync(onMapReadyCallback);
    }

    public TextView getLabelView(int id) {
        return findViewById(id);
    }

    public LinearLayout getLinToastView(int id) {
        return findViewById(id);
    }

    public EditText getLabelViewInput(int id) {
        return findViewById(id);
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefUpdate = PreferenceManager.getDefaultSharedPreferences(BaseActivity.this);

        initViews();
        setEvents();

        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            Util.screenWidth = (displayMetrics.widthPixels) / 7;
            int height = displayMetrics.heightPixels;
        } catch (Exception e) {
        }


        mRegistrationBroadcastReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {

                playNotificationSound(context);
                // checking for type intent filter
                if (intent.getAction().equals(Config.APPOINTMENT_NOTIFICATION)) {
                    final String notification_type = intent.getStringExtra("notification_type");
                    final String message = intent.getStringExtra("message");

                    if (notification_type != null && !notification_type.equalsIgnoreCase("")) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(BaseActivity.this);
                        builder.setTitle("" + getResources().getString(R.string.app_name));
                        builder.setMessage("" + message);
                        builder.setCancelable(true);
                        builder.setNeutralButton("OK", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.dismiss();
                            }
                        });
                        builder.show();

                    }
                    FirebaseMessaging.getInstance().subscribeToTopic(Config.TOPIC_GLOBAL);

                } else if (intent.getAction().equals(Config.INTERVATION_NOTIFICATION)) {
                    final String notification_type = intent.getStringExtra("notification_type");
                    final String message = intent.getStringExtra("message");

                    if (notification_type != null && !notification_type.equalsIgnoreCase("")) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(BaseActivity.this);
                        builder.setTitle("" + getResources().getString(R.string.app_name));
                        builder.setMessage("" + message);
                        builder.setCancelable(true);
                        builder.setNeutralButton("OK", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.dismiss();
                            }
                        });
                        builder.show();

                    }
                    FirebaseMessaging.getInstance().subscribeToTopic(Config.TOPIC_GLOBAL);

                }
            }
        };


        if (Util.isNetworkAvailable(BaseActivity.this)) {
            APIMobil.getApplicationVersion(BaseActivity.this);

            APIMobil.getTeamsConditionsNew(BaseActivity.this);

        }

    }


    public void playNotificationSound(Context context) {
        try {
            Uri notification = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
            Ringtone r = RingtoneManager.getRingtone(context, notification);
            r.play();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    protected void onRestart() {

        Log.d("BaseActivity", "onRestart");

        //basActivi=BaseActivity.this;
        //checkLocation(BaseActivity.this);

        super.onRestart();
    }


    @Override
    protected void onResume() {
        super.onResume();

        Log.d("BaseActivity", "onResume");
        setVisible(true);

        if (Build.VERSION.SDK_INT >= 23 && !Settings.canDrawOverlays(this)) {
            if (!overlayDialogShown) {
                overlayDialogShown = true;

                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(BaseActivity.this);
                alertDialogBuilder.setTitle(BaseActivity.this.getResources().getString(R.string.app_name))
                        .setMessage("Paramétrage de l'écran de superposition")
                        .setCancelable(false)
                        .setPositiveButton("Paramètres", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                dialog.dismiss();
                                overlayDialogShown = false;

                                Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.fromParts("package", getApplicationContext().getPackageName(), null));
                                startActivityForResult(intent, REQUEST_CODE);
                            }
                        });

                AlertDialog alertDialog = alertDialogBuilder.create();
                alertDialog.show();
            }
        } else {
            Start();
        }

        // register GCM registration complete receiver
        LocalBroadcastManager.getInstance(this).registerReceiver(mRegistrationBroadcastReceiver, new IntentFilter(Config.REGISTRATION_COMPLETE));

        // register new push message receiver
        // by doing this, the activity will be notified each time a new message arrives
        LocalBroadcastManager.getInstance(this).registerReceiver(mRegistrationBroadcastReceiver, new IntentFilter(Config.APPOINTMENT_NOTIFICATION));
        LocalBroadcastManager.getInstance(this).registerReceiver(mRegistrationBroadcastReceiver, new IntentFilter(Config.INTERVATION_NOTIFICATION));
        NotificationUtils.clearNotifications(getApplicationContext());

    }

    @Override
    public void onPause() {
        super.onPause();
        LocalBroadcastManager.getInstance(this).unregisterReceiver(mRegistrationBroadcastReceiver);
        Log.d("BaseActivity", "onPause");
        setVisible(false);

        Stop();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE) {
            if (Settings.canDrawOverlays(this)) {
                Start();
            }
        }
    }


    public void Start() {
        startService(new Intent(BaseActivity.this, ToastService.class));
    }

    public void Stop() {
        stopService(new Intent(BaseActivity.this, ToastService.class));
    }


    @Override
    public void onSuccessReceivedTeamsConditions(Response<TeamCondition1> response) {
        TeamCondition1 beenTeamsCon = response.body();

        String strCondions = beenTeamsCon.getContent().getRendered().toString();

        SharedPreferences.Editor editor = prefUpdate.edit();
        editor.putString("str_teams_conditions", strCondions);
        editor.commit();

        //textContains.setText(Html.fromHtml(strCondions));

    }

    @Override
    public void onFailedTeamsConditions(String error) {

    }

    /**
     * Background Async Task to download file
     */
    class DownloadFileFromURL extends AsyncTask<String, String, String> {

        /**
         * Before starting background thread
         * Show Progress Bar Dialog
         */
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            // showDialog(progress_bar_type);
        }

        /**
         * Downloading file in background thread
         */
        @Override
        protected String doInBackground(String... f_url) {
            int count;
            try {
                URL url = new URL(f_url[0]);
                URLConnection conection = url.openConnection();
                conection.connect();
                // this will be useful so that you can show a tipical 0-100% progress bar
                final int lenghtOfFile = conection.getContentLength();

                // download the file
                InputStream input = new BufferedInputStream(url.openStream(), 8192);

                String strURL = url.toString();
                String fileName = strURL.substring(strURL.lastIndexOf('/') + 1, strURL.length());
                File SDCardRoot = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS); //External Storage path Download
                file = new File(SDCardRoot, "" + fileName);//mobileparebriseds.apk

                FileOutputStream fileOutput = new FileOutputStream(file);

                //create a buffer...
                byte[] buffer = new byte[1024];
                int bufferLength = 0;

                while ((bufferLength = input.read(buffer)) > 0) {
                    fileOutput.write(buffer, 0, bufferLength);
                    downloadedSize += bufferLength;
                    // update the progressbar //
                    runOnUiThread(new Runnable() {
                        public void run() {
                            //pb.setProgress(downloadedSize);
                            //float per = ((float)downloadedSize/totalSize) * 100;
                            publishProgress("" + (int) ((downloadedSize * 100) / lenghtOfFile));
                            //cur_val.setText("Downloaded " + downloadedSize + "KB / " + totalSize + "KB (" + (int)per + "%)" );
                        }
                    });
                }

                fileOutput.close();

                input.close();

            } catch (Exception e) {
                Log.e("Error: ", e.getMessage());
            }

            return null;
        }

        /**
         * Updating progress bar
         */
        protected void onProgressUpdate(String... progress) {
            // setting progress percentage
            //pDialog.setProgress(Integer.parseInt(progress[0]));
        }


        @Override
        protected void onPostExecute(String file_url) {

            try {
                if (android.os.Build.VERSION.SDK_INT <= android.os.Build.VERSION_CODES.M) {
                    Log.d("BaseActivity", "call if for app update");
                    // do something for phones running an SDK before lollipop
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setDataAndType(Uri.fromFile(file), "application/vnd.android.package-archive");
                    startActivity(intent);
                } else {
                    Log.d("BaseActivity", "call else for app update");
                    // Do something for lollipop and above versions
                    Uri apkURI = FileProvider.getUriForFile(BaseActivity.this, BaseActivity.this.getApplicationContext().getPackageName() + ".provider", file);
                    Intent install = new Intent(Intent.ACTION_VIEW);
                    install.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    install.setDataAndType(apkURI, "application/vnd.android.package-archive");
                    install.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    BaseActivity.this.startActivity(install);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

        }

    }

    /**
     * Showing Dialog
     */
    @Override
    protected Dialog onCreateDialog(int id) {
        switch (id) {
            case progress_bar_type: // we set this to 0
                pDialog = new ProgressDialog(this);
                pDialog.setMessage("Downloading file. Please wait...");
                pDialog.setIndeterminate(false);
                pDialog.setMax(100);
                pDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
                pDialog.setCancelable(false);
                pDialog.show();
                return pDialog;
            default:
                return null;
        }
    }


    @Override
    public void onSuccessReceive(Response<AppVersionResponse> response) {

        AppVersionResponse appVersionResponse = response.body();
        //Float fromAPIAppVersion = Float.valueOf(appVersionResponse.getVersion());
        String fromAPIAppVersion = appVersionResponse.getVersion().toString().trim();
        final String downloadPath = appVersionResponse.getApk();
        Log.d("BaseActivity", "res=" + fromAPIAppVersion);


        String currentAppVersionCode = "";
        try {
            PackageInfo pInfo = BaseActivity.this.getPackageManager().getPackageInfo(getPackageName(), 0);
            currentAppVersionCode = pInfo.versionName;
            Log.d("Version Name", "=" + currentAppVersionCode);

        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }

        if (!currentAppVersionCode.equalsIgnoreCase(fromAPIAppVersion)) {
            new DownloadFileFromURL().execute(downloadPath);

//            AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(BaseActivity.this);
//            alertDialogBuilder.setTitle(BaseActivity.this.getResources().getString(R.string.app_name))
//                    .setMessage("Application Update Available")
//                    .setCancelable(true)
//                    .setPositiveButton("Update", new DialogInterface.OnClickListener() {
//                        public void onClick(DialogInterface dialog, int id) {
//
//                            new DownloadFileFromURL().execute(downloadPath);
//                        }
//                    });
//
//            AlertDialog alertDialog = alertDialogBuilder.create();
//            alertDialog.show();
        } else {
            Log.i("BaseActivity", "Application is upto date.");
        }
    }

    @Override
    public void onFailed(String error) {
        Log.d("BaseActivity", "call fail");
    }


}
