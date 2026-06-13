package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q70 extends gj {
    public final RectF A;
    public Paint B;

    @Nullable
    public ej<Float, Float> x;
    public final List<gj> y;
    public final RectF z;

    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.ArrayList, java.util.List<gj>] */
    public q70(kx1 kx1Var, hp1 hp1Var, List<hp1> list, cx1 cx1Var) {
        int i;
        gj gjVar;
        gj q70Var;
        super(kx1Var, hp1Var);
        this.y = new ArrayList();
        this.z = new RectF();
        this.A = new RectF();
        this.B = new Paint();
        l7 l7Var = hp1Var.s;
        if (l7Var != null) {
            ej<Float, Float> ejVarA = l7Var.a();
            this.x = ejVarA;
            d(ejVarA);
            this.x.a(this);
        } else {
            this.x = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(cx1Var.i.size());
        int size = list.size() - 1;
        gj gjVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            hp1 hp1Var2 = list.get(size);
            int iB = t6.b(hp1Var2.e);
            if (iB == 0) {
                q70Var = new q70(kx1Var, hp1Var2, cx1Var.c.get(hp1Var2.g), cx1Var);
            } else if (iB == 1) {
                q70Var = new bd3(kx1Var, hp1Var2);
            } else if (iB == 2) {
                q70Var = new zg1(kx1Var, hp1Var2);
            } else if (iB == 3) {
                q70Var = new ga2(kx1Var, hp1Var2);
            } else if (iB == 4) {
                q70Var = new s93(kx1Var, hp1Var2);
            } else if (iB != 5) {
                StringBuilder sbA = p12.a("Unknown layer type ");
                sbA.append(s31.c(hp1Var2.e));
                tv1.b(sbA.toString());
                q70Var = null;
            } else {
                q70Var = new ik3(kx1Var, hp1Var2);
            }
            if (q70Var != null) {
                longSparseArray.put(q70Var.o.d, q70Var);
                if (gjVar2 != null) {
                    gjVar2.r = q70Var;
                    gjVar2 = null;
                } else {
                    this.y.add(0, q70Var);
                    int iB2 = t6.b(hp1Var2.u);
                    if (iB2 == 1 || iB2 == 2) {
                        gjVar2 = q70Var;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            gj gjVar3 = (gj) longSparseArray.get(longSparseArray.keyAt(i));
            if (gjVar3 != null && (gjVar = (gj) longSparseArray.get(gjVar3.o.f)) != null) {
                gjVar3.s = gjVar;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<gj>] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.ArrayList, java.util.List<gj>] */
    @Override // defpackage.gj, defpackage.ao0
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        super.c(rectF, matrix, z);
        for (int size = this.y.size() - 1; size >= 0; size--) {
            this.z.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((gj) this.y.get(size)).c(this.z, this.m, true);
            rectF.union(this.z);
        }
    }

    @Override // defpackage.gj, defpackage.io1
    public final <T> void e(T t, @Nullable ux1<T> ux1Var) {
        super.e(t, ux1Var);
        if (t == px1.A) {
            if (ux1Var == null) {
                ej<Float, Float> ejVar = this.x;
                if (ejVar != null) {
                    ejVar.j(null);
                    return;
                }
                return;
            }
            bt3 bt3Var = new bt3(ux1Var, null);
            this.x = bt3Var;
            bt3Var.a(this);
            d(this.x);
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.ArrayList, java.util.List<gj>] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList, java.util.List<gj>] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayList, java.util.List<gj>] */
    @Override // defpackage.gj
    public final void j(Canvas canvas, Matrix matrix, int i) {
        RectF rectF = this.A;
        hp1 hp1Var = this.o;
        rectF.set(0.0f, 0.0f, hp1Var.o, hp1Var.p);
        matrix.mapRect(this.A);
        boolean z = this.n.r && this.y.size() > 1 && i != 255;
        if (z) {
            this.B.setAlpha(i);
            ys3.g(canvas, this.A, this.B, 31);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.y.size() - 1; size >= 0; size--) {
            if (!this.A.isEmpty() ? canvas.clipRect(this.A) : true) {
                ((gj) this.y.get(size)).g(canvas, matrix, i);
            }
        }
        canvas.restore();
        xo1.a();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<gj>] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<gj>] */
    @Override // defpackage.gj
    public final void o(ho1 ho1Var, int i, List<ho1> list, ho1 ho1Var2) {
        for (int i2 = 0; i2 < this.y.size(); i2++) {
            ((gj) this.y.get(i2)).f(ho1Var, i, list, ho1Var2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList, java.util.List<gj>] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<gj>] */
    @Override // defpackage.gj
    public final void p(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        super.p(f);
        ej<Float, Float> ejVar = this.x;
        if (ejVar != null) {
            cx1 cx1Var = this.n.b;
            f = ((ejVar.f().floatValue() * this.o.b.m) - this.o.b.k) / ((cx1Var.l - cx1Var.k) + 0.01f);
        }
        if (this.x == null) {
            hp1 hp1Var = this.o;
            float f2 = hp1Var.n;
            cx1 cx1Var2 = hp1Var.b;
            f -= f2 / (cx1Var2.l - cx1Var2.k);
        }
        float f3 = this.o.m;
        if (f3 != 0.0f) {
            f /= f3;
        }
        int size = this.y.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((gj) this.y.get(size)).p(f);
            }
        }
    }
}
