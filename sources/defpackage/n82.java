package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: loaded from: classes2.dex */
public final class n82 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ o82 a;

    public n82(o82 o82Var) {
        this.a = o82Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        o82 o82Var = this.a;
        o82Var.getClass();
        l2.c(network);
        if (o82Var.f.compareAndSet(false, true)) {
            o82Var.x(true);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        o82.a(this.a, network);
    }
}
