package defpackage;

import defpackage.aa0;
import defpackage.qa0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ta0 extends p implements aa0 {
    public static final a Key = new a();

    public static final class a extends q<aa0, ta0> {

        /* JADX INFO: renamed from: ta0$a$a, reason: collision with other inner class name */
        public static final class C0190a extends fp1 implements y31<qa0.a, ta0> {
            public static final C0190a a = new C0190a();

            public C0190a() {
                super(1);
            }

            @Override // defpackage.y31
            public final ta0 invoke(qa0.a aVar) {
                qa0.a aVar2 = aVar;
                if (aVar2 instanceof ta0) {
                    return (ta0) aVar2;
                }
                return null;
            }
        }

        public a() {
            super(aa0.a.a, C0190a.a);
        }
    }

    public ta0() {
        super(aa0.a.a);
    }

    public abstract void dispatch(qa0 qa0Var, Runnable runnable);

    public void dispatchYield(qa0 qa0Var, Runnable runnable) {
        dispatch(qa0Var, runnable);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to ta0 for r3v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // defpackage.p, qa0.a, defpackage.qa0
    public <E extends qa0.a> E get(qa0.b<E> r4) {
        /*
            r3 = this;
            java.lang.String r0 = "key"
            defpackage.kb.f(r4, r0)
            boolean r1 = r4 instanceof defpackage.q
            r2 = 0
            if (r1 == 0) goto L2d
            q r4 = (defpackage.q) r4
            qa0$b r1 = r3.getKey()
            defpackage.kb.f(r1, r0)
            if (r1 == r4) goto L1c
            qa0$b<?> r0 = r4.b
            if (r0 != r1) goto L1a
            goto L1c
        L1a:
            r0 = 0
            goto L1d
        L1c:
            r0 = 1
        L1d:
            if (r0 == 0) goto L32
            y31<qa0$a, E extends B> r4 = r4.a
            java.lang.Object r4 = r4.invoke(r3)
            qa0$a r4 = (qa0.a) r4
            boolean r0 = r4 instanceof qa0.a
            if (r0 == 0) goto L32
            r2 = r4
            goto L32
        L2d:
            aa0$a r0 = aa0.a.a
            if (r0 != r4) goto L32
            r2 = r3
        L32:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta0.get(qa0$b):qa0$a");
    }

    @Override // defpackage.aa0
    public final <T> x90<T> interceptContinuation(x90<? super T> x90Var) {
        return new kl0(this, x90Var);
    }

    public boolean isDispatchNeeded(qa0 qa0Var) {
        return true;
    }

    public ta0 limitedParallelism(int i) {
        oa0.c(i);
        return new zs1(this, i);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to ta0 for r2v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // defpackage.p, defpackage.qa0
    public defpackage.qa0 minusKey(qa0.b<?> r3) {
        /*
            r2 = this;
            java.lang.String r0 = "key"
            defpackage.kb.f(r3, r0)
            boolean r1 = r3 instanceof defpackage.q
            if (r1 == 0) goto L2d
            q r3 = (defpackage.q) r3
            qa0$b r1 = r2.getKey()
            defpackage.kb.f(r1, r0)
            if (r1 == r3) goto L1b
            qa0$b<?> r0 = r3.b
            if (r0 != r1) goto L19
            goto L1b
        L19:
            r0 = 0
            goto L1c
        L1b:
            r0 = 1
        L1c:
            if (r0 == 0) goto L2b
            y31<qa0$a, E extends B> r3 = r3.a
            java.lang.Object r3 = r3.invoke(r2)
            qa0$a r3 = (qa0.a) r3
            if (r3 == 0) goto L2b
            yp0 r3 = defpackage.yp0.a
            goto L33
        L2b:
            r3 = r2
            goto L33
        L2d:
            aa0$a r0 = aa0.a.a
            if (r0 != r3) goto L2b
            yp0 r3 = defpackage.yp0.a
        L33:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta0.minusKey(qa0$b):qa0");
    }

    public final ta0 plus(ta0 ta0Var) {
        return ta0Var;
    }

    @Override // defpackage.aa0
    public final void releaseInterceptedContinuation(x90<?> x90Var) {
        ((kl0) x90Var).p();
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + je0.s(this);
    }
}
