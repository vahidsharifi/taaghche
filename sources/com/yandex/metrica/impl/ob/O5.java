package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class O5 {
    private final C0469j5 a;

    @NonNull
    private final C0494k5 b;
    private final C0519l5 c;

    public O5(Z3 z3) {
        this.a = new C0469j5(z3);
        this.b = new C0494k5(z3);
        this.c = new C0519l5(z3, P0.i().v(), new Gd(C0403gd.a(z3.b()), C0266b3.a(z3.b()), P0.i().u()));
    }

    public C0469j5 a() {
        return this.a;
    }

    @NonNull
    public C0494k5 b() {
        return this.b;
    }

    public AbstractC0420h5 c() {
        return this.c;
    }
}
