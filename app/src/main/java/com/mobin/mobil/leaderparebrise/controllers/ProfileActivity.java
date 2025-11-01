package com.mobin.mobil.leaderparebrise.controllers;


import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.helpers.AppPersistence;

public class ProfileActivity extends BaseActivity
{
	private static final String TAG = ProfileActivity.class.getSimpleName();

	ImageView imgBack;
	TextView texHeader,tvChangePassword;
	EditText edtFirstName,edtLastName,edtEmail;



	@Override
	void initViews() {

	}

	@Override
	void setEvents() {

	}

	public static ProfileActivity newInstance()
	{
		ProfileActivity fragment = new ProfileActivity();
		Log.e("Profile newInstance", "1");
		return fragment;
	}

	@Override
	protected void onCreate(Bundle savedInstanceState)
	{
		super.onCreate(savedInstanceState);
		setContentView(R.layout.fragment_profile1);

		imgBack=(ImageView) findViewById(R.id.imgBack);
		tvChangePassword=(TextView) findViewById(R.id.tvChangePassword);
		texHeader=(TextView) findViewById(R.id.texHeader);
		edtFirstName=(EditText) findViewById(R.id.edtFirstName);
		edtLastName=(EditText) findViewById(R.id.edtLastName);
		edtEmail=(EditText) findViewById(R.id.edtEmail);

		edtFirstName.setText(AppPersistence.first_name);
		edtLastName.setText(AppPersistence.last_name);
		edtEmail.setText(AppPersistence.email);

		tvChangePassword.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				Intent newIntent=new Intent(ProfileActivity.this, ChangePassword.class);
				startActivity(newIntent);
			}
		});

		imgBack.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				onBackPressed();
				finish();
			}
		});

	}



}
