package defpackage;

import android.app.Application;
import defpackage.hy2;
import ir.taaghche.apiprovider.di.ApiUrl;

/* JADX INFO: loaded from: classes2.dex */
public final class sc implements ul2 {
    public static Application a(qc qcVar) {
        Application applicationK = da.k(qcVar.a);
        ic.e(applicationK);
        return applicationK;
    }

    public static rx2 b(xv2 xv2Var, w8 w8Var, g60 g60Var, rt0 rt0Var) {
        xv2Var.getClass();
        return new sx2(w8Var, g60Var, rt0Var);
    }

    public static my2 c(da daVar, hy2 hy2Var) {
        return (my2) rc.a(daVar, hy2Var, "retrofit", my2.class, "retrofit.create(ReviewService::class.java)");
    }

    public static hy2 d(l lVar, qb2 qb2Var, i03 i03Var, a81 a81Var, ApiUrl apiUrl) {
        lVar.getClass();
        kb.f(qb2Var, "client");
        kb.f(i03Var, "rxConverter");
        kb.f(a81Var, "gson");
        hy2.b bVar = new hy2.b();
        bVar.c(apiUrl.getLibraryCategory() + '/');
        bVar.a(i03Var);
        return gr.b(bVar, a81Var, qb2Var);
    }
}
