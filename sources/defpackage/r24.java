package defpackage;

import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p000authapi.zbd;
import com.google.android.gms.internal.p000authapi.zbe;

/* JADX INFO: loaded from: classes2.dex */
public final class r24 extends zbd {
    public final /* synthetic */ t24 a;

    public r24(t24 t24Var) {
        this.a = t24Var;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbd, com.google.android.gms.internal.p000authapi.zbs
    public final void zbb(Status status, Credential credential) {
        this.a.setResult(new zbe(status, credential));
    }

    @Override // com.google.android.gms.internal.p000authapi.zbd, com.google.android.gms.internal.p000authapi.zbs
    public final void zbc(Status status) {
        this.a.setResult(new zbe(status, null));
    }
}
