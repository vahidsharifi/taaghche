package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class my3 {

    @NonNull
    public final py3 a;

    @NonNull
    public final String b;
    public final int c;
    public final long d;

    @NonNull
    public final String e;
    public final long f;

    @Nullable
    public final iy3 g;
    public final int h;

    @Nullable
    public final iy3 i;

    @NonNull
    public final String j;

    @NonNull
    public final String k;
    public final long l;
    public final boolean m;

    @NonNull
    public final String n;

    public my3(@NonNull py3 py3Var, @NonNull String str, int i, long j, @NonNull String str2, long j2, @Nullable iy3 iy3Var, int i2, @Nullable iy3 iy3Var2, @NonNull String str3, @NonNull String str4, long j3, boolean z, @NonNull String str5) {
        this.a = py3Var;
        this.b = str;
        this.c = i;
        this.d = j;
        this.e = str2;
        this.f = j2;
        this.g = iy3Var;
        this.h = i2;
        this.i = iy3Var2;
        this.j = str3;
        this.k = str4;
        this.l = j3;
        this.m = z;
        this.n = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || my3.class != obj.getClass()) {
            return false;
        }
        my3 my3Var = (my3) obj;
        if (this.c != my3Var.c || this.d != my3Var.d || this.f != my3Var.f || this.h != my3Var.h || this.l != my3Var.l || this.m != my3Var.m || this.a != my3Var.a || !this.b.equals(my3Var.b) || !this.e.equals(my3Var.e)) {
            return false;
        }
        iy3 iy3Var = this.g;
        if (iy3Var == null ? my3Var.g != null : !iy3Var.equals(my3Var.g)) {
            return false;
        }
        iy3 iy3Var2 = this.i;
        if (iy3Var2 == null ? my3Var.i != null : !iy3Var2.equals(my3Var.i)) {
            return false;
        }
        if (this.j.equals(my3Var.j) && this.k.equals(my3Var.k)) {
            return this.n.equals(my3Var.n);
        }
        return false;
    }

    public final int hashCode() {
        int iA = (i0.a(this.b, this.a.hashCode() * 31, 31) + this.c) * 31;
        long j = this.d;
        int iA2 = i0.a(this.e, (iA + ((int) (j ^ (j >>> 32)))) * 31, 31);
        long j2 = this.f;
        int i = (iA2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        iy3 iy3Var = this.g;
        int iHashCode = (((i + (iy3Var != null ? iy3Var.hashCode() : 0)) * 31) + this.h) * 31;
        iy3 iy3Var2 = this.i;
        int iA3 = i0.a(this.k, i0.a(this.j, (iHashCode + (iy3Var2 != null ? iy3Var2.hashCode() : 0)) * 31, 31), 31);
        long j3 = this.l;
        return this.n.hashCode() + ((((iA3 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.m ? 1 : 0)) * 31);
    }

    @NonNull
    public final String toString() {
        StringBuilder sbA = p12.a("ProductInfo{type=");
        sbA.append(this.a);
        sbA.append(", sku='");
        s31.b(sbA, this.b, '\'', ", quantity=");
        sbA.append(this.c);
        sbA.append(", priceMicros=");
        sbA.append(this.d);
        sbA.append(", priceCurrency='");
        s31.b(sbA, this.e, '\'', ", introductoryPriceMicros=");
        sbA.append(this.f);
        sbA.append(", introductoryPricePeriod=");
        sbA.append(this.g);
        sbA.append(", introductoryPriceCycles=");
        sbA.append(this.h);
        sbA.append(", subscriptionPeriod=");
        sbA.append(this.i);
        sbA.append(", signature='");
        s31.b(sbA, this.j, '\'', ", purchaseToken='");
        s31.b(sbA, this.k, '\'', ", purchaseTime=");
        sbA.append(this.l);
        sbA.append(", autoRenewing=");
        sbA.append(this.m);
        sbA.append(", purchaseOriginalJson='");
        sbA.append(this.n);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }
}
