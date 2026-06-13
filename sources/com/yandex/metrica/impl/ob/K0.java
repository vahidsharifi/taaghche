package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class K0 {

    @NonNull
    private final N2 a;

    @NonNull
    private final N b;

    public K0(@NonNull Context context) {
        this(new N2(context, "com.yandex.android.appmetrica.build_id"), new N(context, "com.yandex.android.appmetrica.is_offline"));
    }

    @Nullable
    public String a() {
        return this.a.a();
    }

    @Nullable
    public Boolean b() {
        return this.b.a();
    }

    @VisibleForTesting
    public K0(@NonNull N2 n2, @NonNull N n) {
        this.a = n2;
        this.b = n;
    }
}
