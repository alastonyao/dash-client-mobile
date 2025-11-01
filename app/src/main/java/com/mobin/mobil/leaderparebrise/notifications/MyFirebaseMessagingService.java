package com.mobin.mobil.leaderparebrise.notifications;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.support.v4.app.NotificationCompat;
import android.support.v4.content.LocalBroadcastManager;
import android.util.Log;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.controllers.MainActivity;

public class MyFirebaseMessagingService extends FirebaseMessagingService {

    private static final String TAG = MyFirebaseMessagingService.class.getSimpleName();

    private NotificationUtils notificationUtils;
   // NotificationsModel notification;
    @Override
    public void onMessageReceived(RemoteMessage remoteMessage)
    {
        Log.e(TAG, "From: " + remoteMessage.getFrom());

        if (remoteMessage == null)
            return;


        // Check if message contains a data payload.
        if (remoteMessage.getData().size() > 0)
        {
            Log.e(TAG, "Data Payload: " + remoteMessage.getData().toString());
            //notification = NotificationUtils.parseNotification(remoteMessage.getData().toString());

            try {
                String notification_type=remoteMessage.getData().get("notification_type");

                if(notification_type.equalsIgnoreCase("appointment"))
                {
                    String message=remoteMessage.getData().get("message");

                    if (! NotificationUtils.isAppIsInBackground(getApplicationContext()))
                    {
                        Intent pushNotification = new Intent(Config.APPOINTMENT_NOTIFICATION);
                        pushNotification.putExtra("notification_type", notification_type);
                        pushNotification.putExtra("message", message);
                        LocalBroadcastManager.getInstance(this).sendBroadcast(pushNotification);

                    } else
                    {
                        ShowNotificationMaidRequest(getApplicationContext(), notification_type, message);
                    }
                }else if(notification_type.equalsIgnoreCase("intervention"))
                {
                    String message=remoteMessage.getData().get("message");

                    if (! NotificationUtils.isAppIsInBackground(getApplicationContext()))
                    {
                        Intent pushNotification = new Intent(Config.INTERVATION_NOTIFICATION);
                        pushNotification.putExtra("notification_type", notification_type);
                        pushNotification.putExtra("message", message);
                        LocalBroadcastManager.getInstance(this).sendBroadcast(pushNotification);

                    } else
                    {
                        ShowNotificationIntervationRequest(getApplicationContext(), notification_type, message);
                    }

                }else
                {
                    ShowNotificationMaidRequest(getApplicationContext(), ""+getResources().getString(R.string.app_name), "Reçu une nouvelle intervention.");
                }


            } catch (Exception e) {
                Log.e(TAG, "Exception: " + e.getMessage());
            }
        }
    }


    private void ShowNotificationMaidRequest(Context context, String strTitle, String strMessage)
    {
        Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.ic_launcher);
        Intent notificationIntent = new Intent(context, MainActivity.class);
        //notificationIntent.putExtra(Constant.NotificationMessage, notification);
        notificationIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        int uniqueInt = (int) (System.currentTimeMillis() & 0xfffffff);
        PendingIntent pendingIntent = PendingIntent.getActivity(context, uniqueInt, notificationIntent, PendingIntent.FLAG_ONE_SHOT);
        Uri defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
        try {
            NotificationCompat.Builder notificationBuilder = new NotificationCompat.Builder(
                    context).setSmallIcon(R.drawable.ic_launcher).setLargeIcon(bitmap)
                    .setContentTitle(""+strTitle)
                    .setContentText(""+strMessage)
                    .setAutoCancel(true).setSound(defaultSoundUri)
                    .setContentIntent(pendingIntent);

            NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
            notificationManager.notify(0, notificationBuilder.build());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void ShowNotificationIntervationRequest(Context context, String strTitle, String strMessage)
    {
        Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.ic_launcher);
        Intent notificationIntent = new Intent(context, MainActivity.class);
        //notificationIntent.putExtra(Constant.NotificationMessage, notification);
        notificationIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        int uniqueInt = (int) (System.currentTimeMillis() & 0xfffffff);
        PendingIntent pendingIntent = PendingIntent.getActivity(context, uniqueInt, notificationIntent, PendingIntent.FLAG_ONE_SHOT);
        Uri defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
        try {
            NotificationCompat.Builder notificationBuilder = new NotificationCompat.Builder(
                    context).setSmallIcon(R.drawable.ic_launcher).setLargeIcon(bitmap)
                    .setContentTitle(""+strTitle)
                    .setContentText(""+strMessage)
                    .setAutoCancel(true).setSound(defaultSoundUri)
                    .setContentIntent(pendingIntent);

            NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
            notificationManager.notify(0, notificationBuilder.build());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
