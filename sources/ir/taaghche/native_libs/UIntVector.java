package ir.taaghche.native_libs;

/* JADX INFO: loaded from: classes3.dex */
public final class UIntVector {
    public transient long a;
    public transient boolean b = true;

    public UIntVector(long j) {
        this.a = j;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    native_libsJNI.Ffef1ffd53d88998d4110d9c033d5a1e7(j);
                }
                this.a = 0L;
            }
        }
    }
}
