package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0416h1 {

    @NonNull
    private final Rm a;

    @NonNull
    private final R2 b;

    @NonNull
    private final L9 c;
    private long d;

    @Nullable
    private Ci e;

    @NonNull
    private final W0 f;

    @VisibleForTesting
    public C0416h1(@NonNull L9 l9, @Nullable Ci ci, @NonNull Rm rm, @NonNull R2 r2, @NonNull W0 w0) {
        this.c = l9;
        this.e = ci;
        this.d = l9.d(0L);
        this.a = rm;
        this.b = r2;
        this.f = w0;
    }

    public void a() {
        Ci ci = this.e;
        if (ci == null || !this.b.b(this.d, ci.a, "should send EVENT_IDENTITY_LIGHT")) {
            return;
        }
        this.f.b();
        long jB = this.a.b();
        this.d = jB;
        this.c.i(jB);
    }

    public void a(@Nullable Ci ci) {
        this.e = ci;
    }
}
