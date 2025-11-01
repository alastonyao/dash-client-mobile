package com.mobin.mobil.leaderparebrise.notifications;

/**
 * Created by Ravi Tamada on 28/09/16.
 * www.androidhive.info
 */

public class Config {

    // global topic to receive app wide push notifications
    public static final String TOPIC_GLOBAL = "global";

    // broadcast receiver intent filters
    public static final String REGISTRATION_COMPLETE = "registrationComplete";
    public static final String APPOINTMENT_NOTIFICATION = "APPOINTMENT_NOTIFICATION";
    public static final String INTERVATION_NOTIFICATION = "INTERVATION_NOTIFICATION";

    public static final int NOTIFICATION_ID = 100;
    public static final int NOTIFICATION_ID_BIG_IMAGE = 101;

    public static final String SHARED_PREF = "ah_firebase";
}
