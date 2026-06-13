package defpackage;

import defpackage.sm2;
import defpackage.ze1;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class qe1 implements Closeable {
    public static final ThreadPoolExecutor C;
    public final f A;
    public final Set<Integer> B;
    public final boolean a;
    public final d b;
    public final String d;
    public int e;
    public int f;
    public boolean g;
    public final ScheduledThreadPoolExecutor h;
    public final ThreadPoolExecutor i;
    public final sm2.a j;
    public long q;
    public final se4 s;
    public final Socket y;
    public final bf1 z;
    public final Map<Integer, af1> c = new LinkedHashMap();
    public long k = 0;
    public long l = 0;
    public long m = 0;
    public long n = 0;
    public long o = 0;
    public long p = 0;
    public se4 r = new se4();

    public class a extends h72 {
        public final /* synthetic */ int b;
        public final /* synthetic */ long c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object[] objArr, int i, long j) {
            super("OkHttp Window Update %s stream %d", objArr);
            this.b = i;
            this.c = j;
        }

        @Override // defpackage.h72
        public final void a() {
            try {
                qe1.this.z.windowUpdate(this.b, this.c);
            } catch (IOException unused) {
                qe1.a(qe1.this);
            }
        }
    }

    public static class b {
        public Socket a;
        public String b;
        public js c;
        public is d;
        public d e = d.a;
        public int f;
    }

    public final class c extends h72 {
        public c() {
            super("OkHttp %s ping", qe1.this.d);
        }

        @Override // defpackage.h72
        public final void a() {
            qe1 qe1Var;
            boolean z;
            synchronized (qe1.this) {
                qe1Var = qe1.this;
                long j = qe1Var.l;
                long j2 = qe1Var.k;
                if (j < j2) {
                    z = true;
                } else {
                    qe1Var.k = j2 + 1;
                    z = false;
                }
            }
            if (z) {
                qe1.a(qe1Var);
            } else {
                qe1Var.X(false, 1, 0);
            }
        }
    }

    public static abstract class d {
        public static final a a = new a();

        public class a extends d {
            @Override // qe1.d
            public final void b(af1 af1Var) {
                af1Var.c(5);
            }
        }

        public void a(qe1 qe1Var) {
        }

        public abstract void b(af1 af1Var);
    }

    public final class e extends h72 {
        public final boolean b;
        public final int c;
        public final int d;

        public e(int i, int i2) {
            super("OkHttp %s ping %08x%08x", qe1.this.d, Integer.valueOf(i), Integer.valueOf(i2));
            this.b = true;
            this.c = i;
            this.d = i2;
        }

        @Override // defpackage.h72
        public final void a() {
            qe1.this.X(this.b, this.c, this.d);
        }
    }

    public class f extends h72 implements ze1.b {
        public final ze1 b;

        public f(ze1 ze1Var) {
            super("OkHttp %s", qe1.this.d);
            this.b = ze1Var;
        }

        @Override // defpackage.h72
        public final void a() {
            try {
                try {
                    this.b.g(this);
                    do {
                    } while (this.b.b(false, this));
                    qe1.this.b(1, 6);
                } catch (IOException unused) {
                }
            } catch (IOException unused2) {
                qe1.this.b(2, 2);
            } catch (Throwable th) {
                try {
                    qe1.this.b(3, 3);
                } catch (IOException unused3) {
                }
                ps3.f(this.b);
                throw th;
            }
            ps3.f(this.b);
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        byte[] bArr = ps3.a;
        C = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new ms3("OkHttp Http2Connection", true));
    }

    public qe1(b bVar) {
        se4 se4Var = new se4();
        this.s = se4Var;
        this.B = new LinkedHashSet();
        this.j = sm2.a;
        this.a = true;
        this.b = bVar.e;
        this.f = 3;
        this.r.c(7, 16777216);
        String str = bVar.b;
        this.d = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ms3(ps3.n("OkHttp %s Writer", str), false));
        this.h = scheduledThreadPoolExecutor;
        if (bVar.f != 0) {
            c cVar = new c();
            long j = bVar.f;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(cVar, j, j, TimeUnit.MILLISECONDS);
        }
        this.i = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ms3(ps3.n("OkHttp %s Push Observer", str), true));
        se4Var.c(7, 65535);
        se4Var.c(5, 16384);
        this.q = se4Var.a();
        this.y = bVar.a;
        this.z = new bf1(bVar.d, true);
        this.A = new f(new ze1(bVar.c, true));
    }

    public static void a(qe1 qe1Var) {
        qe1Var.getClass();
        try {
            qe1Var.b(2, 2);
        } catch (IOException unused) {
        }
    }

    public final boolean E(int i) {
        return i != 0 && (i & 1) == 0;
    }

    public final synchronized af1 I(int i) {
        af1 af1VarRemove;
        af1VarRemove = this.c.remove(Integer.valueOf(i));
        notifyAll();
        return af1VarRemove;
    }

    public final void N(int i) {
        synchronized (this.z) {
            synchronized (this) {
                if (this.g) {
                    return;
                }
                this.g = true;
                this.z.g(this.e, i, ps3.a);
            }
        }
    }

    public final synchronized void R(long j) {
        long j2 = this.p + j;
        this.p = j2;
        if (j2 >= this.r.a() / 2) {
            a0(0, this.p);
            this.p = 0L;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r3), r8.z.d);
        r6 = r3;
        r8.q -= r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void V(int r9, boolean r10, defpackage.fs r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 != 0) goto Ld
            bf1 r12 = r8.z
            r12.data(r10, r9, r11, r0)
            return
        Ld:
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 <= 0) goto L65
            monitor-enter(r8)
        L12:
            long r3 = r8.q     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 > 0) goto L30
            java.util.Map<java.lang.Integer, af1> r3 = r8.c     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            boolean r3 = r3.containsKey(r4)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            if (r3 == 0) goto L28
            r8.wait()     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            goto L12
        L28:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            throw r9     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
        L30:
            long r3 = java.lang.Math.min(r12, r3)     // Catch: java.lang.Throwable -> L54
            int r4 = (int) r3     // Catch: java.lang.Throwable -> L54
            bf1 r3 = r8.z     // Catch: java.lang.Throwable -> L54
            int r3 = r3.d     // Catch: java.lang.Throwable -> L54
            int r3 = java.lang.Math.min(r4, r3)     // Catch: java.lang.Throwable -> L54
            long r4 = r8.q     // Catch: java.lang.Throwable -> L54
            long r6 = (long) r3     // Catch: java.lang.Throwable -> L54
            long r4 = r4 - r6
            r8.q = r4     // Catch: java.lang.Throwable -> L54
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L54
            long r12 = r12 - r6
            bf1 r4 = r8.z
            if (r10 == 0) goto L4f
            int r5 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r5 != 0) goto L4f
            r5 = 1
            goto L50
        L4f:
            r5 = 0
        L50:
            r4.data(r5, r9, r11, r3)
            goto Ld
        L54:
            r9 = move-exception
            goto L63
        L56:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L54
            r9.interrupt()     // Catch: java.lang.Throwable -> L54
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L54
            r9.<init>()     // Catch: java.lang.Throwable -> L54
            throw r9     // Catch: java.lang.Throwable -> L54
        L63:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L54
            throw r9
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qe1.V(int, boolean, fs, long):void");
    }

    public final void X(boolean z, int i, int i2) {
        try {
            this.z.ping(z, i, i2);
        } catch (IOException unused) {
            try {
                b(2, 2);
            } catch (IOException unused2) {
            }
        }
    }

    public final void Z(int i, int i2) {
        try {
            this.h.execute(new pe1(this, new Object[]{this.d, Integer.valueOf(i)}, i, i2));
        } catch (RejectedExecutionException unused) {
        }
    }

    public final void a0(int i, long j) {
        try {
            this.h.execute(new a(new Object[]{this.d, Integer.valueOf(i)}, i, j));
        } catch (RejectedExecutionException unused) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, af1>] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, af1>] */
    public final void b(int i, int i2) {
        af1[] af1VarArr = null;
        try {
            N(i);
            e = null;
        } catch (IOException e2) {
            e = e2;
        }
        synchronized (this) {
            if (!this.c.isEmpty()) {
                af1VarArr = (af1[]) this.c.values().toArray(new af1[this.c.size()]);
                this.c.clear();
            }
        }
        if (af1VarArr != null) {
            for (af1 af1Var : af1VarArr) {
                try {
                    af1Var.c(i2);
                } catch (IOException e3) {
                    if (e != null) {
                        e = e3;
                    }
                }
            }
        }
        try {
            this.z.close();
        } catch (IOException e4) {
            if (e == null) {
                e = e4;
            }
        }
        try {
            this.y.close();
        } catch (IOException e5) {
            e = e5;
        }
        this.h.shutdown();
        this.i.shutdown();
        if (e != null) {
            throw e;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b(1, 6);
    }

    public final void flush() {
        this.z.flush();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, af1>] */
    public final synchronized af1 g(int i) {
        return (af1) this.c.get(Integer.valueOf(i));
    }

    public final synchronized int x() {
        se4 se4Var;
        se4Var = this.s;
        return (se4Var.a & 16) != 0 ? ((int[]) se4Var.b)[4] : Integer.MAX_VALUE;
    }

    public final synchronized void y(h72 h72Var) {
        if (!this.g) {
            this.i.execute(h72Var);
        }
    }
}
