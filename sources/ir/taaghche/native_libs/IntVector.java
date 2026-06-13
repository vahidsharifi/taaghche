package ir.taaghche.native_libs;

/* JADX INFO: loaded from: classes3.dex */
public final class IntVector {
    public transient long a;
    public transient boolean b = true;

    public IntVector(long j) {
        this.a = j;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    native_libsJNI.F2478d3a8498f33bcfc902e7c260d387d(j);
                }
                this.a = 0L;
            }
        }
    }
}
