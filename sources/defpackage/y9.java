package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class y9 extends q51<yk0> {
    public final /* synthetic */ b72 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y9(rx2 rx2Var, Context context, b72 b72Var) {
        super(rx2Var, context);
        this.k = b72Var;
        this.h = false;
        this.i = false;
    }

    @Override // defpackage.q51, defpackage.lb2
    /* JADX INFO: renamed from: c */
    public final void b(ox2<yk0> ox2Var) {
        super.b(ox2Var);
        yk0 yk0Var = ox2Var.b;
        if (!this.b && !this.d) {
            this.k.a(this.f);
            return;
        }
        yk0Var.setMessage(this.f);
        yk0Var.setShowDialog(Boolean.valueOf(this.d));
        this.k.b(yk0Var);
    }

    @Override // defpackage.q51, defpackage.lb2
    public final void onError(Throwable th) {
        super.onError(th);
        this.k.a(this.f);
    }
}
