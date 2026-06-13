package defpackage;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class cs4 extends Thread {
    public cs4(Runnable runnable, String str) {
        super(runnable, str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        super.run();
    }
}
