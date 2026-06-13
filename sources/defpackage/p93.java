package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p93 implements r90 {
    public final String a;
    public final List<r90> b;
    public final boolean c;

    public p93(String str, List<r90> list, boolean z) {
        this.a = str;
        this.b = list;
        this.c = z;
    }

    @Override // defpackage.r90
    public final b90 a(kx1 kx1Var, gj gjVar) {
        return new j90(kx1Var, gjVar, this);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("ShapeGroup{name='");
        sbA.append(this.a);
        sbA.append("' Shapes: ");
        sbA.append(Arrays.toString(this.b.toArray()));
        sbA.append('}');
        return sbA.toString();
    }
}
