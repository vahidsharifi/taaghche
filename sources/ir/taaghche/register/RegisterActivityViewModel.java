package ir.taaghche.register;

import android.app.Application;
import defpackage.g60;
import defpackage.kb;
import defpackage.oi3;
import defpackage.pi;
import defpackage.pk2;
import defpackage.w8;

/* JADX INFO: loaded from: classes3.dex */
public final class RegisterActivityViewModel extends pi {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegisterActivityViewModel(Application application, w8 w8Var, oi3 oi3Var, g60 g60Var, pk2 pk2Var) {
        super(application, w8Var, oi3Var, g60Var, pk2Var);
        kb.f(oi3Var, "repository");
        kb.f(g60Var, "commonServiceProxy");
        kb.f(pk2Var, "prefs");
    }
}
