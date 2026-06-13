package defpackage;

import androidx.annotation.Nullable;
import com.google.firebase.encoders.annotations.Encodable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class yg extends kv1 {
    public final long a;
    public final long b;
    public final l40 c;
    public final Integer d;
    public final String e;
    public final List<iv1> f;
    public final wm2 g;

    public yg(long j, long j2, l40 l40Var, Integer num, String str, List list, wm2 wm2Var, a aVar) {
        this.a = j;
        this.b = j2;
        this.c = l40Var;
        this.d = num;
        this.e = str;
        this.f = list;
        this.g = wm2Var;
    }

    @Override // defpackage.kv1
    @Nullable
    public final l40 a() {
        return this.c;
    }

    @Override // defpackage.kv1
    @Nullable
    @Encodable.Field(name = "logEvent")
    public final List<iv1> b() {
        return this.f;
    }

    @Override // defpackage.kv1
    @Nullable
    public final Integer c() {
        return this.d;
    }

    @Override // defpackage.kv1
    @Nullable
    public final String d() {
        return this.e;
    }

    @Override // defpackage.kv1
    @Nullable
    public final wm2 e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        l40 l40Var;
        Integer num;
        String str;
        List<iv1> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kv1)) {
            return false;
        }
        kv1 kv1Var = (kv1) obj;
        if (this.a == kv1Var.f() && this.b == kv1Var.g() && ((l40Var = this.c) != null ? l40Var.equals(kv1Var.a()) : kv1Var.a() == null) && ((num = this.d) != null ? num.equals(kv1Var.c()) : kv1Var.c() == null) && ((str = this.e) != null ? str.equals(kv1Var.d()) : kv1Var.d() == null) && ((list = this.f) != null ? list.equals(kv1Var.b()) : kv1Var.b() == null)) {
            wm2 wm2Var = this.g;
            if (wm2Var == null) {
                if (kv1Var.e() == null) {
                    return true;
                }
            } else if (wm2Var.equals(kv1Var.e())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.kv1
    public final long f() {
        return this.a;
    }

    @Override // defpackage.kv1
    public final long g() {
        return this.b;
    }

    public final int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        l40 l40Var = this.c;
        int iHashCode = (i ^ (l40Var == null ? 0 : l40Var.hashCode())) * 1000003;
        Integer num = this.d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<iv1> list = this.f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        wm2 wm2Var = this.g;
        return iHashCode4 ^ (wm2Var != null ? wm2Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("LogRequest{requestTimeMs=");
        sbA.append(this.a);
        sbA.append(", requestUptimeMs=");
        sbA.append(this.b);
        sbA.append(", clientInfo=");
        sbA.append(this.c);
        sbA.append(", logSource=");
        sbA.append(this.d);
        sbA.append(", logSourceName=");
        sbA.append(this.e);
        sbA.append(", logEvents=");
        sbA.append(this.f);
        sbA.append(", qosTier=");
        sbA.append(this.g);
        sbA.append("}");
        return sbA.toString();
    }
}
