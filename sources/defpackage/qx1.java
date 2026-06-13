package defpackage;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class qx1<V> {

    @Nullable
    public final V a;

    @Nullable
    public final Throwable b;

    public qx1(V v) {
        this.a = v;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qx1)) {
            return false;
        }
        qx1 qx1Var = (qx1) obj;
        V v = this.a;
        if (v != null && v.equals(qx1Var.a)) {
            return true;
        }
        Throwable th = this.b;
        if (th == null || qx1Var.b == null) {
            return false;
        }
        return th.toString().equals(this.b.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public qx1(Throwable th) {
        this.b = th;
        this.a = null;
    }
}
