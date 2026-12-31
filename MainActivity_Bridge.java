package vn.io.linhkienpinthapmuoi.lichmientay;

import android.annotation.SuppressLint;
import android.appwidget.AppWidgetManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Cầu nối Native Android cho Lịch Vạn Niên Miền Tây v2.6.0
 * Copyright © Mr. Nghi - Linh Kiện Pin Tháp Mười
 * Hotline/Zalo: 0937915712 | Web: linhkienpinthapmuoi.io.vn
 */
public class MainActivity_Bridge extends AppCompatActivity {

    private WebView webView;

    @SuppressLint({"SetJavaScriptEnabled", "HardwareIds"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        webView = new WebView(this);
        setContentView(webView);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setAllowFileAccess(true);

        webView.setWebViewClient(new WebViewClient());
        webView.addJavascriptInterface(new NativeBridge(), "Android");

        // Đặt thư mục web (index.html, manifest.json, sw.js) vào app/src/main/assets/www/
        webView.loadUrl("file:///android_asset/www/index.html");
    }

    public class NativeBridge {
        @SuppressLint("HardwareIds")
        @JavascriptInterface
        public String getDeviceId() {
            String androidId = Settings.Secure.getString(
                getContentResolver(),
                Settings.Secure.ANDROID_ID
            );
            return androidId != null ? androidId.toUpperCase() : "";
        }

        @JavascriptInterface
        public void pinWidget(String widgetId) {
            runOnUiThread(() -> {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    AppWidgetManager awm = getSystemService(AppWidgetManager.class);
                    if (awm != null && awm.isRequestPinAppWidgetSupported()) {
                        Toast.makeText(
                            MainActivity_Bridge.this,
                            "Sẵn sàng ghim Widget: " + widgetId,
                            Toast.LENGTH_SHORT
                        ).show();
                    }
                }
            });
        }
    }
}
