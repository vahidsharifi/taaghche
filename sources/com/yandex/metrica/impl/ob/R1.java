package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
public class R1 extends C0866yn implements F2 {

    @NonNull
    private final Executor b;
    private volatile b g;

    @NonNull
    private Ud h;

    @NonNull
    private final L9 i;
    private final BlockingQueue<b> d = new LinkedBlockingQueue();
    private final Object e = new Object();
    private final Object f = new Object();
    private Executor c = new ExecutorC0686rn();

    public static class b {

        @NonNull
        public final T1 a;

        @NonNull
        private final String b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            return this.b.equals(((b) obj).b);
        }

        public int hashCode() {
            return this.b.hashCode();
        }

        private b(@NonNull T1 t1) {
            this.a = t1;
            this.b = t1.a();
        }
    }

    public R1(@NonNull Context context, @NonNull Executor executor, @NonNull L9 l9) {
        this.b = executor;
        this.i = l9;
        this.h = new Ud(context);
    }

    @NonNull
    @VisibleForTesting
    public W1 a(@NonNull T1 t1) {
        return new W1(this.h, new Vd(new Wd(this.i, t1.b()), t1.j()), t1, this, new V1(), "NetworkTaskQueue");
    }

    @Override // com.yandex.metrica.impl.ob.F2
    public void a() {
    }

    public void b(T1 t1) {
        synchronized (this.e) {
            b bVar = new b(t1);
            if (c()) {
                if (!(this.d.contains(bVar) || bVar.equals(this.g)) && bVar.a.u()) {
                    this.d.offer(bVar);
                }
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        T1 t1 = null;
        while (c()) {
            try {
                synchronized (this.f) {
                }
                this.g = this.d.take();
                t1 = this.g.a;
                (t1.z() ? this.b : this.c).execute(a(t1));
                synchronized (this.f) {
                    this.g = null;
                    t1.w();
                    t1.x();
                }
            } catch (InterruptedException unused) {
                synchronized (this.f) {
                    this.g = null;
                    if (t1 != null) {
                        t1.w();
                        t1.x();
                    }
                }
            } catch (Throwable th) {
                synchronized (this.f) {
                    this.g = null;
                    if (t1 != null) {
                        t1.w();
                        t1.x();
                    }
                    throw th;
                }
            }
        }
    }

    @Override // com.yandex.metrica.impl.ob.F2
    public void b() {
        synchronized (this.f) {
            b bVar = this.g;
            if (bVar != null) {
                bVar.a.x();
            }
            ArrayList arrayList = new ArrayList(this.d.size());
            this.d.drainTo(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((b) it.next()).a.x();
            }
        }
    }
}
