package defpackage;

import defpackage.x13;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class dh extends x13.a {
    public final long a;
    public final long b;
    public final Set<x13.b> c;

    public static final class b extends x13.a.AbstractC0199a {
        public Long a;
        public Long b;
        public Set<x13.b> c;

        @Override // x13.a.AbstractC0199a
        public final x13.a a() {
            String strA = this.a == null ? " delta" : "";
            if (this.b == null) {
                strA = th3.a(strA, " maxAllowedDelay");
            }
            if (this.c == null) {
                strA = th3.a(strA, " flags");
            }
            if (strA.isEmpty()) {
                return new dh(this.a.longValue(), this.b.longValue(), this.c, null);
            }
            throw new IllegalStateException(th3.a("Missing required properties:", strA));
        }

        @Override // x13.a.AbstractC0199a
        public final x13.a.AbstractC0199a b(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // x13.a.AbstractC0199a
        public final x13.a.AbstractC0199a c() {
            this.b = 86400000L;
            return this;
        }
    }

    public dh(long j, long j2, Set set, a aVar) {
        this.a = j;
        this.b = j2;
        this.c = set;
    }

    @Override // x13.a
    public final long b() {
        return this.a;
    }

    @Override // x13.a
    public final Set<x13.b> c() {
        return this.c;
    }

    @Override // x13.a
    public final long d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x13.a)) {
            return false;
        }
        x13.a aVar = (x13.a) obj;
        return this.a == aVar.b() && this.b == aVar.d() && this.c.equals(aVar.c());
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.b;
        return this.c.hashCode() ^ ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("ConfigValue{delta=");
        sbA.append(this.a);
        sbA.append(", maxAllowedDelay=");
        sbA.append(this.b);
        sbA.append(", flags=");
        sbA.append(this.c);
        sbA.append("}");
        return sbA.toString();
    }
}
