package defpackage;

import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class az1 implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ az1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                mainActivity.getClass();
                int i2 = ((bf3) obj).a;
                if (i2 != 0) {
                    mainActivity.d.c(i2);
                } else {
                    mainActivity.d.e(true);
                }
                break;
            case 1:
                je jeVar = (je) this.b;
                jeVar.u(jeVar.j);
                break;
            case 2:
                ((sm) this.b).a();
                break;
            default:
                dk3 dk3Var = (dk3) this.b;
                int i3 = dk3.s;
                dk3Var.f();
                break;
        }
        return null;
    }
}
