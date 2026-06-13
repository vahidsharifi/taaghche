package ir.taaghche.native_libs;

/* JADX INFO: loaded from: classes3.dex */
public final class ddcache {
    public transient long a;
    public transient boolean b;

    public ddcache(String str, String str2) {
        long jFbda19ef07a1328145daae7f16ea6da5b = native_libsJNI.Fbda19ef07a1328145daae7f16ea6da5b(str, str2);
        this.b = true;
        this.a = jFbda19ef07a1328145daae7f16ea6da5b;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    native_libsJNI.F6ec4b6dafe0b14de2d046c3a1d571370(j);
                }
                this.a = 0L;
            }
        }
    }
}
