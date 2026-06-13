package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class ix3 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(ix3.class, Object.class, "lastScheduledTask");
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(ix3.class, "producerIndex");
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(ix3.class, "consumerIndex");
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(ix3.class, "blockingTasksInBuffer");
    public final AtomicReferenceArray<oj3> a = new AtomicReferenceArray<>(128);
    private volatile /* synthetic */ Object lastScheduledTask = null;
    private volatile /* synthetic */ int producerIndex = 0;
    private volatile /* synthetic */ int consumerIndex = 0;
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    public final oj3 a(oj3 oj3Var, boolean z) {
        if (z) {
            return b(oj3Var);
        }
        oj3 oj3Var2 = (oj3) b.getAndSet(this, oj3Var);
        if (oj3Var2 == null) {
            return null;
        }
        return b(oj3Var2);
    }

    public final oj3 b(oj3 oj3Var) {
        if (oj3Var.b.b() == 1) {
            e.incrementAndGet(this);
        }
        if (this.producerIndex - this.consumerIndex == 127) {
            return oj3Var;
        }
        int i = this.producerIndex & 127;
        while (this.a.get(i) != null) {
            Thread.yield();
        }
        this.a.lazySet(i, oj3Var);
        c.incrementAndGet(this);
        return null;
    }

    public final int c() {
        return this.lastScheduledTask != null ? (this.producerIndex - this.consumerIndex) + 1 : this.producerIndex - this.consumerIndex;
    }

    public final oj3 d() {
        oj3 oj3Var = (oj3) b.getAndSet(this, null);
        return oj3Var == null ? e() : oj3Var;
    }

    public final oj3 e() {
        oj3 andSet;
        while (true) {
            int i = this.consumerIndex;
            if (i - this.producerIndex == 0) {
                return null;
            }
            int i2 = i & 127;
            if (d.compareAndSet(this, i, i + 1) && (andSet = this.a.getAndSet(i2, null)) != null) {
                if (andSet.b.b() == 1) {
                    e.decrementAndGet(this);
                }
                return andSet;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        return g(r9, true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long f(defpackage.ix3 r9) {
        /*
            r8 = this;
            int r0 = r9.consumerIndex
            int r1 = r9.producerIndex
            java.util.concurrent.atomic.AtomicReferenceArray<oj3> r2 = r9.a
        L6:
            r3 = 1
            if (r0 == r1) goto L39
            r4 = r0 & 127(0x7f, float:1.78E-43)
            int r5 = r9.blockingTasksInBuffer
            if (r5 == 0) goto L39
            java.lang.Object r5 = r2.get(r4)
            oj3 r5 = (defpackage.oj3) r5
            if (r5 == 0) goto L36
            pj3 r6 = r5.b
            int r6 = r6.b()
            r7 = 0
            if (r6 != r3) goto L21
            goto L22
        L21:
            r3 = 0
        L22:
            if (r3 == 0) goto L36
            r3 = 0
            boolean r3 = r2.compareAndSet(r4, r5, r3)
            if (r3 == 0) goto L36
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = defpackage.ix3.e
            r0.decrementAndGet(r9)
            r8.a(r5, r7)
            r0 = -1
            return r0
        L36:
            int r0 = r0 + 1
            goto L6
        L39:
            long r0 = r8.g(r9, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix3.f(ix3):long");
    }

    public final long g(ix3 ix3Var, boolean z) {
        oj3 oj3Var;
        boolean z2;
        do {
            oj3Var = (oj3) ix3Var.lastScheduledTask;
            if (oj3Var != null) {
                z2 = true;
                if (z) {
                    if (!(oj3Var.b.b() == 1)) {
                        return -2L;
                    }
                }
                sj3.e.getClass();
                long jNanoTime = System.nanoTime() - oj3Var.a;
                long j = sj3.a;
                if (jNanoTime >= j) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(ix3Var, oj3Var, null)) {
                            break;
                        }
                        if (atomicReferenceFieldUpdater.get(ix3Var) != oj3Var) {
                            z2 = false;
                            break;
                        }
                    }
                } else {
                    return j - jNanoTime;
                }
            } else {
                return -2L;
            }
        } while (!z2);
        a(oj3Var, false);
        return -1L;
    }
}
