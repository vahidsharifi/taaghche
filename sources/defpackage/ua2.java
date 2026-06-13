package defpackage;

import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class ua2 implements fo1 {
    public final Object b;

    public ua2(@NonNull Object obj) {
        jk2.f(obj);
        this.b = obj;
    }

    @Override // defpackage.fo1
    public final void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.b.toString().getBytes(fo1.a));
    }

    @Override // defpackage.fo1
    public final boolean equals(Object obj) {
        if (obj instanceof ua2) {
            return this.b.equals(((ua2) obj).b);
        }
        return false;
    }

    @Override // defpackage.fo1
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = p12.a("ObjectKey{object=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }
}
