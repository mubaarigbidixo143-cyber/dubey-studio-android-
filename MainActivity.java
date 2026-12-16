package com.dubeystudio.app;
import android.app.Activity;import android.os.Bundle;import android.webkit.WebView;import android.webkit.WebChromeClient;import android.webkit.WebViewClient;import android.content.Intent;import android.net.Uri;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle b){super.onCreate(b); WebView w=new WebView(this);setContentView(w);w.getSettings().setJavaScriptEnabled(true);w.getSettings().setDomStorageEnabled(true);w.setWebViewClient(new WebViewClient(){@Override public boolean shouldOverrideUrlLoading(WebView v,String u){if(u.startsWith("https://")||u.startsWith("mailto:")){startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(u)));return true;}return false;}});w.setWebChromeClient(new WebChromeClient());w.loadUrl("file:///android_asset/index.html");}
 @Override public void onBackPressed(){super.onBackPressed();}
}
