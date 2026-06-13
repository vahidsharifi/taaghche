package defpackage;

import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yy1 implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yy1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                mainActivity.d.f();
                break;
            case 1:
                ch3 ch3Var = (ch3) this.b;
                int i2 = ch3.q0;
                ch3Var.n3();
                break;
            default:
                ((a92) this.b).p.c();
                break;
        }
        return null;
    }
}
