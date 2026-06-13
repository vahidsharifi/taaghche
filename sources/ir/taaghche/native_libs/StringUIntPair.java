package ir.taaghche.native_libs;

/* JADX INFO: loaded from: classes3.dex */
public final class StringUIntPair {
    public transient long a;
    public transient boolean b;

    public StringUIntPair(long j, boolean z) {
        this.b = z;
        this.a = j;
    }

    public final String a() {
        return native_libsJNI.F2d81f8062312b186fb665ee6d467ff38(this.a, this);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    native_libsJNI.F524935675d1d9bbe689b963859614f9e(j);
                }
                this.a = 0L;
            }
        }
    }

    public StringUIntPair() {
        this(native_libsJNI.F8aced589f5ec93d9418bfd350240416f(), true);
    }
}
