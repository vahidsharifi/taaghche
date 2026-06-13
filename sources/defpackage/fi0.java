package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fi0 extends y13 {
    public static final fi0 b = new fi0();

    public fi0() {
        super(sj3.b, sj3.c, sj3.d);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.ta0
    public final String toString() {
        return "Dispatchers.Default";
    }
}
