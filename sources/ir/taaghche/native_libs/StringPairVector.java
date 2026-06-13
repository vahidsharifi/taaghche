package ir.taaghche.native_libs;

/* JADX INFO: loaded from: classes3.dex */
public final class StringPairVector {
    public transient long a;
    public transient boolean b = true;

    public StringPairVector(long j) {
        this.a = j;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    native_libsJNI.Fcf373e10a551dc0c78d8b22b6dfcd685(j);
                }
                this.a = 0L;
            }
        }
    }
}
