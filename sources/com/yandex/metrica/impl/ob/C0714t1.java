package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0714t1 {

    @NonNull
    private final U0 a;

    @NonNull
    private final C0663r0 b;

    public C0714t1(@NonNull U0 u0) {
        this(u0, new C0663r0(u0));
    }

    @NonNull
    public C0663r0 a() {
        return this.b;
    }

    @NonNull
    public U0 b() {
        return this.a;
    }

    @VisibleForTesting
    public C0714t1(@NonNull U0 u0, @NonNull C0663r0 c0663r0) {
        this.a = u0;
        this.b = c0663r0;
    }
}
