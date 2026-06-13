package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class y52 implements x52, c63<Object, x52> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(y52.class, Object.class, "_state");
    public volatile /* synthetic */ Object _state;

    public final class a extends b {
        public final tu<jq3> f;
        public final /* synthetic */ y52 g;

        /* JADX INFO: renamed from: y52$a$a, reason: collision with other inner class name */
        public static final class C0202a extends fp1 implements y31<Throwable, jq3> {
            public final /* synthetic */ y52 a;
            public final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0202a(y52 y52Var, a aVar) {
                super(1);
                this.a = y52Var;
                this.b = aVar;
            }

            @Override // defpackage.y31
            public final jq3 invoke(Throwable th) {
                this.a.b(this.b.d);
                return jq3.a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Object obj, tu<? super jq3> tuVar) {
            this.g = obj;
            this.f = tuVar;
        }

        @Override // y52.b
        public final void r() {
            this.f.d();
        }

        @Override // y52.b
        public final boolean s() {
            return b.e.compareAndSet(this, 0, 1) && this.f.j(jq3.a, new C0202a(this.g, this)) != null;
        }

        @Override // defpackage.av1
        public final String toString() {
            StringBuilder sbA = p12.a("LockCont[");
            sbA.append(this.d);
            sbA.append(", ");
            sbA.append(this.f);
            sbA.append("] for ");
            sbA.append(this.g);
            return sbA.toString();
        }
    }

    public abstract class b extends av1 implements ul0 {
        public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(b.class, "isTaken");
        public final Object d = null;
        private volatile /* synthetic */ int isTaken = 0;

        @Override // defpackage.ul0
        public final void dispose() {
            o();
        }

        public abstract void r();

        public abstract boolean s();
    }

    public static final class c extends zu1 {
        public volatile Object owner;

        public c(Object obj) {
            this.owner = obj;
        }

        @Override // defpackage.av1
        public final String toString() {
            StringBuilder sbA = p12.a("LockedQueue[");
            sbA.append(this.owner);
            sbA.append(']');
            return sbA.toString();
        }
    }

    public static final class d extends ce<y52> {
        public final c b;

        public d(c cVar) {
            this.b = cVar;
        }

        @Override // defpackage.ce
        public final void b(y52 y52Var, Object obj) {
            y52 y52Var2 = y52Var;
            Object obj2 = obj == null ? oa0.f : this.b;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = y52.a;
            while (!atomicReferenceFieldUpdater.compareAndSet(y52Var2, this, obj2) && atomicReferenceFieldUpdater.get(y52Var2) == this) {
            }
        }

        @Override // defpackage.ce
        public final Object c(y52 y52Var) {
            c cVar = this.b;
            if (cVar.i() == cVar) {
                return null;
            }
            return oa0.b;
        }
    }

    public y52(boolean z) {
        this._state = z ? oa0.e : oa0.f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003c, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003d, code lost:
    
        if (r0 == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0041, code lost:
    
        return defpackage.jq3.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0042, code lost:
    
        r10 = defpackage.l80.m(defpackage.je0.t(r10));
        r0 = new y52.a(r9, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004f, code lost:
    
        r1 = r9._state;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0053, code lost:
    
        if ((r1 instanceof defpackage.up0) == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0055, code lost:
    
        r6 = (defpackage.up0) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
    
        if (r6.a == defpackage.oa0.d) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005e, code lost:
    
        r7 = defpackage.y52.a;
        r8 = new y52.c(r6.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
    
        if (r7.compareAndSet(r9, r1, r8) == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0072, code lost:
    
        if (r7.get(r9) == r1) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0075, code lost:
    
        r6 = defpackage.oa0.e;
        r7 = defpackage.y52.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007d, code lost:
    
        if (r7.compareAndSet(r9, r1, r6) == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007f, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0085, code lost:
    
        if (r7.get(r9) == r1) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0087, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0088, code lost:
    
        if (r1 == false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x008a, code lost:
    
        r10.B(defpackage.jq3.a, new defpackage.z52(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0097, code lost:
    
        if ((r1 instanceof y52.c) == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0099, code lost:
    
        r6 = (y52.c) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009e, code lost:
    
        if (r6.owner == null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a0, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a2, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a3, code lost:
    
        if (r7 == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ad, code lost:
    
        if (r6.k().f(r0, r6) == false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b1, code lost:
    
        if (r9._state == r1) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b9, code lost:
    
        if (y52.b.e.compareAndSet(r0, 0, 1) != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00bc, code lost:
    
        r0 = new y52.a(r9, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c2, code lost:
    
        r10.i(new defpackage.kv2(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ca, code lost:
    
        r10 = r10.t();
        r0 = defpackage.ya0.COROUTINE_SUSPENDED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d0, code lost:
    
        if (r10 != r0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d3, code lost:
    
        r10 = defpackage.jq3.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d5, code lost:
    
        if (r10 != r0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d7, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00da, code lost:
    
        return defpackage.jq3.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00e4, code lost:
    
        throw new java.lang.IllegalStateException("Already locked by null".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00e7, code lost:
    
        if ((r1 instanceof defpackage.lc2) == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00e9, code lost:
    
        ((defpackage.lc2) r1).a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0108, code lost:
    
        throw new java.lang.IllegalStateException(("Illegal state " + r1).toString());
     */
    @Override // defpackage.x52
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(defpackage.x90 r10) {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y52.a(x90):java.lang.Object");
    }

    @Override // defpackage.x52
    public final void b(Object obj) {
        av1 av1Var;
        while (true) {
            Object obj2 = this._state;
            boolean z = true;
            if (obj2 instanceof up0) {
                if (obj == null) {
                    if (!(((up0) obj2).a != oa0.d)) {
                        throw new IllegalStateException("Mutex is not locked".toString());
                    }
                } else {
                    up0 up0Var = (up0) obj2;
                    if (!(up0Var.a == obj)) {
                        StringBuilder sbA = p12.a("Mutex is locked by ");
                        sbA.append(up0Var.a);
                        sbA.append(" but expected ");
                        sbA.append(obj);
                        throw new IllegalStateException(sbA.toString().toString());
                    }
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
                up0 up0Var2 = oa0.f;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, up0Var2)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    return;
                }
            } else if (obj2 instanceof lc2) {
                ((lc2) obj2).a(this);
            } else {
                if (!(obj2 instanceof c)) {
                    throw new IllegalStateException(("Illegal state " + obj2).toString());
                }
                if (obj != null) {
                    c cVar = (c) obj2;
                    if (!(cVar.owner == obj)) {
                        StringBuilder sbA2 = p12.a("Mutex is locked by ");
                        sbA2.append(cVar.owner);
                        sbA2.append(" but expected ");
                        sbA2.append(obj);
                        throw new IllegalStateException(sbA2.toString().toString());
                    }
                }
                c cVar2 = (c) obj2;
                while (true) {
                    av1Var = (av1) cVar2.i();
                    if (av1Var == cVar2) {
                        av1Var = null;
                        break;
                    } else if (av1Var.o()) {
                        break;
                    } else {
                        av1Var.l();
                    }
                }
                if (av1Var == null) {
                    d dVar = new d(cVar2);
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = a;
                    while (true) {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, dVar)) {
                            break;
                        } else if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                            z = false;
                            break;
                        }
                    }
                    if (z && dVar.a(this) == null) {
                        return;
                    }
                } else {
                    b bVar = (b) av1Var;
                    if (bVar.s()) {
                        Object obj3 = bVar.d;
                        if (obj3 == null) {
                            obj3 = oa0.c;
                        }
                        cVar2.owner = obj3;
                        bVar.r();
                        return;
                    }
                }
            }
        }
    }

    public final String toString() {
        while (true) {
            Object obj = this._state;
            if (obj instanceof up0) {
                StringBuilder sbA = p12.a("Mutex[");
                sbA.append(((up0) obj).a);
                sbA.append(']');
                return sbA.toString();
            }
            if (!(obj instanceof lc2)) {
                if (obj instanceof c) {
                    StringBuilder sbA2 = p12.a("Mutex[");
                    sbA2.append(((c) obj).owner);
                    sbA2.append(']');
                    return sbA2.toString();
                }
                throw new IllegalStateException(("Illegal state " + obj).toString());
            }
            ((lc2) obj).a(this);
        }
    }
}
