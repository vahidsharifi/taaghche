package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class q22 implements r90 {
    public final String a;
    public final int b;
    public final boolean c;

    public q22(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    @Override // defpackage.r90
    @Nullable
    public final b90 a(kx1 kx1Var, gj gjVar) {
        if (kx1Var.n) {
            return new r22(this);
        }
        tv1.b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("MergePaths{mode=");
        sbA.append(s31.d(this.b));
        sbA.append('}');
        return sbA.toString();
    }
}
