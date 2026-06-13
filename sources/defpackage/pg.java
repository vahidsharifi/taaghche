package defpackage;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class pg extends sh {
    public final Iterable<vt0> a;
    public final byte[] b;

    public pg(Iterable iterable, byte[] bArr, a aVar) {
        this.a = iterable;
        this.b = bArr;
    }

    @Override // defpackage.sh
    public final Iterable<vt0> a() {
        return this.a;
    }

    @Override // defpackage.sh
    @Nullable
    public final byte[] b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sh)) {
            return false;
        }
        sh shVar = (sh) obj;
        if (this.a.equals(shVar.a())) {
            if (Arrays.equals(this.b, shVar instanceof pg ? ((pg) shVar).b : shVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("BackendRequest{events=");
        sbA.append(this.a);
        sbA.append(", extras=");
        sbA.append(Arrays.toString(this.b));
        sbA.append("}");
        return sbA.toString();
    }
}
