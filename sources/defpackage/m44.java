package defpackage;

import android.accounts.Account;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.auth.zzal;

/* JADX INFO: loaded from: classes2.dex */
public final class m44 extends e54 {
    public final /* synthetic */ t44 a;

    public m44(t44 t44Var) {
        this.a = t44Var;
    }

    @Override // defpackage.e54, com.google.android.gms.auth.account.zzb
    public final void zzb(Account account) {
        this.a.setResult(new h54(account != null ? Status.RESULT_SUCCESS : zzal.a, account));
    }
}
