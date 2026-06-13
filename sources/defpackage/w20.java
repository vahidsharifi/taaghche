package defpackage;

import android.app.Application;
import defpackage.hy2;
import ir.taaghche.apiprovider.di.ApiUrl;
import ir.taaghche.repository.model.api.IApiRepository;

/* JADX INFO: loaded from: classes2.dex */
public final class w20 implements ul2 {
    public static oi3 a(xv2 xv2Var, w8 w8Var, Application application, IApiRepository iApiRepository, dg1 dg1Var, dr2 dr2Var, om omVar, g60 g60Var, pk2 pk2Var, xx2 xx2Var, rt0 rt0Var) {
        xv2Var.getClass();
        return new oi3(application, iApiRepository, dg1Var, w8Var, dr2Var, omVar, g60Var, pk2Var, xx2Var, rt0Var);
    }

    public static os2 b(da daVar, hy2 hy2Var) {
        return (os2) rc.a(daVar, hy2Var, "retrofit", os2.class, "retrofit.create(Recommen…dbackService::class.java)");
    }

    public static hy2 c(l lVar, qb2 qb2Var, i03 i03Var, a81 a81Var, ApiUrl apiUrl) {
        lVar.getClass();
        kb.f(qb2Var, "client");
        kb.f(i03Var, "rxConverter");
        kb.f(a81Var, "gson");
        hy2.b bVar = new hy2.b();
        bVar.c(apiUrl.getSearchBase() + '/');
        bVar.a(i03Var);
        return gr.b(bVar, a81Var, qb2Var);
    }
}
