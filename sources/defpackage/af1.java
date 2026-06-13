package defpackage;

import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.RejectedExecutionException;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: loaded from: classes3.dex */
public final class af1 {
    public long a = 0;
    public long b;
    public final int c;
    public final qe1 d;
    public final Deque<z81> e;
    public boolean f;
    public final b g;
    public final a h;
    public final c i;
    public final c j;
    public int k;

    public final class a implements dc3 {
        public final fs a = new fs();
        public boolean b;
        public boolean c;

        public a() {
        }

        public final void a(boolean z) throws IOException {
            af1 af1Var;
            long jMin;
            af1 af1Var2;
            synchronized (af1.this) {
                af1.this.j.i();
                while (true) {
                    try {
                        af1Var = af1.this;
                        if (af1Var.b > 0 || this.c || this.b || af1Var.k != 0) {
                            break;
                        } else {
                            af1Var.j();
                        }
                    } finally {
                    }
                }
                af1Var.j.o();
                af1.this.b();
                jMin = Math.min(af1.this.b, this.a.b);
                af1Var2 = af1.this;
                af1Var2.b -= jMin;
            }
            af1Var2.j.i();
            try {
                af1 af1Var3 = af1.this;
                af1Var3.d.V(af1Var3.c, z && jMin == this.a.b, this.a, jMin);
            } finally {
            }
        }

