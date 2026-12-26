package com.iiot.quiz;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;

/** 用 WebView 显示打包在 assets 里的刷题页面，全部离线运行。 */
public class MainActivity extends Activity {
  private WebView web;

  @Override
  protected void onCreate(Bundle state) {
    super.onCreate(state);
    web = new WebView(this);
    web.getSettings().setJavaScriptEnabled(true);
    web.getSettings().setDomStorageEnabled(true);
    web.addJavascriptInterface(new Bridge(), "Native");
    setContentView(web);
    applyBars(false);
    web.loadUrl("file:///android_asset/index.html");
  }

  /** 返回键先交给页面处理，页面已在首页时才退出。 */
  @Override
  public void onBackPressed() {
    web.evaluateJavascript("window.onBack ? window.onBack() : false", handled -> {
      if (!"true".equals(handled)) finish();
    });
  }

  private void applyBars(boolean dark) {
    int bg = Color.parseColor(dark ? "#0F1614" : "#F2F5F3");
    getWindow().setStatusBarColor(bg);
    getWindow().setNavigationBarColor(Color.parseColor(dark ? "#18211E" : "#FFFFFF"));
    getWindow().getDecorView().setSystemUiVisibility(dark ? 0
        : View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
    web.setBackgroundColor(bg);
  }

  private class Bridge {
    @JavascriptInterface
    public void setDark(boolean dark) {
      runOnUiThread(() -> applyBars(dark));
    }
  }
}
