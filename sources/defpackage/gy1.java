package defpackage;

import android.os.Handler;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gy1 implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gy1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                ef3 ef3Var = (ef3) obj;
                int i = MainActivity.s0;
                mainActivity.getClass();
                try {
                    fh3 fh3Var = (fh3) new y71().c(ef3Var.a, fh3.class);
                    if (fh3Var != null) {
                        new Handler().post(new uy1(mainActivity, fh3Var, 0));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            default:
                sm smVar = (sm) this.b;
                smVar.getClass();
                if (((q82) obj).a == smVar.i.getId()) {
                    smVar.a();
                }
                break;
        }
        return null;
    }
}
