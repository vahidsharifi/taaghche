package ir.taaghche.native_libs;

/* JADX INFO: loaded from: classes3.dex */
public class pcache {
    public transient long a;
    public transient boolean b;

    public pcache(String str, String str2) {
        long jF63710a56b3641e1e6b1723b267745275 = native_libsJNI.F63710a56b3641e1e6b1723b267745275(str, str2);
        this.b = true;
        this.a = jF63710a56b3641e1e6b1723b267745275;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.a;
            if (j != 0) {
                if (this.b) {
                    this.b = false;
                    native_libsJNI.F94ef4713bbc27a521d7eb111b89d1b77(j);
                }
                this.a = 0L;
            }
        }
    }
}
