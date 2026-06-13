package defpackage;

import android.app.Dialog;
import android.content.Context;
import defpackage.kj3;

/* JADX INFO: loaded from: classes2.dex */
public final class ls2 extends kj3.l {
    public final /* synthetic */ Dialog a;

    public ls2(Dialog dialog) {
        this.a = dialog;
    }

    @Override // kj3.l
    public final void a(kj3 kj3Var) {
        b(kj3Var);
    }

    @Override // kj3.l
    public final void b(kj3 kj3Var) {
        kj3Var.b(false);
        Context context = this.a.getContext();
        kb.e(context, "dialog.context");
        context.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).edit().putBoolean("keyFeatureDiscoveryDisplayed", true).apply();
    }

    @Override // kj3.l
    public final void c(kj3 kj3Var) {
        kj3Var.b(true);
    }
}
