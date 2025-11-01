package com.mobin.mobil.leaderparebrise.interfaces;

/**
 * Created by macbook on 27/11/2017.
 */

public interface OnUploadMissionLocalDBListener {
    void OnMissionDocumentUploadSuccess(String step);

    void OnMissionDocumentUploadFail(String step, String error);
}
