package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.engine.c;
import defpackage.a42;
import defpackage.ed0;
import defpackage.fo1;
import defpackage.gd0;
import defpackage.p12;
import defpackage.t32;
import defpackage.u42;
import defpackage.v32;
import defpackage.yn3;
import defpackage.zw2;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k implements c, ed0.a<Object> {
    public final c.a a;
    public final d<?> b;
    public int c;
    public int d = -1;
    public fo1 e;
    public List<t32<File, ?>> f;
    public int g;
    public volatile t32.a<?> h;
    public File i;
    public zw2 j;

    public k(d<?> dVar, c.a aVar) {
        this.b = dVar;
        this.a = aVar;
    }

    @Override // com.bumptech.glide.load.engine.c
    public final boolean b() {
        List<Class<?>> list;
        List<Class<?>> listD;
        ArrayList arrayList = (ArrayList) this.b.a();
        if (arrayList.isEmpty()) {
            return false;
        }
        d<?> dVar = this.b;
        Registry registry = dVar.c.b;
        Class<?> cls = dVar.d.getClass();
        Class<?> cls2 = dVar.g;
        Class<?> cls3 = dVar.k;
        a42 a42Var = registry.h;
        u42 andSet = a42Var.a.getAndSet(null);
        if (andSet == null) {
            andSet = new u42(cls, cls2, cls3);
        } else {
            andSet.a(cls, cls2, cls3);
        }
        synchronized (a42Var.b) {
            list = a42Var.b.get(andSet);
        }
        a42Var.a.set(andSet);
        List list2 = list;
        if (list == null) {
            ArrayList arrayList2 = new ArrayList();
            v32 v32Var = registry.a;
            synchronized (v32Var) {
                listD = v32Var.a.d(cls);
            }
            Iterator it = ((ArrayList) listD).iterator();
            while (it.hasNext()) {
                for (Class cls4 : (ArrayList) registry.c.b((Class) it.next(), cls2)) {
                    if (!((ArrayList) registry.f.a(cls4, cls3)).isEmpty() && !arrayList2.contains(cls4)) {
                        arrayList2.add(cls4);
                    }
                }
            }
            a42 a42Var2 = registry.h;
            List<Class<?>> listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            synchronized (a42Var2.b) {
                a42Var2.b.put(new u42(cls, cls2, cls3), listUnmodifiableList);
            }
            list2 = arrayList2;
        }
        if (list2.isEmpty()) {
            if (File.class.equals(this.b.k)) {
                return false;
            }
            StringBuilder sbA = p12.a("Failed to find any load path from ");
            sbA.append(this.b.d.getClass());
            sbA.append(" to ");
            sbA.append(this.b.k);
            throw new IllegalStateException(sbA.toString());
        }
        while (true) {
            List<t32<File, ?>> list3 = this.f;
            if (list3 != null) {
                if (this.g < list3.size()) {
                    this.h = null;
                    boolean z = false;
                    while (!z) {
                        if (!(this.g < this.f.size())) {
                            break;
                        }
                        List<t32<File, ?>> list4 = this.f;
                        int i = this.g;
                        this.g = i + 1;
                        t32<File, ?> t32Var = list4.get(i);
                        File file = this.i;
                        d<?> dVar2 = this.b;
                        this.h = t32Var.b(file, dVar2.e, dVar2.f, dVar2.i);
                        if (this.h != null && this.b.g(this.h.c.a())) {
                            this.h.c.c(this.b.o, this);
                            z = true;
                        }
                    }
                    return z;
                }
            }
            int i2 = this.d + 1;
            this.d = i2;
            if (i2 >= list2.size()) {
                int i3 = this.c + 1;
                this.c = i3;
                if (i3 >= arrayList.size()) {
                    return false;
                }
                this.d = 0;
            }
            fo1 fo1Var = (fo1) arrayList.get(this.c);
            Class cls5 = (Class) list2.get(this.d);
            yn3<Z> yn3VarF = this.b.f(cls5);
            d<?> dVar3 = this.b;
            this.j = new zw2(dVar3.c.a, fo1Var, dVar3.n, dVar3.e, dVar3.f, yn3VarF, cls5, dVar3.i);
            File fileA = dVar3.b().a(this.j);
            this.i = fileA;
            if (fileA != null) {
                this.e = fo1Var;
                this.f = this.b.c.b.f(fileA);
                this.g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.c
    public final void cancel() {
        t32.a<?> aVar = this.h;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // ed0.a
    public final void d(@NonNull Exception exc) {
        this.a.a(this.j, exc, this.h.c, gd0.RESOURCE_DISK_CACHE);
    }

    @Override // ed0.a
    public final void f(Object obj) {
        this.a.d(this.e, obj, this.h.c, gd0.RESOURCE_DISK_CACHE, this.j);
    }
}
