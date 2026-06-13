package defpackage;

import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInResult;
import com.google.android.gms.auth.api.signin.internal.zba;
import com.google.android.gms.auth.api.signin.internal.zbn;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class s24 extends zba {
    public final /* synthetic */ u24 a;

    public s24(u24 u24Var) {
        this.a = u24Var;
    }

    @Override // com.google.android.gms.auth.api.signin.internal.zba, com.google.android.gms.auth.api.signin.internal.zbr
    public final void zbd(GoogleSignInAccount googleSignInAccount, Status status) {
        if (googleSignInAccount != null) {
            zbn.zbc(this.a.c).zbe(this.a.d, googleSignInAccount);
        }
        this.a.setResult(new GoogleSignInResult(googleSignInAccount, status));
    }
}
