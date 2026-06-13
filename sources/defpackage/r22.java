package defpackage;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.graphics.Path;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(19)
public final class r22 implements nf2, q71 {
    public final Path a = new Path();
    public final Path b = new Path();
    public final Path c = new Path();
    public final List<nf2> d = new ArrayList();
    public final q22 e;

    public r22(q22 q22Var) {
        if (Build.VERSION.SDK_INT < 19) {
            throw new IllegalStateException("Merge paths are not supported pre-KitKat.");
        }
        q22Var.getClass();
        this.e = q22Var;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<nf2>] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList, java.util.List<nf2>] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList, java.util.List<nf2>] */
    @TargetApi(19)
    public final void a(Path.Op op) {
        Matrix matrixE;
        Matrix matrixE2;
        this.b.reset();
        this.a.reset();
        for (int size = this.d.size() - 1; size >= 1; size--) {
            nf2 nf2Var = (nf2) this.d.get(size);
            if (nf2Var instanceof j90) {
                j90 j90Var = (j90) nf2Var;
                ArrayList arrayList = (ArrayList) j90Var.d();
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    Path path = ((nf2) arrayList.get(size2)).getPath();
                    xn3 xn3Var = j90Var.k;
                    if (xn3Var != null) {
                        matrixE2 = xn3Var.e();
                    } else {
                        j90Var.c.reset();
                        matrixE2 = j90Var.c;
                    }
                    path.transform(matrixE2);
                    this.b.addPath(path);
                }
            } else {
                this.b.addPath(nf2Var.getPath());
            }
        }
        int i = 0;
        nf2 nf2Var2 = (nf2) this.d.get(0);
        if (nf2Var2 instanceof j90) {
            j90 j90Var2 = (j90) nf2Var2;
            List<nf2> listD = j90Var2.d();
            while (true) {
                ArrayList arrayList2 = (ArrayList) listD;
                if (i >= arrayList2.size()) {
                    break;
                }
                Path path2 = ((nf2) arrayList2.get(i)).getPath();
                xn3 xn3Var2 = j90Var2.k;
                if (xn3Var2 != null) {
                    matrixE = xn3Var2.e();
                } else {
                    j90Var2.c.reset();
                    matrixE = j90Var2.c;
                }
                path2.transform(matrixE);
                this.a.addPath(path2);
                i++;
            }
        } else {
            this.a.set(nf2Var2.getPath());
        }
        this.c.op(this.a, this.b, op);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<nf2>] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<nf2>] */
    @Override // defpackage.b90
    public final void b(List<b90> list, List<b90> list2) {
        for (int i = 0; i < this.d.size(); i++) {
            ((nf2) this.d.get(i)).b(list, list2);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<nf2>] */
    @Override // defpackage.q71
    public final void d(ListIterator<b90> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            b90 b90VarPrevious = listIterator.previous();
            if (b90VarPrevious instanceof nf2) {
                this.d.add((nf2) b90VarPrevious);
                listIterator.remove();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<nf2>] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList, java.util.List<nf2>] */
    @Override // defpackage.nf2
    public final Path getPath() {
        this.c.reset();
        q22 q22Var = this.e;
        if (q22Var.c) {
            return this.c;
        }
        int iB = t6.b(q22Var.b);
        if (iB == 0) {
            for (int i = 0; i < this.d.size(); i++) {
                this.c.addPath(((nf2) this.d.get(i)).getPath());
            }
        } else if (iB == 1) {
            a(Path.Op.UNION);
        } else if (iB == 2) {
            a(Path.Op.REVERSE_DIFFERENCE);
        } else if (iB == 3) {
            a(Path.Op.INTERSECT);
        } else if (iB == 4) {
            a(Path.Op.XOR);
        }
        return this.c;
    }
}
