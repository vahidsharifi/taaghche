package defpackage;

import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.core.app.TaaghcheBaseApplication;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class oo implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oo(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                to toVar = (to) this.b;
                boolean z = to.l0;
                toVar.g3();
                break;
            case 1:
                MainActivity mainActivity = (MainActivity) this.b;
                e1 e1Var = mainActivity.W;
                File fileQ0 = mainActivity.q0();
                String str = TaaghcheBaseApplication.a;
                GoogleSignInOptions googleSignInOptions = mainActivity.n0;
                kb.f(e1Var, "accountHandler");
                kb.f(fileQ0, "localProfileFile");
                kb.f(str, "androidID");
                e1Var.h();
                e1Var.i(fileQ0);
                e1Var.m();
                e1Var.d();
                e1Var.k();
                e1Var.j();
                if (googleSignInOptions != null) {
                    e1Var.o(GoogleSignIn.getClient((Context) mainActivity, googleSignInOptions));
                }
                e1Var.f();
                e1Var.b();
                e1Var.p();
                e1Var.c(str);
                e1Var.a();
                e1Var.r();
                break;
            default:
                sm smVar = (sm) this.b;
                smVar.getClass();
                if (((t82) obj).a == smVar.i.getId()) {
                    smVar.a();
                }
                break;
        }
        return null;
    }
}
