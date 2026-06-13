package defpackage;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class xj2 implements r90 {
    public final String a;
    public final int b;
    public final l7 c;
    public final z7<PointF, PointF> d;
    public final l7 e;
    public final l7 f;
    public final l7 g;
    public final l7 h;
    public final l7 i;
    public final boolean j;

    /* JADX WARN: Incorrect types in method signature: (Ljava/lang/String;Ljava/lang/Object;Ll7;Lz7<Landroid/graphics/PointF;Landroid/graphics/PointF;>;Ll7;Ll7;Ll7;Ll7;Ll7;Z)V */
    public xj2(String str, int i, l7 l7Var, z7 z7Var, l7 l7Var2, l7 l7Var3, l7 l7Var4, l7 l7Var5, l7 l7Var6, boolean z) {
        this.a = str;
        this.b = i;
        this.c = l7Var;
        this.d = z7Var;
        this.e = l7Var2;
        this.f = l7Var3;
        this.g = l7Var4;
        this.h = l7Var5;
        this.i = l7Var6;
        this.j = z;
    }

    @Override // defpackage.r90
    public final b90 a(kx1 kx1Var, gj gjVar) {
        return new wj2(kx1Var, gjVar, this);
    }
}
