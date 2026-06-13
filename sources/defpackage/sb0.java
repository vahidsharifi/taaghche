package defpackage;

import defpackage.qb0;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class sb0 implements dk2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ qb0.b c;

    public sb0(qb0.b bVar, int i, String str) {
        this.c = bVar;
        this.a = i;
        this.b = str;
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        qb0 qb0Var = qb0.this;
        qb0.B2(qb0Var, qb0Var.getActivity().getResources().getString(R.string.server_error));
        qb0.this.i.buttonWithLoading.a();
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        qb0.C2(qb0.this, this.a, this.b);
        qb0.this.i.buttonWithLoading.a();
    }
}
