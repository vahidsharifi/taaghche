package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Fd<T> implements InterfaceC0775vc<T> {

    @NonNull
    private final R2 a;

    @NonNull
    private final Rc b;

    public Fd(@NonNull Rc rc, @NonNull R2 r2) {
        this.b = rc;
        this.a = r2;
    }

    @NonNull
    public abstract String a();

    public boolean a(long j) {
        R2 r2 = this.a;
        long jA = this.b.a();
        StringBuilder sbA = p12.a("last ");
        sbA.append(a());
        sbA.append(" scan attempt");
        return r2.b(jA, j, sbA.toString());
    }
}
