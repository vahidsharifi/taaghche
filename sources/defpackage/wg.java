package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wg extends du0 {
    public final long b;
    public final int c;
    public final int d;
    public final long e;
    public final int f;

    public wg(long j, int i, int i2, long j2, int i3) {
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = j2;
        this.f = i3;
    }

    @Override // defpackage.du0
    public final int a() {
        return this.d;
    }

    @Override // defpackage.du0
    public final long b() {
        return this.e;
    }

    @Override // defpackage.du0
    public final int c() {
        return this.c;
    }

    @Override // defpackage.du0
    public final int d() {
        return this.f;
    }

    @Override // defpackage.du0
    public final long e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof du0)) {
            return false;
        }
        du0 du0Var = (du0) obj;
        return this.b == du0Var.e() && this.c == du0Var.c() && this.d == du0Var.a() && this.e == du0Var.b() && this.f == du0Var.d();
    }

    public final int hashCode() {
        long j = this.b;
        int i = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003;
        long j2 = this.e;
        return this.f ^ ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("EventStoreConfig{maxStorageSizeInBytes=");
        sbA.append(this.b);
        sbA.append(", loadBatchSize=");
        sbA.append(this.c);
        sbA.append(", criticalSectionEnterTimeoutMs=");
        sbA.append(this.d);
        sbA.append(", eventCleanUpAge=");
        sbA.append(this.e);
        sbA.append(", maxBlobByteSizePerRow=");
        return o12.a(sbA, this.f, "}");
    }
}
