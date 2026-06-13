package defpackage;

import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.webengage.sdk.android.WebEngage;
import defpackage.yc2;
import io.realm.l;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 implements e1 {
    public final g60 a;
    public final he0 b;
    public final pk2 c;
    public final ps1 d;
    public final kx3 e;

    public f1(g60 g60Var, he0 he0Var, pk2 pk2Var, ps1 ps1Var, kx3 kx3Var) {
        kb.f(g60Var, "commonServiceProxy");
        kb.f(pk2Var, "prefs");
        kb.f(ps1Var, "librarySyncProvider");
        kb.f(kx3Var, "workerManager");
        this.a = g60Var;
        this.b = he0Var;
        this.c = pk2Var;
        this.d = ps1Var;
        this.e = kx3Var;
    }

    @Override // defpackage.e1
    public final void a() {
        pa.c("MyBookApplication::logoutWebengagePush:");
        WebEngage.get().user().logout();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    @Override // defpackage.e1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            r3 = this;
            g60 r0 = r3.a
            g1 r0 = r0.d()
            g60 r1 = r3.a
            java.lang.String r1 = r1.i()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L44
            com.auth0.android.jwt.JWT r1 = new com.auth0.android.jwt.JWT
            g60 r2 = r3.a
            java.lang.String r2 = r2.i()
            r1.<init>(r2)
            pm1 r1 = r1.c
            java.util.Map<java.lang.String, z30> r1 = r1.b
            java.lang.String r2 = "session"
            java.lang.Object r1 = r1.get(r2)
            z30 r1 = (defpackage.z30) r1
            if (r1 == 0) goto L2c
            goto L31
        L2c:
            yi r1 = new yi
            r1.<init>()
        L31:
            java.lang.String r2 = r1.asString()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L44
            java.lang.String r1 = r1.asString()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            goto L46
        L44:
            java.lang.String r1 = ""
        L46:
            java.lang.String r2 = r0.phone
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L5a
            int r2 = r0.id
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r0 = r0.email
            defpackage.pa.h(r2, r0, r1)
            goto L6d
        L5a:
            java.lang.String r2 = r0.email
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L6d
            int r2 = r0.id
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r0 = r0.phone
            defpackage.pa.h(r2, r0, r1)
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f1.b():void");
    }

    @Override // defpackage.e1
    public final void c(String str) {
        pa.g("AndroidId:" + str);
    }

    @Override // defpackage.e1
    public final void d() {
        this.a.r("");
    }

    @Override // defpackage.e1
    public final void e() {
        StringBuilder sbA = p12.a("UserId:");
        sbA.append(this.a.d().id);
        pa.g(sbA.toString());
    }

    @Override // defpackage.e1
    public final void f() {
        z6.b(this.c.a, "PREFS_SUBSCRIPTION_HINT", false);
    }

    @Override // defpackage.e1
    public final void g() {
        tw3.b(String.valueOf(this.a.d().id), this.a.d().email);
    }

    @Override // defpackage.e1
    public final void h() {
        this.a.t(true);
    }

    @Override // defpackage.e1
    public final void i(File file) {
        file.delete();
    }

    @Override // defpackage.e1
    public final void j() {
        z6.b(this.a.a, "OVERLAY_KEY", false);
    }

    @Override // defpackage.e1
    public final void k() {
        ps1 ps1Var = this.d;
        ps1Var.c = false;
        ps1Var.a = false;
    }

    @Override // defpackage.e1
    public final void l(String str) {
        pa.g("AndroidId:" + str);
    }

    @Override // defpackage.e1
    public final void m() {
        this.c.i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.e1
    public final void n() {
        he0 he0Var = this.b;
        synchronized (he0Var) {
            l lVarB = he0Var.a.b();
            try {
                lVarB.beginTransaction();
                vr2 vr2VarM0 = lVarB.m0(jp.class);
                vr2VarM0.x(jp.COL_OWNERSHIP_STATE, 0);
                yc2.a aVar = new yc2.a();
                while (aVar.hasNext()) {
                    ((jp) aVar.next()).delete(he0Var.b);
                }
                vr2 vr2VarM02 = lVarB.m0(Cdo.class);
                vr2VarM02.g(Cdo.COL_IS_CHANGES_COMMITTED, Boolean.TRUE);
                vr2VarM02.m().a();
                lVarB.m0(bx3.class).m().a();
                lVarB.m0(qs1.class).m().a();
                lVarB.g();
            } finally {
                lVarB.close();
            }
        }
    }

    @Override // defpackage.e1
    public final void o(GoogleSignInClient googleSignInClient) {
        if (googleSignInClient != null) {
            googleSignInClient.signOut();
        }
    }

    @Override // defpackage.e1
    public final void p() {
        pa.f(this.a.d().id);
    }

    @Override // defpackage.e1
    public final void q() {
        this.d.b(false);
    }

    @Override // defpackage.e1
    public final void r() {
        this.c.e(0);
    }
}
