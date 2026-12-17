package com.afterthehero.game;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;
import android.content.Intent;
import android.net.Uri;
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
    // Required for JavaScript login/record-replacement confirmation and alerts.
    view.setWebChromeClient(new WebChromeClient());
    view.setWebViewClient(new WebViewClient() {
      @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest request) {
        if (!request.isForMainFrame()) return false;
        Uri uri = request.getUrl();
        if ("https".equals(uri.getScheme()) && ("dfsdsfadsf.github.io".equals(uri.getHost()) || "github.com".equals(uri.getHost()))) {
          try { startActivity(new Intent(Intent.ACTION_VIEW, uri)); } catch (android.content.ActivityNotFoundException ignored) {}
          return true;
        }
        return false;
      }
    });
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