        @Override // defpackage.dc3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            synchronized (af1.this) {
                if (this.b) {
                    return;
                }
                af1 af1Var = af1.this;
                if (!af1Var.h.c) {
                    if (this.a.b > 0) {
                        while (this.a.b > 0) {
                            a(true);
                        }
                    } else {
                        af1Var.d.V(af1Var.c, true, null, 0L);
                    }
                }
                synchronized (af1.this) {
                    this.b = true;
                }
                af1.this.d.flush();
                af1.this.a();
            }
        }

        @Override // defpackage.dc3, java.io.Flushable
        public final void flush() throws IOException {
            synchronized (af1.this) {
                af1.this.b();
            }
            while (this.a.b > 0) {
                a(false);
                af1.this.d.flush();
            }
        }

        @Override // defpackage.dc3
        public final ll3 timeout() {
            return af1.this.j;
        }

        @Override // defpackage.dc3
        public final void write(fs fsVar, long j) throws IOException {
            this.a.write(fsVar, j);
            while (this.a.b >= 16384) {
                a(false);
            }
        }
    }

    public final class b implements hd3 {
        public final fs a = new fs();
        public final fs b = new fs();
        public final long c;
        public boolean d;
        public boolean e;

        public b(long j) {
            this.c = j;
        }

        public final void a(long j) {
            af1.this.d.R(j);
        }

        /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayDeque, java.util.Deque<z81>] */
        @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            long j;
            synchronized (af1.this) {
                this.d = true;
                fs fsVar = this.b;
                j = fsVar.b;
                fsVar.b();
                if (!af1.this.e.isEmpty()) {
                    af1.this.getClass();
                }
                af1.this.notifyAll();
            }
            if (j > 0) {
                a(j);
            }
            af1.this.a();
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x0084  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
        /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayDeque, java.util.Deque<z81>] */
        @Override // defpackage.hd3
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final long f(defpackage.fs r12, long r13) throws okhttp3.internal.http2.StreamResetException {
            /*
                r11 = this;
                r0 = 0
                int r2 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
                if (r2 < 0) goto La5
            L6:
                af1 r2 = defpackage.af1.this
                monitor-enter(r2)
                af1 r3 = defpackage.af1.this     // Catch: java.lang.Throwable -> La2
                af1$c r3 = r3.i     // Catch: java.lang.Throwable -> La2
                r3.i()     // Catch: java.lang.Throwable -> La2
                af1 r3 = defpackage.af1.this     // Catch: java.lang.Throwable -> L99
                int r4 = r3.k     // Catch: java.lang.Throwable -> L99
                if (r4 == 0) goto L17
                goto L18
            L17:
                r4 = 0
            L18:
                boolean r5 = r11.d     // Catch: java.lang.Throwable -> L99
                if (r5 != 0) goto L91
                java.util.Deque<z81> r3 = r3.e     // Catch: java.lang.Throwable -> L99
                boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L99
                if (r3 != 0) goto L29
                af1 r3 = defpackage.af1.this     // Catch: java.lang.Throwable -> L99
                r3.getClass()     // Catch: java.lang.Throwable -> L99
            L29:
                fs r3 = r11.b     // Catch: java.lang.Throwable -> L99
                long r5 = r3.b     // Catch: java.lang.Throwable -> L99
                r7 = -1
                int r9 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r9 <= 0) goto L63
                long r13 = java.lang.Math.min(r13, r5)     // Catch: java.lang.Throwable -> L99
                long r12 = r3.f(r12, r13)     // Catch: java.lang.Throwable -> L99
                af1 r14 = defpackage.af1.this     // Catch: java.lang.Throwable -> L99
                long r5 = r14.a     // Catch: java.lang.Throwable -> L99
                long r5 = r5 + r12
                r14.a = r5     // Catch: java.lang.Throwable -> L99
                if (r4 != 0) goto L78
                qe1 r14 = r14.d     // Catch: java.lang.Throwable -> L99
                se4 r14 = r14.r     // Catch: java.lang.Throwable -> L99
                int r14 = r14.a()     // Catch: java.lang.Throwable -> L99
                int r14 = r14 / 2
                long r9 = (long) r14     // Catch: java.lang.Throwable -> L99
                int r14 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
                if (r14 < 0) goto L78
                af1 r14 = defpackage.af1.this     // Catch: java.lang.Throwable -> L99
                qe1 r3 = r14.d     // Catch: java.lang.Throwable -> L99
                int r5 = r14.c     // Catch: java.lang.Throwable -> L99
                long r9 = r14.a     // Catch: java.lang.Throwable -> L99
                r3.a0(r5, r9)     // Catch: java.lang.Throwable -> L99
                af1 r14 = defpackage.af1.this     // Catch: java.lang.Throwable -> L99
                r14.a = r0     // Catch: java.lang.Throwable -> L99
                goto L78
            L63:
                boolean r3 = r11.e     // Catch: java.lang.Throwable -> L99
                if (r3 != 0) goto L77
                if (r4 != 0) goto L77
                af1 r3 = defpackage.af1.this     // Catch: java.lang.Throwable -> L99
                r3.j()     // Catch: java.lang.Throwable -> L99
                af1 r3 = defpackage.af1.this     // Catch: java.lang.Throwable -> La2
                af1$c r3 = r3.i     // Catch: java.lang.Throwable -> La2
                r3.o()     // Catch: java.lang.Throwable -> La2
                monitor-exit(r2)     // Catch: java.lang.Throwable -> La2
                goto L6
            L77:
                r12 = r7
            L78:
                af1 r14 = defpackage.af1.this     // Catch: java.lang.Throwable -> La2
                af1$c r14 = r14.i     // Catch: java.lang.Throwable -> La2
                r14.o()     // Catch: java.lang.Throwable -> La2
                monitor-exit(r2)     // Catch: java.lang.Throwable -> La2
                int r14 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
                if (r14 == 0) goto L88
                r11.a(r12)
                return r12
            L88:
                if (r4 != 0) goto L8b
                return r7
            L8b:
                okhttp3.internal.http2.StreamResetException r12 = new okhttp3.internal.http2.StreamResetException
                r12.<init>(r4)
                throw r12
            L91:
                java.io.IOException r12 = new java.io.IOException     // Catch: java.lang.Throwable -> L99
                java.lang.String r13 = "stream closed"
                r12.<init>(r13)     // Catch: java.lang.Throwable -> L99
                throw r12     // Catch: java.lang.Throwable -> L99
            L99:
                r12 = move-exception
                af1 r13 = defpackage.af1.this     // Catch: java.lang.Throwable -> La2
                af1$c r13 = r13.i     // Catch: java.lang.Throwable -> La2
                r13.o()     // Catch: java.lang.Throwable -> La2
                throw r12     // Catch: java.lang.Throwable -> La2
            La2:
                r12 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> La2
                throw r12
            La5:
                java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "byteCount < 0: "
                java.lang.String r13 = defpackage.v1.c(r0, r13)
                r12.<init>(r13)
                goto Lb2
            Lb1:
                throw r12
            Lb2:
                goto Lb1
            */
            throw new UnsupportedOperationException("Method not decompiled: af1.b.f(fs, long):long");
        }

        @Override // defpackage.hd3
        public final ll3 timeout() {
            return af1.this.i;
        }
    }

    public class c extends ud {
        public c() {
        }

        @Override // defpackage.ud
        public final IOException m(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // defpackage.ud
        public final void n() {
            af1.this.e(6);
            qe1 qe1Var = af1.this.d;
            synchronized (qe1Var) {
                long j = qe1Var.n;
                long j2 = qe1Var.m;
                if (j < j2) {
                    return;
                }
                qe1Var.m = j2 + 1;
                qe1Var.o = System.nanoTime() + C.NANOS_PER_SECOND;
                try {
                    qe1Var.h.execute(new re1(qe1Var, qe1Var.d));
                } catch (RejectedExecutionException unused) {
                }
            }
        }

        public final void o() throws IOException {
            if (l()) {
                throw m(null);
            }
        }
    }

    public af1(int i, qe1 qe1Var, boolean z, boolean z2, z81 z81Var) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.e = arrayDeque;
        this.i = new c();
        this.j = new c();
        this.k = 0;
        if (qe1Var == null) {
            throw new NullPointerException("connection == null");
        }
        this.c = i;
        this.d = qe1Var;
        this.b = qe1Var.s.a();
        b bVar = new b(qe1Var.r.a());
        this.g = bVar;
        a aVar = new a();
        this.h = aVar;
        bVar.e = z2;
        aVar.c = z;
        if (z81Var != null) {
            arrayDeque.add(z81Var);
        }
        if (g() && z81Var != null) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (!g() && z81Var == null) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            r2 = this;
            monitor-enter(r2)
            af1$b r0 = r2.g     // Catch: java.lang.Throwable -> L2e
            boolean r1 = r0.e     // Catch: java.lang.Throwable -> L2e
            if (r1 != 0) goto L17
            boolean r0 = r0.d     // Catch: java.lang.Throwable -> L2e
            if (r0 == 0) goto L17
            af1$a r0 = r2.h     // Catch: java.lang.Throwable -> L2e
            boolean r1 = r0.c     // Catch: java.lang.Throwable -> L2e
            if (r1 != 0) goto L15
            boolean r0 = r0.b     // Catch: java.lang.Throwable -> L2e
            if (r0 == 0) goto L17
        L15:
            r0 = 1
            goto L18
        L17:
            r0 = 0
        L18:
            boolean r1 = r2.h()     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2e
            if (r0 == 0) goto L24
            r0 = 6
            r2.c(r0)
            goto L2d
        L24:
            if (r1 != 0) goto L2d
            qe1 r0 = r2.d
            int r1 = r2.c
            r0.I(r1)
        L2d:
            return
        L2e:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2e
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af1.a():void");
    }

    public final void b() throws IOException {
        a aVar = this.h;
        if (aVar.b) {
            throw new IOException("stream closed");
        }
        if (aVar.c) {
            throw new IOException("stream finished");
        }
        if (this.k != 0) {
            throw new StreamResetException(this.k);
        }
    }

    public final void c(int i) {
        if (d(i)) {
            qe1 qe1Var = this.d;
            qe1Var.z.y(this.c, i);
        }
    }

    public final boolean d(int i) {
        synchronized (this) {
            if (this.k != 0) {
                return false;
            }
            if (this.g.e && this.h.c) {
                return false;
            }
            this.k = i;
            notifyAll();
            this.d.I(this.c);
            return true;
        }
    }

    public final void e(int i) {
        if (d(i)) {
            this.d.Z(this.c, i);
        }
    }

    public final dc3 f() {
        synchronized (this) {
            if (!this.f && !g()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.h;
    }

    public final boolean g() {
        return this.d.a == ((this.c & 1) == 1);
    }

    public final synchronized boolean h() {
        if (this.k != 0) {
            return false;
        }
        b bVar = this.g;
        if (bVar.e || bVar.d) {
            a aVar = this.h;
            if (aVar.c || aVar.b) {
                if (this.f) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void i() {
        boolean zH;
        synchronized (this) {
            this.g.e = true;
            zH = h();
            notifyAll();
        }
        if (zH) {
            return;
        }
        this.d.I(this.c);
    }

    public final void j() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
