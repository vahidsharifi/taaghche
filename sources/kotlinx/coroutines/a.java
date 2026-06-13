package kotlinx.coroutines;

import defpackage.c83;
import defpackage.d;
import defpackage.g83;
import defpackage.jk2;
import defpackage.nu;
import defpackage.qa0;
import defpackage.ua0;
import java.lang.Thread;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final List<ua0> a = g83.y(c83.u(d.b()));

    public static final void a(qa0 qa0Var, Throwable th) {
        Throwable runtimeException;
        Iterator<ua0> it = a.iterator();
        while (it.hasNext()) {
            try {
                it.next().handleException(th);
            } catch (Throwable th2) {
                Thread threadCurrentThread = Thread.currentThread();
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = threadCurrentThread.getUncaughtExceptionHandler();
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    nu.a(runtimeException, th);
                }
                uncaughtExceptionHandler.uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        try {
            nu.a(th, new DiagnosticCoroutineContextException(qa0Var));
        } catch (Throwable th3) {
            jk2.k(th3);
        }
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }
}
