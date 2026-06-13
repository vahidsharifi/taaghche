package defpackage;

import android.graphics.Bitmap;
import defpackage.el0;
import defpackage.v0;

/* JADX INFO: loaded from: classes2.dex */
public final class z0 implements gh3 {
    public final /* synthetic */ v0 a;

    public z0(v0 v0Var) {
        this.a = v0Var;
    }

    @Override // defpackage.gh3
    public final void a(fh3 fh3Var) {
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        if (this.a.isAdded()) {
            this.a.v2();
        }
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        if (this.a.isAdded()) {
            v0 v0Var = this.a;
            v0.c cVar = v0.H;
            g1 g1VarD = v0Var.c.d();
            ew2<Bitmap> ew2VarB = qk2.f(v0Var.h).b();
            ew2VarB.K = ap.k(g1VarD.profileImageUri);
            ew2VarB.M = true;
            ew2 ew2Var = (ew2) ew2VarB.r();
            el0.a aVar = el0.a;
            ew2Var.f(aVar).z(v0.H);
            ew2<Bitmap> ew2VarB2 = qk2.f(v0Var.h).b();
            ew2VarB2.K = wv2.c(g1VarD.profileImageUri, 0, 800);
            ew2VarB2.M = true;
            ((ew2) ew2VarB2.r()).f(aVar).z(v0.I);
            this.a.Q2(true);
            this.a.v2();
        }
    }
}
