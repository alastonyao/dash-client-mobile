package com.mobin.mobil.leaderparebrise.utils;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

import java.util.Timer;
import java.util.TimerTask;

public class Sample_service extends Service {

    Timer timer = new Timer();
    TimerTask updateProfile = new CustomTimerTask(Sample_service.this);

    public void onCreate() {

        super.onCreate();

        //Toast.makeText(this, "Service Started", Toast.LENGTH_LONG).show();
        timer.scheduleAtFixedRate(updateProfile, 0, 3000); // 10 seconds
    }


    @Override
    public void onDestroy() {
        // TODO Auto-generated method stub
        super.onDestroy();
        //Toast.makeText(this, "Service Stopped", Toast.LENGTH_SHORT).show();
        timer.cancel();
    }



    @Override
    public IBinder onBind(Intent intent) {
        // TODO Auto-generated method stub
        return null;
    }

}
