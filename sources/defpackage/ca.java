package defpackage;

import android.app.Application;
import defpackage.hy2;
import ir.taaghche.apiprovider.di.ApiUrl;
import ir.taaghche.repository.model.api.IApiRepository;

/* JADX INFO: loaded from: classes3.dex */
public final class ca implements ul2 {
    public static pr1 a(da daVar, hy2 hy2Var) {
        return (pr1) rc.a(daVar, hy2Var, "retrofit", pr1.class, "retrofit.create(LibraryC…egoryService::class.java)");
    }

    public static hy2 b(l lVar, qb2 qb2Var, i03 i03Var, a81 a81Var, ApiUrl apiUrl) {
        lVar.getClass();
        kb.f(qb2Var, "client");
        kb.f(i03Var, "rxConverter");
        kb.f(a81Var, "gson");
        hy2.b bVar = new hy2.b();
        bVar.c(apiUrl.getBaseUrl() + '/');
        bVar.a(i03Var);
        return gr.b(bVar, a81Var, qb2Var);
    }

    public static om c(xv2 xv2Var, Application application, IApiRepository iApiRepository, dg1 dg1Var) {
        xv2Var.getClass();
        return new om(application, iApiRepository, dg1Var);
    }

    public static r82 d(da daVar, hy2 hy2Var) {
        return (r82) rc.a(daVar, hy2Var, "retrofit", r82.class, "retrofit.create(NewBookService::class.java)");
    }

    public static hy2 e(l lVar, qb2 qb2Var, i03 i03Var, a81 a81Var, ApiUrl apiUrl) {
        lVar.getClass();
        kb.f(qb2Var, "client");
        kb.f(i03Var, "rxConverter");
        kb.f(a81Var, "gson");
        hy2.b bVar = new hy2.b();
        bVar.c(apiUrl.getRecommendationFeedbackBaseUrl() + '/');
        bVar.a(i03Var);
        return gr.b(bVar, a81Var, qb2Var);
    }
}
