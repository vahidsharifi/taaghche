package defpackage;

import defpackage.dk3;
import defpackage.lp0;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dx implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dx(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gx gxVar = (gx) this.b;
                kb.f(gxVar, "this$0");
                gxVar.j = System.currentTimeMillis();
                gxVar.o.setTargetPosition(0);
                gxVar.d.startSmoothScroll(gxVar.o);
                break;
            case 1:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                mainActivity.onNewIntent(mainActivity.getIntent());
                break;
            case 2:
                lp0 lp0Var = (lp0) this.b;
                lp0.a aVar = lp0Var.q;
                if (aVar != null) {
                    aVar.W(lp0Var.p);
                }
                break;
            default:
                ((dk3.d) this.b).a.k();
                break;
        }
    }
}
