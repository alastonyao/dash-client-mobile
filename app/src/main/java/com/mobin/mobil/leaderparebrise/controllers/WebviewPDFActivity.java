package com.mobin.mobil.leaderparebrise.controllers;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.JsResult;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import android.widget.TextView;

import com.leaderparebrise.R;

public class WebviewPDFActivity extends BaseActivity{

    private static final String TAG = WebviewPDFActivity.class.getSimpleName();

    TextView header;
    ImageView ivBack;

    ProgressBar progressBar;
    WebView webviewPage;

    public static String pdfPDFTitle;
    public static String pdfURL;

    @Override
    void initViews()
    {

    }


    @Override
    void setEvents() {

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pdf_webview);

        header=(TextView)findViewById(R.id.header);
        ivBack=(ImageView)findViewById(R.id.ivBack);
        progressBar=(ProgressBar)findViewById(R.id.progressBar);
        progressBar.setVisibility(View.VISIBLE);



        webviewPage = (WebView) findViewById(R.id.webView1);

        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                if(webviewPage.canGoBack())
                {
                    webviewPage.goBack();
                }else
                {
                    if (Build.VERSION.SDK_INT < 18) {
                        webviewPage.clearView();
                    } else {
                        webviewPage.loadUrl("about:blank");
                    }
                    onBackPressed();
                    finish();
                }

            }
        });

        header.setText(pdfPDFTitle);
        webviewPage.getSettings().setJavaScriptEnabled(true);
        //webviewPage.setWebChromeClient(new MyWebViewClient());
        webviewPage.getSettings().setJavaScriptEnabled(true);

        webviewPage.loadUrl("http://drive.google.com/viewerng/viewer?embedded=true&url=" +pdfURL);//http://drive.google.com/viewerng/viewer?embedded=true&url
        progressBar.setProgress(10);
        webviewPage.setWebChromeClient(new MyWebViewClient());

        webviewPage.setWebViewClient(new WebViewClient()
        {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url)
            {
                Log.e("shouldOverride", "Image is loading..."+ url);

                return super.shouldOverrideUrlLoading(view, url);
            }

            public void onPageStarted(WebView view, String url, Bitmap favicon)
            {
                super.onPageStarted(view, url, favicon);
                Log.e("onPageStarted called", "URL===> "+ url);
            }

            @Override
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl)
            {
                Log.i("onReceivedError", "=" + description);
            }


            public void onPageFinished(WebView view, String url)
            {
                super.onPageFinished(view, url);

                webviewPage.loadUrl("javascript:(function() { " +
                        "document.querySelector('[role=\"toolbar\"]').remove();})()");

//                webviewPage.loadUrl("javascript:(function() { " +
//                        "document.getElementsByClassName('ndfHFb-c4YZDc-GSQQnc-LgbsSe ndfHFb-c4YZDc-to915-LgbsSe VIpgJd-TzA9Ye-eEGnhe ndfHFb-c4YZDc-LgbsSe')[0].style.display='none'; })()");

                Log.e("onPageFinished called", "URL===> "+ url);


            }
        });

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        Log.e("On Destroy", "= Call");
        if (Build.VERSION.SDK_INT < 18) {
            webviewPage.clearView();
        } else {
            webviewPage.loadUrl("about:blank");
        }
    }

    //
    @SuppressWarnings("unused")
    private class MyWebViewClient extends WebChromeClient
    {
        @Override
        public void onProgressChanged(WebView view, int newProgress)
        {
            setValue(newProgress);
            super.onProgressChanged(view, newProgress);
        }

        @Override
        public boolean onJsAlert(WebView view, String url, String message, JsResult result)
        {
            return onJsAlert(view, url, message, result);
        }

    }
    public void setValue(int progress)
    {
        this.progressBar.setProgress(progress);
    }


}
