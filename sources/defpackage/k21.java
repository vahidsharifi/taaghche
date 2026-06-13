package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k21 implements hd3 {
    public final hd3 a;

    public k21(hd3 hd3Var) {
        if (hd3Var == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.a = hd3Var;
    }

    @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // defpackage.hd3
    public long f(fs fsVar, long j) {
        return this.a.f(fsVar, j);
    }

    @Override // defpackage.hd3
    public final ll3 timeout() {
        return this.a.timeout();
    }

    public final String toString() {
        return getClass().getSimpleName() + "(" + this.a.toString() + ")";
    }
}
