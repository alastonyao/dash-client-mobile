package com.mobin.mobil.leaderparebrise.utils;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;

import java.util.Timer;
import java.util.TimerTask;

import static com.mobin.mobil.leaderparebrise.utils.Util.myview;

public class ToastService extends Service {

    Timer timer = new Timer();
    TimerTask updateProfile = new CustomToastTimerTask(ToastService.this);

    public void onCreate() {

        super.onCreate();

        //Toast.makeText(this, "Service Started", Toast.LENGTH_LONG).show();
        timer.scheduleAtFixedRate(updateProfile, 0, 3000); // 3 seconds
    }


    @Override
    public void onDestroy() {
        // TODO Auto-generated method stub
        super.onDestroy();
        //Toast.makeText(this, "Service Stopped", Toast.LENGTH_SHORT).show();

        if (Util.wm != null && myview != null) {
            Util.wm.removeView(myview);
            Util.wm = null;
            Log.d("ToastService", "onDestroy success call");
        }

        timer.cancel();
    }



    @Override
    public IBinder onBind(Intent intent) {
        // TODO Auto-generated method stub
        return null;
    }

}
