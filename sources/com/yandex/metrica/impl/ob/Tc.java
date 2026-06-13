package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
class Tc {

    @NonNull
    public final Cc a;

    @NonNull
    public final Bk b;

    @NonNull
    public final Dd c;

    @NonNull
    public final Bc d;

    @Nullable
    public final Xc e;

    @VisibleForTesting
    public Tc(@NonNull Cc cc, @Nullable Xc xc, @NonNull C0266b3 c0266b3, @NonNull Bk bk, @NonNull Dd dd, @NonNull Bc bc) {
        this.a = cc;
        this.b = bk;
        this.c = dd;
        this.d = bc;
        this.e = xc;
    }

    public static Tc a(@NonNull C0851yd c0851yd, @NonNull Dd dd, @NonNull Bc bc, @NonNull C0266b3 c0266b3, @NonNull Bk bk) {
        return new Tc(c0851yd.a, c0851yd.c, c0266b3, bk, dd, bc);
    }
}
