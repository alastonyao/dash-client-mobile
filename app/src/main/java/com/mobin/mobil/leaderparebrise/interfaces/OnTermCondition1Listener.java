package com.mobin.mobil.leaderparebrise.interfaces;

import com.mobin.mobil.leaderparebrise.model.TeamCondition1;

import retrofit2.Response;

/**
 * Created by macbook on 23/11/2017.
 */

public interface OnTermCondition1Listener
{
    void onSuccessReceivedTeamsConditions(Response<TeamCondition1> response);

    void onFailedTeamsConditions(String error);
}
