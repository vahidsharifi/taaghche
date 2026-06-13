package com.yandex.metrica.identifiers.impl;

import defpackage.kb;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public final class f {
    public final String a;
    public final String b;
    public final Boolean c;

    public f(String str, String str2, Boolean bool) {
        this.a = str;
        this.b = str2;
        this.c = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kb.a(this.a, fVar.a) && kb.a(this.b, fVar.b) && kb.a(this.c, fVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool = this.c;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("AdsIdInfo(provider=");
        sbA.append(this.a);
        sbA.append(", advId=");
        sbA.append(this.b);
        sbA.append(", limitedAdTracking=");
        sbA.append(this.c);
        sbA.append(")");
        return sbA.toString();
    }
}
