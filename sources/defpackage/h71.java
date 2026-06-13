package defpackage;

import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class h71 implements r90 {
    public final int a;
    public final Path.FillType b;
    public final m7 c;
    public final n7 d;
    public final q7 e;
    public final q7 f;
    public final String g;
    public final boolean h;

    public h71(String str, int i, Path.FillType fillType, m7 m7Var, n7 n7Var, q7 q7Var, q7 q7Var2, boolean z) {
        this.a = i;
        this.b = fillType;
        this.c = m7Var;
        this.d = n7Var;
        this.e = q7Var;
        this.f = q7Var2;
        this.g = str;
        this.h = z;
    }

    @Override // defpackage.r90
    public final b90 a(kx1 kx1Var, gj gjVar) {
        return new i71(kx1Var, gjVar, this);
    }
}
