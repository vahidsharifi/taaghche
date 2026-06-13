package defpackage;

import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
public final class ou extends pu {
    public final Future<?> a;

    public ou(Future<?> future) {
        this.a = future;
    }

    @Override // defpackage.qu
    public final void a(Throwable th) {
        if (th != null) {
            this.a.cancel(false);
        }
    }

    @Override // defpackage.y31
    public final jq3 invoke(Throwable th) {
        if (th != null) {
            this.a.cancel(false);
        }
        return jq3.a;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("CancelFutureOnCancel[");
        sbA.append(this.a);
        sbA.append(']');
        return sbA.toString();
    }
}
