package defpackage;

import android.util.Log;
import java.lang.Thread;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public final class gq4 extends FutureTask {
    public final /* synthetic */ br4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gq4(br4 br4Var, Runnable runnable, Object obj) {
        super(runnable, obj);
        this.a = br4Var;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.a.a.e;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
        } else if (Log.isLoggable("GAv4", 6)) {
            new StringBuilder(String.valueOf(th).length() + 37);
        }
        super.setException(th);
    }
}
