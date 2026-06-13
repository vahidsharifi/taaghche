package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.data.a;
import com.bumptech.glide.load.engine.c;
import com.bumptech.glide.load.engine.f;
import com.bumptech.glide.load.engine.h;
import defpackage.ax0;
import defpackage.br0;
import defpackage.ed0;
import defpackage.el0;
import defpackage.ex2;
import defpackage.fo1;
import defpackage.fv1;
import defpackage.gd0;
import defpackage.jn0;
import defpackage.l2;
import defpackage.le0;
import defpackage.mv1;
import defpackage.oc2;
import defpackage.p12;
import defpackage.sc2;
import defpackage.t6;
import defpackage.vk2;
import defpackage.xw2;
import defpackage.ye3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e<R> implements c.a, Runnable, Comparable<e<?>>, ax0.d {
    public Object A;
    public Thread B;
    public fo1 C;
    public fo1 D;
    public Object E;
    public gd0 F;
    public ed0<?> G;
    public volatile com.bumptech.glide.load.engine.c H;
    public volatile boolean I;
    public volatile boolean J;
    public final d d;
    public final Pools.Pool<e<?>> e;
    public com.bumptech.glide.c h;
    public fo1 i;
    public vk2 j;
    public br0 k;
    public int l;
    public int m;
    public el0 n;
    public sc2 o;
    public a<R> p;
    public int q;
    public f r;
    public int s;
    public long y;
    public boolean z;
    public final com.bumptech.glide.load.engine.d<R> a = new com.bumptech.glide.load.engine.d<>();
    public final List<Throwable> b = new ArrayList();
    public final ye3.a c = new ye3.a();
    public final c<?> f = new c<>();
    public final C0066e g = new C0066e();

    public interface a<R> {
    }

    public final class b<Z> implements f.a<Z> {
        public final gd0 a;

        public b(gd0 gd0Var) {
            this.a = gd0Var;
        }
    }

    public static class c<Z> {
        public fo1 a;
        public ex2<Z> b;
        public fv1<Z> c;
    }

    public interface d {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.e$e, reason: collision with other inner class name */
    public static class C0066e {
        public boolean a;
        public boolean b;
        public boolean c;

        public final boolean a() {
            return (this.c || this.b) && this.a;
        }
    }

    public enum f {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    public e(d dVar, Pools.Pool<e<?>> pool) {
        this.d = dVar;
        this.e = pool;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.bumptech.glide.load.engine.c.a
    public final void a(fo1 fo1Var, Exception exc, ed0<?> ed0Var, gd0 gd0Var) {
        ed0Var.b();
        GlideException glideException = new GlideException("Fetching data failed", Collections.singletonList(exc));
        Class<?> clsA = ed0Var.a();
        glideException.b = fo1Var;
        glideException.c = gd0Var;
        glideException.d = clsA;
        this.b.add(glideException);
        if (Thread.currentThread() == this.B) {
            l();
        } else {
            this.s = 2;
            ((h) this.p).i(this);
        }
    }

    @Override // ax0.d
    @NonNull
    public final ye3 b() {
        return this.c;
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public final void c() {
        this.s = 2;
        ((h) this.p).i(this);
    }

    @Override // java.lang.Comparable
    public final int compareTo(@NonNull e<?> eVar) {
        e<?> eVar2 = eVar;
        int iOrdinal = this.j.ordinal() - eVar2.j.ordinal();
        return iOrdinal == 0 ? this.q - eVar2.q : iOrdinal;
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public final void d(fo1 fo1Var, Object obj, ed0<?> ed0Var, gd0 gd0Var, fo1 fo1Var2) {
        this.C = fo1Var;
        this.E = obj;
        this.G = ed0Var;
        this.F = gd0Var;
        this.D = fo1Var2;
        if (Thread.currentThread() == this.B) {
            f();
        } else {
            this.s = 3;
            ((h) this.p).i(this);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final <Data> xw2<R> e(Data data, gd0 gd0Var) {
        com.bumptech.glide.load.data.a<Data> aVarB;
        j<Data, ?, R> jVarD = this.a.d(data.getClass());
        sc2 sc2Var = this.o;
        if (Build.VERSION.SDK_INT >= 26) {
            boolean z = gd0Var == gd0.RESOURCE_DISK_CACHE || this.a.r;
            oc2<Boolean> oc2Var = jn0.i;
            Boolean bool = (Boolean) sc2Var.c(oc2Var);
            if (bool == null || (bool.booleanValue() && !z)) {
                sc2Var = new sc2();
                sc2Var.d(this.o);
                sc2Var.b.put(oc2Var, Boolean.valueOf(z));
            }
        }
        sc2 sc2Var2 = sc2Var;
        com.bumptech.glide.load.data.b bVar = this.h.b.e;
        synchronized (bVar) {
            a.InterfaceC0063a<?> interfaceC0063a = bVar.a.get(data.getClass());
            if (interfaceC0063a == null) {
                Iterator<a.InterfaceC0063a<?>> it = bVar.a.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    a.InterfaceC0063a<?> next = it.next();
                    if (next.a().isAssignableFrom(data.getClass())) {
                        interfaceC0063a = next;
                        break;
                    }
                }
            }
            if (interfaceC0063a == null) {
                interfaceC0063a = com.bumptech.glide.load.data.b.b;
            }
            aVarB = interfaceC0063a.b(data);
        }
        try {
            return jVarD.a(aVarB, sc2Var2, this.l, this.m, new b(gd0Var));
        } finally {
            aVarB.b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList, java.util.List<java.lang.Throwable>] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.e.f():void");
    }

    public final com.bumptech.glide.load.engine.c h() {
        int iOrdinal = this.r.ordinal();
        if (iOrdinal == 1) {
            return new k(this.a, this);
        }
        if (iOrdinal == 2) {
            return new com.bumptech.glide.load.engine.b(this.a, this);
        }
        if (iOrdinal == 3) {
            return new l(this.a, this);
        }
        if (iOrdinal == 5) {
            return null;
        }
        StringBuilder sbA = p12.a("Unrecognized stage: ");
        sbA.append(this.r);
        throw new IllegalStateException(sbA.toString());
    }

    public final f i(f fVar) {
        f fVar2 = f.RESOURCE_CACHE;
        f fVar3 = f.DATA_CACHE;
        f fVar4 = f.FINISHED;
        int iOrdinal = fVar.ordinal();
        if (iOrdinal == 0) {
            return this.n.b() ? fVar2 : i(fVar2);
        }
        if (iOrdinal == 1) {
            return this.n.a() ? fVar3 : i(fVar3);
        }
        if (iOrdinal == 2) {
            return this.z ? fVar4 : f.SOURCE;
        }
        if (iOrdinal == 3 || iOrdinal == 5) {
            return fVar4;
        }
        throw new IllegalArgumentException("Unrecognized stage: " + fVar);
    }

    public final void j() {
        boolean zA;
        n();
        GlideException glideException = new GlideException("Failed to load resource", new ArrayList(this.b));
        h<?> hVar = (h) this.p;
        synchronized (hVar) {
            hVar.y = glideException;
        }
        synchronized (hVar) {
            hVar.b.a();
            if (hVar.C) {
                hVar.g();
            } else {
                if (hVar.a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (hVar.z) {
                    throw new IllegalStateException("Already failed once");
                }
                hVar.z = true;
                fo1 fo1Var = hVar.l;
                h.e eVar = hVar.a;
                eVar.getClass();
                ArrayList<h.d> arrayList = new ArrayList(eVar.a);
                hVar.e(arrayList.size() + 1);
                ((g) hVar.f).e(hVar, fo1Var, null);
                for (h.d dVar : arrayList) {
                    dVar.b.execute(new h.a(dVar.a));
                }
                hVar.d();
            }
        }
        C0066e c0066e = this.g;
        synchronized (c0066e) {
            c0066e.c = true;
            zA = c0066e.a();
        }
        if (zA) {
            k();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<java.lang.Throwable>] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList, java.util.List<t32$a<?>>] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayList, java.util.List<fo1>] */
    public final void k() {
        C0066e c0066e = this.g;
        synchronized (c0066e) {
            c0066e.b = false;
            c0066e.a = false;
            c0066e.c = false;
        }
        c<?> cVar = this.f;
        cVar.a = null;
        cVar.b = null;
        cVar.c = null;
        com.bumptech.glide.load.engine.d<R> dVar = this.a;
        dVar.c = null;
        dVar.d = null;
        dVar.n = null;
        dVar.g = null;
        dVar.k = null;
        dVar.i = null;
        dVar.o = null;
        dVar.j = null;
        dVar.p = null;
        dVar.a.clear();
        dVar.l = false;
        dVar.b.clear();
        dVar.m = false;
        this.I = false;
        this.h = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.k = null;
        this.p = null;
        this.r = null;
        this.H = null;
        this.B = null;
        this.C = null;
        this.E = null;
        this.F = null;
        this.G = null;
        this.y = 0L;
        this.J = false;
        this.A = null;
        this.b.clear();
        this.e.release(this);
    }

    public final void l() {
        this.B = Thread.currentThread();
        this.y = mv1.b();
        boolean zB = false;
        while (!this.J && this.H != null && !(zB = this.H.b())) {
            this.r = i(this.r);
            this.H = h();
            if (this.r == f.SOURCE) {
                this.s = 2;
                ((h) this.p).i(this);
                return;
            }
        }
        if ((this.r == f.FINISHED || this.J) && !zB) {
            j();
        }
    }

    public final void m() {
        int iB = t6.b(this.s);
        if (iB == 0) {
            this.r = i(f.INITIALIZE);
            this.H = h();
            l();
        } else if (iB == 1) {
            l();
        } else if (iB == 2) {
            f();
        } else {
            StringBuilder sbA = p12.a("Unrecognized run reason: ");
            sbA.append(le0.a(this.s));
            throw new IllegalStateException(sbA.toString());
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<java.lang.Throwable>] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList, java.util.List<java.lang.Throwable>] */
    public final void n() {
        Throwable th;
        this.c.a();
        if (!this.I) {
            this.I = true;
            return;
        }
        if (this.b.isEmpty()) {
            th = null;
        } else {
            ?? r0 = this.b;
            th = (Throwable) r0.get(r0.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList, java.util.List<java.lang.Throwable>] */
    @Override // java.lang.Runnable
    public final void run() {
        ed0<?> ed0Var = this.G;
        try {
            try {
                if (this.J) {
                    j();
                } else {
                    m();
                    if (ed0Var != null) {
                        ed0Var.b();
                    }
                }
            } finally {
                if (ed0Var != null) {
                    ed0Var.b();
                }
            }
        } catch (CallbackException e) {
            throw e;
        } catch (Throwable th) {
            if (Log.isLoggable("DecodeJob", 3)) {
                l2.c(this.r);
            }
            if (this.r != f.ENCODE) {
                this.b.add(th);
                j();
            }
            if (!this.J) {
                throw th;
            }
            throw th;
        }
    }
}
