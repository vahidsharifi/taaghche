package defpackage;

import com.google.android.gms.common.api.Api;

/* JADX INFO: loaded from: classes.dex */
public final class q04 implements Runnable {
    public final /* synthetic */ r04 a;

    public q04(r04 r04Var) {
        this.a = r04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Api.Client client = this.a.a.b;
        client.disconnect(client.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
