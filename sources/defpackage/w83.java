package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public abstract class w83 extends t51<c92> {
    public final Context e;
    public final e51 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w83(Context context, w8 w8Var, g60 g60Var, kx3 kx3Var, e51 e51Var, boolean z) {
        super(w8Var, g60Var, kx3Var, z);
        kb.f(context, "context");
        kb.f(w8Var, "apiProvider");
        kb.f(g60Var, "commonServiceProxy");
        kb.f(kx3Var, "workerManager");
        this.e = context;
        this.f = e51Var;
    }

    @Override // defpackage.t51
    public final void c(s51 s51Var) {
        c92 c92Var = (c92) s51Var;
        x83 sessionInfo = c92Var.getSessionInfo();
        String session = sessionInfo.getSession();
        long timestamp = sessionInfo.getTimestamp();
        if (session != null && this.b.s(session, timestamp)) {
            tk0 tk0VarE = wv2.e(this.e);
            w8 w8Var = this.a;
            String str = tk0VarE.mybookVersion;
            kb.e(str, "mybookVersion");
            String str2 = tk0VarE.mybookVersionName;
            kb.e(str2, "mybookVersionName");
            w8Var.k(str, str2, "android-" + tk0VarE.appName, session);
            e51 e51Var = this.f;
            if (e51Var != null) {
                e51Var.a = c92Var.getAccount().id;
                this.b.d.d(new f51(e51Var));
            }
            this.b.m(c92Var.getAccount());
        }
        f(c92Var);
    }

    public abstract void f(c92 c92Var);
}
