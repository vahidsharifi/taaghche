package defpackage;

import android.os.Handler;
import defpackage.v0;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class po implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ po(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        int i = 0;
        switch (this.a) {
            case 0:
                to toVar = (to) this.b;
                ht2 ht2Var = (ht2) obj;
                boolean z = to.l0;
                toVar.getClass();
                if (!(toVar instanceof ch3)) {
                    int i2 = ht2Var.a;
                    if (i2 == 3 && to.l0) {
                        toVar.n3();
                        to.l0 = false;
                    } else if (i2 == 4 && to.l0) {
                        toVar.o3();
                        to.l0 = false;
                    } else if (i2 == 5 || i2 == 6 || i2 == 7) {
                        toVar.o3();
                    }
                }
                break;
            case 1:
                MainActivity mainActivity = (MainActivity) this.b;
                t82 t82Var = (t82) obj;
                int i3 = MainActivity.s0;
                mainActivity.getClass();
                if (t82Var.b == 3) {
                    mainActivity.d.g(t82Var.a);
                }
                break;
            case 2:
                v0 v0Var = (v0) this.b;
                v0.c cVar = v0.H;
                v0Var.getClass();
                v0Var.F = true;
                if (v0Var.isAdded()) {
                    new Handler().postDelayed(new u0(v0Var, i), 100L);
                    v0Var.A = 0;
                }
                break;
            default:
                sm smVar = (sm) this.b;
                smVar.getClass();
                if (((go) obj).a == smVar.i.getId()) {
                    smVar.a();
                }
                break;
        }
        return null;
    }
}
