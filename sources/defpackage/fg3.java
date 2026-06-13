package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class fg3 extends hk {
    public final gj o;
    public final String p;
    public final boolean q;
    public final ej<Integer, Integer> r;

    @Nullable
    public ej<ColorFilter, ColorFilter> s;

    /* JADX WARN: Illegal instructions before constructor call */
    public fg3(kx1 kx1Var, gj gjVar, aa3 aa3Var) {
        int iB = t6.b(aa3Var.g);
        super(kx1Var, gjVar, iB != 0 ? iB != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT, v1.a(aa3Var.h), aa3Var.i, aa3Var.e, aa3Var.f, aa3Var.c, aa3Var.b);
        this.o = gjVar;
        this.p = aa3Var.a;
        this.q = aa3Var.j;
        ej<Integer, Integer> ejVarA = aa3Var.d.a();
        this.r = (k50) ejVarA;
        ejVarA.a(this);
        gjVar.d(ejVarA);
    }

    @Override // defpackage.hk, defpackage.io1
    public final <T> void e(T t, @Nullable ux1<T> ux1Var) {
        super.e(t, ux1Var);
        if (t == px1.b) {
            this.r.j(ux1Var);
            return;
        }
        if (t == px1.C) {
            ej<ColorFilter, ColorFilter> ejVar = this.s;
            if (ejVar != null) {
                this.o.n(ejVar);
            }
            if (ux1Var == null) {
                this.s = null;
                return;
            }
            bt3 bt3Var = new bt3(ux1Var, null);
            this.s = bt3Var;
            bt3Var.a(this);
            this.o.d(this.r);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ej, ej<java.lang.Integer, java.lang.Integer>, k50] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r2v1 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    @Override // defpackage.hk, defpackage.ao0
    public final void g(android.graphics.Canvas r5, android.graphics.Matrix r6, int r7) {
        /*
            r4 = this;
            boolean r0 = r4.q
            if (r0 == 0) goto L5
            return
        L5:
            ap1 r0 = r4.i
            ej<java.lang.Integer, java.lang.Integer> r1 = r4.r
            oo1 r2 = r1.b()
            float r3 = r1.d()
            int r1 = r1.k(r2, r3)
            r0.setColor(r1)
            ej<android.graphics.ColorFilter, android.graphics.ColorFilter> r0 = r4.s
            if (r0 == 0) goto L27
            ap1 r1 = r4.i
            java.lang.Object r0 = r0.f()
            android.graphics.ColorFilter r0 = (android.graphics.ColorFilter) r0
            r1.setColorFilter(r0)
        L27:
            super.g(r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg3.g(android.graphics.Canvas, android.graphics.Matrix, int):void");
    }

    @Override // defpackage.b90
    public final String getName() {
        return this.p;
    }
}
