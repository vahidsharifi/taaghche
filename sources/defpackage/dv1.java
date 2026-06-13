package defpackage;

import com.facebook.c;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public final class dv1<T> {
    public T a;
    public CountDownLatch b = new CountDownLatch(1);

    public class a implements Callable<Void> {
        public final /* synthetic */ Callable a;

        public a(Callable callable) {
            this.a = callable;
        }

        @Override // java.util.concurrent.Callable
        public final Void call() {
            try {
                dv1.this.a = (T) this.a.call();
                dv1.this.b.countDown();
                return null;
            } catch (Throwable th) {
                dv1.this.b.countDown();
                throw th;
            }
        }
    }

    public dv1(Callable<T> callable) {
        c.b().execute(new FutureTask(new a(callable)));
    }
}
