package defpackage;

import defpackage.if3;
import java.lang.ref.Reference;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class b80 {
    public static final ThreadPoolExecutor g;
    public final int a;
    public final long b;
    public final a c;
    public final Deque<vq2> d;
    public final oz2 e;
    public boolean f;

    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayDeque, java.util.Deque<vq2>] */
        /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayDeque, java.util.Deque<vq2>] */
        @Override // java.lang.Runnable
        public final void run() {
            long j;
            while (true) {
                b80 b80Var = b80.this;
                long jNanoTime = System.nanoTime();
                synchronized (b80Var) {
                    vq2 vq2Var = null;
                    long j2 = Long.MIN_VALUE;
                    int i = 0;
                    int i2 = 0;
                    for (vq2 vq2Var2 : b80Var.d) {
                        if (b80Var.a(vq2Var2, jNanoTime) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j3 = jNanoTime - vq2Var2.o;
                            if (j3 > j2) {
                                vq2Var = vq2Var2;
                                j2 = j3;
                            }
                        }
                    }
                    j = b80Var.b;
                    if (j2 >= j || i > b80Var.a) {
                        b80Var.d.remove(vq2Var);
                        ps3.g(vq2Var.e);
                        j = 0;
                    } else if (i > 0) {
                        j -= j2;
                    } else if (i2 <= 0) {
                        b80Var.f = false;
                        j = -1;
                    }
                }
                if (j == -1) {
                    return;
                }
                if (j > 0) {
                    long j4 = j / 1000000;
                    long j5 = j - (1000000 * j4);
                    synchronized (b80.this) {
                        try {
                            b80.this.wait(j4, (int) j5);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            }
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        byte[] bArr = ps3.a;
        g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new ms3("OkHttp ConnectionPool", true));
    }

    public b80() {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        this.c = new a();
        this.d = new ArrayDeque();
        this.e = new oz2();
        this.a = 5;
        this.b = timeUnit.toNanos(5L);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List, java.util.List<java.lang.ref.Reference<if3>>] */
    public final int a(vq2 vq2Var, long j) {
        ?? r0 = vq2Var.n;
        int i = 0;
        while (i < r0.size()) {
            Reference reference = (Reference) r0.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                StringBuilder sbA = p12.a("A connection to ");
                sbA.append(vq2Var.c.a.a);
                sbA.append(" was leaked. Did you forget to close a response body?");
                kg2.a.n(sbA.toString(), ((if3.a) reference).a);
                r0.remove(i);
                vq2Var.k = true;
                if (r0.isEmpty()) {
                    vq2Var.o = j - this.b;
                    return 0;
                }
            }
        }
        return r0.size();
    }
}
