package defpackage;

import android.graphics.Bitmap;
import defpackage.wm;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class zq1 implements wm.a {
    public final /* synthetic */ xq1 a;

    public class a extends n62 {
        public a() {
        }

        @Override // defpackage.n62
        public final void b() {
            zq1.this.a.J.Y();
            d.c(zq1.this.a.J, R.string.server_error, null, null, null);
        }

        @Override // defpackage.n62
        public final void c(Bitmap bitmap) {
            xq1 xq1Var = zq1.this.a;
            MainActivity mainActivity = xq1Var.J;
            new wm(xq1Var.p, xq1Var.B.getId(), xq1Var.B.getRefId()).a(new wq1(xq1Var, bitmap));
            zq1.this.a.J.Y();
        }
    }

    public zq1(xq1 xq1Var) {
        this.a = xq1Var;
    }

    @Override // wm.a
    public final void o() {
        this.a.J.Y();
        d.c(this.a.J, R.string.server_error, null, null, null);
    }

    @Override // wm.a
    public final void p(fo foVar) {
        a aVar = new a();
        ew2<Bitmap> ew2VarB = qk2.f(this.a.J).b();
        ew2VarB.K = wv2.d(foVar.book.getShareUri(), 800, 800);
        ew2VarB.M = true;
        ew2VarB.z(aVar);
    }
}
