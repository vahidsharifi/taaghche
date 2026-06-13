package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class zs1 extends ta0 implements Runnable, hj0 {
    public final ta0 a;
    public final int b;
    public final /* synthetic */ hj0 c;
    public final bv1<Runnable> d;
    public final Object e;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public zs1(ta0 ta0Var, int i) {
        this.a = ta0Var;
        this.b = i;
        hj0 hj0Var = ta0Var instanceof hj0 ? (hj0) ta0Var : null;
        this.c = hj0Var == null ? eh0.a : hj0Var;
        this.d = new bv1<>();
        this.e = new Object();
    }

    public final boolean N() {
        synchronized (this.e) {
            if (this.runningWorkers >= this.b) {
                return false;
            }
            this.runningWorkers++;
            return true;
        }
    }

    @Override // defpackage.hj0
    public final void b(long j, tu<? super jq3> tuVar) {
        this.c.b(j, tuVar);
    }

    @Override // defpackage.ta0
    public final void dispatch(qa0 qa0Var, Runnable runnable) {
        this.d.a(runnable);
        if ((this.runningWorkers >= this.b) || !N()) {
            return;
        }
        this.a.dispatch(this, this);
    }

    @Override // defpackage.ta0
    public final void dispatchYield(qa0 qa0Var, Runnable runnable) {
        this.d.a(runnable);
        if ((this.runningWorkers >= this.b) || !N()) {
            return;
        }
        this.a.dispatchYield(this, this);
    }

    @Override // defpackage.ta0
    public final ta0 limitedParallelism(int i) {
        oa0.c(i);
        return i >= this.b ? this : super.limitedParallelism(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
    
        r1 = r4.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        r4.runningWorkers--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
    
        if (r4.d.c() != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
    
        monitor-exit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
    
        r4.runningWorkers++;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r4 = this;
            r0 = 0
        L1:
            r1 = 0
        L2:
            bv1<java.lang.Runnable> r2 = r4.d
            java.lang.Object r2 = r2.d()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            if (r2 == 0) goto L2a
            r2.run()     // Catch: java.lang.Throwable -> L10
            goto L16
        L10:
            r2 = move-exception
            yp0 r3 = defpackage.yp0.a
            defpackage.y53.g(r3, r2)
        L16:
            int r1 = r1 + 1
            r2 = 16
            if (r1 < r2) goto L2
            ta0 r2 = r4.a
            boolean r2 = r2.isDispatchNeeded(r4)
            if (r2 == 0) goto L2
            ta0 r0 = r4.a
            r0.dispatch(r4, r4)
            return
        L2a:
            java.lang.Object r1 = r4.e
            monitor-enter(r1)
            int r2 = r4.runningWorkers     // Catch: java.lang.Throwable -> L45
            int r2 = r2 + (-1)
            r4.runningWorkers = r2     // Catch: java.lang.Throwable -> L45
            bv1<java.lang.Runnable> r2 = r4.d     // Catch: java.lang.Throwable -> L45
            int r2 = r2.c()     // Catch: java.lang.Throwable -> L45
            if (r2 != 0) goto L3d
            monitor-exit(r1)
            return
        L3d:
            int r2 = r4.runningWorkers     // Catch: java.lang.Throwable -> L45
            int r2 = r2 + 1
            r4.runningWorkers = r2     // Catch: java.lang.Throwable -> L45
            monitor-exit(r1)
            goto L1
        L45:
            r0 = move-exception
            monitor-exit(r1)
            goto L49
        L48:
            throw r0
        L49:
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs1.run():void");
    }
}
