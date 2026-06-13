package defpackage;

import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class cd0 implements fo1 {
    public final fo1 b;
    public final fo1 c;

    public cd0(fo1 fo1Var, fo1 fo1Var2) {
        this.b = fo1Var;
        this.c = fo1Var2;
    }

    @Override // defpackage.fo1
    public final void b(@NonNull MessageDigest messageDigest) {
        this.b.b(messageDigest);
        this.c.b(messageDigest);
    }

    @Override // defpackage.fo1
    public final boolean equals(Object obj) {
        if (!(obj instanceof cd0)) {
            return false;
        }
        cd0 cd0Var = (cd0) obj;
        return this.b.equals(cd0Var.b) && this.c.equals(cd0Var.c);
    }

    @Override // defpackage.fo1
    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("DataCacheKey{sourceKey=");
        sbA.append(this.b);
        sbA.append(", signature=");
        sbA.append(this.c);
        sbA.append('}');
        return sbA.toString();
    }
}
