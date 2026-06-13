package defpackage;

import android.graphics.PointF;
import defpackage.ej;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class ud3 extends ej<PointF, PointF> {
    public final PointF i;
    public final ej<Float, Float> j;
    public final ej<Float, Float> k;

    public ud3(ej<Float, Float> ejVar, ej<Float, Float> ejVar2) {
        super(Collections.emptyList());
        this.i = new PointF();
        this.j = ejVar;
        this.k = ejVar2;
        i(this.d);
    }

    @Override // defpackage.ej
    public final PointF f() {
        return this.i;
    }

    @Override // defpackage.ej
    public final PointF g(oo1<PointF> oo1Var, float f) {
        return this.i;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList, java.util.List<ej$a>] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.ArrayList, java.util.List<ej$a>] */
    @Override // defpackage.ej
    public final void i(float f) {
        this.j.i(f);
        this.k.i(f);
        this.i.set(this.j.f().floatValue(), this.k.f().floatValue());
        for (int i = 0; i < this.a.size(); i++) {
            ((ej.a) this.a.get(i)).a();
        }
    }
}
