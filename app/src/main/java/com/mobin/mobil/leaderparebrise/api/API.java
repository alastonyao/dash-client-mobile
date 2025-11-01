package com.mobin.mobil.leaderparebrise.api;

import com.mobin.mobil.leaderparebrise.model.Answer;
import com.mobin.mobil.leaderparebrise.model.AppVersionResponse;
import com.mobin.mobil.leaderparebrise.model.Auth;
import com.mobin.mobil.leaderparebrise.model.ChangePasswordResponse;
import com.mobin.mobil.leaderparebrise.model.PlumberCalendar;
import com.mobin.mobil.leaderparebrise.model.Question;
import com.mobin.mobil.leaderparebrise.model.TeamCondition;
import com.mobin.mobil.leaderparebrise.model.TeamCondition1;
import com.mobin.mobil.leaderparebrise.model.UploadStatus;

import java.util.HashMap;
import java.util.List;

import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Url;

/**
 * Created by macbook on 22/11/2017.
 */

public interface API {
    @POST("simple-jwt-authentication/v1/token")
    Call<Auth> login(@Body Auth auth);


    @POST(APIMobil.baseURL + "rdv/v1/updatenotificationinfo/")
    public Call<ResponseBody> notoficationToken(@Header("Authorization") String header, @Body RequestBody file);

    @GET
    Call<PlumberCalendar> getListing(@Header("Authorization") String header, @Url String url);


    @GET
    Call<ResponseBody> steps(@Header("Authorization") String header, @Url String url);

    @GET
    Call<ResponseBody> stepsMisson(@Header("Authorization") String header, @Url String url);


    @GET
    Call<TeamCondition> tearmsConditions(@Header("Authorization") String header, @Url String url);

    @GET
    Call<TeamCondition1> tearmsConditions1(@Header("Authorization") String header, @Url String url);

    @POST
    @FormUrlEncoded
    Call<ResponseBody> stepsImage(@Header("Authorization") String header, @Url String url, @FieldMap HashMap<String, String> params);

//    @POST
//    @Multipart
//    Call<ResponseBody> steps3API(@Header("Authorization") String header, @Url String url, @Part HashMap<String, String> params,@Part MultipartBody.Part image);

    @POST(APIMobil.baseURL + "rdv/v1/updaterepairinfo/")
    public Call<UploadStatus> steps3API1(@Body RequestBody file);

    @POST(APIMobil.baseURL + "rdv/v1/updatelaststepinfo/")
    public Call<UploadStatus> steps4API1(@Body RequestBody file);

    @POST(APIMobil.baseURL + "rdv/v1/updatemissionimages/")
    public Call<UploadStatus> steps2MissionAPI(@Body RequestBody file);

    @POST(APIMobil.baseURL + "rdv/v1/step_date_offline_to_online/")
    public Call<ResponseBody> updateIntervationLocalDB(@Body RequestBody file);

    @POST(APIMobil.baseURL + "rdv/v1/step_update_missionimage_offline_to_online/")
    public Call<ResponseBody> updateMissionLocalDB(@Body RequestBody file);

    @POST(APIMobil.baseURL + "rdv/v1/addreview/")
    public Call<ResponseBody> sendReviews(@Body RequestBody file);

    @GET
    Call<ResponseBody> forgotPassword(@Url String url);

    @GET
    Call<ResponseBody> sendLocation(@Header("Authorization") String header, @Url String url);

    @GET
    Call<List<Question>> getFAQs(@Url String url);

    @GET
    Call<List<Answer>> getAnswers(@Url String url);

    @POST("customer/v1/changepassword?")
    @FormUrlEncoded
    Call<ChangePasswordResponse> changePassword(
            @Field("user_id") String user_id,
            @Field("old_password") String old_password,
            @Field("new_password") String new_password,
            @Field("confirm_password") String confirm_password);

    @GET
    Call<AppVersionResponse> applicationVersion(@Header("Authorization") String header, @Url String url);


}
