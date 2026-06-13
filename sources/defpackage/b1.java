package defpackage;

import android.os.Bundle;
import defpackage.v0;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class b1 extends m62<xr3> {
    public final /* synthetic */ v0.b c;

    public b1(v0.b bVar) {
        this.c = bVar;
    }

    @Override // defpackage.m62
    public final void e(String str) {
        if (v0.this.isAdded()) {
            v0.P2(v0.this);
            if (ma0.m(str)) {
                m21.e(v0.this, R.string.no_charge_available, null);
            } else {
                v0.this.L2(str, null);
            }
        }
    }

    @Override // defpackage.m62
    public final void f(xr3 xr3Var) {
        xr3 xr3Var2 = xr3Var;
        if (v0.this.isAdded()) {
            if (ma0.m(xr3Var2.paymentUrl)) {
                v0.P2(v0.this);
                m21.e(v0.this, R.string.no_charge_available, null);
                return;
            }
            mw3 mw3Var = new mw3();
            String str = xr3Var2.paymentUrl;
            Bundle bundle = new Bundle();
            bundle.putInt("BUNDLE_KEY_TYPE", 2);
            bundle.putString("URL", str);
            mw3Var.setArguments(bundle);
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            v0Var.h.V(mw3Var);
            v0.P2(v0.this);
        }
    }
}
