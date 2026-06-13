package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import defpackage.l61;

/* JADX INFO: loaded from: classes.dex */
public final class i61 extends sn0<f61> {
    public i61(f61 f61Var) {
        super(f61Var);
    }

    @Override // defpackage.sn0, defpackage.ki1
    public final void a() {
        ((f61) this.a).b().prepareToDraw();
    }

    @Override // defpackage.xw2
    @NonNull
    public final Class<f61> c() {
        return f61.class;
    }

    @Override // defpackage.xw2
    public final int getSize() {
        l61 l61Var = ((f61) this.a).a.a;
        return l61Var.a.f() + l61Var.o;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList, java.util.List<l61$b>] */
    @Override // defpackage.xw2
    public final void recycle() {
        ((f61) this.a).stop();
        f61 f61Var = (f61) this.a;
        f61Var.d = true;
        l61 l61Var = f61Var.a.a;
        l61Var.c.clear();
        Bitmap bitmap = l61Var.l;
        if (bitmap != null) {
            l61Var.e.a(bitmap);
            l61Var.l = null;
        }
        l61Var.f = false;
        l61.a aVar = l61Var.i;
        if (aVar != null) {
            l61Var.d.k(aVar);
            l61Var.i = null;
        }
        l61.a aVar2 = l61Var.k;
        if (aVar2 != null) {
            l61Var.d.k(aVar2);
            l61Var.k = null;
        }
        l61.a aVar3 = l61Var.n;
        if (aVar3 != null) {
            l61Var.d.k(aVar3);
            l61Var.n = null;
        }
        l61Var.a.clear();
        l61Var.j = true;
    }
}
