package com.mobin.mobil.leaderparebrise.interfaces;

/**
 * Created by macbook on 27/11/2017.
 */

public interface OnSendReviewsListener {
    void OnSendReviewsSuccess(String step);

    void OnSendReviewsFail(String step, String error);
}
