package defpackage;

import defpackage.av1;
import defpackage.b00;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k<E> extends j0<E> implements pz<E> {

    public static final class a<E> implements a00<E> {
        public final k<E> a;
        public Object b = l.d;

        public a(k<E> kVar) {
            this.a = kVar;
        }

        @Override // defpackage.a00
        public final Object a(x90<? super Boolean> x90Var) {
            Object obj = this.b;
            di3 di3Var = l.d;
            if (obj != di3Var) {
                return Boolean.valueOf(b(obj));
            }
            Object objS = this.a.s();
            this.b = objS;
            if (objS != di3Var) {
                return Boolean.valueOf(b(objS));
            }
            uu uuVarM = l80.m(je0.t(x90Var));
            d dVar = new d(this, uuVarM);
            while (true) {
                if (this.a.m(dVar)) {
                    k<E> kVar = this.a;
                    kVar.getClass();
                    uuVarM.i(kVar.new e(dVar));
                    break;
                }
                Object objS2 = this.a.s();
                this.b = objS2;
                if (objS2 instanceof n40) {
                    n40 n40Var = (n40) objS2;
                    if (n40Var.d == null) {
                        uuVarM.resumeWith(Boolean.FALSE);
                    } else {
                        uuVarM.resumeWith(jk2.k(n40Var.w()));
                    }
                } else if (objS2 != l.d) {
                    Boolean bool = Boolean.TRUE;
                    y31<E, jq3> y31Var = this.a.a;
                    uuVarM.B(bool, y31Var != null ? new hc2(y31Var, objS2, uuVarM.e) : null);
                }
            }
            return uuVarM.t();
        }

        public final boolean b(Object obj) throws Throwable {
            if (!(obj instanceof n40)) {
                return true;
            }
            n40 n40Var = (n40) obj;
            if (n40Var.d == null) {
                return false;
            }
            Throwable thW = n40Var.w();
            String str = ke3.a;
            throw thW;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.a00
        public final E next() throws Throwable {
            E e = (E) this.b;
            if (e instanceof n40) {
                Throwable thW = ((n40) e).w();
                String str = ke3.a;
                throw thW;
            }
            di3 di3Var = l.d;
            if (e == di3Var) {
                throw new IllegalStateException("'hasNext' should be called prior to 'next' invocation");
            }
            this.b = di3Var;
            return e;
        }
    }

    public static class b<E> extends bs2<E> {
        public final tu<Object> d;
        public final int e = 1;

        public b(tu tuVar) {
            this.d = tuVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ds2
        public final di3 a(Object obj) {
            if (this.d.j(this.e == 1 ? new b00(obj) : obj, r(obj)) == null) {
                return null;
            }
            return vs3.a;
        }

        @Override // defpackage.ds2
        public final void e(E e) {
            this.d.d();
        }

        @Override // defpackage.bs2
        public final void s(n40<?> n40Var) {
            if (this.e == 1) {
                this.d.resumeWith(new b00(new b00.a(n40Var.d)));
            } else {
                this.d.resumeWith(jk2.k(n40Var.w()));
            }
        }

        @Override // defpackage.av1
        public final String toString() {
            StringBuilder sbA = p12.a("ReceiveElement@");
            sbA.append(je0.s(this));
            sbA.append("[receiveMode=");
            return ui1.a(sbA, this.e, ']');
        }
    }

    public static final class c<E> extends b<E> {
        public final y31<E, jq3> f;

        public c(tu tuVar, y31 y31Var) {
            super(tuVar);
            this.f = y31Var;
        }

        @Override // defpackage.bs2
        public final y31<Throwable, jq3> r(E e) {
            return new hc2(this.f, e, this.d.getContext());
        }
    }

    public static class d<E> extends bs2<E> {
        public final a<E> d;
        public final tu<Boolean> e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(a<E> aVar, tu<? super Boolean> tuVar) {
            this.d = aVar;
            this.e = tuVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ds2
        public final di3 a(Object obj) {
            if (this.e.j(Boolean.TRUE, r(obj)) == null) {
                return null;
            }
            return vs3.a;
        }

        @Override // defpackage.ds2
        public final void e(E e) {
            this.d.b = e;
            this.e.d();
        }

        @Override // defpackage.bs2
        public final y31<Throwable, jq3> r(E e) {
            y31<E, jq3> y31Var = this.d.a.a;
            if (y31Var != null) {
                return new hc2(y31Var, e, this.e.getContext());
            }
            return null;
        }

        @Override // defpackage.bs2
        public final void s(n40<?> n40Var) {
            if ((n40Var.d == null ? this.e.b(Boolean.FALSE, null) : this.e.l(n40Var.w())) != null) {
                this.d.b = n40Var;
                this.e.d();
            }
        }

        @Override // defpackage.av1
        public final String toString() {
            StringBuilder sbA = p12.a("ReceiveHasNext@");
            sbA.append(je0.s(this));
            return sbA.toString();
        }
    }

    public final class e extends cl {
        public final bs2<?> a;

        public e(bs2<?> bs2Var) {
            this.a = bs2Var;
        }

        @Override // defpackage.qu
        public final void a(Throwable th) {
            if (this.a.o()) {
                k.this.getClass();
            }
        }

        @Override // defpackage.y31
        public final jq3 invoke(Throwable th) {
            if (this.a.o()) {
                k.this.getClass();
            }
            return jq3.a;
        }

        public final String toString() {
            StringBuilder sbA = p12.a("RemoveReceiveOnCancel[");
            sbA.append(this.a);
            sbA.append(']');
            return sbA.toString();
        }
    }

    public static final class f extends av1.a {
        public final /* synthetic */ k d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(av1 av1Var, k kVar) {
            super(av1Var);
            this.d = kVar;
        }

        @Override // defpackage.ce
        public final Object c(av1 av1Var) {
            if (this.d.o()) {
                return null;
            }
            return b50.c;
        }
    }

    @ie0(c = "kotlinx.coroutines.channels.AbstractChannel", f = "AbstractChannel.kt", l = {633}, m = "receiveCatching-JP2dKIU")
    public static final class g extends z90 {
        public /* synthetic */ Object a;
        public final /* synthetic */ k<E> b;
        public int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(k<E> kVar, x90<? super g> x90Var) {
            super(x90Var);
            this.b = kVar;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objE = this.b.e(this);
            return objE == ya0.COROUTINE_SUSPENDED ? objE : new b00(objE);
        }
    }

    public k(y31<? super E, jq3> y31Var) {
        super(y31Var);
    }

    @Override // defpackage.cs2
    public final void a(CancellationException cancellationException) {
        if (p()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new CancellationException(getClass().getSimpleName() + " was cancelled");
        }
        q(close(cancellationException));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cs2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(defpackage.x90<? super defpackage.b00<? extends E>> r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof k.g
            if (r0 == 0) goto L13
            r0 = r6
            k$g r0 = (k.g) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            k$g r0 = new k$g
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.a
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L28
            defpackage.jk2.r(r6)
            goto L9f
        L28:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L30:
            defpackage.jk2.r(r6)
            java.lang.Object r6 = r5.s()
            di3 r2 = defpackage.l.d
            if (r6 == r2) goto L4a
            boolean r0 = r6 instanceof defpackage.n40
            if (r0 == 0) goto L49
            n40 r6 = (defpackage.n40) r6
            java.lang.Throwable r6 = r6.d
            b00$a r0 = new b00$a
            r0.<init>(r6)
            r6 = r0
        L49:
            return r6
        L4a:
            r0.c = r3
            x90 r6 = defpackage.je0.t(r0)
            uu r6 = defpackage.l80.m(r6)
            y31<E, jq3> r0 = r5.a
            if (r0 != 0) goto L5e
            k$b r0 = new k$b
            r0.<init>(r6)
            goto L65
        L5e:
            k$c r0 = new k$c
            y31<E, jq3> r2 = r5.a
            r0.<init>(r6, r2)
        L65:
            boolean r2 = r5.m(r0)
            if (r2 == 0) goto L74
            k$e r2 = new k$e
            r2.<init>(r0)
            r6.i(r2)
            goto L98
        L74:
            java.lang.Object r2 = r5.s()
            boolean r4 = r2 instanceof defpackage.n40
            if (r4 == 0) goto L82
            n40 r2 = (defpackage.n40) r2
            r0.s(r2)
            goto L98
        L82:
            di3 r4 = defpackage.l.d
            if (r2 == r4) goto L65
            int r4 = r0.e
            if (r4 != r3) goto L90
            b00 r3 = new b00
            r3.<init>(r2)
            goto L91
        L90:
            r3 = r2
        L91:
            y31 r0 = r0.r(r2)
            r6.B(r3, r0)
        L98:
            java.lang.Object r6 = r6.t()
            if (r6 != r1) goto L9f
            return r1
        L9f:
            b00 r6 = (defpackage.b00) r6
            java.lang.Object r6 = r6.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k.e(x90):java.lang.Object");
    }

    @Override // defpackage.cs2
    public final a00<E> iterator() {
        return new a(this);
    }

    @Override // defpackage.j0
    public final ds2<E> k() {
        ds2<E> ds2VarK = super.k();
        if (ds2VarK != null) {
            boolean z = ds2VarK instanceof n40;
        }
        return ds2VarK;
    }

    public boolean m(bs2<? super E> bs2Var) {
        int iQ;
        av1 av1VarK;
        if (!n()) {
            av1 av1Var = this.b;
            f fVar = new f(bs2Var, this);
            do {
                av1 av1VarK2 = av1Var.k();
                if (!(!(av1VarK2 instanceof s63))) {
                    break;
                }
                iQ = av1VarK2.q(bs2Var, av1Var, fVar);
                if (iQ == 1) {
                    return true;
                }
            } while (iQ != 2);
        } else {
            av1 av1Var2 = this.b;
            do {
                av1VarK = av1Var2.k();
                if (!(!(av1VarK instanceof s63))) {
                }
            } while (!av1VarK.f(bs2Var, av1Var2));
            return true;
        }
        return false;
    }

    public abstract boolean n();

    public abstract boolean o();

    public boolean p() {
        av1 av1VarJ = this.b.j();
        n40<?> n40Var = null;
        n40<?> n40Var2 = av1VarJ instanceof n40 ? (n40) av1VarJ : null;
        if (n40Var2 != null) {
            g(n40Var2);
            n40Var = n40Var2;
        }
        return n40Var != null && o();
    }

    public void q(boolean z) {
        n40<?> n40VarF = f();
        if (n40VarF == null) {
            throw new IllegalStateException("Cannot happen".toString());
        }
        Object objX = null;
        while (true) {
            av1 av1VarK = n40VarF.k();
            if (av1VarK instanceof zu1) {
                r(objX, n40VarF);
                return;
            } else if (av1VarK.o()) {
                objX = je0.x(objX, (s63) av1VarK);
            } else {
                av1VarK.l();
            }
        }
    }

    public void r(Object obj, n40<?> n40Var) {
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                ((s63) obj).t(n40Var);
                return;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                ((s63) arrayList.get(size)).t(n40Var);
            }
        }
    }

    public Object s() {
        while (true) {
            s63 s63VarL = l();
            if (s63VarL == null) {
                return l.d;
            }
            if (s63VarL.u() != null) {
                s63VarL.r();
                return s63VarL.s();
            }
            s63VarL.v();
        }
    }
}
