package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import defpackage.cz3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0655qg {

    @NonNull
    private final C0804wg a;

    @NonNull
    private final InterfaceExecutorC0786vn b;

    @NonNull
    private final C0630pg c;

    @NonNull
    private final cz3 d;

    @NonNull
    private final X2 e;

    @NonNull
    private final C0729tg f;

    @NonNull
    private final C0738u0 g;

    @NonNull
    private final C0440i0 h;

    @VisibleForTesting
    public C0655qg(@NonNull C0804wg c0804wg, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull C0630pg c0630pg, @NonNull X2 x2, @NonNull cz3 cz3Var, @NonNull C0729tg c0729tg, @NonNull C0738u0 c0738u0, @NonNull C0440i0 c0440i0) {
        this.a = c0804wg;
        this.b = interfaceExecutorC0786vn;
        this.c = c0630pg;
        this.e = x2;
        this.d = cz3Var;
        this.f = c0729tg;
        this.g = c0738u0;
        this.h = c0440i0;
    }

    @NonNull
    public C0630pg a() {
        return this.c;
    }

    @NonNull
    public C0440i0 b() {
        return this.h;
    }

    @NonNull
    public C0738u0 c() {
        return this.g;
    }

    @NonNull
    public InterfaceExecutorC0786vn d() {
        return this.b;
    }

    @NonNull
    public C0804wg e() {
        return this.a;
    }

    @NonNull
    public C0729tg f() {
        return this.f;
    }

    @NonNull
    public cz3 g() {
        return this.d;
    }

    @NonNull
    public X2 h() {
        return this.e;
    }
}
