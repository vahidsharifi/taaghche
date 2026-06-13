package defpackage;

import android.view.View;
import defpackage.bh2;
import defpackage.oh2;

/* JADX INFO: loaded from: classes3.dex */
public final class th2 implements bh2.a {
    public final /* synthetic */ oh2 a;

    public th2(oh2 oh2Var) {
        this.a = oh2Var;
    }

    @Override // bh2.a
    public final void a(bh2 bh2Var, View view) {
        kb.f(view, "v");
        bh2Var.dismissAllowingStateLoss();
        oh2 oh2Var = this.a;
        oh2.a aVar = oh2.H;
        if (oh2Var.i3()) {
            this.a.s3();
        }
    }

    @Override // bh2.a
    public final void b(bh2 bh2Var, View view) {
        kb.f(view, "v");
        oh2 oh2Var = this.a;
        oh2.a aVar = oh2.H;
        oh2Var.w3();
        bh2Var.dismissAllowingStateLoss();
        this.a.x3();
        if (this.a.i3()) {
            this.a.s3();
        }
    }
}
