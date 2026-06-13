package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import defpackage.ej;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class oy0 implements ao0, ej.a, jo1 {
    public final Path a;
    public final ap1 b;
    public final gj c;
    public final String d;
    public final boolean e;
    public final List<nf2> f;
    public final ej<Integer, Integer> g;
    public final ej<Integer, Integer> h;

    @Nullable
    public ej<ColorFilter, ColorFilter> i;
    public final kx1 j;

    public oy0(kx1 kx1Var, gj gjVar, n93 n93Var) {
        Path path = new Path();
        this.a = path;
        this.b = new ap1(1);
        this.f = new ArrayList();
        this.c = gjVar;
        this.d = n93Var.c;
        this.e = n93Var.f;
        this.j = kx1Var;
        if (n93Var.d == null || n93Var.e == null) {
            this.g = null;
            this.h = null;
            return;
        }
        path.setFillType(n93Var.b);
        ej<Integer, Integer> ejVarA = n93Var.d.a();
        this.g = (k50) ejVarA;
        ejVarA.a(this);
        gjVar.d(ejVarA);
        ej<Integer, Integer> ejVarA2 = n93Var.e.a();
        this.h = (lj1) ejVarA2;
        ejVarA2.a(this);
        gjVar.d(ejVarA2);
    }

    @Override // ej.a
    public final void a() {
        this.j.invalidateSelf();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<nf2>] */
    @Override // defpackage.b90
    public final void b(List<b90> list, List<b90> list2) {
        for (int i = 0; i < list2.size(); i++) {
            b90 b90Var = list2.get(i);
            if (b90Var instanceof nf2) {
                this.f.add((nf2) b90Var);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<nf2>] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList, java.util.List<nf2>] */
    @Override // defpackage.ao0
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        this.a.reset();
        for (int i = 0; i < this.f.size(); i++) {
            this.a.addPath(((nf2) this.f.get(i)).getPath(), matrix);
        }
        this.a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // defpackage.io1
    public final <T> void e(T t, @Nullable ux1<T> ux1Var) {
        if (t == px1.a) {
            this.g.j(ux1Var);
            return;
        }
        if (t == px1.d) {
            this.h.j(ux1Var);
            return;
        }
        if (t == px1.C) {
            ej<ColorFilter, ColorFilter> ejVar = this.i;
            if (ejVar != null) {
                this.c.n(ejVar);
            }
            if (ux1Var == null) {
                this.i = null;
                return;
            }
            bt3 bt3Var = new bt3(ux1Var, null);
            this.i = bt3Var;
            bt3Var.a(this);
            this.c.d(this.i);
        }
    }

    @Override // defpackage.io1
    public final void f(ho1 ho1Var, int i, List<ho1> list, ho1 ho1Var2) {
        n32.e(ho1Var, i, list, ho1Var2, this);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList, java.util.List<nf2>] */
    /* JADX WARN: Type inference failed for: r1v0, types: [ej, ej<java.lang.Integer, java.lang.Integer>, k50] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.ArrayList, java.util.List<nf2>] */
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
    @Override // defpackage.ao0
    public final void g(android.graphics.Canvas r5, android.graphics.Matrix r6, int r7) {
        /*
            r4 = this;
            boolean r0 = r4.e
            if (r0 == 0) goto L5
            return
        L5:
            ap1 r0 = r4.b
            ej<java.lang.Integer, java.lang.Integer> r1 = r4.g
            oo1 r2 = r1.b()
            float r3 = r1.d()
            int r1 = r1.k(r2, r3)
            r0.setColor(r1)
            float r7 = (float) r7
            r0 = 1132396544(0x437f0000, float:255.0)
            float r7 = r7 / r0
            ej<java.lang.Integer, java.lang.Integer> r1 = r4.h
            java.lang.Object r1 = r1.f()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            float r1 = (float) r1
            float r7 = r7 * r1
            r1 = 1120403456(0x42c80000, float:100.0)
            float r7 = r7 / r1
            float r7 = r7 * r0
            int r7 = (int) r7
            ap1 r0 = r4.b
            r1 = 0
            int r7 = defpackage.n32.c(r7)
            r0.setAlpha(r7)
            ej<android.graphics.ColorFilter, android.graphics.ColorFilter> r7 = r4.i
            if (r7 == 0) goto L4a
            ap1 r0 = r4.b
            java.lang.Object r7 = r7.f()
            android.graphics.ColorFilter r7 = (android.graphics.ColorFilter) r7
            r0.setColorFilter(r7)
        L4a:
            android.graphics.Path r7 = r4.a
            r7.reset()
        L4f:
            java.util.List<nf2> r7 = r4.f
            int r7 = r7.size()
            if (r1 >= r7) goto L6b
            android.graphics.Path r7 = r4.a
            java.util.List<nf2> r0 = r4.f
            java.lang.Object r0 = r0.get(r1)
            nf2 r0 = (defpackage.nf2) r0
            android.graphics.Path r0 = r0.getPath()
            r7.addPath(r0, r6)
            int r1 = r1 + 1
            goto L4f
        L6b:
            android.graphics.Path r6 = r4.a
            ap1 r7 = r4.b
            r5.drawPath(r6, r7)
            defpackage.xo1.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy0.g(android.graphics.Canvas, android.graphics.Matrix, int):void");
    }

    @Override // defpackage.b90
    public final String getName() {
        return this.d;
    }
}
