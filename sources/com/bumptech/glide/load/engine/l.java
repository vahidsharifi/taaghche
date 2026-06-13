package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.engine.c;
import defpackage.cd0;
import defpackage.dd0;
import defpackage.ed0;
import defpackage.fo1;
import defpackage.gd0;
import defpackage.jd3;
import defpackage.l2;
import defpackage.lq0;
import defpackage.mv1;
import defpackage.t32;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l implements c, c.a {
    public final d<?> a;
    public final c.a b;
    public int c;
    public b d;
    public Object e;
    public volatile t32.a<?> f;
    public cd0 g;

    public l(d<?> dVar, c.a aVar) {
        this.a = dVar;
        this.b = aVar;
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public final void a(fo1 fo1Var, Exception exc, ed0<?> ed0Var, gd0 gd0Var) {
        this.b.a(fo1Var, exc, ed0Var, this.f.c.e());
    }

    @Override // com.bumptech.glide.load.engine.c
    public final boolean b() {
        Object obj = this.e;
        if (obj != null) {
            this.e = null;
            long jB = mv1.b();
            try {
                lq0<X> lq0VarE = this.a.e(obj);
                dd0 dd0Var = new dd0(lq0VarE, obj, this.a.i);
                fo1 fo1Var = this.f.a;
                d<?> dVar = this.a;
                this.g = new cd0(fo1Var, dVar.n);
                dVar.b().b(this.g, dd0Var);
                if (Log.isLoggable("SourceGenerator", 2)) {
                    l2.c(this.g);
                    obj.toString();
                    lq0VarE.toString();
                    mv1.a(jB);
                }
                this.f.c.b();
                this.d = new b(Collections.singletonList(this.f.a), this.a, this);
            } catch (Throwable th) {
                this.f.c.b();
                throw th;
            }
        }
        b bVar = this.d;
        if (bVar != null && bVar.b()) {
            return true;
        }
        this.d = null;
        this.f = null;
        boolean z = false;
        while (!z) {
            if (!(this.c < ((ArrayList) this.a.c()).size())) {
                break;
            }
            List<t32.a<?>> listC = this.a.c();
            int i = this.c;
            this.c = i + 1;
            this.f = (t32.a) ((ArrayList) listC).get(i);
            if (this.f != null && (this.a.p.c(this.f.c.e()) || this.a.g(this.f.c.a()))) {
                this.f.c.c(this.a.o, new jd3(this, this.f));
                z = true;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public final void c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.engine.c
    public final void cancel() {
        t32.a<?> aVar = this.f;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public final void d(fo1 fo1Var, Object obj, ed0<?> ed0Var, gd0 gd0Var, fo1 fo1Var2) {
        this.b.d(fo1Var, obj, ed0Var, this.f.c.e(), fo1Var);
    }
}
