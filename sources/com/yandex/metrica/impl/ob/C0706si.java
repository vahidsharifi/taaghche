package com.yandex.metrica.impl.ob;

import defpackage.p12;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.si, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0706si {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public C0706si(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0706si.class != obj.getClass()) {
            return false;
        }
        C0706si c0706si = (C0706si) obj;
        return this.a == c0706si.a && this.b == c0706si.b && this.c == c0706si.c && this.d == c0706si.d;
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.c;
        int i2 = (i + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.d;
        return i2 + ((int) (j4 ^ (j4 >>> 32)));
    }

    public String toString() {
        StringBuilder sbA = p12.a("CacheControl{cellsAroundTtl=");
        sbA.append(this.a);
        sbA.append(", wifiNetworksTtl=");
        sbA.append(this.b);
        sbA.append(", lastKnownLocationTtl=");
        sbA.append(this.c);
        sbA.append(", netInterfacesTtl=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }
}
