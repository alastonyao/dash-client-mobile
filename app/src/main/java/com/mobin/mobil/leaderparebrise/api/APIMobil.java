package com.mobin.mobil.leaderparebrise.api;

import android.content.Context;
import androidx.annotation.NonNull;
import android.util.Log;

import com.google.gson.Gson;
import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.helpers.AppPersistence;
import com.mobin.mobil.leaderparebrise.interfaces.OnAnswersListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnApplicationVersionListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnEmailRequestListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnFAQsListingListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnListingListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnLoginListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnMissionStepCompleteListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnSendReviewsListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnStepCompleteListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnTermCondition1Listener;
import com.mobin.mobil.leaderparebrise.interfaces.OnTermConditionListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnUploadIntervationLocalDBListener;
import com.mobin.mobil.leaderparebrise.interfaces.OnUploadMissionLocalDBListener;
import com.mobin.mobil.leaderparebrise.model.Answer;
import com.mobin.mobil.leaderparebrise.model.AppVersionResponse;
import com.mobin.mobil.leaderparebrise.model.Auth;
import com.mobin.mobil.leaderparebrise.model.PlumberCalendar;
import com.mobin.mobil.leaderparebrise.model.Question;
import com.mobin.mobil.leaderparebrise.model.TeamCondition;
import com.mobin.mobil.leaderparebrise.model.TeamCondition1;
import com.mobin.mobil.leaderparebrise.model.User;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.concurrent.TimeUnit;

import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Converter;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import java.util.concurrent.TimeUnit;


/**
 * Created by macbook on 22/11/2017.
 */

public final class APIMobil {
    //public static final String baseURL = "https://admin.leaderparebrise.fr/wp-json/";
    public static final String baseURL = "https://dash.centralparebrise.fr/wp-json/";

    public static final String TermsConditionsURL="https://dash.centralparebrise.fr/wp-json/wp/v2/pages/3045";

    private static Retrofit retrofit;

    private APIMobil() {
    }

    // N'oubliez pas les imports



    public static API getAPI() {
        if (retrofit == null) {

            // 1. Créer l'intercepteur de logging
            HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
            loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY); // Affiche les en-têtes et le corps

            // 2. Construire un OkHttpClient en ajoutant l'intercepteur
            OkHttpClient okHttpClient = new OkHttpClient.Builder()
                    .addInterceptor(loggingInterceptor) // <-- LA LIGNE MAGIQUE
                    .connectTimeout(60, TimeUnit.SECONDS)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .build();

            retrofit = new Retrofit.Builder()
                    .baseUrl(baseURL)
                    .client(okHttpClient) // <-- ASSOCIER LE CLIENT À RETROFIT
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }

        return retrofit.create(API.class);
    }



    //    public static void getJobListings(Context context, String[] data, final OnListingListener listener) {
