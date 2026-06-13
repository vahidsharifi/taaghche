package defpackage;

import androidx.annotation.Nullable;
import defpackage.iv1;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class xg extends iv1 {
    public final long a;
    public final Integer b;
    public final long c;
    public final byte[] d;
    public final String e;
    public final long f;
    public final l82 g;

    public static final class a extends iv1.a {
        public Long a;
        public Integer b;
        public Long c;
        public byte[] d;
        public String e;
        public Long f;
        public l82 g;
    }

    public xg(long j, Integer num, long j2, byte[] bArr, String str, long j3, l82 l82Var) {
        this.a = j;
        this.b = num;
        this.c = j2;
        this.d = bArr;
        this.e = str;
        this.f = j3;
        this.g = l82Var;
    }

    @Override // defpackage.iv1
    @Nullable
    public final Integer a() {
        return this.b;
    }

    @Override // defpackage.iv1
    public final long b() {
        return this.a;
    }

    @Override // defpackage.iv1
    public final long c() {
        return this.c;
    }

    @Override // defpackage.iv1
    @Nullable
    public final l82 d() {
        return this.g;
    }

    @Override // defpackage.iv1
    @Nullable
    public final byte[] e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        Integer num;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof iv1)) {
            return false;
        }
        iv1 iv1Var = (iv1) obj;
        if (this.a == iv1Var.b() && ((num = this.b) != null ? num.equals(iv1Var.a()) : iv1Var.a() == null) && this.c == iv1Var.c()) {
            if (Arrays.equals(this.d, iv1Var instanceof xg ? ((xg) iv1Var).d : iv1Var.e()) && ((str = this.e) != null ? str.equals(iv1Var.f()) : iv1Var.f() == null) && this.f == iv1Var.g()) {
                l82 l82Var = this.g;
                if (l82Var == null) {
                    if (iv1Var.d() == null) {
                        return true;
                    }
                } else if (l82Var.equals(iv1Var.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.iv1
    @Nullable
    public final String f() {
        return this.e;
    }

    @Override // defpackage.iv1
    public final long g() {
        return this.f;
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j2 = this.c;
        int iHashCode2 = (((((i ^ iHashCode) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.d)) * 1000003;
        String str = this.e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j3 = this.f;
        int i2 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        l82 l82Var = this.g;
        return i2 ^ (l82Var != null ? l82Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("LogEvent{eventTimeMs=");
        sbA.append(this.a);
        sbA.append(", eventCode=");
        sbA.append(this.b);
        sbA.append(", eventUptimeMs=");
        sbA.append(this.c);
        sbA.append(", sourceExtension=");
        sbA.append(Arrays.toString(this.d));
        sbA.append(", sourceExtensionJsonProto3=");
        sbA.append(this.e);
        sbA.append(", timezoneOffsetSeconds=");
        sbA.append(this.f);
        sbA.append(", networkConnectionInfo=");
        sbA.append(this.g);
        sbA.append("}");
        return sbA.toString();
    }
}
