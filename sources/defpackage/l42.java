package defpackage;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class l42 extends zo1 {
    public final /* synthetic */ MservicesActivity f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l42(MservicesActivity mservicesActivity, Context context) {
        super(context);
        this.f0 = mservicesActivity;
    }

    @Override // defpackage.zo1
    public final void r(View view, int i) {
        MservicesActivity mservicesActivity = this.f0;
        mservicesActivity.getClass();
        if (i != -2) {
            t42 t42VarE = mservicesActivity.z.e();
            if (t42VarE != null) {
                t42VarE.I2(view, i);
                return;
            }
            return;
        }
        boolean z = false;
        try {
            View currentFocus = mservicesActivity.getCurrentFocus();
            if (currentFocus != null) {
                ((InputMethodManager) mservicesActivity.getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        } catch (Exception unused) {
        }
        if (!mservicesActivity.K() && !mservicesActivity.z.a()) {
            z = true;
        }
        mservicesActivity.E = z;
    }
}