//        String url = baseURL + "rdv/v1/getall/" + data[0] + "/" + data[1] + "/" + data[2];
//        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, url, null, new
//                com.android.volley.Response.Listener<JSONObject>() {
//                    @Override
//                    public void onResponse(JSONObject response) {
//                        PlumberCalendar plumberCalendar = new Gson().fromJson(response + "", PlumberCalendar.class);
//                        listener.onListingReceived(plumberCalendar.plumberJobs);
//                    }
//                }, new com.android.volley.Response.ErrorListener() {
//            @Override
//            public void onErrorResponse(VolleyError error) {
//                listener.onListingFailed(error.toString());
//            }
//
//
//        }
//        ) {
//            @Override
//            public Map<String, String> getHeaders() throws AuthFailureError {
//                HashMap<String, String> headers = new HashMap<>();
//                headers.put("Authorization", AppPersistence.token);
//                return headers;
//            }
//        };
//
//        RequestQueue queue = Volley.newRequestQueue(context);
//        queue.add(jsonObjectRequest);
//
//    }

    public static void forgotPassword(final OnEmailRequestListener listener, String email) {
        String url = " technicien/v1/password/" + email;
        Log.i("forgotPassword= ", url);
        getAPI().forgotPassword(url).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
                Log.i("forgotPasswordAPI", response + "");
                if (response.isSuccessful())
                    try {
                        listener.onForgotPasswordApiResponse(response.body().string());
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
            }

            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t) {

            }
        });
    }

    //public static void getListing(final String[] data, final OnListingListener listener) {
    public static void getListing(final String strDate, final OnListingListener listener)
    {
        //String strDAte="2018/05/18";

        String url = baseURL + "rdv/v1/getall/"+strDate+"?w=w&u=2652";
        Log.i("getListingURL", url);
        Log.i("tokan", AppPersistence.token);
        getAPI().getListing(AppPersistence.token, url).enqueue(new Callback<PlumberCalendar>() {
            @Override
            public void onResponse(@NonNull Call<PlumberCalendar> call, @NonNull Response<PlumberCalendar> response)
            {
                Log.i("getListingsAPI", new Gson().toJson(response.body()));
                if (response.isSuccessful())
                {
                    listener.onListingReceived(response.body().plumberJobs);
                } else {
                    Auth error = parseError(response);
                    listener.onListingFailed(error.getMessage());
                   // listener.onListingReceived( response.body().plumberJobs);
                }
            }

            @Override
            public void onFailure(@NonNull Call<PlumberCalendar> call, @NonNull Throwable t)
            {
                listener.onListingFailed(t.toString());
            }
        });
    }



    public static void getAnswers(int parentID, final OnAnswersListener listener) {
        String url = baseURL + "wp/v2/dwkb?dwkb_category=" + parentID;
        //  final List<Answer> answerList = new ArrayList<>();
        Log.i("AnswersApiURL", url);
        getAPI().getAnswers(url).enqueue(new Callback<List<Answer>>() {
            @Override
            public void onResponse(@NonNull Call<List<Answer>> call, @NonNull Response<List<Answer>> response) {
                Log.e("answersApi", new Gson().toJson(response.body()));
                if (response.isSuccessful()) {
                    listener.onAnswersReceived(response.body());
                } else {
                    try {
                        listener.onListingFailed(response.errorBody().string());
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Answer>> call, @NonNull Throwable t) {
                listener.onListingFailed(t.toString());
                Log.i("answersApiError", t.toString());
            }
        });


    }

    public static void getFAQs(final OnFAQsListingListener listener) {
        String url = baseURL + "wp/v2/dwkb_category";
        Log.i("getFAQsUrl", url);
        getAPI().getFAQs(url).enqueue(new Callback<List<Question>>() {
            @Override
            public void onResponse(@NonNull Call<List<Question>> call, @NonNull Response<List<Question>> response) {
                Log.i("FAQsAPI", new Gson().toJson(response.body()));
                if (response.isSuccessful()) {
                    listener.onListingReceived(response.body());
                } else {
                    try {
                        listener.onListingFailed(response.errorBody().string());
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Question>> call, @NonNull Throwable t) {
                listener.onListingFailed(t.toString());
            }
        });
    }

    public static void sendLocation(double lat, double lng) {
        String url = baseURL + "technicien/v1/setPosition/" + lat + "/" + lng;

        Log.e("sendLocation= ", url);
        Log.e("TAG","TOKEN = "+AppPersistence.token);
        getAPI().sendLocation(AppPersistence.token, url).enqueue(new Callback<ResponseBody>()
        {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
               // Log.i("sendLocationApi", response +"");
            }

            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t) {
                //Log.e("sendLocationApiError", t.toString());
            }
        });
    }



    public static void stepsApi(String jobID, final int stepNo, final OnStepCompleteListener listener) {

        String url = baseURL + "rdv/v1/notify/" + jobID + "/" + stepNo + "/" + User.lat + "/" + User.lng;
        Call<ResponseBody> call = getAPI().steps(AppPersistence.token, url);

        Log.i("stepsApiURL", url);
        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
                Log.i("StepsAPI", response + "");
                if (response.isSuccessful())
                {
                    listener.OnStepCompleted(stepNo);
                }
            }

            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t) {
                listener.OnStepFailed(stepNo, t.toString());
            }
        });


    }

    public static void submitRateReviews(MultipartBody requestBody,final OnSendReviewsListener listener)
    {

        Call<ResponseBody> call = APIMobil.getAPI().sendReviews(requestBody);
        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull retrofit2.Response<ResponseBody> response) {
                Log.e("sent reviews", response + "");
                if (response.isSuccessful())
                {
                    listener.OnSendReviewsSuccess("Success");

                }else
                {
                    listener.OnSendReviewsFail("Fail","error");
                }
            }
            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t)
            {
                listener.OnSendReviewsFail("Fail",t.toString());
            }
        });
    }


    public static void stepsApiMission(String jobID, final int stepNo, final OnMissionStepCompleteListener listener)
    {

        String url = baseURL + "rdv/v1/updateappointmentstep/" + jobID + "/" + stepNo + "/" + User.lat + "/" + User.lng;
        Call<ResponseBody> call = getAPI().stepsMisson(AppPersistence.token, url);
        Log.i("stepsApiMissionURL", url);
        // Log.i("Parameters ", ""+getStepParams());
        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
                Log.i("StepsAPI MIssion", response + "");
                if (response.isSuccessful())
                {
                    listener.OnMissionStepCompleted(stepNo);
                }
            }

            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t) {
                listener.OnMissionStepFailed(stepNo, t.toString());
            }
        });

    }


    public static void updateIntervationLocalDatabase(MultipartBody requestBody,final OnUploadIntervationLocalDBListener listener)
    {

        Call<ResponseBody> call = APIMobil.getAPI().updateIntervationLocalDB(requestBody);
        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull retrofit2.Response<ResponseBody> response) {
                Log.i("Document upload", response + "");

                if (response.isSuccessful())
                {
                    listener.OnDocumentUploadSuccess("Success");

                }else
                {
                    listener.OnDocumentUploadFail("Fail","error");
                }
            }
            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t)
            {
                listener.OnDocumentUploadFail("Fail",t.toString());
            }
        });
    }


    public static void updateMissionLocalDatabase(MultipartBody requestBody,final OnUploadMissionLocalDBListener listener)
    {

        Call<ResponseBody> call = APIMobil.getAPI().updateMissionLocalDB(requestBody);
        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull retrofit2.Response<ResponseBody> response) {
                Log.i("Document upload", response + "");

                if (response.isSuccessful())
                {
                    listener.OnMissionDocumentUploadSuccess("Success");

                }else
                {
                    listener.OnMissionDocumentUploadFail("Fail","error");
                }
            }
            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t)
            {
                listener.OnMissionDocumentUploadFail("Fail",t.toString());
            }
        });
    }



