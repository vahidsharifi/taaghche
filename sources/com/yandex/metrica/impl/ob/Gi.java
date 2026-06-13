package com.yandex.metrica.impl.ob;

import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class Gi {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public Gi(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Gi.class != obj.getClass()) {
            return false;
        }
        Gi gi = (Gi) obj;
        return this.a == gi.a && this.b == gi.b && this.c == gi.c && this.d == gi.d;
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
        StringBuilder sbA = p12.a("SdkFingerprintingConfig{minCollectingInterval=");
        sbA.append(this.a);
        sbA.append(", minFirstCollectingDelay=");
        sbA.append(this.b);
        sbA.append(", minCollectingDelayAfterLaunch=");
        sbA.append(this.c);
        sbA.append(", minRequestRetryInterval=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }
}
