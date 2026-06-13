package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class ng0<T> {
    public final CountDownLatch a = new CountDownLatch(1);
    public T b;
    public Collection<na<T>> c;

    public class a implements Runnable {
        public final /* synthetic */ Object a;

        public a(Object obj) {
            this.a = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Iterator<na<T>> it = ng0.this.c.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            ng0.this.c = null;
        }
    }

    public final synchronized void a(T t) {
        while (true) {
            try {
                break;
            } catch (InterruptedException unused) {
            }
        }
        if (!this.a.await(0L, TimeUnit.MILLISECONDS)) {
            this.b = t;
            this.a.countDown();
            if (this.c != null) {
                n81.a(new a(t));
            }
        }
    }
}
