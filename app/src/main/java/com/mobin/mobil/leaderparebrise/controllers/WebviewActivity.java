package com.mobin.mobil.leaderparebrise.controllers;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.api.APIMobil;
import com.mobin.mobil.leaderparebrise.interfaces.OnTermCondition1Listener;
import com.mobin.mobil.leaderparebrise.interfaces.OnTermConditionListener;
import com.mobin.mobil.leaderparebrise.model.TeamCondition;
import com.mobin.mobil.leaderparebrise.model.TeamCondition1;

import retrofit2.Response;


public class WebviewActivity extends BaseActivity /*implements OnTermCondition1Listener*/ {

    private static final String TAG = WebviewActivity.class.getSimpleName();

    ImageView ivBack;
    TextView textContains;
    ProgressBar progressBar;
//    WebView webviewPage;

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
        setContentView(R.layout.activity_webview);

        ivBack=(ImageView)findViewById(R.id.ivBack);
        textContains=(TextView) findViewById(R.id.textContains);
        progressBar=(ProgressBar)findViewById(R.id.progressBar);

        progressBar.setVisibility(View.GONE);
        //APIMobil.getTeamsConditions(WebviewActivity.this);
        //APIMobil.getTeamsConditionsNew(WebviewActivity.this);

        String strTeamsConditions= prefUpdate.getString("str_teams_conditions","no data found");
        textContains.setText(Html.fromHtml(strTeamsConditions));

//        webviewPage = (WebView) findViewById(R.id.webView1);
//
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
//                if(webviewPage.canGoBack())
//                {
//                    webviewPage.goBack();
//                }else
//                {
                    onBackPressed();
                    finish();
               // }

            }
        });
//
//        webviewPage.getSettings().setJavaScriptEnabled(true);
//        //webviewPage.setWebChromeClient(new MyWebViewClient());
//        webviewPage.getSettings().setJavaScriptEnabled(true);
//        webviewPage.loadUrl("https://www.leaderparebrise.fr/conditions-generales-vente/");
//        progressBar.setProgress(10);
//        webviewPage.setWebChromeClient(new MyWebViewClient());
//
//        webviewPage.setWebViewClient(new WebViewClient()
//        {
//            @Override
//            public boolean shouldOverrideUrlLoading(WebView view, String url)
//            {
//                Log.e("shouldOverride", "Image is loading..."+ url);
//
//                return super.shouldOverrideUrlLoading(view, url);
//            }
//
//            public void onPageStarted(WebView view, String url, Bitmap favicon)
//            {
//                super.onPageStarted(view, url, favicon);
//                Log.e("onPageStarted called", "URL===> "+ url);
//            }
//
//            @Override
//            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl)
//            {
//                Log.i("onReceivedError", "=" + description);
//            }
//
//
//            public void onPageFinished(WebView view, String url)
//            {
//                super.onPageFinished(view, url);
//
//                Log.e("onPageFinished called", "URL===> "+ url);
//
//
//            }
//        });


    }

/*    @Override
    public void onSuccessReceivedTeamsConditions(Response<TeamCondition1> response)
    {
        progressBar.setVisibility(View.GONE);
        TeamCondition1 beenTeamsCon = response.body();

        String strCondions=beenTeamsCon.getContent().getRendered().toString();

        textContains.setText(Html.fromHtml(strCondions));

    }

    @Override
    public void onFailedTeamsConditions(String error)
    {
        progressBar.setVisibility(View.GONE);
        textContains.setText("No data found");
    }*/

    //
//    @SuppressWarnings("unused")
//    private class MyWebViewClient extends WebChromeClient
//    {
//        @Override
//        public void onProgressChanged(WebView view, int newProgress)
//        {
//            setValue(newProgress);
//            super.onProgressChanged(view, newProgress);
//        }
//
//        @Override
//        public boolean onJsAlert(WebView view, String url, String message, JsResult result)
//        {
//            return onJsAlert(view, url, message, result);
//        }
//
//    }
//    public void setValue(int progress)
//    {
//        this.progressBar.setProgress(progress);
//    }
//

}
