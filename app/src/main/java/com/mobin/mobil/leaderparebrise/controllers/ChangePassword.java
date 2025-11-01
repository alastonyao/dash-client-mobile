package com.mobin.mobil.leaderparebrise.controllers;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import com.google.gson.Gson;
import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.api.API;
import com.mobin.mobil.leaderparebrise.api.ApiClient;
import com.mobin.mobil.leaderparebrise.helpers.AppPersistence;
import com.mobin.mobil.leaderparebrise.model.ChangePasswordGetSet;
import com.mobin.mobil.leaderparebrise.model.ChangePasswordResponse;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ChangePassword extends BaseActivity {

    private static final String TAG = ChangePassword.class.getSimpleName();

    /*public static final String inputFormat = "HH:mm";

    //private Date date;
    private Date dateCompareOne;
    private Date dateCompareTwo;

    private String compareStringOne = "9:00";
    private String compareStringTwo = "7:00";

    SimpleDateFormat inputParser = new SimpleDateFormat(inputFormat, Locale.US);

    private void compareDates(){
        Calendar now = Calendar.getInstance();

        int hour = now.get(Calendar.HOUR);
        int minute = now.get(Calendar.MINUTE);

        //date = parseDate(hour + ":" + minute);
        dateCompareOne = parseDate(compareStringOne);
        dateCompareTwo = parseDate(compareStringTwo);
        //Log.d("ChangePassword","Date = "+date);


        Date d = new Date();
        Date date1 = null;

        SimpleDateFormat sdf=new SimpleDateFormat("hh:mm");

        String currentDateTimeString = sdf.format(d);

        Log.d("ChangePassword","string="+currentDateTimeString);
        //try {
            //date1 = sdf.parse(currentDateTimeString);
            date1 = parseDate("08:00");
            Log.d("ChangePassword","date="+date1);
        *//*} catch (ParseException e) {
            e.printStackTrace();
        }*//*

        if ( dateCompareOne.before( date1 ) && dateCompareTwo.after(date1)) {
            Log.d("ChangePassword","IF");
        } else {
            Log.d("ChangePassword","ELSE");
        }
    }

    private Date parseDate(String date) {

        try {
            return inputParser.parse(date);
        } catch (java.text.ParseException e) {
            return new Date(0);
        }
    }*/

    EditText edtOldPassword, edtNewPassword, edtConfirmPassword;
    Button btnChangePassword;
    ImageView ivBack;
    ProgressDialog progressDialog;

    ChangePasswordGetSet changePasswordGetSet;
    ChangePasswordResponse changePasswordResponse;

    @Override
    void initViews() {

    }

    @Override
    void setEvents() {

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_password);

        //compareDates();

        edtOldPassword = findViewById(R.id.edtOldPassword);
        edtNewPassword = findViewById(R.id.edtNewPassword);
        edtConfirmPassword = findViewById(R.id.edtConfirmPassword);
        btnChangePassword = findViewById(R.id.btnChangePassword);
        ivBack = findViewById(R.id.ivBack);

        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        changePasswordGetSet = new ChangePasswordGetSet();

        btnChangePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // hide keyboard on click
                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(btnChangePassword.getWindowToken(), 0);

                String strOldPassword = edtOldPassword.getText().toString().trim();
                String strNewPassword = edtNewPassword.getText().toString().trim();
                String strConfirmPassword = edtConfirmPassword.getText().toString().trim();

                if (strOldPassword.equalsIgnoreCase("")) {
                    edtOldPassword.requestFocus();
                    edtOldPassword.setError("Enter current password");
                } else if (strNewPassword.equalsIgnoreCase("")) {
                    edtNewPassword.requestFocus();
                    edtNewPassword.setError("Enter new password");
                } else if (strConfirmPassword.equalsIgnoreCase("")) {
                    edtConfirmPassword.requestFocus();
                    edtConfirmPassword.setError("Enter confirm password");
                } else if (!strNewPassword.equals(strConfirmPassword)) {
                    edtConfirmPassword.requestFocus();
                    edtConfirmPassword.setError("Password dose not match");
                }else {
                    //Toast.makeText(ChangePassword.this, "Comming Soon", Toast.LENGTH_SHORT).show();
                    Log.d(TAG,"CALL");

                    changePasswordGetSet.setUser_id(AppPersistence.user_id);
                    changePasswordGetSet.setOld_password(strOldPassword);
                    changePasswordGetSet.setNew_password(strNewPassword);
                    changePasswordGetSet.setConfirm_password(strConfirmPassword);

                    postChangePassword();
                }
            }
        });

    }

    // Retrofit
    private void postChangePassword() {

        API apiService = ApiClient.getClient().create(API.class);

        progressDialog = new ProgressDialog(ChangePassword.this);
        progressDialog.setCancelable(false);
        progressDialog.setMessage("Please Wait");
        progressDialog.setIndeterminate(true);
        progressDialog.show();

        Call<ChangePasswordResponse> call = apiService.changePassword(
                changePasswordGetSet.getUser_id(),
                changePasswordGetSet.getOld_password(),
                changePasswordGetSet.getNew_password(),
                changePasswordGetSet.getConfirm_password());


        call.enqueue(new Callback<ChangePasswordResponse>() {
            @Override
            public void onResponse(Call<ChangePasswordResponse> call, Response<ChangePasswordResponse> response) {

                Log.e(TAG, "Form Response = " + response + "");

                changePasswordResponse = response.body();

                Log.i("getChangePassword", new Gson().toJson(response.body()));

                Log.d(TAG, "call retro");

                if (progressDialog != null && progressDialog.isShowing())
                    progressDialog.dismiss();

                if (changePasswordResponse.isStatus()) {
                    Log.d(TAG, "if");

                    String message = changePasswordResponse.getMsg();

                    //Toast.makeText(getActivity(), message, Toast.LENGTH_SHORT).show();

                    AlertDialog.Builder builder = new AlertDialog.Builder(ChangePassword.this);
                    builder.setMessage(message)
                            .setCancelable(false)
                            .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    //do things
                                    edtOldPassword.setText("");
                                    edtNewPassword.setText("");
                                    edtConfirmPassword.setText("");
                                    dialog.dismiss();
                                }
                            });
                    AlertDialog alert = builder.create();
                    alert.show();

                } else {
                    Log.d(TAG, "else");

                    String errormessage = changePasswordResponse.getMsg();

                    //Toast.makeText(getActivity(), message, Toast.LENGTH_SHORT).show();

                    AlertDialog.Builder builder = new AlertDialog.Builder(ChangePassword.this);
                    builder.setMessage(errormessage)
                            .setCancelable(false)
                            .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    //do things
                                    dialog.dismiss();
                                }
                            });
                    AlertDialog alert = builder.create();
                    alert.show();
                }
            }

            @Override
            public void onFailure(Call<ChangePasswordResponse> call, Throwable t) {
                if (progressDialog != null && progressDialog.isShowing())
                    progressDialog.dismiss();
                Log.e(TAG, t.toString());
                t.printStackTrace();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        //checkLocation(ChangePassword.this);

        if (!isVisible) {
            Log.d(TAG,"Background");
        } else {
            Log.d(TAG,"Foreground");
        }
    }

}
