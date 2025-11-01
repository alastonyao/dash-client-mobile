package com.mobin.mobil.leaderparebrise.model;

import com.google.gson.annotations.SerializedName;

/**
 * Created by macbook on 22/11/2017.
 */

public class Auth {
    @SerializedName("data")
    private User user;
    @SerializedName("username")
    private String name;
    private String password, message/*,device_id,notification_token*/;

    public Auth(String name, String password/*,String device_id,String notification_token*/) {
        this.name = name;
        this.password = password;
//        this.device_id=device_id;
//        this.notification_token=notification_token;
    }

    public User getUser() {
        return user;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getMessage() {
        return message;
    }

//    public String getDeviceId() {
//        return device_id;
//    }
//
//    public String getNotificationToken() {
//        return notification_token;
//    }

}
