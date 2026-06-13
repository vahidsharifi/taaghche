package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qg extends uh {
    public final int a;
    public final long b;

    public qg(int i, long j) {
        if (i == 0) {
            throw new NullPointerException("Null status");
        }
        this.a = i;
        this.b = j;
    }

    @Override // defpackage.uh
    public final long b() {
        return this.b;
    }

    @Override // defpackage.uh
    public final int c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uh)) {
            return false;
        }
        uh uhVar = (uh) obj;
        return t6.a(this.a, uhVar.c()) && this.b == uhVar.b();
    }

    public final int hashCode() {
        int iB = (t6.b(this.a) ^ 1000003) * 1000003;
        long j = this.b;
        return iB ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sbA = p12.a("BackendResponse{status=");
        sbA.append(th.i(this.a));
        sbA.append(", nextRequestWaitMillis=");
        return v1.d(sbA, this.b, "}");
    }
}
