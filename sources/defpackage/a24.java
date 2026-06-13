package defpackage;

import android.app.Dialog;
import com.google.android.gms.common.api.internal.zabw;

/* JADX INFO: loaded from: classes.dex */
public final class a24 extends zabw {
    public final /* synthetic */ Dialog a;
    public final /* synthetic */ b24 b;

    public a24(b24 b24Var, Dialog dialog) {
        this.b = b24Var;
        this.a = dialog;
    }

    @Override // com.google.android.gms.common.api.internal.zabw
    public final void zaa() {
        this.b.b.e();
        if (this.a.isShowing()) {
            this.a.dismiss();
        }
    }
}
