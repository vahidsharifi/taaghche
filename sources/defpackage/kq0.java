package defpackage;

import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class kq0 {
    public final nq0 a;
    public final byte[] b;

    public kq0(@NonNull nq0 nq0Var, @NonNull byte[] bArr) {
        if (nq0Var == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.a = nq0Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kq0)) {
            return false;
        }
        kq0 kq0Var = (kq0) obj;
        if (this.a.equals(kq0Var.a)) {
            return Arrays.equals(this.b, kq0Var.b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("EncodedPayload{encoding=");
        sbA.append(this.a);
        sbA.append(", bytes=[...]}");
        return sbA.toString();
    }
}
