package com.mobin.mobil.leaderparebrise.interfaces;

/**
 * Created by macbook on 27/11/2017.
 */

public interface OnUploadIntervationLocalDBListener {
    void OnDocumentUploadSuccess(String step);

    void OnDocumentUploadFail(String step, String error);
}
