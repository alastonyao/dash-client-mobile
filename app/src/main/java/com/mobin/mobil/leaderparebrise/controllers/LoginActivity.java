package com.mobin.mobil.leaderparebrise.controllers;

import android.Manifest;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Environment;
import android.preference.PreferenceManager;
import android.provider.Settings;
import androidx.annotation.NonNull;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputLayout;
import androidx.core.app.ActivityCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.appcompat.app.AppCompatActivity;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.api.APIMobil;
import com.mobin.mobil.leaderparebrise.helpers.AppPersistence;
import com.mobin.mobil.leaderparebrise.interfaces.OnLoginListener;
import com.mobin.mobil.leaderparebrise.model.Auth;
import com.mobin.mobil.leaderparebrise.model.User;
import com.mobin.mobil.leaderparebrise.notifications.Config;
import com.mobin.mobil.leaderparebrise.notifications.NotificationUtils;
import com.mobin.mobil.leaderparebrise.utils.Util;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;

import static com.mobin.mobil.leaderparebrise.utils.SLeekUI.updateUI;

public class LoginActivity extends AppCompatActivity implements OnLoginListener {

    EditText etName, etPass;
    Button login;
    TextInputLayout inputLayoutName, inputLayoutPassword;
    public SharedPreferences prefUpdate;

    int PERMISSION_ALL = 1;
    String[] PERMISSIONS = {Manifest.permission.ACCESS_FINE_LOCATION,Manifest.permission.CALL_PHONE,Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.CAMERA, Manifest.permission.POST_NOTIFICATIONS};

    private BroadcastReceiver mRegistrationBroadcastReceiver;

    public void forgotPassword(View v) {
        startActivity(new Intent(v.getContext(), ForgotPasswordActivity.class));
    }

    ProgressDialog progresDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setContentView(R.layout.activity_login);
        super.onCreate(savedInstanceState);
        prefUpdate= PreferenceManager.getDefaultSharedPreferences(LoginActivity.this);
        etName = findViewById(R.id.name);
        etPass = findViewById(R.id.password);
        inputLayoutName = findViewById(R.id.inputLayoutName);
        inputLayoutPassword = findViewById(R.id.inputLayoutPassword);


//        if(APIMobil.baseURL.contains("dev"))
//        {
//            etName.setText("technicien-test@centraleparebrise.fr");
//            etPass.setText("1cBSNuYlu!@tMh)9p*bT9fwR");
//        }

        if(!hasPermissions(this, PERMISSIONS)){
            ActivityCompat.requestPermissions(this, PERMISSIONS, PERMISSION_ALL);
        }

