package com.mobin.mobil.leaderparebrise.controllers;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.preference.PreferenceManager;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.github.barteksc.pdfviewer.PDFView;
import com.leaderparebrise.R;

import java.io.File;
import java.util.Locale;

import com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener;

public class ViewPDFActivity extends AppCompatActivity
{
    TextView txtHeader;
    ImageView imageBack;
    PDFView pdfView;

    //File fileDirectory = null;
    File isFileExist = null;

    public static String pdfPDFTitle;
    public static String pdfURL;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.view_pdf_activity);

        if (Environment.getExternalStorageState() == null)
        {
            //FILE = Environment.getDataDirectory() + pdfPDFTitle;
            //fileDirectory = new File( Environment.getDataDirectory() + "/"+ getResources().getString(R.string.app_name));
            isFileExist = new File( Environment.getDataDirectory() + "/"+ getResources().getString(R.string.app_name)+"/"+pdfPDFTitle);

        }else if (Environment.getExternalStorageState() != null) {
            // search for directory on SD card
            //FILE = Environment.getExternalStorageDirectory() + pdfPDFTitle;
            //fileDirectory = new File( Environment.getExternalStorageDirectory() + "/"+ getResources().getString(R.string.app_name));
            isFileExist = new File( Environment.getExternalStorageDirectory() + "/"+ getResources().getString(R.string.app_name)+"/"+pdfPDFTitle);
        }

        txtHeader=(TextView)findViewById(R.id.txtHeader);
        imageBack=(ImageView)findViewById(R.id.imageBack);
        pdfView= (PDFView) findViewById(R.id.pdfView);

        imageBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                onBackPressed();
                finish();
            }
        });

        if(isFileExist.exists())
        {
            if(isFileExist.canRead())
            {
                pdfView.fromFile(isFileExist).defaultPage(1).onLoad(new OnLoadCompleteListener()
                {
                    @Override
                    public void loadComplete(int nbPages) {
                    }
                }).load();

            }
        }else
        {
            Toast.makeText(ViewPDFActivity.this, getResources().getString(R.string.Document_non_disponible), Toast.LENGTH_LONG).show();
        }


    }



}
