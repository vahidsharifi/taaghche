package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class kw3 extends zd1 {
    public String p;
    public String q;
    public WebView r;

    public class a extends sw3 {
        public a(Context context) {
            super(context);
        }

        @Override // defpackage.sw3
        public final void a(@Nullable WebView webView, @Nullable SslErrorHandler sslErrorHandler) {
            c(webView, sslErrorHandler);
        }

        @Override // defpackage.sw3
        public final void b(@Nullable WebView webView, @Nullable SslErrorHandler sslErrorHandler) {
            c(webView, sslErrorHandler);
        }

        public final void c(@Nullable WebView webView, @Nullable SslErrorHandler sslErrorHandler) {
            if (sslErrorHandler == null) {
                return;
            }
            if (webView == null) {
                sslErrorHandler.cancel();
                return;
            }
            if (webView.getUrl() == null) {
                sslErrorHandler.cancel();
            } else if (webView.getUrl().contains("shaparak.ir") || webView.getUrl().contains("taaghche.ir") || webView.getUrl().contains("taaghche.com")) {
                sslErrorHandler.proceed();
            } else {
                sslErrorHandler.cancel();
            }
        }
    }

    public static class b {
        public WeakReference<MainActivity> a;

        public b(MainActivity mainActivity) {
            this.a = new WeakReference<>(mainActivity);
        }

        @JavascriptInterface
        public void onCodeClicked(String str, String str2) {
            String strReplace = str.replace("\n", "");
            if (this.a.get() != null) {
                ma0.c(this.a.get(), "Taaghche Discount Code", strReplace);
                if (ma0.m(str2)) {
                    return;
                }
                Toast.makeText(this.a.get(), str2, 1).show();
            }
        }

        @JavascriptInterface
        public void onDestinationClicked(String str) {
            new Handler(Looper.getMainLooper()).postDelayed(new p82(this, str, 1), 200L);
        }
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        this.r.setBackgroundColor(mcVar.S1(this.h));
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.p = arguments.getString("ESSAY_TITLE");
        this.q = arguments.getString("ESSAY_MESSAGE");
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"SetJavaScriptEnabled, WebViewClientOnReceivedSslError", "AddJavascriptInterface"})
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.r = (WebView) layoutInflater.inflate(R.layout.fragment_essay, (ViewGroup) null);
        b bVar = new b((MainActivity) this.h);
        this.r.getSettings().setJavaScriptEnabled(true);
        this.r.addJavascriptInterface(bVar, "injectedObject");
        this.r.setWebViewClient(new a(this.h));
        this.r.loadDataWithBaseURL("file:///android_asset/", h0.a(p12.a(ze.d("<html dir=\"rtl\"><head><style type=\"text/css\">@font-face {font-family: MyFont;src: url(\"file:///android_asset/fonts/Nazanintar.ttf\")}body {color :", qk3.b().id() == 2 ? "#ffffff" : "#000000", ";font-family: MyFont;font-size: medium;text-align: right; line-height:1.4em;}</style></head><body>")), this.q, "</body></html>"), "text/html; charset=utf-8", "UTF-8", null);
        return this.r;
    }

    @Override // defpackage.t42
    public final CharSequence y2() {
        return getString(R.string.essay_page);
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return this.p;
    }
}
