package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.c;
import defpackage.cd0;
import defpackage.ed0;
import defpackage.fo1;
import defpackage.gd0;
import defpackage.t32;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c, ed0.a<Object> {
    public final List<fo1> a;
    public final d<?> b;
    public final c.a c;
    public int d;
    public fo1 e;
    public List<t32<File, ?>> f;
    public int g;
    public volatile t32.a<?> h;
    public File i;

    public b(d<?> dVar, c.a aVar) {
        List<fo1> listA = dVar.a();
        this.d = -1;
        this.a = listA;
        this.b = dVar;
        this.c = aVar;
    }

    @Override // com.bumptech.glide.load.engine.c
    public final boolean b() {
        while (true) {
            List<t32<File, ?>> list = this.f;
            if (list != null) {
                if (this.g < list.size()) {
                    this.h = null;
                    boolean z = false;
                    while (!z) {
                        if (!(this.g < this.f.size())) {
                            break;
                        }
                        List<t32<File, ?>> list2 = this.f;
                        int i = this.g;
                        this.g = i + 1;
                        t32<File, ?> t32Var = list2.get(i);
                        File file = this.i;
                        d<?> dVar = this.b;
                        this.h = t32Var.b(file, dVar.e, dVar.f, dVar.i);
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
            if (i2 >= this.a.size()) {
                return false;
            }
            fo1 fo1Var = this.a.get(this.d);
            d<?> dVar2 = this.b;
            File fileA = dVar2.b().a(new cd0(fo1Var, dVar2.n));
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
        this.c.a(this.e, exc, this.h.c, gd0.DATA_DISK_CACHE);
    }

    @Override // ed0.a
    public final void f(Object obj) {
        this.c.d(this.e, obj, this.h.c, gd0.DATA_DISK_CACHE, this.e);
    }

    public b(List<fo1> list, d<?> dVar, c.a aVar) {
        this.d = -1;
        this.a = list;
        this.b = dVar;
        this.c = aVar;
    }
}
