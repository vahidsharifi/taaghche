package defpackage;

import defpackage.v0;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.core.MyBookApplication;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bz1 implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bz1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                pa.f(mainActivity.e.d().id);
                pa.g("UserId:" + mainActivity.e.d().id);
                MyBookApplication.o.m();
                break;
            case 1:
                v0 v0Var = (v0) this.b;
                v0.c cVar = v0.H;
                v0Var.getClass();
                if (v0Var.isAdded()) {
                    v0Var.Q2(false);
                }
                break;
            default:
                es1 es1Var = (es1) this.b;
                if (es1Var.P > 0) {
                    es1Var.o3();
                }
                break;
        }
        return null;
    }
}
