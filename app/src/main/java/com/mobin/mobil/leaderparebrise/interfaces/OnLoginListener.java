package com.mobin.mobil.leaderparebrise.interfaces;

import com.mobin.mobil.leaderparebrise.model.User;

/**
 * Created by macbook on 22/11/2017.
 */

public interface OnLoginListener {
    void OnLoginSuccess(User user);

    void OnLoginFail(String error);


}
