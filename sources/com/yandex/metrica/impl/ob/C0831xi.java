package com.yandex.metrica.impl.ob;

import defpackage.p12;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0831xi {
    private final String a;
    private final int b;
    private final int c;
    private final boolean d;
    private final boolean e;

    public C0831xi(String str, int i, int i2, boolean z, boolean z2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final boolean d() {
        return this.d;
    }

    public final boolean e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0831xi)) {
            return false;
        }
        C0831xi c0831xi = (C0831xi) obj;
        return defpackage.kb.a(this.a, c0831xi.a) && this.b == c0831xi.b && this.c == c0831xi.c && this.d == c0831xi.d && this.e == c0831xi.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        String str = this.a;
        int iHashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.b) * 31) + this.c) * 31;
        boolean z = this.d;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.e;
        return i + (z2 ? 1 : z2);
    }

    public String toString() {
        StringBuilder sbA = p12.a("EgressConfig(url=");
        sbA.append(this.a);
        sbA.append(", repeatedDelay=");
        sbA.append(this.b);
        sbA.append(", randomDelayWindow=");
        sbA.append(this.c);
        sbA.append(", isBackgroundAllowed=");
        sbA.append(this.d);
        sbA.append(", isDiagnosticsEnabled=");
        sbA.append(this.e);
        sbA.append(")");
        return sbA.toString();
    }
}
