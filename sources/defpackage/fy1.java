package defpackage;

import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.core.app.TaaghcheBaseApplication;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fy1 implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fy1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                ne3 ne3Var = (ne3) obj;
                int i = MainActivity.s0;
                mainActivity.getClass();
                int i2 = ne3Var.a;
                TaaghcheBaseApplication.b = i2;
                boolean z = ne3Var.c;
                TaaghcheBaseApplication.c = z;
                if (ne3Var.b == 1 && !z) {
                    mainActivity.d.g(i2);
                }
                break;
            case 1:
                ch3 ch3Var = (ch3) this.b;
                int i3 = ch3.q0;
                ch3Var.n3();
                break;
            case 2:
                je jeVar = (je) this.b;
                int i4 = je.r;
                jeVar.k();
                break;
            default:
                dk3 dk3Var = (dk3) this.b;
                int i5 = dk3.s;
                dk3Var.f();
                break;
        }
        return null;
    }
}
