package defpackage;

import android.app.Application;
import defpackage.hy2;
import ir.taaghche.apiprovider.di.ApiUrl;

/* JADX INFO: loaded from: classes3.dex */
public final class aa implements ul2 {
    public static hy2 a(l lVar, qb2 qb2Var, i03 i03Var, a81 a81Var, ApiUrl apiUrl) {
        lVar.getClass();
        kb.f(qb2Var, "client");
        kb.f(i03Var, "rxConverter");
        kb.f(a81Var, "gson");
        hy2.b bVar = new hy2.b();
        bVar.c(apiUrl.getProfileBaseUrl() + '/');
        bVar.a(i03Var);
        return gr.b(bVar, a81Var, qb2Var);
    }

    public static pk2 b(xv2 xv2Var, Application application) {
        xv2Var.getClass();
        return new pk2(application);
    }

    public static g53 c(da daVar, hy2 hy2Var) {
        return (g53) rc.a(daVar, hy2Var, "retrofit", g53.class, "retrofit.create(SearchService::class.java)");
    }

    public static hy2 d(l lVar, qb2 qb2Var, i03 i03Var, a81 a81Var, ApiUrl apiUrl) {
        lVar.getClass();
        kb.f(qb2Var, "client");
        kb.f(i03Var, "rxConverter");
        kb.f(a81Var, "gson");
        hy2.b bVar = new hy2.b();
        bVar.c(apiUrl.getTrace() + '/');
        bVar.a(i03Var);
        return gr.b(bVar, a81Var, qb2Var);
    }
}
