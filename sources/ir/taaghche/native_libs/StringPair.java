package ir.taaghche.native_libs;

/* JADX INFO: loaded from: classes3.dex */
public final class StringPair {
    public transient long a;
    public transient boolean b = false;

    public StringPair(long j) {
        this.a = j;
    }

    public final String a() {
        return native_libsJNI.F3398241ba27c2b34e139673bf6938824(this.a, this);
    }

    public final String b() {
        return native_libsJNI.F9a1076648caba4154d307cc892baf348(this.a, this);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    native_libsJNI.Fd131024a559dcb21825878faa88f9005(j);
                }
                this.a = 0L;
            }
        }
    }
}
