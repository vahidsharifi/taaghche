package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.load.engine.e;
import com.bumptech.glide.load.engine.i;
import defpackage.ar0;
import defpackage.ax0;
import defpackage.ax2;
import defpackage.bn1;
import defpackage.fo1;
import defpackage.gd0;
import defpackage.jk2;
import defpackage.r61;
import defpackage.su0;
import defpackage.xw2;
import defpackage.yb3;
import defpackage.ye3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class h<R> implements e.a<R>, ax0.d {
    public static final c D = new c();
    public i<?> A;
    public com.bumptech.glide.load.engine.e<R> B;
    public volatile boolean C;
    public final e a;
    public final ye3.a b;
    public final i.a c;
    public final Pools.Pool<h<?>> d;
    public final c e;
    public final ar0 f;
    public final r61 g;
    public final r61 h;
    public final r61 i;
    public final r61 j;
    public final AtomicInteger k;
    public fo1 l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public xw2<?> q;
    public gd0 r;
    public boolean s;
    public GlideException y;
    public boolean z;

    public class a implements Runnable {
        public final ax2 a;

        public a(ax2 ax2Var) {
            this.a = ax2Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            yb3 yb3Var = (yb3) this.a;
            yb3Var.a.a();
            synchronized (yb3Var.b) {
                synchronized (h.this) {
                    if (h.this.a.a.contains(new d(this.a, su0.b))) {
                        h hVar = h.this;
                        ax2 ax2Var = this.a;
                        hVar.getClass();
                        try {
                            ((yb3) ax2Var).l(hVar.y, 5);
                        } catch (Throwable th) {
                            throw new CallbackException(th);
                        }
                    }
                    h.this.d();
                }
            }
        }
    }

    public class b implements Runnable {
        public final ax2 a;

        public b(ax2 ax2Var) {
            this.a = ax2Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            yb3 yb3Var = (yb3) this.a;
            yb3Var.a.a();
            synchronized (yb3Var.b) {
                synchronized (h.this) {
                    if (h.this.a.a.contains(new d(this.a, su0.b))) {
                        h.this.A.a();
                        h hVar = h.this;
                        ax2 ax2Var = this.a;
                        hVar.getClass();
                        try {
                            ((yb3) ax2Var).m(hVar.A, hVar.r);
                            h.this.h(this.a);
                        } catch (Throwable th) {
                            throw new CallbackException(th);
                        }
                    }
                    h.this.d();
                }
            }
        }
    }

    @VisibleForTesting
    public static class c {
    }

    public static final class d {
        public final ax2 a;
        public final Executor b;

        public d(ax2 ax2Var, Executor executor) {
            this.a = ax2Var;
            this.b = executor;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.a.equals(((d) obj).a);
            }
            return false;
        }

        public final int hashCode() {
            return this.a.hashCode();
        }
    }

    public static final class e implements Iterable<d> {
        public final List<d> a = new ArrayList(2);

        public final boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.lang.Iterable
        @NonNull
        public final Iterator<d> iterator() {
            return this.a.iterator();
        }
    }

    public h(r61 r61Var, r61 r61Var2, r61 r61Var3, r61 r61Var4, ar0 ar0Var, i.a aVar, Pools.Pool<h<?>> pool) {
        c cVar = D;
        this.a = new e();
        this.b = new ye3.a();
        this.k = new AtomicInteger();
        this.g = r61Var;
        this.h = r61Var2;
        this.i = r61Var3;
        this.j = r61Var4;
        this.f = ar0Var;
        this.c = aVar;
        this.d = pool;
        this.e = cVar;
    }

    public final synchronized void a(ax2 ax2Var, Executor executor) {
        this.b.a();
        this.a.a.add(new d(ax2Var, executor));
        boolean z = true;
        if (this.s) {
            e(1);
            executor.execute(new b(ax2Var));
        } else if (this.z) {
            e(1);
            executor.execute(new a(ax2Var));
        } else {
            if (this.C) {
                z = false;
            }
            jk2.d(z, "Cannot add callbacks to a cancelled EngineJob");
        }
    }

    @Override // ax0.d
    @NonNull
    public final ye3 b() {
        return this.b;
    }

    public final void c() {
        if (f()) {
            return;
        }
        this.C = true;
        com.bumptech.glide.load.engine.e<R> eVar = this.B;
        eVar.J = true;
        com.bumptech.glide.load.engine.c cVar = eVar.H;
        if (cVar != null) {
            cVar.cancel();
        }
        ar0 ar0Var = this.f;
        fo1 fo1Var = this.l;
        g gVar = (g) ar0Var;
        synchronized (gVar) {
            bn1 bn1Var = gVar.a;
            bn1Var.getClass();
            Map mapA = bn1Var.a(this.p);
            if (equals(mapA.get(fo1Var))) {
                mapA.remove(fo1Var);
            }
        }
    }

    public final void d() {
        i<?> iVar;
        synchronized (this) {
            this.b.a();
            jk2.d(f(), "Not yet complete!");
            int iDecrementAndGet = this.k.decrementAndGet();
            jk2.d(iDecrementAndGet >= 0, "Can't decrement below 0");
            if (iDecrementAndGet == 0) {
                iVar = this.A;
                g();
            } else {
                iVar = null;
            }
        }
        if (iVar != null) {
            iVar.b();
        }
    }

    public final synchronized void e(int i) {
        i<?> iVar;
        jk2.d(f(), "Not yet complete!");
        if (this.k.getAndAdd(i) == 0 && (iVar = this.A) != null) {
            iVar.a();
        }
    }

    public final boolean f() {
        return this.z || this.s || this.C;
    }

    public final synchronized void g() {
        boolean zA;
        if (this.l == null) {
            throw new IllegalArgumentException();
        }
        this.a.a.clear();
        this.l = null;
        this.A = null;
        this.q = null;
        this.z = false;
        this.C = false;
        this.s = false;
        com.bumptech.glide.load.engine.e<R> eVar = this.B;
        e.C0066e c0066e = eVar.g;
        synchronized (c0066e) {
            c0066e.a = true;
            zA = c0066e.a();
        }
        if (zA) {
            eVar.k();
        }
        this.B = null;
        this.y = null;
        this.r = null;
        this.d.release(this);
    }

    public final synchronized void h(ax2 ax2Var) {
        this.b.a();
        this.a.a.remove(new d(ax2Var, su0.b));
        if (this.a.isEmpty()) {
            c();
            if ((this.s || this.z) && this.k.get() == 0) {
                g();
            }
        }
    }

    public final void i(com.bumptech.glide.load.engine.e<?> eVar) {
        (this.n ? this.i : this.o ? this.j : this.h).execute(eVar);
    }
}
