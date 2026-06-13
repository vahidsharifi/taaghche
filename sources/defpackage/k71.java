package defpackage;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k71 implements r90 {
    public final String a;
    public final int b;
    public final m7 c;
    public final n7 d;
    public final q7 e;
    public final q7 f;
    public final l7 g;
    public final int h;
    public final int i;
    public final float j;
    public final List<l7> k;

    @Nullable
    public final l7 l;
    public final boolean m;

    /* JADX WARN: Incorrect types in method signature: (Ljava/lang/String;Ljava/lang/Object;Lm7;Ln7;Lq7;Lq7;Ll7;Ljava/lang/Object;Ljava/lang/Object;FLjava/util/List<Ll7;>;Ll7;Z)V */
    public k71(String str, int i, m7 m7Var, n7 n7Var, q7 q7Var, q7 q7Var2, l7 l7Var, int i2, int i3, float f, List list, @Nullable l7 l7Var2, boolean z) {
        this.a = str;
        this.b = i;
        this.c = m7Var;
        this.d = n7Var;
        this.e = q7Var;
        this.f = q7Var2;
        this.g = l7Var;
        this.h = i2;
        this.i = i3;
        this.j = f;
        this.k = list;
        this.l = l7Var2;
        this.m = z;
    }

    @Override // defpackage.r90
    public final b90 a(kx1 kx1Var, gj gjVar) {
        return new l71(kx1Var, gjVar, this);
    }
}
