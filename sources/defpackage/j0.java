package defpackage;

import defpackage.av1;
import defpackage.b00;
import defpackage.w63;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.UndeliveredElementException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j0<E> implements w63<E> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(j0.class, Object.class, "onCloseHandler");
    public final y31<E, jq3> a;
    public final zu1 b = new zu1();
    private volatile /* synthetic */ Object onCloseHandler = null;

    public static final class a<E> extends s63 {
        public final E d;

        public a(E e) {
            this.d = e;
        }

        @Override // defpackage.s63
        public final void r() {
        }

        @Override // defpackage.s63
        public final Object s() {
            return this.d;
        }

        @Override // defpackage.s63
        public final void t(n40<?> n40Var) {
        }

        @Override // defpackage.av1
        public final String toString() {
            StringBuilder sbA = p12.a("SendBuffered@");
            sbA.append(je0.s(this));
            sbA.append('(');
            sbA.append(this.d);
            sbA.append(')');
            return sbA.toString();
        }

        @Override // defpackage.s63
        public final di3 u() {
            return vs3.a;
        }
    }

    public static final class b extends av1.a {
        public final /* synthetic */ j0 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(av1 av1Var, j0 j0Var) {
            super(av1Var);
            this.d = j0Var;
        }

        @Override // defpackage.ce
        public final Object c(av1 av1Var) {
            if (this.d.i()) {
                return null;
            }
            return b50.c;
        }
    }

    public static final class c implements c63<E, w63<? super E>> {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j0(y31<? super E, jq3> y31Var) {
        this.a = y31Var;
    }

    public static final void b(j0 j0Var, x90 x90Var, Object obj, n40 n40Var) {
        UndeliveredElementException undeliveredElementExceptionA;
        j0Var.g(n40Var);
        Throwable thX = n40Var.x();
        y31<E, jq3> y31Var = j0Var.a;
        if (y31Var == null || (undeliveredElementExceptionA = b50.a(y31Var, obj, null)) == null) {
            ((uu) x90Var).resumeWith(jk2.k(thX));
        } else {
            nu.a(undeliveredElementExceptionA, thX);
            ((uu) x90Var).resumeWith(jk2.k(undeliveredElementExceptionA));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
    
        return defpackage.l.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0039, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(defpackage.s63 r5) {
        /*
            r4 = this;
            boolean r0 = r4.h()
            if (r0 == 0) goto L18
            zu1 r0 = r4.b
        L8:
            av1 r1 = r0.k()
            boolean r2 = r1 instanceof defpackage.ds2
            if (r2 == 0) goto L11
            return r1
        L11:
            boolean r1 = r1.f(r5, r0)
            if (r1 == 0) goto L8
            goto L39
        L18:
            zu1 r0 = r4.b
            j0$b r1 = new j0$b
            r1.<init>(r5, r4)
        L1f:
            av1 r2 = r0.k()
            boolean r3 = r2 instanceof defpackage.ds2
            if (r3 == 0) goto L28
            return r2
        L28:
            int r2 = r2.q(r5, r0, r1)
            r3 = 1
            if (r2 == r3) goto L34
            r3 = 2
            if (r2 == r3) goto L33
            goto L1f
        L33:
            r3 = 0
        L34:
            if (r3 != 0) goto L39
            di3 r5 = defpackage.l.e
            return r5
        L39:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j0.c(s63):java.lang.Object");
    }

    @Override // defpackage.w63
    public final boolean close(Throwable th) {
        boolean z;
        boolean z2;
        Object obj;
        di3 di3Var;
        n40<?> n40Var = new n40<>(th);
        av1 av1Var = this.b;
        while (true) {
            av1 av1VarK = av1Var.k();
            z = false;
            if (!(!(av1VarK instanceof n40))) {
                z2 = false;
                break;
            }
            if (av1VarK.f(n40Var, av1Var)) {
                z2 = true;
                break;
            }
        }
        if (!z2) {
            n40Var = (n40) this.b.k();
        }
        g(n40Var);
        if (z2 && (obj = this.onCloseHandler) != null && obj != (di3Var = l.f)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, di3Var)) {
                    z = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            if (z) {
                qp3.b(obj, 1);
                ((y31) obj).invoke(th);
            }
        }
        return z2;
    }

    public String d() {
        return "";
    }

    public final n40<?> f() {
        av1 av1VarK = this.b.k();
        n40<?> n40Var = av1VarK instanceof n40 ? (n40) av1VarK : null;
        if (n40Var == null) {
            return null;
        }
        g(n40Var);
        return n40Var;
    }

    public final void g(n40<?> n40Var) {
        Object objX = null;
        while (true) {
            av1 av1VarK = n40Var.k();
            bs2 bs2Var = av1VarK instanceof bs2 ? (bs2) av1VarK : null;
            if (bs2Var == null) {
                break;
            } else if (bs2Var.o()) {
                objX = je0.x(objX, bs2Var);
            } else {
                bs2Var.l();
            }
        }
        if (objX == null) {
            return;
        }
        if (!(objX instanceof ArrayList)) {
            ((bs2) objX).s(n40Var);
            return;
        }
        ArrayList arrayList = (ArrayList) objX;
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            } else {
                ((bs2) arrayList.get(size)).s(n40Var);
            }
        }
    }

    @Override // defpackage.w63
    public final c63<E, w63<E>> getOnSend() {
        return new c();
    }

    public abstract boolean h();

    public abstract boolean i();

    @Override // defpackage.w63
    public final void invokeOnClose(y31<? super Throwable, jq3> y31Var) {
        boolean z;
        boolean z2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
        while (true) {
            z = true;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, y31Var)) {
                z2 = true;
                break;
            } else if (atomicReferenceFieldUpdater.get(this) != null) {
                z2 = false;
                break;
            }
        }
        if (!z2) {
            Object obj = this.onCloseHandler;
            if (obj != l.f) {
                throw new IllegalStateException(z6.a("Another handler was already registered: ", obj));
            }
            throw new IllegalStateException("Another handler was already registered and successfully invoked");
        }
        n40<?> n40VarF = f();
        if (n40VarF != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = c;
            di3 di3Var = l.f;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, y31Var, di3Var)) {
                    break;
                } else if (atomicReferenceFieldUpdater2.get(this) != y31Var) {
                    z = false;
                    break;
                }
            }
            if (z) {
                y31Var.invoke(n40VarF.d);
            }
        }
    }

    @Override // defpackage.w63
    public final boolean isClosedForSend() {
        return f() != null;
    }

    public Object j(E e) {
        ds2<E> ds2VarK;
        do {
            ds2VarK = k();
            if (ds2VarK == null) {
                return l.c;
            }
        } while (ds2VarK.a(e) == null);
        ds2VarK.e(e);
        return ds2VarK.b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [av1] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.ds2<E> k() {
        /*
            r4 = this;
            zu1 r0 = r4.b
        L2:
            java.lang.Object r1 = r0.i()
            av1 r1 = (defpackage.av1) r1
            r2 = 0
            if (r1 != r0) goto Ld
        Lb:
            r1 = r2
            goto L26
        Ld:
            boolean r3 = r1 instanceof defpackage.ds2
            if (r3 != 0) goto L12
            goto Lb
        L12:
            r2 = r1
            ds2 r2 = (defpackage.ds2) r2
            boolean r2 = r2 instanceof defpackage.n40
            if (r2 == 0) goto L20
            boolean r2 = r1.n()
            if (r2 != 0) goto L20
            goto L26
        L20:
            av1 r2 = r1.p()
            if (r2 != 0) goto L29
        L26:
            ds2 r1 = (defpackage.ds2) r1
            return r1
        L29:
            r2.m()
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j0.k():ds2");
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
    
        r1 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.s63 l() {
        /*
            r4 = this;
            zu1 r0 = r4.b
        L2:
            java.lang.Object r1 = r0.i()
            av1 r1 = (defpackage.av1) r1
            r2 = 0
            if (r1 != r0) goto Ld
        Lb:
            r1 = r2
            goto L26
        Ld:
            boolean r3 = r1 instanceof defpackage.s63
            if (r3 != 0) goto L12
            goto Lb
        L12:
            r2 = r1
            s63 r2 = (defpackage.s63) r2
            boolean r2 = r2 instanceof defpackage.n40
            if (r2 == 0) goto L20
            boolean r2 = r1.n()
            if (r2 != 0) goto L20
            goto L26
        L20:
            av1 r2 = r1.p()
            if (r2 != 0) goto L29
        L26:
            s63 r1 = (defpackage.s63) r1
            return r1
        L29:
            r2.m()
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j0.l():s63");
    }

    @Override // defpackage.w63
    public final boolean offer(E e) {
        UndeliveredElementException undeliveredElementExceptionA;
        try {
            return w63.a.b(this, e);
        } catch (Throwable th) {
            y31<E, jq3> y31Var = this.a;
            if (y31Var == null || (undeliveredElementExceptionA = b50.a(y31Var, e, null)) == null) {
                throw th;
            }
            nu.a(undeliveredElementExceptionA, th);
            throw undeliveredElementExceptionA;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0091, code lost:
    
        r3 = r4.t();
        r4 = defpackage.ya0.COROUTINE_SUSPENDED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0097, code lost:
    
        if (r3 != r4) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009a, code lost:
    
        r3 = defpackage.jq3.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009c, code lost:
    
        if (r3 != r4) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009e, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a1, code lost:
    
        return defpackage.jq3.a;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007e A[SYNTHETIC] */
    @Override // defpackage.w63
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object send(E r3, defpackage.x90<? super defpackage.jq3> r4) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.j(r3)
            di3 r1 = defpackage.l.b
            if (r0 != r1) goto Lb
            jq3 r3 = defpackage.jq3.a
            return r3
        Lb:
            x90 r4 = defpackage.je0.t(r4)
            uu r4 = defpackage.l80.m(r4)
        L13:
            zu1 r0 = r2.b
            av1 r0 = r0.j()
            boolean r0 = r0 instanceof defpackage.ds2
            if (r0 != 0) goto L25
            boolean r0 = r2.i()
            if (r0 == 0) goto L25
            r0 = 1
            goto L26
        L25:
            r0 = 0
        L26:
            if (r0 == 0) goto L76
            y31<E, jq3> r0 = r2.a
            if (r0 != 0) goto L32
            m73 r0 = new m73
            r0.<init>(r3, r4)
            goto L39
        L32:
            n73 r0 = new n73
            y31<E, jq3> r1 = r2.a
            r0.<init>(r3, r4, r1)
        L39:
            java.lang.Object r1 = r2.c(r0)
            if (r1 != 0) goto L48
            kv2 r3 = new kv2
            r3.<init>(r0)
            r4.i(r3)
            goto L91
        L48:
            boolean r0 = r1 instanceof defpackage.n40
            if (r0 == 0) goto L52
            n40 r1 = (defpackage.n40) r1
            b(r2, r4, r3, r1)
            goto L91
        L52:
            di3 r0 = defpackage.l.e
            if (r1 == r0) goto L76
            boolean r0 = r1 instanceof defpackage.bs2
            if (r0 == 0) goto L5b
            goto L76
        L5b:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r0 = "enqueueSend returned "
            r4.append(r0)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L76:
            java.lang.Object r0 = r2.j(r3)
            di3 r1 = defpackage.l.b
            if (r0 != r1) goto L84
            jq3 r3 = defpackage.jq3.a
            r4.resumeWith(r3)
            goto L91
        L84:
            di3 r1 = defpackage.l.c
            if (r0 == r1) goto L13
            boolean r1 = r0 instanceof defpackage.n40
            if (r1 == 0) goto La2
            n40 r0 = (defpackage.n40) r0
            b(r2, r4, r3, r0)
        L91:
            java.lang.Object r3 = r4.t()
            ya0 r4 = defpackage.ya0.COROUTINE_SUSPENDED
            if (r3 != r4) goto L9a
            goto L9c
        L9a:
            jq3 r3 = defpackage.jq3.a
        L9c:
            if (r3 != r4) goto L9f
            return r3
        L9f:
            jq3 r3 = defpackage.jq3.a
            return r3
        La2:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r1 = "offerInternal returned "
            r4.append(r1)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            goto Lbe
        Lbd:
            throw r3
        Lbe:
            goto Lbd
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j0.send(java.lang.Object, x90):java.lang.Object");
    }

    public final String toString() {
        String string;
        String string2;
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('@');
        sb.append(je0.s(this));
        sb.append('{');
        av1 av1VarJ = this.b.j();
        if (av1VarJ == this.b) {
            string2 = "EmptyQueue";
        } else {
            if (av1VarJ instanceof n40) {
                string = av1VarJ.toString();
            } else if (av1VarJ instanceof bs2) {
                string = "ReceiveQueued";
            } else if (av1VarJ instanceof s63) {
                string = "SendQueued";
            } else {
                string = "UNEXPECTED:" + av1VarJ;
            }
            av1 av1VarK = this.b.k();
            if (av1VarK != av1VarJ) {
                StringBuilder sbE = v1.e(string, ",queueSize=");
                zu1 zu1Var = this.b;
                int i = 0;
                for (av1 av1VarJ2 = (av1) zu1Var.i(); !kb.a(av1VarJ2, zu1Var); av1VarJ2 = av1VarJ2.j()) {
                    if (av1VarJ2 instanceof av1) {
                        i++;
                    }
                }
                sbE.append(i);
                string2 = sbE.toString();
                if (av1VarK instanceof n40) {
                    string2 = string2 + ",closedForSend=" + av1VarK;
                }
            } else {
                string2 = string;
            }
        }
        sb.append(string2);
        sb.append('}');
        sb.append(d());
        return sb.toString();
    }

    @Override // defpackage.w63
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public final Object mo20trySendJP2dKIU(E e) {
        b00.a aVar;
        Object objJ = j(e);
        if (objJ == l.b) {
            return jq3.a;
        }
        if (objJ == l.c) {
            n40<?> n40VarF = f();
            if (n40VarF == null) {
                return b00.b;
            }
            g(n40VarF);
            aVar = new b00.a(n40VarF.x());
        } else {
            if (!(objJ instanceof n40)) {
                throw new IllegalStateException(("trySend returned " + objJ).toString());
            }
            n40<?> n40Var = (n40) objJ;
            g(n40Var);
            aVar = new b00.a(n40Var.x());
        }
        return aVar;
    }
}
