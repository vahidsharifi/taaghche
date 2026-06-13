package defpackage;

import com.google.android.gms.auth.api.signin.internal.zba;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class w24 extends zba {
    public final /* synthetic */ y24 a;

    public w24(y24 y24Var) {
        this.a = y24Var;
    }

    @Override // com.google.android.gms.auth.api.signin.internal.zba, com.google.android.gms.auth.api.signin.internal.zbr
    public final void zbc(Status status) {
        this.a.setResult(status);
    }
}