        displayFirebaseRegId();
    }


    public void login(View v)
    {
        login = (Button) v;
        String name = etName.getText().toString().trim();
        String password = etPass.getText().toString().trim();

        if(Util.isNetworkAvailable(LoginActivity.this))
        {
            if(!name.equalsIgnoreCase(""))
            {
                if(!password.equalsIgnoreCase(""))
                {
                    progresDialog=new ProgressDialog(LoginActivity.this);
                    progresDialog.setCancelable(false);
                    progresDialog.setMessage(getResources().getString(R.string.loading));
                    progresDialog.setIndeterminate(true);
                    progresDialog.show();

                    APIMobil.login(LoginActivity.this, new Auth(name, password/*,device_id,notification_token*/), this);
                }else
                {
                    showSnackbar(getResources().getString(R.string.Please_enter_password));
                }
            }else
            {
                showSnackbar(getResources().getString(R.string.please_enter_the_email_id));
            }

        }else
        {
            showSnackbar(getResources().getString(R.string.Please_check_your_internet_connection));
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

    @Override
    public void OnLoginSuccess(User user)
    {
        callNotificationToken(user);
    }

    public static boolean hasPermissions(Context context, String... permissions)
    {
        if (context != null && permissions != null)
        {
            for (String permission : permissions)
            {
                if (ActivityCompat.checkSelfPermission(context, permission) != PackageManager.PERMISSION_GRANTED) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public void OnLoginFail(String error)
    {
        if(progresDialog !=null && progresDialog.isShowing())
        {
            progresDialog.dismiss();
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(LoginActivity.this);
        builder.setTitle(""+getResources().getString(R.string.app_name));
        builder.setMessage(""+error);
        builder.setCancelable(true);
        builder.setNeutralButton("OK", new DialogInterface.OnClickListener()
        {
            @Override
            public void onClick(DialogInterface dialog, int which)
            {
                dialog.dismiss();
            }
        });
        builder.show();
        //updateUI(login, error, R.string.login);
    }


    @Override
    protected void onResume() {
        super.onResume();
        LocalBroadcastManager.getInstance(this).registerReceiver(mRegistrationBroadcastReceiver,new IntentFilter(Config.REGISTRATION_COMPLETE));
        NotificationUtils.clearNotifications(getApplicationContext());

    }


    @Override
    protected void onPause() {
        LocalBroadcastManager.getInstance(this).unregisterReceiver(mRegistrationBroadcastReceiver);
        super.onPause();
    }


    private void displayFirebaseRegId() {
        SharedPreferences pref = getApplicationContext().getSharedPreferences(Config.SHARED_PREF, 0);
        String regId = pref.getString("regId", null);
        if (!TextUtils.isEmpty(regId))
        {
            Log.e("SignUpActivity", "Firebase Reg Id: " + regId);
            Util.GCM_ID = regId;
        }else {
            Log.e("SignUpActivity", "Firebase Reg Id is not received yet!= ");
        }
    }



    private void callNotificationToken(final User user)
    {

        MultipartBody.Builder builder = new MultipartBody.Builder();
        builder.setType(MultipartBody.FORM);

        String device_id= Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID);
        String notification_token=Util.GCM_ID;

        Log.i("device_id", ""+device_id);
        Log.i("FCM ID ", ""+notification_token);

        builder.addFormDataPart("device_id", device_id);
        builder.addFormDataPart("notification_token", notification_token);

        String userToken=user.token;//eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJ1dWlkIjoiMjEyMjViMDctMjE3YS00MTNlLTgxOWMtNDc5YjM0Mzk5N2ZkIiwiaXNzIjoiaHR0cHM6XC9cL2Rldi5sZWFkZXJwYXJlYnJpc2UuZnIiLCJpYXQiOjE1Mjg0ODg1NTIsIm5iZiI6MTUyODQ4ODU1MiwiZXhwIjoxMDE2ODQ4ODU1MiwiZGF0YSI6eyJ1c2VyIjp7ImlkIjoiMjYifX19.oyMxF9ZRfb4hL5l57-8KkixuTUqq6Rv4KnYr3U-_GN0
        //String userTo=AppPersistence.token;//Bearer eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJ1dWlkIjoiMjEyMjViMDctMjE3YS00MTNlLTgxOWMtNDc5YjM0Mzk5N2ZkIiwiaXNzIjoiaHR0cHM6XC9cL2Rldi5sZWFkZXJwYXJlYnJpc2UuZnIiLCJpYXQiOjE1Mjg0ODg1NTIsIm5iZiI6MTUyODQ4ODU1MiwiZXhwIjoxMDE2ODQ4ODU1MiwiZGF0YSI6eyJ1c2VyIjp7ImlkIjoiMjYifX19.oyMxF9ZRfb4hL5l57-8KkixuTUqq6Rv4KnYr3U-_GN0
        MultipartBody requestBody = builder.build();
        Call<ResponseBody> call = APIMobil.getAPI().notoficationToken("Bearer "+userToken,requestBody);
        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull retrofit2.Response<ResponseBody> response) {
                Log.i("Pass Notification Token", response + "");
                if (response.isSuccessful())
                {
                    updateUI(login, R.string.success, R.string.login);
                    AppPersistence.saveUser(LoginActivity.this, user);
                    SharedPreferences.Editor editor=prefUpdate.edit();
                    editor.putInt("selected_date_pos",0);
                    editor.commit();

                    if(progresDialog !=null && progresDialog.isShowing())
                    {
                        progresDialog.dismiss();
                    }

                    onBackPressed();
                    Intent main = new Intent(LoginActivity.this, MainActivity.class);
                    startActivity(main);

                }else
                {
                    OnLoginFail(getString(R.string.error));
                    if(progresDialog !=null && progresDialog.isShowing())
                    {
                        progresDialog.dismiss();
                    }
                }
            }
            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t)
            {
                if(progresDialog !=null && progresDialog.isShowing())
                {
                    progresDialog.dismiss();
                }
                Log.e("LoginError", t.toString());
                OnLoginFail(t.toString());
            }
        });

    }

}
