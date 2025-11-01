package com.mobin.mobil.leaderparebrise.utils;

import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.os.Handler;
import android.widget.Toast;

import java.util.TimerTask;

public class CustomTimerTask extends TimerTask {

    private Context context;
    private Handler mHandler = new Handler();

    public CustomTimerTask(Context con) {
        this.context = con;
    }

    public Toast toast;
    static boolean gps_enabled = false;

    @Override
    public void run() {
        new Thread(new Runnable() {

            public void run() {

                mHandler.post(new Runnable() {
                    public void run() {
                            //Toast.makeText(context, context.getResources().getString(R.string.gps_network_not_enabled), Toast.LENGTH_SHORT).show();
                        LocationManager lm = (LocationManager) context.getSystemService(Context.LOCATION_SERVICE);
                        try
                        {
                            gps_enabled = lm.isProviderEnabled(LocationManager.GPS_PROVIDER);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (!gps_enabled) {
//                            toast = Toast.makeText(context,context.getResources().getString(R.string.gps_network_not_enabled), Toast.LENGTH_SHORT);
//                            toast.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL, 0, 100); // top
//                            toast.show();
                            context.startService(new Intent(context , ToastService.class));
                        }else
                        {
                            //context.stopService(new Intent(context , ToastService.class));
                        }
                    }
                });
            }
        }).start();

    }
}