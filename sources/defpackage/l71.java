package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class l71 extends hk {
    public final String o;
    public final boolean p;
    public final LongSparseArray<LinearGradient> q;
    public final LongSparseArray<RadialGradient> r;
    public final RectF s;
    public final int t;
    public final int u;
    public final ej<d71, d71> v;
    public final ej<PointF, PointF> w;
    public final ej<PointF, PointF> x;

    @Nullable
    public bt3 y;

    /* JADX WARN: Illegal instructions before constructor call */
    public l71(kx1 kx1Var, gj gjVar, k71 k71Var) {
        int iB = t6.b(k71Var.h);
        super(kx1Var, gjVar, iB != 0 ? iB != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT, v1.a(k71Var.i), k71Var.j, k71Var.d, k71Var.g, k71Var.k, k71Var.l);
        this.q = new LongSparseArray<>();
        this.r = new LongSparseArray<>();
        this.s = new RectF();
        this.o = k71Var.a;
        this.t = k71Var.b;
        this.p = k71Var.m;
        this.u = (int) (kx1Var.b.b() / 32.0f);
        ej<d71, d71> ejVarA = k71Var.c.a();
        this.v = (f71) ejVarA;
        ejVarA.a(this);
        gjVar.d(ejVarA);
        ej<PointF, PointF> ejVarA2 = k71Var.e.a();
        this.w = (vj2) ejVarA2;
        ejVarA2.a(this);
        gjVar.d(ejVarA2);
        ej<PointF, PointF> ejVarA3 = k71Var.f.a();
        this.x = (vj2) ejVarA3;
        ejVarA3.a(this);
        gjVar.d(ejVarA3);
    }

    public final int[] d(int[] iArr) {
        bt3 bt3Var = this.y;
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
    @Override // defpackage.hk, defpackage.io1
    public final <T> void e(T t, @Nullable ux1<T> ux1Var) {
        super.e(t, ux1Var);
        if (t == px1.D) {
            bt3 bt3Var = this.y;
            if (bt3Var != null) {
                this.f.n(bt3Var);
            }
            if (ux1Var == null) {
                this.y = null;
                return;
            }
            bt3 bt3Var2 = new bt3(ux1Var, null);
            this.y = bt3Var2;
            bt3Var2.a(this);
            this.f.d(this.y);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // defpackage.hk, defpackage.ao0
    public final void g(Canvas canvas, Matrix matrix, int i) {
        RadialGradient radialGradient;
        if (this.p) {
            return;
        }
        c(this.s, matrix, false);
        if (this.t == 1) {
            long jH = h();
            radialGradient = this.q.get(jH);
            if (radialGradient == null) {
                PointF pointFF = this.w.f();
                PointF pointFF2 = this.x.f();
                d71 d71VarF = this.v.f();
                radialGradient = new LinearGradient(pointFF.x, pointFF.y, pointFF2.x, pointFF2.y, d(d71VarF.b), d71VarF.a, Shader.TileMode.CLAMP);
                this.q.put(jH, radialGradient);
            }
        } else {
            long jH2 = h();
            radialGradient = this.r.get(jH2);
            if (radialGradient == null) {
                PointF pointFF3 = this.w.f();
                PointF pointFF4 = this.x.f();
                d71 d71VarF2 = this.v.f();
                int[] iArrD = d(d71VarF2.b);
                float[] fArr = d71VarF2.a;
                radialGradient = new RadialGradient(pointFF3.x, pointFF3.y, (float) Math.hypot(pointFF4.x - r9, pointFF4.y - r10), iArrD, fArr, Shader.TileMode.CLAMP);
                this.r.put(jH2, radialGradient);
            }
        }
        radialGradient.setLocalMatrix(matrix);
        this.i.setShader(radialGradient);
        super.g(canvas, matrix, i);
    }

    @Override // defpackage.b90
    public final String getName() {
        return this.o;
    }

    public final int h() {
        int iRound = Math.round(this.w.d * this.u);
        int iRound2 = Math.round(this.x.d * this.u);
        int iRound3 = Math.round(this.v.d * this.u);
        int i = iRound != 0 ? iRound * 527 : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }
}
