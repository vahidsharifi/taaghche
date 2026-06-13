package defpackage;

import android.content.Intent;
import android.net.Uri;
import ir.mservices.mybook.adapters.a;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mx implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mx(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                a aVar = (a) this.b;
                aVar.getClass();
                if (((gt2) obj).a == 1) {
                    aVar.c();
                    aVar.d();
                }
                break;
            case 1:
                MainActivity mainActivity = (MainActivity) this.b;
                ow0 ow0Var = (ow0) obj;
                int i = MainActivity.s0;
                if (!mainActivity.J() && !ma0.m(ow0Var.a)) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(ow0Var.a));
                    if (!mainActivity.m0(intent)) {
                        mainActivity.u0(ow0Var.a);
                    } else {
                        mainActivity.C0(ow0Var.a, intent);
                    }
                }
                break;
            case 2:
                je jeVar = (je) this.b;
                int i2 = je.r;
                jeVar.k();
                break;
            case 3:
                dk3 dk3Var = (dk3) this.b;
                int i3 = dk3.s;
                dk3Var.f();
                break;
            default:
                as1 as1Var = (as1) this.b;
                if (as1Var.S0.booleanValue()) {
                    as1Var.Q = 1;
                } else {
                    as1Var.Q = 10;
                }
                as1Var.o3();
                break;
        }
        return null;
    }
}
