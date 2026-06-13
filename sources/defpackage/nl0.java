package defpackage;

import defpackage.uq2;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes3.dex */
public final class nl0 {
    public ThreadPoolExecutor a;
    public final Deque<uq2.b> b = new ArrayDeque();
    public final Deque<uq2.b> c = new ArrayDeque();
    public final Deque<uq2> d = new ArrayDeque();

    public final void a(uq2.b bVar) {
        b(this.c, bVar);
    }

    public final <T> void b(Deque<T> deque, T t) {
        synchronized (this) {
            if (!deque.remove(t)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        c();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayDeque, java.util.Deque<uq2$b>] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayDeque, java.util.Deque<uq2$b>] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayDeque, java.util.Deque<uq2>] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayDeque, java.util.Deque<uq2$b>] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayDeque, java.util.Deque<uq2$b>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c() {
        /*
            r15 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            monitor-enter(r15)
            java.util.Deque<uq2$b> r1 = r15.b     // Catch: java.lang.Throwable -> Lbf
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lbf
        Lc:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> Lbf
            if (r2 == 0) goto L37
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> Lbf
            uq2$b r2 = (uq2.b) r2     // Catch: java.lang.Throwable -> Lbf
            java.util.Deque<uq2$b> r3 = r15.c     // Catch: java.lang.Throwable -> Lbf
            int r3 = r3.size()     // Catch: java.lang.Throwable -> Lbf
            r4 = 64
            if (r3 < r4) goto L23
            goto L37
        L23:
            int r3 = r15.d(r2)     // Catch: java.lang.Throwable -> Lbf
            r4 = 5
            if (r3 < r4) goto L2b
            goto Lc
        L2b:
            r1.remove()     // Catch: java.lang.Throwable -> Lbf
            r0.add(r2)     // Catch: java.lang.Throwable -> Lbf
            java.util.Deque<uq2$b> r3 = r15.c     // Catch: java.lang.Throwable -> Lbf
            r3.add(r2)     // Catch: java.lang.Throwable -> Lbf
            goto Lc
        L37:
            monitor-enter(r15)     // Catch: java.lang.Throwable -> Lbf
            java.util.Deque<uq2$b> r1 = r15.c     // Catch: java.lang.Throwable -> Lbc
            int r1 = r1.size()     // Catch: java.lang.Throwable -> Lbc
            java.util.Deque<uq2> r2 = r15.d     // Catch: java.lang.Throwable -> Lbc
            int r2 = r2.size()     // Catch: java.lang.Throwable -> Lbc
            int r1 = r1 + r2
            monitor-exit(r15)     // Catch: java.lang.Throwable -> Lbf
            r2 = 0
            if (r1 <= 0) goto L4b
            r1 = 1
            goto L4c
        L4b:
            r1 = 0
        L4c:
            monitor-exit(r15)     // Catch: java.lang.Throwable -> Lbf
            int r3 = r0.size()
            r4 = 0
        L52:
            if (r4 >= r3) goto Lbb
            java.lang.Object r5 = r0.get(r4)
            uq2$b r5 = (uq2.b) r5
            monitor-enter(r15)
            java.util.concurrent.ThreadPoolExecutor r6 = r15.a     // Catch: java.lang.Throwable -> Lb8
            if (r6 != 0) goto L7d
            java.util.concurrent.ThreadPoolExecutor r6 = new java.util.concurrent.ThreadPoolExecutor     // Catch: java.lang.Throwable -> Lb8
            r8 = 0
            r9 = 2147483647(0x7fffffff, float:NaN)
            r10 = 60
            java.util.concurrent.TimeUnit r12 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> Lb8
            java.util.concurrent.SynchronousQueue r13 = new java.util.concurrent.SynchronousQueue     // Catch: java.lang.Throwable -> Lb8
            r13.<init>()     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r7 = "OkHttp Dispatcher"
            byte[] r14 = defpackage.ps3.a     // Catch: java.lang.Throwable -> Lb8
            ms3 r14 = new ms3     // Catch: java.lang.Throwable -> Lb8
            r14.<init>(r7, r2)     // Catch: java.lang.Throwable -> Lb8
            r7 = r6
            r7.<init>(r8, r9, r10, r12, r13, r14)     // Catch: java.lang.Throwable -> Lb8
            r15.a = r6     // Catch: java.lang.Throwable -> Lb8
        L7d:
            java.util.concurrent.ThreadPoolExecutor r6 = r15.a     // Catch: java.lang.Throwable -> Lb8
            monitor-exit(r15)
            r5.getClass()
            r6.execute(r5)     // Catch: java.lang.Throwable -> L87 java.util.concurrent.RejectedExecutionException -> L89
            goto Lab
        L87:
            r0 = move-exception
            goto Lae
        L89:
            r6 = move-exception
            java.io.InterruptedIOException r7 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L87
            java.lang.String r8 = "executor rejected"
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L87
            r7.initCause(r6)     // Catch: java.lang.Throwable -> L87
            uq2 r6 = defpackage.uq2.this     // Catch: java.lang.Throwable -> L87
            wt0 r6 = r6.d     // Catch: java.lang.Throwable -> L87
            r6.getClass()     // Catch: java.lang.Throwable -> L87
            iu r6 = r5.b     // Catch: java.lang.Throwable -> L87
            uq2 r8 = defpackage.uq2.this     // Catch: java.lang.Throwable -> L87
            r6.onFailure(r8, r7)     // Catch: java.lang.Throwable -> L87
            uq2 r6 = defpackage.uq2.this
            qb2 r6 = r6.a
            nl0 r6 = r6.a
            r6.a(r5)
        Lab:
            int r4 = r4 + 1
            goto L52
        Lae:
            uq2 r1 = defpackage.uq2.this
            qb2 r1 = r1.a
            nl0 r1 = r1.a
            r1.a(r5)
            throw r0
        Lb8:
            r0 = move-exception
            monitor-exit(r15)
            throw r0
        Lbb:
            return r1
        Lbc:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> Lbf
            throw r0     // Catch: java.lang.Throwable -> Lbf
        Lbf:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> Lbf
            goto Lc3
        Lc2:
            throw r0
        Lc3:
            goto Lc2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nl0.c():boolean");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayDeque, java.util.Deque<uq2$b>] */
    public final int d(uq2.b bVar) {
        Iterator it = this.c.iterator();
        int i = 0;
        while (it.hasNext()) {
            uq2 uq2Var = uq2.this;
            if (!uq2Var.f && uq2Var.e.a.d.equals(uq2.this.e.a.d)) {
                i++;
            }
        }
        return i;
    }
}
