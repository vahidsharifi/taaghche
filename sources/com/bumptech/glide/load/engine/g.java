package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.load.engine.a;
import com.bumptech.glide.load.engine.e;
import com.bumptech.glide.load.engine.i;
import defpackage.ar0;
import defpackage.ax0;
import defpackage.ax2;
import defpackage.bn1;
import defpackage.br0;
import defpackage.cl0;
import defpackage.dl0;
import defpackage.el0;
import defpackage.fo1;
import defpackage.gd0;
import defpackage.h61;
import defpackage.hl0;
import defpackage.hx2;
import defpackage.i22;
import defpackage.il0;
import defpackage.jk2;
import defpackage.mv1;
import defpackage.r61;
import defpackage.rj1;
import defpackage.sc2;
import defpackage.vk2;
import defpackage.xw2;
import defpackage.yb3;
import defpackage.yn3;
import defpackage.zx1;
import java.io.File;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class g implements ar0, i22.a, i.a {
    public static final boolean h = Log.isLoggable("Engine", 2);
    public final bn1 a;
    public final h61 b;
    public final i22 c;
    public final b d;
    public final hx2 e;
    public final a f;
    public final com.bumptech.glide.load.engine.a g;

    @VisibleForTesting
    public static class a {
        public final e.d a;
        public final Pools.Pool<e<?>> b = (ax0.c) ax0.a(150, new C0067a());
        public int c;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.g$a$a, reason: collision with other inner class name */
        public class C0067a implements ax0.b<e<?>> {
            public C0067a() {
            }

            @Override // ax0.b
            public final e<?> a() {
                a aVar = a.this;
                return new e<>(aVar.a, aVar.b);
            }
        }

        public a(e.d dVar) {
            this.a = dVar;
        }
    }

    @VisibleForTesting
    public static class b {
        public final r61 a;
        public final r61 b;
        public final r61 c;
        public final r61 d;
        public final ar0 e;
        public final i.a f;
        public final Pools.Pool<h<?>> g = (ax0.c) ax0.a(150, new a());

        public class a implements ax0.b<h<?>> {
            public a() {
            }

            @Override // ax0.b
            public final h<?> a() {
                b bVar = b.this;
                return new h<>(bVar.a, bVar.b, bVar.c, bVar.d, bVar.e, bVar.f, bVar.g);
            }
        }

        public b(r61 r61Var, r61 r61Var2, r61 r61Var3, r61 r61Var4, ar0 ar0Var, i.a aVar) {
            this.a = r61Var;
            this.b = r61Var2;
            this.c = r61Var3;
            this.d = r61Var4;
            this.e = ar0Var;
            this.f = aVar;
        }
    }

    public static class c implements e.d {
        public final cl0.a a;
        public volatile cl0 b;

        public c(cl0.a aVar) {
            this.a = aVar;
        }

        public final cl0 a() {
            if (this.b == null) {
                synchronized (this) {
                    if (this.b == null) {
                        hl0 hl0Var = (hl0) this.a;
                        rj1 rj1Var = (rj1) hl0Var.b;
                        File cacheDir = rj1Var.a.getCacheDir();
                        il0 il0Var = null;
                        if (cacheDir == null) {
                            cacheDir = null;
                        } else if (rj1Var.b != null) {
                            cacheDir = new File(cacheDir, rj1Var.b);
                        }
                        if (cacheDir != null && (cacheDir.mkdirs() || (cacheDir.exists() && cacheDir.isDirectory()))) {
                            il0Var = new il0(cacheDir, hl0Var.a);
                        }
                        this.b = il0Var;
                    }
                    if (this.b == null) {
                        this.b = new dl0();
                    }
                }
            }
            return this.b;
        }
    }

    public class d {
        public final h<?> a;
        public final ax2 b;

        public d(ax2 ax2Var, h<?> hVar) {
            this.b = ax2Var;
            this.a = hVar;
        }
    }

    public g(i22 i22Var, cl0.a aVar, r61 r61Var, r61 r61Var2, r61 r61Var3, r61 r61Var4) {
        this.c = i22Var;
        c cVar = new c(aVar);
        com.bumptech.glide.load.engine.a aVar2 = new com.bumptech.glide.load.engine.a();
        this.g = aVar2;
        synchronized (this) {
            synchronized (aVar2) {
                aVar2.d = this;
            }
        }
        this.b = new h61();
        this.a = new bn1(0);
        this.d = new b(r61Var, r61Var2, r61Var3, r61Var4, this, this);
        this.f = new a(cVar);
        this.e = new hx2();
        ((zx1) i22Var).d = this;
    }

    public static void d(long j, fo1 fo1Var) {
        mv1.a(j);
        fo1Var.toString();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<fo1, com.bumptech.glide.load.engine.a$a>] */
    @Override // com.bumptech.glide.load.engine.i.a
    public final void a(fo1 fo1Var, i<?> iVar) {
        com.bumptech.glide.load.engine.a aVar = this.g;
        synchronized (aVar) {
            a.C0065a c0065a = (a.C0065a) aVar.b.remove(fo1Var);
            if (c0065a != null) {
                c0065a.c = null;
                c0065a.clear();
            }
        }
        if (iVar.a) {
            ((zx1) this.c).d(fo1Var, iVar);
        } else {
            this.e.a(iVar, false);
        }
    }

    public final <R> d b(com.bumptech.glide.c cVar, Object obj, fo1 fo1Var, int i, int i2, Class<?> cls, Class<R> cls2, vk2 vk2Var, el0 el0Var, Map<Class<?>, yn3<?>> map, boolean z, boolean z2, sc2 sc2Var, boolean z3, boolean z4, boolean z5, boolean z6, ax2 ax2Var, Executor executor) throws Throwable {
        long jB = h ? mv1.b() : 0L;
        this.b.getClass();
        br0 br0Var = new br0(obj, fo1Var, i, i2, map, cls, cls2, sc2Var);
        synchronized (this) {
            i<?> iVarC = c(br0Var, z3, jB);
            if (iVarC == null) {
                return g(cVar, obj, fo1Var, i, i2, cls, cls2, vk2Var, el0Var, map, z, z2, sc2Var, z3, z4, z5, z6, ax2Var, executor, br0Var, jB);
            }
            ((yb3) ax2Var).m(iVarC, gd0.MEMORY_CACHE);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<fo1, com.bumptech.glide.load.engine.a$a>] */
    @Nullable
    public final i<?> c(br0 br0Var, boolean z, long j) {
        i<?> iVar;
        Object objRemove;
        if (!z) {
            return null;
        }
        com.bumptech.glide.load.engine.a aVar = this.g;
        synchronized (aVar) {
            a.C0065a c0065a = (a.C0065a) aVar.b.get(br0Var);
            if (c0065a == null) {
                iVar = null;
            } else {
                iVar = c0065a.get();
                if (iVar == null) {
                    aVar.b(c0065a);
                }
            }
        }
        if (iVar != null) {
            iVar.a();
        }
        if (iVar != null) {
            if (h) {
                d(j, br0Var);
            }
            return iVar;
        }
        zx1 zx1Var = (zx1) this.c;
        synchronized (zx1Var) {
            objRemove = zx1Var.a.remove(br0Var);
            if (objRemove != null) {
                zx1Var.c -= (long) zx1Var.b(objRemove);
            }
        }
        xw2 xw2Var = (xw2) objRemove;
        i<?> iVar2 = xw2Var == null ? null : xw2Var instanceof i ? (i) xw2Var : new i<>(xw2Var, true, true, br0Var, this);
        if (iVar2 != null) {
            iVar2.a();
            this.g.a(br0Var, iVar2);
        }
        if (iVar2 == null) {
            return null;
        }
        if (h) {
            d(j, br0Var);
        }
        return iVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000c, B:9:0x0021), top: B:15:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void e(com.bumptech.glide.load.engine.h<?> r2, defpackage.fo1 r3, com.bumptech.glide.load.engine.i<?> r4) {
        /*
            r1 = this;
            monitor-enter(r1)
            if (r4 == 0) goto Lc
            boolean r0 = r4.a     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto Lc
            com.bumptech.glide.load.engine.a r0 = r1.g     // Catch: java.lang.Throwable -> L26
            r0.a(r3, r4)     // Catch: java.lang.Throwable -> L26
        Lc:
            bn1 r4 = r1.a     // Catch: java.lang.Throwable -> L26
            r4.getClass()     // Catch: java.lang.Throwable -> L26
            boolean r0 = r2.p     // Catch: java.lang.Throwable -> L26
            java.util.Map r4 = r4.a(r0)     // Catch: java.lang.Throwable -> L26
            java.lang.Object r0 = r4.get(r3)     // Catch: java.lang.Throwable -> L26
            boolean r2 = r2.equals(r0)     // Catch: java.lang.Throwable -> L26
            if (r2 == 0) goto L24
            r4.remove(r3)     // Catch: java.lang.Throwable -> L26
        L24:
            monitor-exit(r1)
            return
        L26:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.g.e(com.bumptech.glide.load.engine.h, fo1, com.bumptech.glide.load.engine.i):void");
    }

    public final void f(xw2<?> xw2Var) {
        if (!(xw2Var instanceof i)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((i) xw2Var).b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> d g(com.bumptech.glide.c cVar, Object obj, fo1 fo1Var, int i, int i2, Class<?> cls, Class<R> cls2, vk2 vk2Var, el0 el0Var, Map<Class<?>, yn3<?>> map, boolean z, boolean z2, sc2 sc2Var, boolean z3, boolean z4, boolean z5, boolean z6, ax2 ax2Var, Executor executor, br0 br0Var, long j) {
        h hVar = (h) this.a.a(z6).get(br0Var);
        if (hVar != null) {
            hVar.a(ax2Var, executor);
            if (h) {
                d(j, br0Var);
            }
            return new d(ax2Var, hVar);
        }
        h<?> hVarAcquire = this.d.g.acquire();
        jk2.f(hVarAcquire);
        synchronized (hVarAcquire) {
            hVarAcquire.l = br0Var;
            hVarAcquire.m = z3;
            hVarAcquire.n = z4;
            hVarAcquire.o = z5;
            hVarAcquire.p = z6;
        }
        a aVar = this.f;
        e<R> eVar = (e) aVar.b.acquire();
        jk2.f(eVar);
        int i3 = aVar.c;
        aVar.c = i3 + 1;
        com.bumptech.glide.load.engine.d<R> dVar = eVar.a;
        e.d dVar2 = eVar.d;
        dVar.c = cVar;
        dVar.d = obj;
        dVar.n = fo1Var;
        dVar.e = i;
        dVar.f = i2;
        dVar.p = el0Var;
        dVar.g = cls;
        dVar.h = dVar2;
        dVar.k = cls2;
        dVar.o = vk2Var;
        dVar.i = sc2Var;
        dVar.j = map;
        dVar.q = z;
        dVar.r = z2;
        eVar.h = cVar;
        eVar.i = fo1Var;
        eVar.j = vk2Var;
        eVar.k = br0Var;
        eVar.l = i;
        eVar.m = i2;
        eVar.n = el0Var;
        eVar.z = z6;
        eVar.o = sc2Var;
        eVar.p = hVarAcquire;
        eVar.q = i3;
        boolean z7 = true;
        eVar.s = 1;
        eVar.A = obj;
        bn1 bn1Var = this.a;
        bn1Var.getClass();
        bn1Var.a(hVarAcquire.p).put(br0Var, hVarAcquire);
        hVarAcquire.a(ax2Var, executor);
        synchronized (hVarAcquire) {
            hVarAcquire.B = eVar;
            e.f fVarI = eVar.i(e.f.INITIALIZE);
            if (fVarI != e.f.RESOURCE_CACHE && fVarI != e.f.DATA_CACHE) {
                z7 = false;
            }
            (z7 ? hVarAcquire.g : hVarAcquire.n ? hVarAcquire.i : hVarAcquire.o ? hVarAcquire.j : hVarAcquire.h).execute(eVar);
        }
        if (h) {
            d(j, br0Var);
        }
        return new d(ax2Var, hVarAcquire);
    }
}
