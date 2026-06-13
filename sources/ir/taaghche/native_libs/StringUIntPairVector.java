package ir.taaghche.native_libs;

/* JADX INFO: loaded from: classes3.dex */
public final class StringUIntPairVector {
    public transient long a;
    public transient boolean b = true;

    public StringUIntPairVector(long j) {
        this.a = j;
    }

    public final StringUIntPair a(int i) {
        return new StringUIntPair(native_libsJNI.F0425c472acb7b4798c38fe6822d98836(this.a, this, i), false);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    native_libsJNI.Fe141769cd4ea2c31bc00ac13c612833a(j);
                }
                this.a = 0L;
            }
        }
    }
}
