package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class rv2 implements r90 {
    public final String a;
    public final l7 b;
    public final l7 c;
    public final x7 d;
    public final boolean e;

    public rv2(String str, l7 l7Var, l7 l7Var2, x7 x7Var, boolean z) {
        this.a = str;
        this.b = l7Var;
        this.c = l7Var2;
        this.d = x7Var;
        this.e = z;
    }

    @Override // defpackage.r90
    @Nullable
    public final b90 a(kx1 kx1Var, gj gjVar) {
        return new sv2(kx1Var, gjVar, this);
    }
}
