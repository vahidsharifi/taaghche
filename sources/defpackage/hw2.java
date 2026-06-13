package defpackage;

import android.os.Process;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final class hw2 implements ThreadFactory {
    public String a = "fonts-androidx";
    public int b = 10;

    public static class a extends Thread {
        public final int a;

        public a(Runnable runnable, String str, int i) {
            super(runnable, str);
            this.a = i;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(this.a);
            super.run();
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new a(runnable, this.a, this.b);
    }
}
