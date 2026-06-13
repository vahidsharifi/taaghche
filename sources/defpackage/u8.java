package defpackage;

import defpackage.hy2;
import ir.taaghche.apiprovider.di.ApiUrl;

/* JADX INFO: loaded from: classes3.dex */
public final class u8 implements ul2 {
    public static jl2 a(da daVar, hy2 hy2Var) {
        return (jl2) rc.a(daVar, hy2Var, "retrofit", jl2.class, "retrofit.create(ProfileService::class.java)");
    }

    public static hy2 b(l lVar, qb2 qb2Var, i03 i03Var, a81 a81Var, ApiUrl apiUrl) {
        lVar.getClass();
        kb.f(qb2Var, "client");
        kb.f(i03Var, "rxConverter");
        kb.f(a81Var, "gson");
        hy2.b bVar = new hy2.b();
        bVar.c(apiUrl.getReadingTimeBaseUrl() + '/');
        bVar.a(i03Var);
        return gr.b(bVar, a81Var, qb2Var);
    }
}
