package com.afterthehero.game;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.view.View;
import android.view.Window;
public final class MainActivity extends Activity {
  @Override public void onCreate(Bundle state) {
    super.onCreate(state);
    requestWindowFeature(Window.FEATURE_NO_TITLE);
    getWindow().getDecorView().setSystemUiVisibility(5894);
    WebView view = new WebView(this);
    view.setBackgroundColor(0xff000000);
    WebSettings settings = view.getSettings();
    settings.setJavaScriptEnabled(true);
    settings.setDomStorageEnabled(true);
    settings.setAllowFileAccess(true);
    settings.setTextZoom(100);
    settings.setMediaPlaybackRequiresUserGesture(false);
    setContentView(view);
    view.loadUrl("file:///android_asset/index.html");
  }
}
