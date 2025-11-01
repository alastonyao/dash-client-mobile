package com.mobin.mobil.leaderparebrise.utils;

import android.content.Context;
import android.graphics.PixelFormat;
import android.location.LocationManager;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;

import com.leaderparebrise.R;

import java.util.TimerTask;

import static android.content.Context.LAYOUT_INFLATER_SERVICE;
import static android.content.Context.WINDOW_SERVICE;
import static com.mobin.mobil.leaderparebrise.utils.Util.myview;
import static com.mobin.mobil.leaderparebrise.utils.Util.params;


public class CustomToastTimerTask extends TimerTask {

    private Context context;
    private Handler mHandler = new Handler();

    public CustomToastTimerTask(Context con) {
        this.context = con;
    }

    public static boolean gps_enabled = false;
    public static boolean isVisibles = false;


    //View myview;

    private ViewGroup parent;
    private LinearLayout orientationChanger;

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
                        if (!gps_enabled /*&& !isVisibles*/)
                        {
                            Log.d("CustomToastTimerTask","IF");
                            Log.d("CustomToastTimerTask",""+isVisibles);

//                            Toast toast = Toast.makeText(context,context.getResources().getString(R.string.gps_network_not_enabled), Toast.LENGTH_SHORT);
//                            toast.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL, 0, 100); // top
//                            toast.show();

                                if (Util.wm == null) {
                                    Util.li = (LayoutInflater) context.getSystemService(LAYOUT_INFLATER_SERVICE);

                                    Util.wm = (WindowManager) context.getSystemService(WINDOW_SERVICE);

                                    params = new WindowManager.LayoutParams(
                                            //WindowManager.LayoutParams.TYPE_INPUT_METHOD |
                                            WindowManager.LayoutParams.TYPE_SYSTEM_OVERLAY,// | WindowManager.LayoutParams.TYPE_SYSTEM_ALERT,
                                            WindowManager.LayoutParams.FLAG_WATCH_OUTSIDE_TOUCH | WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,
                                            PixelFormat.TRANSLUCENT);

                                    myview = Util.li.inflate(R.layout.item_toast, parent, false);
                                    parent = (ViewGroup) myview.getParent();

                                    Util.wm.addView(myview, params);
                                }
                        }
                        else
                        {
                            Log.d("CustomToastTimerTask","ELSE");

                                if (Util.wm != null && myview != null) {
                                    Log.d("CustomToastTimerTask", "wm = IF");
                                    Util.wm.removeView(myview);
                                    Util.wm = null;
                                } else {
                                    Log.d("CustomToastTimerTask", "wm = ELSE");
                                }
                            //view.setVisibility(View.GONE);
                        }
                    }
                });
            }
        }).start();

    }
}