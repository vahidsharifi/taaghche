package defpackage;

import com.google.android.gms.auth.api.proxy.ProxyResponse;
import com.google.android.gms.internal.auth.zzbd;

/* JADX INFO: loaded from: classes2.dex */
public final class l84 extends zzbd {
    public final /* synthetic */ p84 a;

    public l84(p84 p84Var) {
        this.a = p84Var;
    }

    @Override // com.google.android.gms.internal.auth.zzbd, com.google.android.gms.internal.auth.zzbg
    public final void zzb(ProxyResponse proxyResponse) {
        this.a.setResult(new x84(proxyResponse));
    }
}
