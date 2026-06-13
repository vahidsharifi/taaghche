package com.bumptech.glide.load.engine;

import com.bumptech.glide.Registry;
import com.bumptech.glide.load.engine.e;
import com.bumptech.glide.load.engine.g;
import defpackage.cl0;
import defpackage.cu1;
import defpackage.cx2;
import defpackage.el0;
import defpackage.fo1;
import defpackage.ix2;
import defpackage.nq3;
import defpackage.oa0;
import defpackage.sc2;
import defpackage.t32;
import defpackage.u42;
import defpackage.vk2;
import defpackage.vn3;
import defpackage.yn3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d<Transcode> {
    public final List<t32.a<?>> a = new ArrayList();
    public final List<fo1> b = new ArrayList();
    public com.bumptech.glide.c c;
    public Object d;
    public int e;
    public int f;
    public Class<?> g;
    public e.d h;
    public sc2 i;
    public Map<Class<?>, yn3<?>> j;
    public Class<Transcode> k;
    public boolean l;
    public boolean m;
    public fo1 n;
    public vk2 o;
    public el0 p;
    public boolean q;
    public boolean r;

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<fo1>] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.ArrayList, java.util.List<fo1>] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList, java.util.List<fo1>] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList, java.util.List<fo1>] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList, java.util.List<fo1>] */
    public final List<fo1> a() {
        if (!this.m) {
            this.m = true;
            this.b.clear();
            ArrayList arrayList = (ArrayList) c();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                t32.a aVar = (t32.a) arrayList.get(i);
                if (!this.b.contains(aVar.a)) {
                    this.b.add(aVar.a);
                }
                for (int i2 = 0; i2 < aVar.b.size(); i2++) {
                    if (!this.b.contains(aVar.b.get(i2))) {
                        this.b.add(aVar.b.get(i2));
                    }
                }
            }
        }
        return this.b;
    }

    public final cl0 b() {
        return ((g.c) this.h).a();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final List<t32.a<?>> c() {
        if (!this.l) {
            this.l = true;
            this.a.clear();
            List listF = this.c.b.f(this.d);
            int size = listF.size();
            for (int i = 0; i < size; i++) {
                t32.a<?> aVarB = ((t32) listF.get(i)).b(this.d, this.e, this.f, this.i);
                if (aVarB != null) {
                    this.a.add(aVarB);
                }
            }
        }
        return this.a;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final <Data> j<Data, ?, Transcode> d(Class<Data> cls) {
        j<Data, ?, Transcode> jVar;
        ArrayList arrayList;
        ix2 ix2Var;
        Registry registry = this.c.b;
        Class<?> cls2 = this.g;
        Class<Transcode> cls3 = this.k;
        cu1 cu1Var = registry.i;
        u42 andSet = cu1Var.b.getAndSet(null);
        if (andSet == null) {
            andSet = new u42();
        }
        andSet.a(cls, cls2, cls3);
        synchronized (cu1Var.a) {
            jVar = (j) cu1Var.a.get(andSet);
        }
        cu1Var.b.set(andSet);
        registry.i.getClass();
        if (cu1.c.equals(jVar)) {
            return null;
        }
        if (jVar != null) {
            return jVar;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Class<?> cls4 : (ArrayList) registry.c.b(cls, cls2)) {
            for (Class cls5 : (ArrayList) registry.f.a(cls4, cls3)) {
                cx2 cx2Var = registry.c;
                synchronized (cx2Var) {
                    arrayList = new ArrayList();
                    Iterator<String> it = cx2Var.a.iterator();
                    while (it.hasNext()) {
                        List<cx2.a<?, ?>> list = cx2Var.b.get(it.next());
                        if (list != null) {
                            for (cx2.a<?, ?> aVar : list) {
                                if (aVar.a.isAssignableFrom((Class<?>) cls) && cls4.isAssignableFrom(aVar.b)) {
                                    arrayList.add(aVar.c);
                                }
                            }
                        }
                    }
                }
                vn3 vn3Var = registry.f;
                synchronized (vn3Var) {
                    if (!cls5.isAssignableFrom(cls4)) {
                        for (vn3.a<?, ?> aVar2 : vn3Var.a) {
                            if (aVar2.a.isAssignableFrom(cls4) && cls5.isAssignableFrom(aVar2.b)) {
                                ix2Var = aVar2.c;
                            }
                        }
                        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls4 + " to " + cls5);
                    }
                    ix2Var = oa0.a;
                }
                arrayList2.add(new f(cls, cls4, cls5, arrayList, ix2Var, registry.j));
            }
        }
        j<Data, ?, Transcode> jVar2 = arrayList2.isEmpty() ? null : new j<>(cls, cls2, cls3, arrayList2, registry.j);
        cu1 cu1Var2 = registry.i;
        synchronized (cu1Var2.a) {
            cu1Var2.a.put(new u42(cls, cls2, cls3), (j<?, ?, ?>) (jVar2 != null ? jVar2 : cu1.c));
        }
        return jVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        r1 = (defpackage.lq0<X>) r3.b;
     */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList, java.util.List<mq0$a<?>>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <X> defpackage.lq0<X> e(X r6) {
        /*
            r5 = this;
            com.bumptech.glide.c r0 = r5.c
            com.bumptech.glide.Registry r0 = r0.b
            mq0 r0 = r0.b
            java.lang.Class r1 = r6.getClass()
            monitor-enter(r0)
            java.util.List<mq0$a<?>> r2 = r0.a     // Catch: java.lang.Throwable -> L38
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L38
        L11:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L38
            if (r3 == 0) goto L29
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L38
            mq0$a r3 = (mq0.a) r3     // Catch: java.lang.Throwable -> L38
            java.lang.Class<T> r4 = r3.a     // Catch: java.lang.Throwable -> L38
            boolean r4 = r4.isAssignableFrom(r1)     // Catch: java.lang.Throwable -> L38
            if (r4 == 0) goto L11
            lq0<T> r1 = r3.b     // Catch: java.lang.Throwable -> L38
            monitor-exit(r0)
            goto L2b
        L29:
            r1 = 0
            monitor-exit(r0)
        L2b:
            if (r1 == 0) goto L2e
            return r1
        L2e:
            com.bumptech.glide.Registry$NoSourceEncoderAvailableException r0 = new com.bumptech.glide.Registry$NoSourceEncoderAvailableException
            java.lang.Class r6 = r6.getClass()
            r0.<init>(r6)
            throw r0
        L38:
            r6 = move-exception
            monitor-exit(r0)
            goto L3c
        L3b:
            throw r6
        L3c:
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.d.e(java.lang.Object):lq0");
    }

    public final <Z> yn3<Z> f(Class<Z> cls) {
        yn3<Z> yn3Var = (yn3) this.j.get(cls);
        if (yn3Var == null) {
            Iterator<Map.Entry<Class<?>, yn3<?>>> it = this.j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, yn3<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    yn3Var = (yn3) next.getValue();
                    break;
                }
            }
        }
        if (yn3Var != null) {
            return yn3Var;
        }
        if (!this.j.isEmpty() || !this.q) {
            return (yn3<Z>) nq3.b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean g(Class<?> cls) {
        return d(cls) != null;
    }
}
