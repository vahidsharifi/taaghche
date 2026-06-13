package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zg extends lv1 {
    public final long a;

    public zg(long j) {
        this.a = j;
    }

    @Override // defpackage.lv1
    public final long b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof lv1) && this.a == ((lv1) obj).b();
    }

    public final int hashCode() {
        long j = this.a;
        return 1000003 ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return v1.d(p12.a("LogResponse{nextRequestWaitMillis="), this.a, "}");
    }
}
