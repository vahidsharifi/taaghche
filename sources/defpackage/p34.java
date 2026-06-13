package defpackage;

import android.os.Process;

/* JADX INFO: loaded from: classes2.dex */
public final class p34 implements Runnable {
    public final Runnable a;

    public p34(Runnable runnable) {
        this.a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(0);
        this.a.run();
    }
}
