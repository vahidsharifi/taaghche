package defpackage;

import android.location.Location;
import androidx.core.location.LocationManagerCompat;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.fragment.app.strictmode.Violation;
import defpackage.zm;
import ir.taaghche.register.login.LoginViewModel;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qu1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qu1(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        switch (this.a) {
            case 0:
                LocationManagerCompat.l lVar = (LocationManagerCompat.l) this.b;
                Location location = (Location) this.c;
                LocationManagerCompat.k kVar = lVar.a;
                if (kVar != null) {
                    kVar.b.onLocationChanged(location);
                    break;
                }
                break;
            case 1:
                FragmentStrictMode.m15handlePolicyViolation$lambda0((FragmentStrictMode.Policy) this.b, (Violation) this.c);
                break;
            case 2:
                zm.a aVar = (zm.a) this.b;
                b60 b60Var = (b60) this.c;
                zm zmVar = zm.this;
                zmVar.notifyItemRemoved(zmVar.b.indexOf(b60Var));
                zm.this.b.remove(b60Var);
                if (zm.this.b.size() == 0 && (runnable = zm.this.c) != null) {
                    runnable.run();
                    break;
                }
                break;
            case 3:
                LoginViewModel loginViewModel = (LoginViewModel) this.b;
                fh3 fh3Var = (fh3) this.c;
                kb.f(loginViewModel, "this$0");
                kb.f(fh3Var, "$subscriptionInfo");
                loginViewModel.f.o(fh3Var);
                List<em1> list = fh3Var.itemsOnDesk;
                if (list != null && list.size() > 0) {
                    loginViewModel.j.h(fh3Var.itemsOnDesk.get(0).bookId);
                }
                loginViewModel.m.C(fh3Var.itemsOnDesk);
                break;
            case 4:
                wt2 wt2Var = (wt2) this.b;
                String str = (String) this.c;
                kb.f(wt2Var, "this$0");
                kb.f(str, "$url");
                wt2Var.a.a();
                wt2Var.a.c(str);
                break;
            default:
                ((he0) this.b).b.d(new re((jp) this.c));
                break;
        }
    }
}
