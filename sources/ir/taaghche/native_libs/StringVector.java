package ir.taaghche.native_libs;

/* JADX INFO: loaded from: classes3.dex */
public final class StringVector {
    public transient long a;
    public transient boolean b = true;

    public StringVector(long j) {
        this.a = j;
    }

    public final String a(int i) {
        return native_libsJNI.F1343dc074d3256965e09c62a562c53fc(this.a, this, i);
    }

    public final long b() {
        return native_libsJNI.Ff02405bd538392098e86fa1d6acbb7c4(this.a, this);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    native_libsJNI.F4435983c2490257d93f69277e5a53aed(j);
                }
                this.a = 0L;
            }
        }
    }
}
