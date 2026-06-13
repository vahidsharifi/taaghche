package defpackage;

import com.google.android.gms.auth.api.signin.internal.zba;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class a34 extends zba {
    public final /* synthetic */ c34 a;

    public a34(c34 c34Var) {
        this.a = c34Var;
    }

    @Override // com.google.android.gms.auth.api.signin.internal.zba, com.google.android.gms.auth.api.signin.internal.zbr
    public final void zbb(Status status) {
        this.a.setResult(status);
    }
}
