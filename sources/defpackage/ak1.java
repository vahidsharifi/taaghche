package defpackage;

import android.app.Application;
import defpackage.hy2;
import ir.taaghche.apiprovider.di.ApiUrl;

/* JADX INFO: loaded from: classes2.dex */
public final class ak1 implements ul2 {
    public static hy2 a(l lVar, qb2 qb2Var, i03 i03Var, a81 a81Var, ApiUrl apiUrl) {
        lVar.getClass();
        kb.f(qb2Var, "client");
        kb.f(i03Var, "rxConverter");
        kb.f(a81Var, "gson");
        hy2.b bVar = new hy2.b();
        bVar.c(apiUrl.getInAppPurchaseBase() + '/');
        bVar.a(i03Var);
        return gr.b(bVar, a81Var, qb2Var);
    }

    public static xx2 b(xv2 xv2Var, Application application) {
        xv2Var.getClass();
        return new xx2(application);
    }

    public static ua3 c(da daVar, hy2 hy2Var) {
        return (ua3) rc.a(daVar, hy2Var, "retrofit", ua3.class, "retrofit.create(ShelfService::class.java)");
    }
}
