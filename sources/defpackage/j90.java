package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import defpackage.ej;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j90 implements ao0, nf2, ej.a, io1 {
    public ap1 a;
    public RectF b;
    public final Matrix c;
    public final Path d;
    public final RectF e;
    public final String f;
    public final boolean g;
    public final List<b90> h;
    public final kx1 i;

    @Nullable
    public List<nf2> j;

    @Nullable
    public xn3 k;

    public j90(kx1 kx1Var, gj gjVar, p93 p93Var) {
        x7 x7Var;
        String str = p93Var.a;
        boolean z = p93Var.c;
        List<r90> list = p93Var.b;
        ArrayList arrayList = new ArrayList(list.size());
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            b90 b90VarA = list.get(i2).a(kx1Var, gjVar);
            if (b90VarA != null) {
                arrayList.add(b90VarA);
            }
        }
        List<r90> list2 = p93Var.b;
        while (true) {
            if (i >= list2.size()) {
                x7Var = null;
                break;
            }
            r90 r90Var = list2.get(i);
            if (r90Var instanceof x7) {
                x7Var = (x7) r90Var;
                break;
            }
            i++;
        }
        this(kx1Var, gjVar, str, z, arrayList, x7Var);
    }

    @Override // ej.a
    public final void a() {
        this.i.invalidateSelf();
    }

    @Override // defpackage.b90
    public final void b(List<b90> list, List<b90> list2) {
        ArrayList arrayList = new ArrayList(this.h.size() + list.size());
        arrayList.addAll(list);
        int size = this.h.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            b90 b90Var = this.h.get(size);
            b90Var.b(arrayList, this.h.subList(0, size));
            arrayList.add(b90Var);
        }
    }

    @Override // defpackage.ao0
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        this.c.set(matrix);
        xn3 xn3Var = this.k;
        if (xn3Var != null) {
            this.c.preConcat(xn3Var.e());
        }
        this.e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.h.size() - 1; size >= 0; size--) {
            b90 b90Var = this.h.get(size);
            if (b90Var instanceof ao0) {
                ((ao0) b90Var).c(this.e, this.c, z);
                rectF.union(this.e);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList, java.util.List<nf2>] */
    public final List<nf2> d() {
        if (this.j == null) {
            this.j = new ArrayList();
            for (int i = 0; i < this.h.size(); i++) {
                b90 b90Var = this.h.get(i);
                if (b90Var instanceof nf2) {
                    this.j.add((nf2) b90Var);
                }
            }
        }
        return this.j;
    }

    @Override // defpackage.io1
    public final <T> void e(T t, @Nullable ux1<T> ux1Var) {
        xn3 xn3Var = this.k;
        if (xn3Var != null) {
            xn3Var.c(t, ux1Var);
        }
    }

    @Override // defpackage.io1
    public final void f(ho1 ho1Var, int i, List<ho1> list, ho1 ho1Var2) {
        if (ho1Var.e(this.f, i)) {
            if (!"__container".equals(this.f)) {
                ho1Var2 = ho1Var2.a(this.f);
                if (ho1Var.c(this.f, i)) {
                    list.add(ho1Var2.g(this));
                }
            }
            if (ho1Var.f(this.f, i)) {
                int iD = ho1Var.d(this.f, i) + i;
                for (int i2 = 0; i2 < this.h.size(); i2++) {
                    b90 b90Var = this.h.get(i2);
                    if (b90Var instanceof io1) {
                        ((io1) b90Var).f(ho1Var, iD, list, ho1Var2);
                    }
                }
            }
        }
    }

    @Override // defpackage.ao0
    public final void g(Canvas canvas, Matrix matrix, int i) {
        boolean z;
        if (this.g) {
            return;
        }
        this.c.set(matrix);
        xn3 xn3Var = this.k;
        if (xn3Var != null) {
            this.c.preConcat(xn3Var.e());
            i = (int) (((((this.k.j == null ? 100 : r7.f().intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        boolean z2 = false;
        if (this.i.r) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= this.h.size()) {
                    z = false;
                    break;
                } else {
                    if ((this.h.get(i2) instanceof ao0) && (i3 = i3 + 1) >= 2) {
                        z = true;
                        break;
                    }
                    i2++;
                }
            }
            if (z && i != 255) {
                z2 = true;
            }
        }
        if (z2) {
            this.b.set(0.0f, 0.0f, 0.0f, 0.0f);
            c(this.b, this.c, true);
            this.a.setAlpha(i);
            ys3.g(canvas, this.b, this.a, 31);
        }
        if (z2) {
            i = 255;
        }
        for (int size = this.h.size() - 1; size >= 0; size--) {
            b90 b90Var = this.h.get(size);
            if (b90Var instanceof ao0) {
                ((ao0) b90Var).g(canvas, this.c, i);
            }
        }
        if (z2) {
            canvas.restore();
        }
    }

    @Override // defpackage.b90
    public final String getName() {
        return this.f;
    }

    @Override // defpackage.nf2
    public final Path getPath() {
        this.c.reset();
        xn3 xn3Var = this.k;
        if (xn3Var != null) {
            this.c.set(xn3Var.e());
        }
        this.d.reset();
        if (this.g) {
            return this.d;
        }
        for (int size = this.h.size() - 1; size >= 0; size--) {
            b90 b90Var = this.h.get(size);
            if (b90Var instanceof nf2) {
                this.d.addPath(((nf2) b90Var).getPath(), this.c);
            }
        }
        return this.d;
    }

    public j90(kx1 kx1Var, gj gjVar, String str, boolean z, List<b90> list, @Nullable x7 x7Var) {
        this.a = new ap1();
        this.b = new RectF();
        this.c = new Matrix();
        this.d = new Path();
        this.e = new RectF();
        this.f = str;
        this.i = kx1Var;
        this.g = z;
        this.h = list;
        if (x7Var != null) {
            xn3 xn3Var = new xn3(x7Var);
            this.k = xn3Var;
            xn3Var.a(gjVar);
            this.k.b(this);
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            b90 b90Var = list.get(size);
            if (b90Var instanceof q71) {
                arrayList.add((q71) b90Var);
            }
        }
        int size2 = arrayList.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                return;
            } else {
                ((q71) arrayList.get(size2)).d(list.listIterator(list.size()));
            }
        }
    }
}
