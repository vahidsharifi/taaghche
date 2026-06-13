package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j21 implements dc3 {
    public final dc3 a;

    public j21(dc3 dc3Var) {
        if (dc3Var == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.a = dc3Var;
    }

    @Override // defpackage.dc3, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // defpackage.dc3, java.io.Flushable
    public void flush() {
        this.a.flush();
    }

    @Override // defpackage.dc3
    public final ll3 timeout() {
        return this.a.timeout();
    }

    public final String toString() {
        return getClass().getSimpleName() + "(" + this.a.toString() + ")";
    }

    @Override // defpackage.dc3
    public void write(fs fsVar, long j) {
        this.a.write(fsVar, j);
    }
}
