package defpackage;

import android.content.Context;
import defpackage.on2;
import io.realm.l;
import ir.mservices.presentation.SwitchButton;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ln2 implements on2.d.b, SwitchButton.c, l.a.InterfaceC0144a {
    public final /* synthetic */ Object a;

    public /* synthetic */ ln2(Object obj) {
        this.a = obj;
    }

    @Override // ir.mservices.presentation.SwitchButton.c
    public final void a(boolean z) {
        yp2 yp2Var = (yp2) this.a;
        kb.f(yp2Var, "this$0");
        if (!z) {
            yp2Var.a(false);
            return;
        }
        Context context = yp2Var.a.getContext();
        kb.e(context, "parentLayout.context");
        if (!context.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).getBoolean("keyFirstReminderSet", false)) {
            yp2Var.c();
            return;
        }
        yp2Var.a(true);
        uu2 uu2VarA = yp2Var.b.a();
        if (uu2VarA != null) {
            yp2Var.g(uu2VarA);
        }
    }

    @Override // io.realm.l.a.InterfaceC0144a
    public final void onError(Throwable th) {
        l lVar = (l) this.a;
        int i = he0.f;
        pa.d(th);
        lVar.close();
    }
}
