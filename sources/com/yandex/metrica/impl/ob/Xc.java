package com.yandex.metrica.impl.ob;

import androidx.annotation.Nullable;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class Xc {
    public final long a;
    public final float b;
    public final int c;
    public final int d;
    public final long e;
    public final int f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;

    @Nullable
    public final Hc m;

    @Nullable
    public final Hc n;

    @Nullable
    public final Hc o;

    @Nullable
    public final Hc p;

    @Nullable
    public final Mc q;

    public Xc(long j, float f, int i, int i2, long j2, int i3, boolean z, long j3, boolean z2, boolean z3, boolean z4, boolean z5, @Nullable Hc hc, @Nullable Hc hc2, @Nullable Hc hc3, @Nullable Hc hc4, @Nullable Mc mc) {
        this.a = j;
        this.b = f;
        this.c = i;
        this.d = i2;
        this.e = j2;
        this.f = i3;
        this.g = z;
        this.h = j3;
        this.i = z2;
        this.j = z3;
        this.k = z4;
        this.l = z5;
        this.m = hc;
        this.n = hc2;
        this.o = hc3;
        this.p = hc4;
        this.q = mc;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Xc.class != obj.getClass()) {
            return false;
        }
        Xc xc = (Xc) obj;
        if (this.a != xc.a || Float.compare(xc.b, this.b) != 0 || this.c != xc.c || this.d != xc.d || this.e != xc.e || this.f != xc.f || this.g != xc.g || this.h != xc.h || this.i != xc.i || this.j != xc.j || this.k != xc.k || this.l != xc.l) {
            return false;
        }
        Hc hc = this.m;
        if (hc == null ? xc.m != null : !hc.equals(xc.m)) {
            return false;
        }
        Hc hc2 = this.n;
        if (hc2 == null ? xc.n != null : !hc2.equals(xc.n)) {
            return false;
        }
        Hc hc3 = this.o;
        if (hc3 == null ? xc.o != null : !hc3.equals(xc.o)) {
            return false;
        }
        Hc hc4 = this.p;
        if (hc4 == null ? xc.p != null : !hc4.equals(xc.p)) {
            return false;
        }
        Mc mc = this.q;
        Mc mc2 = xc.q;
        return mc != null ? mc.equals(mc2) : mc2 == null;
    }

    public int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        float f = this.b;
        int iFloatToIntBits = (((((i + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.c) * 31) + this.d) * 31;
        long j2 = this.e;
        int i2 = (((((iFloatToIntBits + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f) * 31) + (this.g ? 1 : 0)) * 31;
        long j3 = this.h;
        int i3 = (((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.i ? 1 : 0)) * 31) + (this.j ? 1 : 0)) * 31) + (this.k ? 1 : 0)) * 31) + (this.l ? 1 : 0)) * 31;
        Hc hc = this.m;
        int iHashCode = (i3 + (hc != null ? hc.hashCode() : 0)) * 31;
        Hc hc2 = this.n;
        int iHashCode2 = (iHashCode + (hc2 != null ? hc2.hashCode() : 0)) * 31;
        Hc hc3 = this.o;
        int iHashCode3 = (iHashCode2 + (hc3 != null ? hc3.hashCode() : 0)) * 31;
        Hc hc4 = this.p;
        int iHashCode4 = (iHashCode3 + (hc4 != null ? hc4.hashCode() : 0)) * 31;
        Mc mc = this.q;
        return iHashCode4 + (mc != null ? mc.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA = p12.a("LocationArguments{updateTimeInterval=");
        sbA.append(this.a);
        sbA.append(", updateDistanceInterval=");
        sbA.append(this.b);
        sbA.append(", recordsCountToForceFlush=");
        sbA.append(this.c);
        sbA.append(", maxBatchSize=");
        sbA.append(this.d);
        sbA.append(", maxAgeToForceFlush=");
        sbA.append(this.e);
        sbA.append(", maxRecordsToStoreLocally=");
        sbA.append(this.f);
        sbA.append(", collectionEnabled=");
        sbA.append(this.g);
        sbA.append(", lbsUpdateTimeInterval=");
        sbA.append(this.h);
        sbA.append(", lbsCollectionEnabled=");
        sbA.append(this.i);
        sbA.append(", passiveCollectionEnabled=");
        sbA.append(this.j);
        sbA.append(", allCellsCollectingEnabled=");
        sbA.append(this.k);
        sbA.append(", connectedCellCollectingEnabled=");
        sbA.append(this.l);
        sbA.append(", wifiAccessConfig=");
        sbA.append(this.m);
        sbA.append(", lbsAccessConfig=");
        sbA.append(this.n);
        sbA.append(", gpsAccessConfig=");
        sbA.append(this.o);
        sbA.append(", passiveAccessConfig=");
        sbA.append(this.p);
        sbA.append(", gplConfig=");
        sbA.append(this.q);
        sbA.append('}');
        return sbA.toString();
    }
}
