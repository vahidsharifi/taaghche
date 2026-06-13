package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class z9 extends q51<ow1> {
    public final /* synthetic */ dk2 k;
    public final /* synthetic */ v9 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9(v9 v9Var, rx2 rx2Var, Context context, dk2 dk2Var) {
        super(rx2Var, context);
        this.l = v9Var;
        this.k = dk2Var;
    }

    @Override // defpackage.q51, defpackage.lb2
    /* JADX INFO: renamed from: c */
    public final void b(ox2<ow1> ox2Var) {
        super.b(ox2Var);
        if (this.b) {
            ow1 ow1Var = ox2Var.b;
            if (this.c) {
                this.l.d.m(ow1Var.account);
            }
        } else {
            this.l.e.d(new wv1(this.f));
        }
        v9.x0(this.l, this, this.k);
    }

    @Override // defpackage.q51, defpackage.lb2
    public final void onError(Throwable th) {
        super.onError(th);
        this.l.e.d(new wv1(this.f));
        this.k.b(this.f);
    }
}
