package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import defpackage.ej;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i71 implements ao0, ej.a, jo1 {

    @NonNull
    public final String a;
    public final boolean b;
    public final gj c;
    public final LongSparseArray<LinearGradient> d = new LongSparseArray<>();
    public final LongSparseArray<RadialGradient> e = new LongSparseArray<>();
    public final Path f;
    public final ap1 g;
    public final RectF h;
    public final List<nf2> i;
    public final int j;
    public final ej<d71, d71> k;
    public final ej<Integer, Integer> l;
    public final ej<PointF, PointF> m;
    public final ej<PointF, PointF> n;

    @Nullable
    public ej<ColorFilter, ColorFilter> o;

    @Nullable
    public bt3 p;
    public final kx1 q;
    public final int r;

    public i71(kx1 kx1Var, gj gjVar, h71 h71Var) {
        Path path = new Path();
        this.f = path;
        this.g = new ap1(1);
        this.h = new RectF();
        this.i = new ArrayList();
        this.c = gjVar;
        this.a = h71Var.g;
        this.b = h71Var.h;
        this.q = kx1Var;
        this.j = h71Var.a;
        path.setFillType(h71Var.b);
        this.r = (int) (kx1Var.b.b() / 32.0f);
        ej<d71, d71> ejVarA = h71Var.c.a();
        this.k = (f71) ejVarA;
        ejVarA.a(this);
        gjVar.d(ejVarA);
        ej<Integer, Integer> ejVarA2 = h71Var.d.a();
        this.l = (lj1) ejVarA2;
        ejVarA2.a(this);
        gjVar.d(ejVarA2);
        ej<PointF, PointF> ejVarA3 = h71Var.e.a();
        this.m = (vj2) ejVarA3;
        ejVarA3.a(this);
        gjVar.d(ejVarA3);
        ej<PointF, PointF> ejVarA4 = h71Var.f.a();
        this.n = (vj2) ejVarA4;
        ejVarA4.a(this);
        gjVar.d(ejVarA4);
    }

    @Override // ej.a
    public final void a() {
        this.q.invalidateSelf();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<nf2>] */
    @Override // defpackage.b90
    public final void b(List<b90> list, List<b90> list2) {
        for (int i = 0; i < list2.size(); i++) {
            b90 b90Var = list2.get(i);
            if (b90Var instanceof nf2) {
                this.i.add((nf2) b90Var);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<nf2>] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList, java.util.List<nf2>] */
    @Override // defpackage.ao0
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        this.f.reset();
        for (int i = 0; i < this.i.size(); i++) {
            this.f.addPath(((nf2) this.i.get(i)).getPath(), matrix);
        }
        this.f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    public final int[] d(int[] iArr) {
        bt3 bt3Var = this.p;
        if (bt3Var != null) {
            Integer[] numArr = (Integer[]) bt3Var.f();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.io1
    public final <T> void e(T t, @Nullable ux1<T> ux1Var) {
        if (t == px1.d) {
            this.l.j(ux1Var);
            return;
        }
        if (t == px1.C) {
            ej<ColorFilter, ColorFilter> ejVar = this.o;
            if (ejVar != null) {
                this.c.n(ejVar);
            }
            if (ux1Var == null) {
                this.o = null;
                return;
            }
            bt3 bt3Var = new bt3(ux1Var, null);
            this.o = bt3Var;
            bt3Var.a(this);
            this.c.d(this.o);
            return;
        }
        if (t == px1.D) {
            bt3 bt3Var2 = this.p;
            if (bt3Var2 != null) {
                this.c.n(bt3Var2);
            }
            if (ux1Var == null) {
                this.p = null;
                return;
            }
            bt3 bt3Var3 = new bt3(ux1Var, null);
            this.p = bt3Var3;
            bt3Var3.a(this);
            this.c.d(this.p);
        }
    }

    @Override // defpackage.io1
    public final void f(ho1 ho1Var, int i, List<ho1> list, ho1 ho1Var2) {
        n32.e(ho1Var, i, list, ho1Var2, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList, java.util.List<nf2>] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.ArrayList, java.util.List<nf2>] */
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
    @Override // defpackage.ao0
    public final void g(Canvas canvas, Matrix matrix, int i) {
        RadialGradient radialGradient;
        if (this.b) {
            return;
        }
        this.f.reset();
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            this.f.addPath(((nf2) this.i.get(i2)).getPath(), matrix);
        }
        this.f.computeBounds(this.h, false);
        if (this.j == 1) {
            long jH = h();
            radialGradient = this.d.get(jH);
            if (radialGradient == null) {
                PointF pointFF = this.m.f();
                PointF pointFF2 = this.n.f();
                d71 d71VarF = this.k.f();
                LinearGradient linearGradient = new LinearGradient(pointFF.x, pointFF.y, pointFF2.x, pointFF2.y, d(d71VarF.b), d71VarF.a, Shader.TileMode.CLAMP);
                this.d.put(jH, linearGradient);
                radialGradient = linearGradient;
            }
        } else {
            long jH2 = h();
            radialGradient = this.e.get(jH2);
            if (radialGradient == null) {
                PointF pointFF3 = this.m.f();
                PointF pointFF4 = this.n.f();
                d71 d71VarF2 = this.k.f();
                int[] iArrD = d(d71VarF2.b);
                float[] fArr = d71VarF2.a;
                float f = pointFF3.x;
                float f2 = pointFF3.y;
                float fHypot = (float) Math.hypot(pointFF4.x - f, pointFF4.y - f2);
                radialGradient = new RadialGradient(f, f2, fHypot <= 0.0f ? 0.001f : fHypot, iArrD, fArr, Shader.TileMode.CLAMP);
                this.e.put(jH2, radialGradient);
            }
        }
        radialGradient.setLocalMatrix(matrix);
        this.g.setShader(radialGradient);
        ej<ColorFilter, ColorFilter> ejVar = this.o;
        if (ejVar != null) {
            this.g.setColorFilter(ejVar.f());
        }
        this.g.setAlpha(n32.c((int) ((((i / 255.0f) * this.l.f().intValue()) / 100.0f) * 255.0f)));
        canvas.drawPath(this.f, this.g);
        xo1.a();
    }

    @Override // defpackage.b90
    public final String getName() {
        return this.a;
    }

    public final int h() {
        int iRound = Math.round(this.m.d * this.r);
        int iRound2 = Math.round(this.n.d * this.r);
        int iRound3 = Math.round(this.k.d * this.r);
        int i = iRound != 0 ? iRound * 527 : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }
}
