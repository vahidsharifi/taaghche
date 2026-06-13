package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import defpackage.ej;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class hk implements ej.a, jo1, ao0 {
    public final kx1 e;
    public final gj f;
    public final float[] h;
    public final ap1 i;
    public final ej<?, Float> j;
    public final ej<?, Integer> k;
    public final List<ej<?, Float>> l;

    @Nullable
    public final ej<?, Float> m;

    @Nullable
    public ej<ColorFilter, ColorFilter> n;
    public final PathMeasure a = new PathMeasure();
    public final Path b = new Path();
    public final Path c = new Path();
    public final RectF d = new RectF();
    public final List<a> g = new ArrayList();

    public static final class a {
        public final List<nf2> a = new ArrayList();

        @Nullable
        public final xo3 b;

        public a(xo3 xo3Var) {
            this.b = xo3Var;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public hk(kx1 kx1Var, gj gjVar, Paint.Cap cap, Paint.Join join, float f, n7 n7Var, l7 l7Var, List<l7> list, l7 l7Var2) {
        ap1 ap1Var = new ap1(1);
        this.i = ap1Var;
        this.e = kx1Var;
        this.f = gjVar;
        ap1Var.setStyle(Paint.Style.STROKE);
        ap1Var.setStrokeCap(cap);
        ap1Var.setStrokeJoin(join);
        ap1Var.setStrokeMiter(f);
        this.k = (lj1) n7Var.a();
        this.j = (gz0) l7Var.a();
        if (l7Var2 == null) {
            this.m = null;
        } else {
            this.m = (gz0) l7Var2.a();
        }
        this.l = new ArrayList(list.size());
        this.h = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.l.add(list.get(i).a());
        }
        gjVar.d(this.k);
        gjVar.d(this.j);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            gjVar.d(this.l.get(i2));
        }
        ej<?, Float> ejVar = this.m;
        if (ejVar != null) {
            gjVar.d(ejVar);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.l.get(i3).a(this);
        }
        ej<?, Float> ejVar2 = this.m;
        if (ejVar2 != null) {
            ejVar2.a(this);
        }
    }

    @Override // ej.a
    public final void a() {
        this.e.invalidateSelf();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList, java.util.List<hk$a>] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList, java.util.List<nf2>] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.ArrayList, java.util.List<hk$a>] */
    @Override // defpackage.b90
    public final void b(List<b90> list, List<b90> list2) {
        ArrayList arrayList = (ArrayList) list;
        a aVar = null;
        xo3 xo3Var = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            b90 b90Var = (b90) arrayList.get(size);
            if (b90Var instanceof xo3) {
                xo3 xo3Var2 = (xo3) b90Var;
                if (xo3Var2.c == 2) {
                    xo3Var = xo3Var2;
                }
            }
        }
        if (xo3Var != null) {
            xo3Var.d(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            b90 b90Var2 = list2.get(size2);
            if (b90Var2 instanceof xo3) {
                xo3 xo3Var3 = (xo3) b90Var2;
                if (xo3Var3.c == 2) {
                    if (aVar != null) {
                        this.g.add(aVar);
                    }
                    a aVar2 = new a(xo3Var3);
                    xo3Var3.d(this);
                    aVar = aVar2;
                }
            }
            if (b90Var2 instanceof nf2) {
                if (aVar == null) {
                    aVar = new a(xo3Var);
                }
                aVar.a.add((nf2) b90Var2);
            }
        }
        if (aVar != null) {
            this.g.add(aVar);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<hk$a>] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList, java.util.List<hk$a>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList, java.util.List<nf2>] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList, java.util.List<nf2>] */
    /* JADX WARN: Type inference failed for: r7v2, types: [ej<?, java.lang.Float>, gz0] */
    @Override // defpackage.ao0
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        this.b.reset();
        for (int i = 0; i < this.g.size(); i++) {
            a aVar = (a) this.g.get(i);
            for (int i2 = 0; i2 < aVar.a.size(); i2++) {
                this.b.addPath(((nf2) aVar.a.get(i2)).getPath(), matrix);
            }
        }
        this.b.computeBounds(this.d, false);
        float fK = this.j.k();
        RectF rectF2 = this.d;
        float f = fK / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        xo1.a();
    }

    @CallSuper
    public <T> void e(T t, @Nullable ux1<T> ux1Var) {
        if (t == px1.d) {
            this.k.j(ux1Var);
            return;
        }
        if (t == px1.o) {
            this.j.j(ux1Var);
            return;
        }
        if (t == px1.C) {
            ej<ColorFilter, ColorFilter> ejVar = this.n;
            if (ejVar != null) {
                this.f.n(ejVar);
            }
            if (ux1Var == null) {
                this.n = null;
                return;
            }
            bt3 bt3Var = new bt3(ux1Var, null);
            this.n = bt3Var;
            bt3Var.a(this);
            this.f.d(this.n);
        }
    }

    @Override // defpackage.io1
    public final void f(ho1 ho1Var, int i, List<ho1> list, ho1 ho1Var2) {
        n32.e(ho1Var, i, list, ho1Var2, this);
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.ArrayList, java.util.List<ej<?, java.lang.Float>>] */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.util.ArrayList, java.util.List<nf2>] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.ArrayList, java.util.List<ej<?, java.lang.Float>>] */
    /* JADX WARN: Type inference failed for: r11v23, types: [java.util.ArrayList, java.util.List<nf2>] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.util.ArrayList, java.util.List<nf2>] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.util.ArrayList, java.util.List<ej<?, java.lang.Float>>] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList, java.util.List<nf2>] */
    /* JADX WARN: Type inference failed for: r7v5, types: [ej<?, java.lang.Float>, gz0] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.util.ArrayList, java.util.List<nf2>] */
    /* JADX WARN: Type inference failed for: r8v2, types: [ej, ej<?, java.lang.Integer>, lj1] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.ArrayList, java.util.List<nf2>] */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.util.ArrayList, java.util.List<hk$a>] */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.util.ArrayList, java.util.List<hk$a>] */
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
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v21 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    public void g(android.graphics.Canvas r18, android.graphics.Matrix r19, int r20) {
        /*
            Method dump skipped, instruction units count: 623
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hk.g(android.graphics.Canvas, android.graphics.Matrix, int):void");
    }
}
