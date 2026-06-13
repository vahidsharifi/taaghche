package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import defpackage.p62;
import ir.mservices.mybook.R;
import ir.taaghche.generics.base.MservicesActivity;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nw3 extends sw3 {
    public final /* synthetic */ mw3 b;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            nw3.this.b.J.imgGreenLock.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public class b extends lc0<uc2>.a {
        public b() {
            super();
        }

        @Override // defpackage.b72
        public final void c(fh3 fh3Var) {
            nw3.this.b.c.o(fh3Var);
            List<em1> list = fh3Var.itemsOnDesk;
            if (list != null && list.size() > 0) {
                nw3.this.b.f.h(fh3Var.itemsOnDesk.get(0).bookId);
            }
            ((he0) nw3.this.b.a.c).C(fh3Var.itemsOnDesk);
        }

        @Override // lc0.a
        public final void d(String str) {
            if (ma0.m(str)) {
                mw3 mw3Var = nw3.this.b;
                int i = mw3.L;
                MservicesActivity mservicesActivity = mw3Var.h;
                mservicesActivity.a(mservicesActivity.getResources().getString(R.string.server_error), null);
            } else {
                mw3 mw3Var2 = nw3.this.b;
                int i2 = mw3.L;
                mw3Var2.h.a(str, null);
            }
            f5 f5VarA = f5.a(nw3.this.b.h);
            nw3.this.b.getResources().getString(R.string.payment_page);
            nw3.this.b.getResources().getString(R.string.payment_failure);
            String.valueOf(nw3.this.b.G.bookId);
            f5VarA.getClass();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // lc0.a
        public final void e(uc2 uc2Var) {
            uc2 uc2Var2 = uc2Var;
            mw3 mw3Var = nw3.this.b;
            mw3Var.A = false;
            if (uc2Var2.isSubscription && mw3Var.a.g.d().subscriptionRemainingTime == 0) {
                g60 g60Var = nw3.this.b.a.g;
                synchronized (g60Var) {
                    if (((Long) g60Var.c.get("PREFS_SUBSCRIPTION_REMAINING_TIME")).longValue() == 0) {
                        g60Var.a.edit().putLong("PREFS_SUBSCRIPTION_REMAINING_TIME", 1L).apply();
                        g60Var.c.put("PREFS_SUBSCRIPTION_REMAINING_TIME", (Object) 1L);
                    }
                }
                nw3.this.b.e.e(true);
            }
            p62.d dVar = nw3.this.b.H;
            if (dVar != null) {
                dVar.b(uc2Var2);
            }
            f5 f5VarA = f5.a(nw3.this.b.h);
            nw3.this.b.getResources().getString(R.string.payment_page);
            nw3.this.b.getResources().getString(R.string.payment_success);
            String.valueOf(nw3.this.b.G.bookId);
            f5VarA.getClass();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw3(mw3 mw3Var, Context context) {
        super(context);
        this.b = mw3Var;
    }

    @Override // defpackage.sw3
    public final void a(@Nullable WebView webView, @Nullable SslErrorHandler sslErrorHandler) {
        d(webView, sslErrorHandler);
    }

    @Override // defpackage.sw3
    public final void b(@Nullable WebView webView, @Nullable SslErrorHandler sslErrorHandler) {
        d(webView, sslErrorHandler);
    }

    public final boolean c(String str) {
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("bzqinxygpa");
            String queryParameter2 = Uri.parse(str).getQueryParameter("image");
            String queryParameter3 = Uri.parse(str).getQueryParameter("title");
            if (!ma0.m(queryParameter) && !ma0.m(queryParameter2)) {
                mw3.P2(this.b, queryParameter, queryParameter2, queryParameter3);
                this.b.a();
                return true;
            }
            if (!str.toLowerCase().contains("taaghchepaymentcallback.aspx")) {
                return false;
            }
            mw3 mw3Var = this.b;
            if (mw3Var.D != 1) {
                mw3Var.a();
                return true;
            }
            mw3Var.M2();
            mw3 mw3Var2 = this.b;
            mw3Var2.a.b.j0(mw3Var2.G, false, new b());
            return true;
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            return false;
        }
    }

    public final void d(@Nullable WebView webView, @Nullable SslErrorHandler sslErrorHandler) {
        if (sslErrorHandler == null) {
            return;
        }
        if (webView == null) {
            sslErrorHandler.cancel();
            return;
        }
        if (webView.getUrl() == null) {
            sslErrorHandler.cancel();
            return;
        }
        if (webView.getUrl().contains("shaparak.ir") || webView.getUrl().contains("taaghche.ir") || webView.getUrl().contains("taaghche.com")) {
            sslErrorHandler.proceed();
            return;
        }
        sslErrorHandler.cancel();
        mw3 mw3Var = this.b;
        int i = mw3.L;
        mw3Var.a();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        try {
            Uri uri = Uri.parse(str);
            uri.getQueryParameter("tixwiknmux");
            String queryParameter = uri.getQueryParameter("fgluqpixts");
            String queryParameter2 = uri.getQueryParameter("cxgfthyer");
            String queryParameter3 = uri.getQueryParameter("payload");
            mw3 mw3Var = this.b;
            int i = mw3.L;
            String string = mw3Var.h.getResources().getString(R.string.keep_update_iab);
            if (!ma0.m(string) && !ma0.m(queryParameter3)) {
                if (!ma0.m(queryParameter) && string.equalsIgnoreCase("cafebazaar")) {
                    mw3.Q2(this.b);
                } else if (!ma0.m(queryParameter2) && string.equalsIgnoreCase("myket")) {
                    mw3.Q2(this.b);
                }
            }
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        mw3 mw3Var = this.b;
        if (mw3Var.C) {
            mw3Var.C = false;
        } else {
            mw3Var.A = true;
        }
        if (!str.startsWith("https")) {
            if (this.b.J.imgGreenLock.getVisibility() == 0) {
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -qk2.c(26.0f, this.b.h), 0.0f, 0.0f);
                translateAnimation.setDuration(359L);
                translateAnimation.setAnimationListener(new a());
                this.b.J.hsvAddress.startAnimation(translateAnimation);
                this.b.J.imgGreenLock.startAnimation(translateAnimation);
            }
            this.b.J.txtAddress.setText(str);
            return;
        }
        if (this.b.J.imgGreenLock.getVisibility() == 8) {
            TranslateAnimation translateAnimation2 = new TranslateAnimation(-qk2.c(26.0f, this.b.h), 0.0f, 0.0f, 0.0f);
            translateAnimation2.setDuration(359L);
            this.b.J.imgGreenLock.startAnimation(translateAnimation2);
            this.b.J.hsvAddress.startAnimation(translateAnimation2);
            this.b.J.imgGreenLock.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.argb(255, 26, 194, 34)), 0, 5, 18);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.argb(255, 153, 153, 153)), 5, 8, 18);
        this.b.J.txtAddress.setText(spannableStringBuilder);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        if (ma0.m(str)) {
            return;
        }
        pa.c(str);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (this.b.D != 5) {
            return c(str);
        }
        Uri uri = Uri.parse(str);
        if (uri == null || uri.getHost() == null || uri.getHost().toLowerCase().contains("taaghche")) {
            return false;
        }
        this.b.g.d(new ow0(str));
        return true;
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(24)
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url = webResourceRequest.getUrl();
        if (url == null) {
            return false;
        }
        if (this.b.D == 5) {
            if (url.getHost() == null || url.getHost().toLowerCase().contains("taaghche")) {
                return false;
            }
            this.b.g.d(new ow0(url.toString()));
            return true;
        }
        return c(url.toString());
    }
}
