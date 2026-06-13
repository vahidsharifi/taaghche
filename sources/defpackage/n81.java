package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public final class n81 {

    @VisibleForTesting
    public static final Handler a = new Handler(Looper.getMainLooper());

    public static void a(Runnable runnable) {
        Thread threadCurrentThread = Thread.currentThread();
        Handler handler = a;
        if (threadCurrentThread == handler.getLooper().getThread()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }
}
