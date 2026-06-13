package defpackage;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class aa3 implements r90 {
    public final String a;

    @Nullable
    public final l7 b;
    public final List<l7> c;
    public final k7 d;
    public final n7 e;
    public final l7 f;
    public final int g;
    public final int h;
    public final float i;
    public final boolean j;

    /* JADX WARN: Incorrect types in method signature: (Ljava/lang/String;Ll7;Ljava/util/List<Ll7;>;Lk7;Ln7;Ll7;Ljava/lang/Object;Ljava/lang/Object;FZ)V */
    public aa3(String str, @Nullable l7 l7Var, List list, k7 k7Var, n7 n7Var, l7 l7Var2, int i, int i2, float f, boolean z) {
        this.a = str;
        this.b = l7Var;
        this.c = list;
        this.d = k7Var;
        this.e = n7Var;
        this.f = l7Var2;
        this.g = i;
        this.h = i2;
        this.i = f;
        this.j = z;
    }

    @Override // defpackage.r90
    public final b90 a(kx1 kx1Var, gj gjVar) {
        return new fg3(kx1Var, gjVar, this);
    }
}
