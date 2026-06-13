package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zt0 extends au0 implements hj0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(zt0.class, Object.class, "_queue");
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(zt0.class, Object.class, "_delayed");
    private volatile /* synthetic */ Object _queue = null;
    private volatile /* synthetic */ Object _delayed = null;
    private volatile /* synthetic */ int _isCompleted = 0;

    public final class a extends b {
        public final tu<jq3> c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(long j, tu<? super jq3> tuVar) {
            super(j);
            this.c = tuVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.c.h(zt0.this);
        }

        @Override // zt0.b
        public final String toString() {
            return super.toString() + this.c;
        }
    }

    public static abstract class b implements Runnable, Comparable<b>, ul0, wk3 {
        private volatile Object _heap;
        public long a;
        public int b = -1;

        public b(long j) {
            this.a = j;
        }

        @Override // defpackage.wk3
        public final int a() {
            return this.b;
        }

        @Override // defpackage.wk3
        public final vk3<?> b() {
            Object obj = this._heap;
            if (obj instanceof vk3) {
                return (vk3) obj;
            }
            return null;
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            long j = this.a - bVar.a;
            if (j > 0) {
                return 1;
            }
            return j < 0 ? -1 : 0;
        }

        @Override // defpackage.wk3
        public final void d(int i) {
            this.b = i;
        }

        @Override // defpackage.ul0
        public final synchronized void dispose() {
            Object obj = this._heap;
            di3 di3Var = a8.a;
            if (obj == di3Var) {
                return;
            }
            c cVar = obj instanceof c ? (c) obj : null;
            if (cVar != null) {
                synchronized (cVar) {
                    if (b() != null) {
                        cVar.d(a());
                    }
                }
            }
            this._heap = di3Var;
        }

        @Override // defpackage.wk3
        public final void e(vk3<?> vk3Var) {
            if (!(this._heap != a8.a)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this._heap = vk3Var;
        }

        public final synchronized int f(long j, c cVar, zt0 zt0Var) {
            if (this._heap == a8.a) {
                return 2;
            }
            synchronized (cVar) {
                b bVarB = cVar.b();
                if (zt0Var.X()) {
                    return 1;
                }
                if (bVarB == null) {
                    cVar.b = j;
                } else {
                    long j2 = bVarB.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    if (j - cVar.b > 0) {
                        cVar.b = j;
                    }
                }
                long j3 = this.a;
                long j4 = cVar.b;
                if (j3 - j4 < 0) {
                    this.a = j4;
                }
                cVar.a(this);
                return 0;
            }
        }

        public String toString() {
            StringBuilder sbA = p12.a("Delayed[nanos=");
            sbA.append(this.a);
            sbA.append(']');
            return sbA.toString();
        }
    }

    public static final class c extends vk3<b> {
        public long b;

        public c(long j) {
            this.b = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean X() {
        return this._isCompleted;
    }

    @Override // defpackage.hj0
    public final void b(long j, tu<? super jq3> tuVar) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            a aVar = new a(j2 + jNanoTime, tuVar);
            r0(jNanoTime, aVar);
            l80.f(tuVar, aVar);
        }
    }

    @Override // defpackage.ta0
    public final void dispatch(qa0 qa0Var, Runnable runnable) {
        j0(runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00d1  */
    @Override // defpackage.yt0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long e0() {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt0.e0():long");
    }

    public void j0(Runnable runnable) {
        if (!k0(runnable)) {
            dh0.g.j0(runnable);
            return;
        }
        Thread threadG0 = g0();
        if (Thread.currentThread() != threadG0) {
            LockSupport.unpark(threadG0);
        }
    }

    public final boolean k0(Runnable runnable) {
        while (true) {
            Object obj = this._queue;
            boolean z = false;
            if (X()) {
                return false;
            }
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                        z = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                if (z) {
                    return true;
                }
            } else if (obj instanceof cv1) {
                cv1 cv1Var = (cv1) obj;
                int iA = cv1Var.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = e;
                    cv1 cv1VarE = cv1Var.e();
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, cv1VarE) && atomicReferenceFieldUpdater2.get(this) == obj) {
                    }
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == a8.b) {
                    return false;
                }
                cv1 cv1Var2 = new cv1(8, true);
                cv1Var2.a((Runnable) obj);
                cv1Var2.a(runnable);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = e;
                while (true) {
                    if (atomicReferenceFieldUpdater3.compareAndSet(this, obj, cv1Var2)) {
                        z = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater3.get(this) != obj) {
                        break;
                    }
                }
                if (z) {
                    return true;
                }
            }
        }
    }

    public final boolean l0() {
        ld<ml0<?>> ldVar = this.c;
        if (!(ldVar == null || ldVar.b == ldVar.c)) {
            return false;
        }
        c cVar = (c) this._delayed;
        if (cVar != null && !cVar.c()) {
            return false;
        }
        Object obj = this._queue;
        if (obj == null) {
            return true;
        }
        return obj instanceof cv1 ? ((cv1) obj).d() : obj == a8.b;
    }

    public final void m0() {
        this._queue = null;
        this._delayed = null;
    }

    public final void r0(long j, b bVar) {
        int iF;
        Thread threadG0;
        b bVarB;
        b bVar2 = null;
        if (X()) {
            iF = 1;
        } else {
            c cVar = (c) this._delayed;
            if (cVar == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
                c cVar2 = new c(j);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, cVar2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = this._delayed;
                kb.c(obj);
                cVar = (c) obj;
            }
            iF = bVar.f(j, cVar, this);
        }
        if (iF != 0) {
            if (iF == 1) {
                h0(j, bVar);
                return;
            } else {
                if (iF != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            }
        }
        c cVar3 = (c) this._delayed;
        if (cVar3 != null) {
            synchronized (cVar3) {
                bVarB = cVar3.b();
            }
            bVar2 = bVarB;
        }
        if (!(bVar2 == bVar) || Thread.currentThread() == (threadG0 = g0())) {
            return;
        }
        LockSupport.unpark(threadG0);
    }

    @Override // defpackage.yt0
    public void shutdown() {
        b bVarE;
        uk3 uk3Var = uk3.a;
        uk3.b.set(null);
        this._isCompleted = 1;
        while (true) {
            Object obj = this._queue;
            boolean z = false;
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
                di3 di3Var = a8.b;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, di3Var)) {
                        z = true;
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                if (z) {
                    break;
                }
            } else {
                if (obj instanceof cv1) {
                    ((cv1) obj).b();
                    break;
                }
                if (obj == a8.b) {
                    break;
                }
                cv1 cv1Var = new cv1(8, true);
                cv1Var.a((Runnable) obj);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = e;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, cv1Var)) {
                        z = true;
                        break;
                    } else if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        break;
                    }
                }
                if (z) {
                    break;
                }
            }
        }
        while (e0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            c cVar = (c) this._delayed;
            if (cVar == null || (bVarE = cVar.e()) == null) {
                return;
            } else {
                h0(jNanoTime, bVarE);
            }
        }
    }
}
