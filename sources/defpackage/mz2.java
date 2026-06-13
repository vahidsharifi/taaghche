package defpackage;

import defpackage.w93;

/* JADX INFO: loaded from: classes.dex */
public final class mz2 extends pa0 {
    public mz2(float f) {
        super(f);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.pa0
    public final void c(float f, w93 w93Var) {
        float f2 = this.a;
        w93Var.d(f2 * f, 180.0f, 90.0f);
        float f3 = f2 * 2.0f * f;
        w93.c cVar = new w93.c(0.0f, 0.0f, f3, f3);
        cVar.f = 180.0f;
        cVar.g = 90.0f;
        w93Var.g.add(cVar);
        w93.a aVar = new w93.a(cVar);
        w93Var.a(180.0f);
        w93Var.h.add(aVar);
        w93Var.e = 270.0f;
        float f4 = (f3 + 0.0f) * 0.5f;
        float f5 = (f3 - 0.0f) / 2.0f;
        double d = 270.0f;
        w93Var.c = (((float) Math.cos(Math.toRadians(d))) * f5) + f4;
        w93Var.d = (f5 * ((float) Math.sin(Math.toRadians(d)))) + f4;
    }
}
