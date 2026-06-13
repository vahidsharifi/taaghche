package defpackage;

import android.os.Build;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class fw3 extends sw3 {
    public final /* synthetic */ cw3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw3(cw3 cw3Var, MservicesActivity mservicesActivity) {
        super(mservicesActivity);
        this.b = cw3Var;
        kb.e(mservicesActivity, "activity");
    }

    @Override // defpackage.sw3
    public final void a(WebView webView, SslErrorHandler sslErrorHandler) {
        c(webView, sslErrorHandler);
    }

    @Override // defpackage.sw3
    public final void b(WebView webView, SslErrorHandler sslErrorHandler) {
        c(webView, sslErrorHandler);
    }

    public final void c(WebView webView, SslErrorHandler sslErrorHandler) {
        if ((webView != null ? webView.getUrl() : null) == null) {
            if (sslErrorHandler != null) {
                sslErrorHandler.cancel();
                return;
            }
            return;
        }
        String url = webView.getUrl();
        boolean z = false;
        if (!(url != null && eg3.y(url, "taaghche.ir"))) {
            String url2 = webView.getUrl();
            if (url2 != null && eg3.y(url2, "taaghche.com")) {
                z = true;
            }
            if (!z) {
                if (sslErrorHandler != null) {
                    sslErrorHandler.cancel();
                }
                this.b.a();
                return;
            }
        }
        if (sslErrorHandler != null) {
            sslErrorHandler.proceed();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        CharSequence description;
        if (Build.VERSION.SDK_INT <= 23 || webResourceError == null || (description = webResourceError.getDescription()) == null) {
            return;
        }
        pa.c(description.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView r5, android.webkit.WebResourceRequest r6) {
        /*
            r4 = this;
            cw3 r0 = r4.b
            int r1 = r0.s
            r2 = 1
            if (r1 == r2) goto L19
            r3 = 2
            if (r1 == r3) goto L19
            r3 = 3
            if (r1 == r3) goto L19
            r3 = 4
            if (r1 == r3) goto L19
            r3 = 5
            if (r1 != r3) goto L14
            goto L19
        L14:
            boolean r5 = super.shouldOverrideUrlLoading(r5, r6)
            return r5
        L19:
            java.lang.String r5 = r0.r
            android.net.Uri r5 = android.net.Uri.parse(r5)
            r6 = 0
            if (r5 == 0) goto L42
            java.lang.String r0 = r5.getHost()
            if (r0 == 0) goto L42
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r3 = "ROOT"
            defpackage.kb.e(r1, r3)
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "this as java.lang.String).toLowerCase(locale)"
            defpackage.kb.e(r0, r1)
            java.lang.String r1 = "taaghche"
            boolean r0 = defpackage.eg3.y(r0, r1)
            if (r0 != 0) goto L42
            r0 = 1
            goto L43
        L42:
            r0 = 0
        L43:
            if (r0 == 0) goto L5b
            cw3 r6 = r4.b
            java.lang.String r5 = r5.toString()
            java.lang.String r0 = "uri.toString()"
            defpackage.kb.e(r5, r0)
            rt0 r6 = r6.g
            ow0 r0 = new ow0
            r0.<init>(r5)
            r6.d(r0)
            return r2
        L5b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw3.shouldOverrideUrlLoading(android.webkit.WebView, android.webkit.WebResourceRequest):boolean");
    }
}
