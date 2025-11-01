package com.mobin.mobil.leaderparebrise.interfaces;

import com.mobin.mobil.leaderparebrise.model.AppVersionResponse;
import retrofit2.Response;

public interface OnApplicationVersionListener {

    void onSuccessReceive(Response<AppVersionResponse> response);

    void onFailed(String error);
}
