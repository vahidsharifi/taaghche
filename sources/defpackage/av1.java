package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public class av1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(av1.class, Object.class, "_next");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(av1.class, Object.class, "_prev");
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(av1.class, Object.class, "_removedRef");
    public volatile /* synthetic */ Object _next = this;
    public volatile /* synthetic */ Object _prev = this;
    private volatile /* synthetic */ Object _removedRef = null;

    public static abstract class a extends ce<av1> {
        public final av1 b;
        public av1 c;

        public a(av1 av1Var) {
            this.b = av1Var;
        }

        @Override // defpackage.ce
        public final void b(av1 av1Var, Object obj) {
            av1 av1Var2 = av1Var;
            boolean z = false;
            boolean z2 = obj == null;
            av1 av1Var3 = z2 ? this.b : this.c;
            if (av1Var3 != null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = av1.a;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(av1Var2, this, av1Var3)) {
                        z = true;
                        break;
                    } else if (atomicReferenceFieldUpdater.get(av1Var2) != this) {
                        break;
                    }
                }
                if (z && z2) {
                    av1 av1Var4 = this.b;
                    av1 av1Var5 = this.c;
                    kb.c(av1Var5);
                    av1Var4.h(av1Var5);
                }
            }
        }
    }

    public final boolean f(av1 av1Var, av1 av1Var2) {
        boolean z;
        b.lazySet(av1Var, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        atomicReferenceFieldUpdater.lazySet(av1Var, av1Var2);
        while (true) {
            if (atomicReferenceFieldUpdater.compareAndSet(this, av1Var2, av1Var)) {
                z = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != av1Var2) {
                z = false;
                break;
            }
        }
        if (!z) {
            return false;
        }
        av1Var.h(av1Var2);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x003e, code lost:
    
        r7 = defpackage.av1.a;
        r4 = ((defpackage.lv2) r4).a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0048, code lost:
    
        if (r7.compareAndSet(r3, r2, r4) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004a, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (r7.get(r3) == r2) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0052, code lost:
    
        if (r5 != false) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.av1 g() {
        /*
            r10 = this;
        L0:
            java.lang.Object r0 = r10._prev
            av1 r0 = (defpackage.av1) r0
            r1 = 0
            r2 = r0
        L6:
            r3 = r1
        L7:
            java.lang.Object r4 = r2._next
            r5 = 0
            r6 = 1
            if (r4 != r10) goto L24
            if (r0 != r2) goto L10
            return r2
        L10:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = defpackage.av1.b
        L12:
            boolean r1 = r7.compareAndSet(r10, r0, r2)
            if (r1 == 0) goto L1a
            r5 = 1
            goto L20
        L1a:
            java.lang.Object r1 = r7.get(r10)
            if (r1 == r0) goto L12
        L20:
            if (r5 != 0) goto L23
            goto L0
        L23:
            return r2
        L24:
            boolean r7 = r10.n()
            if (r7 == 0) goto L2b
            return r1
        L2b:
            if (r4 != 0) goto L2e
            return r2
        L2e:
            boolean r7 = r4 instanceof defpackage.lc2
            if (r7 == 0) goto L38
            lc2 r4 = (defpackage.lc2) r4
            r4.a(r2)
            goto L0
        L38:
            boolean r7 = r4 instanceof defpackage.lv2
            if (r7 == 0) goto L5c
            if (r3 == 0) goto L57
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = defpackage.av1.a
            lv2 r4 = (defpackage.lv2) r4
            av1 r4 = r4.a
        L44:
            boolean r8 = r7.compareAndSet(r3, r2, r4)
            if (r8 == 0) goto L4c
            r5 = 1
            goto L52
        L4c:
            java.lang.Object r8 = r7.get(r3)
            if (r8 == r2) goto L44
        L52:
            if (r5 != 0) goto L55
            goto L0
        L55:
            r2 = r3
            goto L6
        L57:
            java.lang.Object r2 = r2._prev
            av1 r2 = (defpackage.av1) r2
            goto L7
        L5c:
            r3 = r4
            av1 r3 = (defpackage.av1) r3
            r9 = r3
            r3 = r2
            r2 = r9
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av1.g():av1");
    }

    public final void h(av1 av1Var) {
        boolean z;
        do {
            av1 av1Var2 = (av1) av1Var._prev;
            if (i() != av1Var) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(av1Var, av1Var2, this)) {
                    z = true;
                    break;
                } else if (atomicReferenceFieldUpdater.get(av1Var) != av1Var2) {
                    z = false;
                    break;
                }
            }
        } while (!z);
        if (n()) {
            av1Var.g();
        }
    }

    public final Object i() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof lc2)) {
                return obj;
            }
            ((lc2) obj).a(this);
        }
    }

    public final av1 j() {
        av1 av1Var;
        Object objI = i();
        lv2 lv2Var = objI instanceof lv2 ? (lv2) objI : null;
        return (lv2Var == null || (av1Var = lv2Var.a) == null) ? (av1) objI : av1Var;
    }

    public final av1 k() {
        av1 av1VarG = g();
        if (av1VarG == null) {
            Object obj = this._prev;
            while (true) {
                av1VarG = (av1) obj;
                if (!av1VarG.n()) {
                    break;
                }
                obj = av1VarG._prev;
            }
        }
        return av1VarG;
    }

    public final void l() {
        ((lv2) i()).a.m();
    }

    public final void m() {
        av1 av1Var = this;
        while (true) {
            Object objI = av1Var.i();
            if (!(objI instanceof lv2)) {
                av1Var.g();
                return;
            }
            av1Var = ((lv2) objI).a;
        }
    }

    public boolean n() {
        return i() instanceof lv2;
    }

    public boolean o() {
        return p() == null;
    }

    public final av1 p() {
        av1 av1Var;
        boolean z;
        do {
            Object objI = i();
            if (objI instanceof lv2) {
                return ((lv2) objI).a;
            }
            if (objI == this) {
                return (av1) objI;
            }
            av1Var = (av1) objI;
            lv2 lv2Var = (lv2) av1Var._removedRef;
            if (lv2Var == null) {
                lv2Var = new lv2(av1Var);
                c.lazySet(av1Var, lv2Var);
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, objI, lv2Var)) {
                    z = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != objI) {
                    z = false;
                    break;
                }
            }
        } while (!z);
        av1Var.g();
        return null;
    }

    public final int q(av1 av1Var, av1 av1Var2, a aVar) {
        boolean z;
        b.lazySet(av1Var, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        atomicReferenceFieldUpdater.lazySet(av1Var, av1Var2);
        aVar.c = av1Var2;
        while (true) {
            if (atomicReferenceFieldUpdater.compareAndSet(this, av1Var2, aVar)) {
                z = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != av1Var2) {
                z = false;
                break;
            }
        }
        if (z) {
            return aVar.a(this) == null ? 1 : 2;
        }
        return 0;
    }

    public String toString() {
        return new ol2(this) { // from class: av1.b
        } + '@' + je0.s(this);
    }
}
