package defpackage;

import android.app.Application;
import defpackage.hy2;
import ir.taaghche.apiprovider.di.ApiUrl;

/* JADX INFO: loaded from: classes2.dex */
public final class tc implements ul2 {
    public static g60 a(xv2 xv2Var, Application application, rt0 rt0Var) {
        xv2Var.getClass();
        return new g60(application, rt0Var);
    }

    public static a33 b(da daVar, hy2 hy2Var) {
        return (a33) rc.a(daVar, hy2Var, "retrofit", a33.class, "retrofit.create(SearchDefaultService::class.java)");
    }

    public static hy2 c(l lVar, qb2 qb2Var, i03 i03Var, a81 a81Var, ApiUrl apiUrl) {
        lVar.getClass();
        kb.f(qb2Var, "client");
        kb.f(i03Var, "rxConverter");
        kb.f(a81Var, "gson");
        hy2.b bVar = new hy2.b();
        bVar.c(apiUrl.getHandlerBaseV3() + '/');
        bVar.a(i03Var);
        return gr.b(bVar, a81Var, qb2Var);
    }
}
