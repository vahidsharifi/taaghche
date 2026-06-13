package defpackage;

import android.content.Context;
import androidx.activity.contextaware.OnContextAvailableListener;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class zb1 implements OnContextAvailableListener {
    public final /* synthetic */ ac1 a;

    public zb1(ac1 ac1Var) {
        this.a = ac1Var;
    }

    @Override // androidx.activity.contextaware.OnContextAvailableListener
    public final void onContextAvailable(Context context) {
        ac1 ac1Var = this.a;
        if (ac1Var.V) {
            return;
        }
        ac1Var.V = true;
        ((iz1) ac1Var.i()).c((MainActivity) ac1Var);
    }
}
