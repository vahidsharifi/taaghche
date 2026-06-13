package defpackage;

import android.os.Handler;
import defpackage.v0;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hy1 implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hy1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                gb3 gb3Var = (gb3) obj;
                if (!mainActivity.c0) {
                    mainActivity.U(null, gb3Var.a, null, null);
                }
                break;
            default:
                v0 v0Var = (v0) this.b;
                v0.c cVar = v0.H;
                v0Var.getClass();
                v0Var.F = true;
                if (v0Var.isAdded()) {
                    new Handler().postDelayed(new p90(v0Var, 3), 100L);
                    v0Var.A = 0;
                }
                break;
        }
        return null;
    }
}
