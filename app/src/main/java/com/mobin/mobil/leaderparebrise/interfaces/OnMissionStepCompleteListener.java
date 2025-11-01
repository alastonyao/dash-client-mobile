package com.mobin.mobil.leaderparebrise.interfaces;

/**
 * Created by macbook on 27/11/2017.
 */

public interface OnMissionStepCompleteListener {
    void OnMissionStepCompleted(int step);

    void OnMissionStepFailed(int step, String error);
}
