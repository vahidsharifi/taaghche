package ir.taaghche.native_libs;

/* JADX INFO: loaded from: classes.dex */
public class ePUB {
    public transient long a;
    public transient boolean b;

    public ePUB(String str, String str2, String str3) {
        long jFf7adceefba0733fb6b463a857b274fef = native_libsJNI.Ff7adceefba0733fb6b463a857b274fef(str, str2, str3);
        this.b = true;
        this.a = jFf7adceefba0733fb6b463a857b274fef;
    }

    public final synchronized void a() {
        long j = this.a;
        if (j != 0) {
            if (this.b) {
                this.b = false;
                native_libsJNI.F7601913b8c8981bd7042bade2d821e95(j);
            }
            this.a = 0L;
        }
    }

    public final void b(int i) {
        native_libsJNI.F03298c326601b622cb1dcb3c8285f7bf(this.a, this, i);
    }

    public final StringVector c() {
        return new StringVector(native_libsJNI.F19fe8d8ca547431d1216b935566e7239(this.a, this));
    }

    public final UIntPair d(String str) {
        return new UIntPair(native_libsJNI.F327b7b5327c3f1a2186869189d62c38b(this.a, this, str));
    }

    public final String g(String str, long j) {
        return native_libsJNI.Fa2e35898c4e130cb0959b0265d927ab7(this.a, this, str, j);
    }
}
