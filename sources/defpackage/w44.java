package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.auth.zzal;

/* JADX INFO: loaded from: classes2.dex */
public final class w44 extends e54 {
    public final /* synthetic */ b54 a;

    public w44(b54 b54Var) {
        this.a = b54Var;
    }

    @Override // defpackage.e54, com.google.android.gms.auth.account.zzb
    public final void zzc(boolean z) {
        this.a.setResult(new p54(z ? Status.RESULT_SUCCESS : zzal.a));
    }
}
