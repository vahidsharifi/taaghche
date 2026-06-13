package defpackage;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class wx3 {

    @NonNull
    public final py3 a;

    @NonNull
    public final String b;

    @NonNull
    public final String c;
    public final long d;
    public long e;

    public wx3(@NonNull py3 py3Var, @NonNull String str, @NonNull String str2, long j, long j2) {
        this.a = py3Var;
        this.b = str;
        this.c = str2;
        this.d = j;
        this.e = j2;
    }

    @NonNull
    public final String toString() {
        StringBuilder sbA = p12.a("BillingInfo{type=");
        sbA.append(this.a);
        sbA.append("sku='");
        sbA.append(this.b);
        sbA.append("'purchaseToken='");
        sbA.append(this.c);
        sbA.append("'purchaseTime=");
        sbA.append(this.d);
        sbA.append("sendTime=");
        return v1.d(sbA, this.e, "}");
    }
}
