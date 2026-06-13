package defpackage;

import defpackage.hy2;
import ir.taaghche.apiprovider.di.ApiUrl;

/* JADX INFO: loaded from: classes2.dex */
public final class rj0 implements ul2 {
    public static hy2 a(l lVar, qb2 qb2Var, i03 i03Var, a81 a81Var, ApiUrl apiUrl) {
        lVar.getClass();
        kb.f(qb2Var, "client");
        kb.f(i03Var, "rxConverter");
        kb.f(a81Var, "gson");
        hy2.b bVar = new hy2.b();
        bVar.c(apiUrl.getInvitationBase() + '/');
        bVar.a(i03Var);
        return gr.b(bVar, a81Var, qb2Var);
    }

    public static pw1 b(da daVar, hy2 hy2Var) {
        return (pw1) rc.a(daVar, hy2Var, "retrofit", pw1.class, "retrofit.create(LoginService::class.java)");
    }
}
