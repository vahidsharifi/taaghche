package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0787w;
import com.yandex.metrica.impl.ob.Pa;

/* JADX INFO: loaded from: classes2.dex */
public class Gh {

    @NonNull
    private final Ch a;

    @NonNull
    private final T9 b;

    @NonNull
    private final R2 c;

    @NonNull
    private final InterfaceExecutorC0786vn d;

    @NonNull
    private final C0787w.c e;

    @NonNull
    private final C0787w f;

    @NonNull
    private final Bh g;
    private boolean h;

    @Nullable
    private Gi i;
    private boolean j;
    private long k;
    private long l;
    private long m;
    private boolean n;
    private boolean o;
    private boolean p;
    private final Object q;

    public Gh(@NonNull Context context, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this(new Ch(context, null, interfaceExecutorC0786vn), Pa.b.a(Hh.class).a(context), new R2(), interfaceExecutorC0786vn, P0.i().a());
    }

    public void a() {
        if (this.h) {
            return;
        }
        this.h = true;
        if (!this.p) {
            this.f.a(this.i.c, this.d, this.e);
        } else {
            this.a.a(this.g);
        }
    }

    public void b() {
        Hh hh = (Hh) this.b.b();
        this.m = hh.c;
        this.n = hh.d;
        this.o = hh.e;
    }

    @VisibleForTesting
    public Gh(@NonNull Ch ch, @NonNull T9 t9, @NonNull R2 r2, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull C0787w c0787w) {
        this.p = false;
        this.q = new Object();
        this.a = ch;
        this.b = t9;
        this.g = new Bh(t9, new Eh(this));
        this.c = r2;
        this.d = interfaceExecutorC0786vn;
        this.e = new Fh(this);
        this.f = c0787w;
    }

    public void b(@Nullable Ti ti) {
        Gi gi;
        Gi gi2;
        boolean z = true;
        if (ti == null || ((this.j || !ti.f().e) && (gi2 = this.i) != null && gi2.equals(ti.K()) && this.k == ti.B() && this.l == ti.p() && !this.a.b(ti))) {
            z = false;
        }
        synchronized (this.q) {
            if (ti != null) {
                this.j = ti.f().e;
                this.i = ti.K();
                this.k = ti.B();
                this.l = ti.p();
                this.a.a(ti);
            } else {
                this.a.a(ti);
            }
        }
        if (z) {
            synchronized (this.q) {
                if (this.j && (gi = this.i) != null) {
                    if (this.n) {
                        if (this.o) {
                            if (this.c.a(this.m, gi.d, "should retry sdk collecting")) {
                                a();
                            }
                        } else if (this.c.a(this.m, gi.a, "should collect sdk as usual")) {
                            a();
                        }
                    } else if (this.k - this.l >= gi.b) {
                        a();
                    }
                }
            }
        }
    }

    public void a(@Nullable Ti ti) {
        Hh hh = (Hh) this.b.b();
        this.m = hh.c;
        this.n = hh.d;
        this.o = hh.e;
        b(ti);
    }
}
