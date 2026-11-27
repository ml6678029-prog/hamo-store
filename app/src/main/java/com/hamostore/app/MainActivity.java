package com.hamostore.app;
import android.app.Activity;import android.os.Bundle;import android.webkit.*;import android.view.*;import android.content.*;import android.net.Uri;
public class MainActivity extends Activity {
 WebView web;
 @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(0xFF202124);getWindow().setNavigationBarColor(0xFF202124);
 web=new WebView(this);web.setBackgroundColor(0xFFF3F3F3);WebSettings s=web.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(true);s.setAllowContentAccess(true);s.setSupportMultipleWindows(true);
 web.setWebViewClient(new WebViewClient(){@Override public boolean shouldOverrideUrlLoading(WebView v,String u){if(u.startsWith("https://")||u.startsWith("http://")||u.startsWith("whatsapp:")){try{startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(u)));}catch(Exception e){}return true;}return false;}});
 web.setWebChromeClient(new WebChromeClient(){ @Override public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> cb,FileChooserParams p){fileCallback=cb;Intent i=p.createIntent();try{startActivityForResult(i,FILE_REQ);}catch(Exception e){fileCallback=null;return false;}return true;}});
 setContentView(web);web.loadUrl("file:///android_asset/index.html");
 }
 static final int FILE_REQ=101;ValueCallback<Uri[]> fileCallback;
 @Override protected void onActivityResult(int r,int c,Intent d){super.onActivityResult(r,c,d);if(r==FILE_REQ&&fileCallback!=null){fileCallback.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(c,d));fileCallback=null;}}
 @Override public void onBackPressed(){if(web!=null&&web.canGoBack())web.goBack();else super.onBackPressed();}
}
