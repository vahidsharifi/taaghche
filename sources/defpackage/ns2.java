package defpackage;

import android.app.Dialog;
import defpackage.kj3;

/* JADX INFO: loaded from: classes2.dex */
public final class ns2 extends kj3.l {
    public final /* synthetic */ Dialog a;
    public final /* synthetic */ jj3 b;

    public ns2(Dialog dialog, jj3 jj3Var) {
        this.a = dialog;
        this.b = jj3Var;
    }

    @Override // kj3.l
    public final void a(kj3 kj3Var) {
        b(kj3Var);
    }

    @Override // kj3.l
    public final void b(kj3 kj3Var) {
        kj3Var.b(false);
        Dialog dialog = this.a;
        kj3.h(dialog, this.b, new ls2(dialog));
    }

    @Override // kj3.l
    public final void c(kj3 kj3Var) {
        kj3Var.b(true);
        Dialog dialog = this.a;
        kj3.h(dialog, this.b, new ls2(dialog));
    }
}
