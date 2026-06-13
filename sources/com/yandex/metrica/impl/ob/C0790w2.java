package com.yandex.metrica.impl.ob;

import defpackage.p12;
import defpackage.ry3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0790w2 {
    private final int a;
    private final int b;
    private final int c;
    private final float d;
    private final ry3 e;

    public C0790w2(int i, int i2, int i3, float f, ry3 ry3Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        this.e = ry3Var;
    }

    public final ry3 a() {
        return this.e;
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.b;
    }

    public final float d() {
        return this.d;
    }

    public final int e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0790w2)) {
            return false;
        }
        C0790w2 c0790w2 = (C0790w2) obj;
        return this.a == c0790w2.a && this.b == c0790w2.b && this.c == c0790w2.c && Float.compare(this.d, c0790w2.d) == 0 && defpackage.kb.a(this.e, c0790w2.e);
    }

    public int hashCode() {
        int iFloatToIntBits = (Float.floatToIntBits(this.d) + (((((this.a * 31) + this.b) * 31) + this.c) * 31)) * 31;
        ry3 ry3Var = this.e;
        return iFloatToIntBits + (ry3Var != null ? ry3Var.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA = p12.a("ScreenInfo(width=");
        sbA.append(this.a);
        sbA.append(", height=");
        sbA.append(this.b);
        sbA.append(", dpi=");
        sbA.append(this.c);
        sbA.append(", scaleFactor=");
        sbA.append(this.d);
        sbA.append(", deviceType=");
        sbA.append(this.e);
        sbA.append(")");
        return sbA.toString();
    }
}
