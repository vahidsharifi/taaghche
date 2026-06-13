package defpackage;

import android.graphics.Path;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class n93 implements r90 {
    public final boolean a;
    public final Path.FillType b;
    public final String c;

    @Nullable
    public final k7 d;

    @Nullable
    public final n7 e;
    public final boolean f;

    public n93(String str, boolean z, Path.FillType fillType, @Nullable k7 k7Var, @Nullable n7 n7Var, boolean z2) {
        this.c = str;
        this.a = z;
        this.b = fillType;
        this.d = k7Var;
        this.e = n7Var;
        this.f = z2;
    }

    @Override // defpackage.r90
    public final b90 a(kx1 kx1Var, gj gjVar) {
        return new oy0(kx1Var, gjVar, this);
    }

    public final String toString() {
        return p0.b(p12.a("ShapeFill{color=, fillEnabled="), this.a, '}');
    }
}
