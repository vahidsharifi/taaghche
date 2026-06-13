package defpackage;

import androidx.lifecycle.Observer;
import defpackage.xh2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gp2 implements Observer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gp2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                jp2 jp2Var = (jp2) this.b;
                kb.f(jp2Var, "this$0");
                jp2Var.m();
                break;
            default:
                xh2 xh2Var = (xh2) this.b;
                sj2 sj2Var = (sj2) obj;
                xh2.a aVar = xh2.D;
                kb.f(xh2Var, "this$0");
                kb.e(sj2Var, "state");
                xh2Var.y2(sj2Var);
                break;
        }
    }
}