//    private static HashMap<String, String> getStep3Params() {
//        HashMap<String, String> params = new HashMap<>();
//        params.put("id_customer_activities", jobPackage.getJobId());
//        params.put("dossier_id", jobPackage.getDossierId());
//        params.put("technician_id", jobPackage.getTechnicianId());
//        params.put("kilometre", jobPackage.getKm());
//        params.put("fuel", jobPackage.getFuel());
//        params.put("comment", jobPackage.getComment());
//       // params.put("repair_img", jobPackage.getImage());
//        return params;
//    }
//
//    public static void steps3API(final int stepNo, final OnStep3PackageListener listener)
//    {
//        String url = baseURL + "rdv/v1/updaterepairinfo/";
//
//        File file = new File(jobPackage.getRepairImg());
//        RequestBody requestFile = RequestBody.create(MediaType.parse("image/*"), file);
//        MultipartBody.Part image = MultipartBody.Part.createFormData("repair_img", file.getName(), requestFile);
//
//        Call<ResponseBody> call = getAPI().steps3API(AppPersistence.token, url, getStep3Params(),image);
//        Log.e("steps3APIURL", url);
//        call.enqueue(new Callback<ResponseBody>() {
//            @Override
//            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
//                Log.i("Steps3 Response", response + "");
//                if (response.isSuccessful())
//                {
//                    listener.OnStep3PackageComplite(stepNo);
//                }
//            }
//            @Override
//            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t)
//            {
//                listener.OnStep3Packageerror(stepNo, t.toString());
//            }
//        });
//
//
//    }
//    public static void steps4Api(String jobID, final int stepNo, final OnStep4Listener listener) {
//
//        String url =  baseURL + "rdv/v1/afterapp/";
//        Call<ResponseBody> call =  call = getAPI().stepsImage(AppPersistence.token, url, getStepParams());
//        Log.i("steps4ApiURL", url);
//        call.enqueue(new Callback<ResponseBody>() {
//            @Override
//            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
//                Log.i("Steps4API", response + "");
//                if (response.isSuccessful())
//                {
//                    listener.OnStep4Complite(stepNo);
//                }
//            }
//            @Override
//            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t) {
//                listener.OnStep4Error(stepNo, t.toString());
//            }
//        });
//
//    }


    public static void login(final Context c, Auth auth, final OnLoginListener l) {

        getAPI().login(auth).enqueue(new Callback<Auth>()
        {
            @Override
            public void onResponse(@NonNull Call<Auth> call, @NonNull Response<Auth> response)
            {
                Auth a = response.body();
                Log.i("LoginAPI", new Gson().toJson(a));
                if (response.isSuccessful())
                {
                    assert a != null;
                    l.OnLoginSuccess(a.getUser());
                } else {
                    // a = parseError(response);

                    l.OnLoginFail(c.getString(R.string.error));
                }
            }


            @Override
            public void onFailure(@NonNull Call<Auth> call, @NonNull Throwable t) {
                Log.e("LoginError", t.toString());
                l.OnLoginFail(t.toString());
            }
        });
    }




 /*   public static void getTeamsConditions(final OnTermConditionListener listener)
    {
        String url = baseURL + "rdv/v1/termsandconditions";
        Log.i("getTearmCondition", url);
        Log.i("tokan", AppPersistence.token);
        getAPI().tearmsConditions(AppPersistence.token, url).enqueue(new Callback<TeamCondition>() {
            @Override
            public void onResponse(@NonNull Call<TeamCondition> call, @NonNull Response<TeamCondition> response)
            {
                Log.e("Tearm Responce", new Gson().toJson(response.body()));
                if (response.isSuccessful())
                {
                    listener.onSuccessReceived(response);
                } else {

                }
            }

            @Override
            public void onFailure(@NonNull Call<TeamCondition> call, @NonNull Throwable t)
            {
                listener.onFailed(t.toString());
            }
        });
    }*/


    public static void getTeamsConditionsNew(final OnTermCondition1Listener listener)
    {
        String url = TermsConditionsURL;
        Log.i("getTearmCondition", url);
        getAPI().tearmsConditions1(AppPersistence.token, url).enqueue(new Callback<TeamCondition1>() {
            @Override
            public void onResponse(@NonNull Call<TeamCondition1> call, @NonNull Response<TeamCondition1> response)
            {
                Log.e("Tearm Responce", new Gson().toJson(response.body()));
                if (response.isSuccessful())
                {
                    listener.onSuccessReceivedTeamsConditions(response);
                } else {

                }
            }

            @Override
            public void onFailure(@NonNull Call<TeamCondition1> call, @NonNull Throwable t)
            {
                listener.onFailedTeamsConditions(t.toString());
            }
        });
    }

    private static Auth parseError(Response<?> response) {
        Converter<ResponseBody, Auth> converter =retrofit.responseBodyConverter(Auth.class, new Annotation[0]);

        Auth error;

        try {
            error = converter.convert(response.errorBody());
        } catch (IOException e) {
            return new Auth(null, null/*,null,null*/);
        }

        return error;
    }


    public static void getApplicationVersion(final OnApplicationVersionListener listener)
    {
        String url = baseURL + "rdv/v1/checkUpdatedApp";
        Log.i("url_app_version", url);
        Log.i("token", AppPersistence.token);
        getAPI().applicationVersion(AppPersistence.token, url).enqueue(new Callback<AppVersionResponse>() {
            @Override
            public void onResponse(@NonNull Call<AppVersionResponse> call, @NonNull Response<AppVersionResponse> response)
            {
                Log.e("AppVersion Response", new Gson().toJson(response.body()));
                if (response.isSuccessful())
                {
                    listener.onSuccessReceive(response);
                } else {

                }
            }

            @Override
            public void onFailure(@NonNull Call<AppVersionResponse> call, @NonNull Throwable t)
            {
                listener.onFailed(t.toString());
            }
        });
    }

}
