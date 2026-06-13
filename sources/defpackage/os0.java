package defpackage;

import android.app.Application;
import defpackage.hy2;
import ir.taaghche.apiprovider.di.ApiUrl;

/* JADX INFO: loaded from: classes2.dex */
public final class os0 implements ul2 {
    public static ek2 a(da daVar, hy2 hy2Var) {
        return (ek2) rc.a(daVar, hy2Var, "retrofit", ek2.class, "retrofit.create(PostService::class.java)");
    }

    public static ps1 b(xv2 xv2Var, Application application, oi3 oi3Var, om omVar, pk2 pk2Var) {
        xv2Var.getClass();
        return new ps1(oi3Var, omVar, pk2Var);
    }

    public static rn2 c(da daVar, hy2 hy2Var) {
        return (rn2) rc.a(daVar, hy2Var, "retrofit", rn2.class, "retrofit.create(QuoteService::class.java)");
    }

    public static hy2 d(l lVar, qb2 qb2Var, i03 i03Var, a81 a81Var, ApiUrl apiUrl) {
        lVar.getClass();
        kb.f(qb2Var, "client");
        kb.f(i03Var, "rxConverter");
        kb.f(a81Var, "gson");
        hy2.b bVar = new hy2.b();
        bVar.c(apiUrl.getQuoteBase() + '/');
        bVar.a(i03Var);
        return gr.b(bVar, a81Var, qb2Var);
    }

    public static hy2 e(l lVar, qb2 qb2Var, i03 i03Var, a81 a81Var, ApiUrl apiUrl) {
        lVar.getClass();
        kb.f(qb2Var, "client");
        kb.f(i03Var, "rxConverter");
        kb.f(a81Var, "gson");
        hy2.b bVar = new hy2.b();
        bVar.c(apiUrl.getReviewBase() + '/');
        bVar.a(i03Var);
        return gr.b(bVar, a81Var, qb2Var);
    }
}
