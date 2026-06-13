package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class z01<T> extends o<jq3> implements yg3 {
    public static final /* synthetic */ AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(z01.class, "requested");
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(z01.class, Object.class, "producer");
    public final tz0<T> c;
    private volatile boolean cancellationRequested;
    public final sg3<? super T> d;
    public volatile /* synthetic */ Object producer;
    public volatile /* synthetic */ long requested;

    /* JADX WARN: Multi-variable type inference failed */
    public z01(tz0<? extends T> tz0Var, sg3<? super T> sg3Var, qa0 qa0Var) {
        super(qa0Var, false, true);
        this.c = tz0Var;
        this.d = sg3Var;
        this.requested = 0L;
        this.producer = new w01(this.b, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object e0(defpackage.z01 r4, defpackage.x90 r5) throws java.lang.Throwable {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof defpackage.y01
            if (r0 == 0) goto L16
            r0 = r5
            y01 r0 = (defpackage.y01) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.d = r1
            goto L1b
        L16:
            y01 r0 = new y01
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.b
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.d
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            z01 r4 = r0.a
            defpackage.jk2.r(r5)     // Catch: java.lang.Throwable -> L5d
            goto L4e
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            defpackage.jk2.r(r5)
            r0.a = r4     // Catch: java.lang.Throwable -> L5d
            r0.d = r3     // Catch: java.lang.Throwable -> L5d
            tz0<T> r5 = r4.c     // Catch: java.lang.Throwable -> L5d
            v01 r2 = new v01     // Catch: java.lang.Throwable -> L5d
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r5 = r5.collect(r2, r0)     // Catch: java.lang.Throwable -> L5d
            if (r5 != r1) goto L49
            goto L4b
        L49:
            jq3 r5 = defpackage.jq3.a     // Catch: java.lang.Throwable -> L5d
        L4b:
            if (r5 != r1) goto L4e
            goto L7f
        L4e:
            sg3<? super T> r5 = r4.d     // Catch: java.lang.Throwable -> L54
            r5.onComplete()     // Catch: java.lang.Throwable -> L54
            goto L5a
        L54:
            r5 = move-exception
            qa0 r4 = r4.b
            defpackage.y53.g(r4, r5)
        L5a:
            jq3 r1 = defpackage.jq3.a
            goto L7f
        L5d:
            r5 = move-exception
            boolean r0 = r4.cancellationRequested
            if (r0 == 0) goto L6e
            boolean r0 = r4.isActive()
            if (r0 != 0) goto L6e
            java.util.concurrent.CancellationException r0 = r4.x()
            if (r5 == r0) goto L7d
        L6e:
            sg3<? super T> r0 = r4.d     // Catch: java.lang.Throwable -> L74
            r0.onError(r5)     // Catch: java.lang.Throwable -> L74
            goto L7d
        L74:
            r0 = move-exception
            defpackage.nu.a(r5, r0)
            qa0 r4 = r4.b
            defpackage.y53.g(r4, r5)
        L7d:
            jq3 r1 = defpackage.jq3.a
        L7f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z01.e0(z01, x90):java.lang.Object");
    }

    @Override // defpackage.yg3
    public final void c(long j) {
        long j2;
        long j3;
        x90 x90Var;
        if (j <= 0) {
            return;
        }
        do {
            j2 = this.requested;
            j3 = j2 + j;
            if (j3 <= 0) {
                j3 = Long.MAX_VALUE;
            }
        } while (!e.compareAndSet(this, j2, j3));
        if (j2 <= 0) {
            do {
                x90Var = (x90) f.getAndSet(this, null);
            } while (x90Var == null);
            x90Var.resumeWith(jq3.a);
        }
    }

    @Override // defpackage.yg3
    public final void cancel() throws Throwable {
        this.cancellationRequested = true;
        a(null);
    }
}
