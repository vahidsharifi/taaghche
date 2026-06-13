package defpackage;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class hp1 {
    public final List<r90> a;
    public final cx1 b;
    public final String c;
    public final long d;
    public final int e;
    public final long f;

    @Nullable
    public final String g;
    public final List<h02> h;
    public final x7 i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final int o;
    public final int p;

    @Nullable
    public final u7 q;

    @Nullable
    public final v7 r;

    @Nullable
    public final l7 s;
    public final List<oo1<Float>> t;
    public final int u;
    public final boolean v;

    /* JADX WARN: Incorrect types in method signature: (Ljava/util/List<Lr90;>;Lcx1;Ljava/lang/String;JLjava/lang/Object;JLjava/lang/String;Ljava/util/List<Lh02;>;Lx7;IIIFFIILu7;Lv7;Ljava/util/List<Loo1<Ljava/lang/Float;>;>;Ljava/lang/Object;Ll7;Z)V */
    public hp1(List list, cx1 cx1Var, String str, long j, int i, long j2, @Nullable String str2, List list2, x7 x7Var, int i2, int i3, int i4, float f, float f2, int i5, int i6, @Nullable u7 u7Var, @Nullable v7 v7Var, List list3, int i7, @Nullable l7 l7Var, boolean z) {
        this.a = list;
        this.b = cx1Var;
        this.c = str;
        this.d = j;
        this.e = i;
        this.f = j2;
        this.g = str2;
        this.h = list2;
        this.i = x7Var;
        this.j = i2;
        this.k = i3;
        this.l = i4;
        this.m = f;
        this.n = f2;
        this.o = i5;
        this.p = i6;
        this.q = u7Var;
        this.r = v7Var;
        this.t = list3;
        this.u = i7;
        this.s = l7Var;
        this.v = z;
    }

    public final String a(String str) {
        StringBuilder sbA = p12.a(str);
        sbA.append(this.c);
        sbA.append("\n");
        hp1 hp1VarD = this.b.d(this.f);
        if (hp1VarD != null) {
            sbA.append("\t\tParents: ");
            sbA.append(hp1VarD.c);
            hp1 hp1VarD2 = this.b.d(hp1VarD.f);
            while (hp1VarD2 != null) {
                sbA.append("->");
                sbA.append(hp1VarD2.c);
                hp1VarD2 = this.b.d(hp1VarD2.f);
            }
            sbA.append(str);
            sbA.append("\n");
        }
        if (!this.h.isEmpty()) {
            sbA.append(str);
            sbA.append("\tMasks: ");
            sbA.append(this.h.size());
            sbA.append("\n");
        }
        if (this.j != 0 && this.k != 0) {
            sbA.append(str);
            sbA.append("\tBackground: ");
            sbA.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(this.j), Integer.valueOf(this.k), Integer.valueOf(this.l)));
        }
        if (!this.a.isEmpty()) {
            sbA.append(str);
            sbA.append("\tShapes:\n");
            for (r90 r90Var : this.a) {
                sbA.append(str);
                sbA.append("\t\t");
                sbA.append(r90Var);
                sbA.append("\n");
            }
        }
        return sbA.toString();
    }

    public final String toString() {
        return a("");
    }
}
