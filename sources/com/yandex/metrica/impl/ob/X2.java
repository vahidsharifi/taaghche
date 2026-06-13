package com.yandex.metrica.impl.ob;

import android.annotation.SuppressLint;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.AppMetricaInitializerJsInterface;
import com.yandex.metrica.AppMetricaJsInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class X2 {

    @NonNull
    private final List<Xm<Lm>> a = new ArrayList();

    @Nullable
    private Lm b;

    public class a implements Xm<Lm> {
        public final /* synthetic */ String a;

        public a(X2 x2, String str) {
            this.a = str;
        }

        @Override // com.yandex.metrica.impl.ob.Xm
        public void b(Lm lm) {
            Lm lm2 = lm;
            if (lm2.c()) {
                lm2.c(this.a);
            }
        }
    }

    @SuppressLint({"AddJavascriptInterface"})
    public void a(@NonNull WebView webView, @NonNull C0854yg c0854yg) {
        if (!U2.a(17)) {
            a("WebView interface is not available on Android < 17.");
            return;
        }
        try {
            if (!webView.getSettings().getJavaScriptEnabled()) {
                a("WebView interface setup failed because javascript is disabled for the WebView.");
                return;
            }
            webView.addJavascriptInterface(new AppMetricaJsInterface(c0854yg), "AppMetrica");
            webView.addJavascriptInterface(new AppMetricaInitializerJsInterface(c0854yg), "AppMetricaInitializer");
            W2 w2 = new W2(this, "WebView interface setup is successful.");
            synchronized (this) {
                Lm lm = this.b;
                if (lm == null) {
                    this.a.add(w2);
                } else {
                    w2.b(lm);
                }
            }
        } catch (Throwable th) {
            Y2 y2 = new Y2(this, th, "WebView interface setup failed because of an exception.");
            synchronized (this) {
                Lm lm2 = this.b;
                if (lm2 == null) {
                    this.a.add(y2);
                } else {
                    y2.b(lm2);
                }
            }
        }
    }

    public void a(@NonNull Lm lm) {
        synchronized (this) {
            this.b = lm;
        }
        Iterator<Xm<Lm>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().b(lm);
        }
        this.a.clear();
    }

    private void a(@NonNull String str) {
        a aVar = new a(this, str);
        synchronized (this) {
            Lm lm = this.b;
            if (lm == null) {
                this.a.add(aVar);
            } else {
                aVar.b(lm);
            }
        }
    }
}
