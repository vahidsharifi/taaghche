package defpackage;

import androidx.annotation.Nullable;
import defpackage.vt0;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class vg extends vt0 {
    public final String a;
    public final Integer b;
    public final kq0 c;
    public final long d;
    public final long e;
    public final Map<String, String> f;

    public static final class b extends vt0.a {
        public String a;
        public Integer b;
        public kq0 c;
        public Long d;
        public Long e;
        public Map<String, String> f;

        @Override // vt0.a
        public final vt0 c() {
            String strA = this.a == null ? " transportName" : "";
            if (this.c == null) {
                strA = th3.a(strA, " encodedPayload");
            }
            if (this.d == null) {
                strA = th3.a(strA, " eventMillis");
            }
            if (this.e == null) {
                strA = th3.a(strA, " uptimeMillis");
            }
            if (this.f == null) {
                strA = th3.a(strA, " autoMetadata");
            }
            if (strA.isEmpty()) {
                return new vg(this.a, this.b, this.c, this.d.longValue(), this.e.longValue(), this.f, null);
            }
            throw new IllegalStateException(th3.a("Missing required properties:", strA));
        }

        @Override // vt0.a
        public final Map<String, String> d() {
            Map<String, String> map = this.f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        public final vt0.a e(kq0 kq0Var) {
            if (kq0Var == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.c = kq0Var;
            return this;
        }

        public final vt0.a f(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        public final vt0.a g(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.a = str;
            return this;
        }

        public final vt0.a h(long j) {
            this.e = Long.valueOf(j);
            return this;
        }
    }

    public vg(String str, Integer num, kq0 kq0Var, long j, long j2, Map map, a aVar) {
        this.a = str;
        this.b = num;
        this.c = kq0Var;
        this.d = j;
        this.e = j2;
        this.f = map;
    }

    @Override // defpackage.vt0
    public final Map<String, String> b() {
        return this.f;
    }

    @Override // defpackage.vt0
    @Nullable
    public final Integer c() {
        return this.b;
    }

    @Override // defpackage.vt0
    public final kq0 d() {
        return this.c;
    }

    @Override // defpackage.vt0
    public final long e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vt0)) {
            return false;
        }
        vt0 vt0Var = (vt0) obj;
        return this.a.equals(vt0Var.g()) && ((num = this.b) != null ? num.equals(vt0Var.c()) : vt0Var.c() == null) && this.c.equals(vt0Var.d()) && this.d == vt0Var.e() && this.e == vt0Var.h() && this.f.equals(vt0Var.b());
    }

    @Override // defpackage.vt0
    public final String g() {
        return this.a;
    }

    @Override // defpackage.vt0
    public final long h() {
        return this.e;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = p12.a("EventInternal{transportName=");
        sbA.append(this.a);
        sbA.append(", code=");
        sbA.append(this.b);
        sbA.append(", encodedPayload=");
        sbA.append(this.c);
        sbA.append(", eventMillis=");
        sbA.append(this.d);
        sbA.append(", uptimeMillis=");
        sbA.append(this.e);
        sbA.append(", autoMetadata=");
        sbA.append(this.f);
        sbA.append("}");
        return sbA.toString();
    }
}
