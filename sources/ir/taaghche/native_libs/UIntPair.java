package ir.taaghche.native_libs;

/* JADX INFO: loaded from: classes3.dex */
public final class UIntPair {
    public transient long a;
    public transient boolean b = true;

    public UIntPair(long j) {
        this.a = j;
    }

    public final long a() {
        return native_libsJNI.F8d0cb255f08532f1797f35747602e8cd(this.a, this);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    native_libsJNI.F5b03056044fe6449948259042e856e04(j);
                }
                this.a = 0L;
            }
        }
    }
}
