package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import io.adtrace.sdk.Constants;

/* JADX INFO: loaded from: classes2.dex */
public class Jg extends ResultReceiver {
    public static final /* synthetic */ int b = 0;

    @NonNull
    private final Hg a;

    public Jg(@NonNull Handler handler, @NonNull Hg hg) {
        super(handler);
        this.a = hg;
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i, Bundle bundle) {
        if (i == 1) {
            Ig igA = null;
            try {
                igA = Ig.a(bundle.getByteArray(Constants.REFERRER));
            } catch (Throwable unused) {
            }
            this.a.a(igA);
        }
    }
}
