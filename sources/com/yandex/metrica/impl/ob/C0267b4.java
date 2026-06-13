package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0267b4 {

    @NonNull
    private final C0590o1 a;

    public C0267b4() {
        this(P0.i().j());
    }

    @NonNull
    public C0445i5<AbstractC0420h5, Z3> a(@NonNull Z3 z3) {
        return new C0445i5<>(new C0268b5(z3), z3);
    }

    @VisibleForTesting
    public C0267b4(@NonNull C0590o1 c0590o1) {
        this.a = c0590o1;
    }

    @NonNull
    public Q2<Z3> a(@NonNull Z3 z3, @NonNull Vi vi) {
        Q2<Z3> q2 = new Q2<>(z3, new C0282bj(vi));
        this.a.a(q2);
        return q2;
    }
}
