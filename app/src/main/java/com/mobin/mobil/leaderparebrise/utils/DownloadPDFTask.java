package com.mobin.mobil.leaderparebrise.utils;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Environment;
import android.os.Handler;
import android.util.Log;
import android.widget.Toast;

import com.leaderparebrise.R;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * Created by SONU on 29/10/15.
 */
public class DownloadPDFTask {

    private static final String TAG = "Download PDF Task";
    private Context context;

    private String downloadUrl = "", downloadFileName = "";
    File fileDirectory = null;
    File isFileExist = null;
    File outputFile = null;

    //private ProgressDialog progressDialog;
    public DownloadPDFTask(Context context, String downloadUrl)
    {
        this.context = context;

        this.downloadUrl = downloadUrl;

        downloadFileName = downloadUrl.substring(downloadUrl.lastIndexOf( '/' ),downloadUrl.length());//Create file name by picking download file name from URL
        Log.e(TAG, downloadFileName);

        //Get File if SD card is present
        if (new CheckForSDCard().isSDCardPresent()) {

            fileDirectory = new File( Environment.getExternalStorageDirectory() + "/"+ context.getResources().getString(R.string.app_name));
            isFileExist = new File( Environment.getExternalStorageDirectory() + "/"+ context.getResources().getString(R.string.app_name)+"/"+downloadFileName);
        } else
        {
            //Toast.makeText(context, "Oops!! There is no SD Card.", Toast.LENGTH_SHORT).show();
        }

        //If File is not present create directory
        if (!fileDirectory.exists())
        {
            fileDirectory.mkdir();
            Log.e(TAG, "Directory Created.");
        }

        if (!isFileExist.exists())
        {
            new DownloadingTask().execute();
        }else
        {
            //Toast.makeText(context, "File alrady Exist", Toast.LENGTH_SHORT).show();
        }

    }

    private class DownloadingTask extends AsyncTask<Void, Void, Void>
    {
        @Override
        protected void onPreExecute()
        {
            super.onPreExecute();
//            progressDialog=new ProgressDialog(context);
//            progressDialog.setMessage("Downloading pdf...");
//            progressDialog.show();
        }

        @Override
        protected Void doInBackground(Void... arg0) {
            try {
                URL url = new URL(downloadUrl);//Create Download URl
                HttpURLConnection c = (HttpURLConnection) url.openConnection();//Open Url Connection
                c.setRequestMethod("GET");//Set Request Method to "GET" since we are grtting data
                c.connect();//connect the URL Connection

                //If Connection response is not OK then show Logs
                if (c.getResponseCode() != HttpURLConnection.HTTP_OK) {
                    Log.e(TAG, "Server returned HTTP " + c.getResponseCode()+ " " + c.getResponseMessage());

                }

                outputFile = new File(fileDirectory, downloadFileName);//Create Output file in Main File

                //Create New File if not present
                if (!outputFile.exists()) {
                    outputFile.createNewFile();
                    Log.e(TAG, "File Created");
                }

                FileOutputStream fos = new FileOutputStream(outputFile);//Get OutputStream for NewFile Location

                InputStream is = c.getInputStream();//Get InputStream for connection

                byte[] buffer = new byte[1024];//Set buffer type
                int len1 = 0;//init length
                while ((len1 = is.read(buffer)) != -1) {
                    fos.write(buffer, 0, len1);//Write new file
                }

                //Close all connection after doing task
                fos.close();
                is.close();

            } catch (Exception e) {

                //Read exception if something went wrong
                e.printStackTrace();
                outputFile = null;
                Log.e(TAG, "Download Error Exception " + e.getMessage());
            }

            return null;
        }


        @Override
        protected void onPostExecute(Void result)
        {
//            if(progressDialog.isShowing() && progressDialog !=null) {
//                progressDialog.dismiss();
//            }

            try {
                if (outputFile != null)
                {
                   // Toast.makeText(context, "Downloaded Successfully", Toast.LENGTH_SHORT).show();
                } else {

                    new Handler().postDelayed(new Runnable()
                    {
                        @Override
                        public void run() {

                        }
                    }, 3000);

                    Log.e(TAG, "Download Failed");

                }
            } catch (Exception e) {
                e.printStackTrace();

                //Change button text if exception occurs

                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {

                    }
                }, 3000);
                Log.e(TAG, "Download Failed with Exception - " + e.getLocalizedMessage());

            }

            super.onPostExecute(result);
        }

    }
}
