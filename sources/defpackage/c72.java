package defpackage;

import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;
import defpackage.hy2;
import defpackage.nj1;
import defpackage.yv2;
import ir.taaghche.apiprovider.di.ApiUrl;
import ir.taaghche.dataprovider.data.response.CoreUrlResponse;

/* JADX INFO: loaded from: classes3.dex */
public final class c72 implements nj1 {
    public ApiUrl a = new ApiUrl();
    public String b = "";
    public String c = "";
    public String d = "";
    public String e = "";
    public String f = "";

    @Override // defpackage.nj1
    public final nx2 a(nj1.a aVar) {
        wq2 wq2Var = (wq2) aVar;
        yv2 yv2Var = wq2Var.f;
        if (this.a.getHasValue()) {
            yv2Var.getClass();
            yv2.a aVar2 = new yv2.a(yv2Var);
            aVar2.c.a(SettingsJsonConstants.SESSION_KEY, this.b);
            aVar2.c.a("x-app-name", this.c);
            aVar2.c.a("x-app-version", this.d);
            aVar2.c.a("x-app-version-name", this.e);
            return wq2Var.a(aVar2.b());
        }
        qb2 qb2Var = new qb2();
        hy2.b bVar = new hy2.b();
        bVar.c("https://base.taaghche.com/v2/config/");
        bVar.b(new a81(new y71()));
        bVar.e(qb2Var);
        Object objB = bVar.d().b(la0.class);
        kb.e(objB, "retrofit.create(CoreService::class.java)");
        ox2<CoreUrlResponse> ox2VarExecute = ((la0) objB).a().execute();
        kb.e(ox2VarExecute, "service.getCoreUrls().execute()");
        if (ox2VarExecute.b()) {
            String strH = new y71().h(ox2VarExecute.b);
            Object objC = new y71().c(strH, ApiUrl.class);
            kb.e(objC, "Gson().fromJson(json, ApiUrl::class.java)");
            ApiUrl apiUrl = (ApiUrl) objC;
            this.a = apiUrl;
            apiUrl.setHasValue(true);
            strH.getClass();
        }
        yv2Var.getClass();
        yv2.a aVar3 = new yv2.a(yv2Var);
        aVar3.c.a(SettingsJsonConstants.SESSION_KEY, this.b);
        aVar3.c.a("x-app-name", this.c);
        aVar3.c.a("x-app-version", this.d);
        aVar3.c.a("x-app-version-name", this.e);
        return wq2Var.a(aVar3.b());
    }
}
