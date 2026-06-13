package defpackage;

import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ky1 implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ky1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                fb3 fb3Var = (fb3) obj;
                int i = MainActivity.s0;
                mainActivity.getClass();
                jp jpVar = fb3Var.a;
                boolean z = fb3Var.b;
                if (!z) {
                    boolean z2 = wv2.l() && jpVar.hasOwner();
                    if (z2 && !jpVar.hasAudioFileOnLocal()) {
                        if (!wv2.m()) {
                            d.c(mainActivity, R.string.network_error, null, null, null);
                        } else {
                            mainActivity.v0(jpVar, false);
                        }
                    } else if (z2 || !jpVar.hasPreviewOnServer()) {
                        mainActivity.G0(jpVar);
                    } else if (!wv2.m()) {
                        d.c(mainActivity, R.string.network_error, null, null, null);
                    } else {
                        mainActivity.v0(jpVar, true);
                    }
                } else if (mainActivity.G != null) {
                    boolean z3 = wv2.l() && jpVar.hasOwner();
                    if (z3 && !jpVar.hasAudioFileOnLocal()) {
                        if (!wv2.m()) {
                            d.c(mainActivity, R.string.network_error, null, null, null);
                        } else {
                            mainActivity.v0(jpVar, false);
                        }
                    } else if (z3 || !jpVar.hasPreviewOnServer() || z) {
                        mainActivity.G0(jpVar);
                    } else if (!wv2.m()) {
                        d.c(mainActivity, R.string.network_error, null, null, null);
                    } else {
                        mainActivity.v0(jpVar, true);
                    }
                }
                break;
            default:
                w00 w00Var = (w00) this.b;
                cg2 cg2Var = (cg2) obj;
                int i2 = w00.a0;
                if (w00Var.isAdded() && cg2Var.a == 1115) {
                    w00Var.X2(cg2Var.b == 0);
                }
                break;
        }
        return null;
    }
}
