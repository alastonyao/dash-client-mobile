package com.mobin.mobil.leaderparebrise.controllers;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.support.v7.app.AppCompatActivity;

import com.crashlytics.android.Crashlytics;
import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.helpers.AppPersistence;

import io.fabric.sdk.android.Fabric;


public class SplashActivity extends AppCompatActivity {

    public static final int READ_WRITE_STORAGE = 52;
    public SharedPreferences prefUpdate;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setContentView(R.layout.splash_screen);
        super.onCreate(savedInstanceState);

        prefUpdate= PreferenceManager.getDefaultSharedPreferences(SplashActivity.this);
        SharedPreferences.Editor editor=prefUpdate.edit();
        editor.putInt("selected_date_pos",0);
        editor.commit();


    }

    /*@Override
    protected void initViews() {

    }

    @Override
    protected void setEvents() {

    }*/



    @Override
    protected void onStart() {
        super.onStart();
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                check();
            }
        }, 2000);

    }

    private void check() {
        AppPersistence.checkUser(this);
        Intent according = new Intent();
        //according.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        if (AppPersistence.userLogged) {
            according.setClass(this, MainActivity.class);
        } else {
            according.setClass(this, LoginActivity.class);
        }
        finish();
        startActivity(according);
    }


}
