package com.mobin.mobil.leaderparebrise.interfaces;

import com.mobin.mobil.leaderparebrise.model.TeamCondition;

import retrofit2.Response;

/**
 * Created by macbook on 23/11/2017.
 */

public interface OnTermConditionListener
{
    void onSuccessReceived(Response<TeamCondition> response);

    void onFailed(String error);
}
