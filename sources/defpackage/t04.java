package defpackage;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.internal.IAccountAccessor;

/* JADX INFO: loaded from: classes.dex */
public final class t04 implements Runnable {
    public final /* synthetic */ ConnectionResult a;
    public final /* synthetic */ u04 b;

    public t04(u04 u04Var, ConnectionResult connectionResult) {
        this.b = u04Var;
        this.a = connectionResult;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Map<com.google.android.gms.common.api.internal.ApiKey<?>, com.google.android.gms.common.api.internal.zabq<?>>, java.util.concurrent.ConcurrentHashMap] */
    @Override // java.lang.Runnable
    public final void run() {
        IAccountAccessor iAccountAccessor;
        u04 u04Var = this.b;
        zabq zabqVar = (zabq) u04Var.f.j.get(u04Var.b);
        if (zabqVar == null) {
            return;
        }
        if (!this.a.isSuccess()) {
            zabqVar.zar(this.a, null);
            return;
        }
        u04 u04Var2 = this.b;
        u04Var2.e = true;
        if (u04Var2.a.requiresSignIn()) {
            u04 u04Var3 = this.b;
            if (!u04Var3.e || (iAccountAccessor = u04Var3.c) == null) {
                return;
            }
            u04Var3.a.getRemoteService(iAccountAccessor, u04Var3.d);
            return;
        }
        try {
            Api.Client client = this.b.a;
            client.getRemoteService(null, client.getScopesForConnectionlessNonSignIn());
        } catch (SecurityException unused) {
            this.b.a.disconnect("Failed to get service from broker.");
            zabqVar.zar(new ConnectionResult(10), null);
        }
    }
}
