package ir.taaghche.register.bottomSheet;

import android.app.Application;
import defpackage.ew1;
import defpackage.g60;
import defpackage.kb;
import defpackage.qa3;
import defpackage.s72;

/* JADX INFO: loaded from: classes3.dex */
public final class BottomSheetViewModel extends qa3 {
    public final g60 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetViewModel(Application application, g60 g60Var) {
        super(application);
        kb.f(g60Var, "commonServiceProxy");
        this.f = g60Var;
    }

    public final void e() {
        d(s72.a.a);
    }

    public final void f(boolean z, boolean z2) {
        d(new s72.b(new ew1(z2, z)));
    }
}
