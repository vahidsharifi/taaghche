package com.yandex.metrica;

import android.webkit.JavascriptInterface;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0854yg;

/* JADX INFO: loaded from: classes2.dex */
public class AppMetricaJsInterface {

    @NonNull
    public final C0854yg a;

    public AppMetricaJsInterface(@NonNull C0854yg c0854yg) {
        this.a = c0854yg;
    }

    @JavascriptInterface
    public void reportEvent(String str, String str2) {
        this.a.c(str, str2);
    }
}
