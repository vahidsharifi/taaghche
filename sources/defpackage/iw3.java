package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import androidx.webkit.WebSettingsCompat;
import androidx.webkit.WebViewFeature;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public class iw3 extends yd1 {
    public static final /* synthetic */ int k = 0;
    public String f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;

    public class a extends sw3 {
        public final /* synthetic */ WebView b;
        public final /* synthetic */ ProgressBar c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, WebView webView, ProgressBar progressBar) {
            super(context);
            this.b = webView;
            this.c = progressBar;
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
            } else if (webView.getUrl().contains("https://en.m.wikipedia.org/wiki/") || webView.getUrl().contains("https://fa.m.wikipedia.org/wiki/")) {
                sslErrorHandler.proceed();
            } else {
                sslErrorHandler.cancel();
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            this.b.getLayoutParams().height = -2;
            this.c.setVisibility(8);
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return !iw3.this.i;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.CustomBottomSheetDialogTheme);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f = arguments.getString("URL");
            this.g = arguments.getBoolean("IS_DARK");
            this.h = arguments.getBoolean("IS_JAVASCRIPT_ENABLE");
            this.i = arguments.getBoolean("IS_REDIRECT_ENABLE");
            this.j = arguments.getBoolean("IS_TOUCH_ENABLE");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    @SuppressLint({"ClickableViewAccessibility", "SetJavaScriptEnabled", "WebViewClientOnReceivedSslError"})
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NestedScrollView nestedScrollView = new NestedScrollView(getActivity());
        nestedScrollView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        FrameLayout frameLayout = new FrameLayout(getActivity());
        nestedScrollView.addView(frameLayout);
        WebView webView = new WebView(getActivity());
        webView.setLayoutParams(new FrameLayout.LayoutParams(-1, qk2.i(getActivity())));
        frameLayout.addView(webView);
        ProgressBar progressBar = new ProgressBar(getActivity(), null, android.R.attr.progressBarStyleHorizontal);
        progressBar.setLayoutParams(new FrameLayout.LayoutParams(-1, qk2.c(10.0f, getActivity())));
        progressBar.setIndeterminate(true);
        frameLayout.addView(progressBar);
        if (WebViewFeature.isFeatureSupported(WebViewFeature.FORCE_DARK)) {
            if (this.g) {
                WebSettingsCompat.setForceDark(webView.getSettings(), 2);
                frameLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            } else {
                WebSettingsCompat.setForceDark(webView.getSettings(), 0);
                frameLayout.setBackgroundColor(-1);
            }
        }
        if (!this.j) {
            webView.setOnTouchListener(new View.OnTouchListener() { // from class: hw3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    int i = iw3.k;
                    return true;
                }
            });
        }
        webView.setWebViewClient(new a(getActivity(), webView, progressBar));
        if (this.h) {
            webView.getSettings().setDomStorageEnabled(true);
            webView.getSettings().setJavaScriptEnabled(true);
        }
        webView.loadUrl(this.f);
        return nestedScrollView;
    }
}
