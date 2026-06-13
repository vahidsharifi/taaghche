package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class Uc {

    @NonNull
    private final B8 a;

    @NonNull
    private final Fc b;

    public Uc(@NonNull Context context) {
        this(Ta.a(context).e(), new Fc(context));
    }

    public void a(@NonNull Wc wc) {
        String strA = this.b.a(wc);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        this.a.a(wc.d(), strA);
    }

    @VisibleForTesting
    public Uc(@NonNull B8 b8, @NonNull Fc fc) {
        this.a = b8;
        this.b = fc;
    }
}
