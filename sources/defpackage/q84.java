package defpackage;

import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.auth.zzbd;
import com.google.android.gms.internal.auth.zzbv;

/* JADX INFO: loaded from: classes2.dex */
public final class q84 extends zzbd {
    public final /* synthetic */ t84 a;

    public q84(t84 t84Var) {
        this.a = t84Var;
    }

    @Override // com.google.android.gms.internal.auth.zzbd, com.google.android.gms.internal.auth.zzbg
    public final void zzc(String str) {
        if (str != null) {
            this.a.setResult(new zzbv(str));
        } else {
            this.a.setResult(new zzbv(new Status(AuthApiStatusCodes.AUTH_APP_CERT_ERROR)));
        }
    }
}
