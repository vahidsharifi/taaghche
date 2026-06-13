package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class Gd {

    @NonNull
    private final C0403gd a;

    @NonNull
    private final Bk b;

    @NonNull
    private final C0266b3 c;

    @NonNull
    private final C0276bd d;
    private final L9 e;

    public Gd(@NonNull C0403gd c0403gd, @NonNull C0266b3 c0266b3, @NonNull L9 l9) {
        this(c0403gd, P0.i().w(), c0266b3, l9, P0.i().k());
    }

    private void a() {
        boolean zG = this.e.g();
        this.a.a(zG);
        this.c.a(zG);
        this.b.a(zG);
        this.d.c();
    }

    public void b(@NonNull Object obj) {
        this.a.b(obj);
        this.b.b();
    }

    @VisibleForTesting
    public Gd(@NonNull C0403gd c0403gd, @NonNull Bk bk, @NonNull C0266b3 c0266b3, @NonNull L9 l9, @NonNull C0276bd c0276bd) {
        this.a = c0403gd;
        this.b = bk;
        this.c = c0266b3;
        this.e = l9;
        this.d = c0276bd;
        c0276bd.a(bk);
        a();
    }

    public void a(@NonNull Object obj) {
        this.a.a(obj);
        this.b.a();
    }

    public void a(boolean z) {
        this.a.a(z);
        this.b.a(z);
        this.c.a(z);
        this.e.d(z);
    }

    public void a(@NonNull Ti ti) {
        this.d.a(ti);
        this.c.a(ti);
        this.b.a(ti);
    }
}
