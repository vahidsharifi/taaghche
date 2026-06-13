package defpackage;

import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: classes3.dex */
public final class vo1 implements hu<Object> {
    public final /* synthetic */ tu a;

    public vo1(tu tuVar) {
        this.a = tuVar;
    }

    @Override // defpackage.hu
    public final void a(cu<Object> cuVar, ox2<Object> ox2Var) {
        kb.g(cuVar, NotificationCompat.CATEGORY_CALL);
        kb.g(ox2Var, "response");
        this.a.resumeWith(ox2Var);
    }

    @Override // defpackage.hu
    public final void b(cu<Object> cuVar, Throwable th) {
        kb.g(cuVar, NotificationCompat.CATEGORY_CALL);
        kb.g(th, "t");
        this.a.resumeWith(jk2.k(th));
    }
}
