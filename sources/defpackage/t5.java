package defpackage;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class t5 implements fo1 {
    public final int b;
    public final fo1 c;

    public t5(int i, fo1 fo1Var) {
        this.b = i;
        this.c = fo1Var;
    }

    @Override // defpackage.fo1
    public final void b(@NonNull MessageDigest messageDigest) {
        this.c.b(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // defpackage.fo1
    public final boolean equals(Object obj) {
        if (!(obj instanceof t5)) {
            return false;
        }
        t5 t5Var = (t5) obj;
        return this.b == t5Var.b && this.c.equals(t5Var.c);
    }

    @Override // defpackage.fo1
    public final int hashCode() {
        return ns3.f(this.c, this.b);
    }
}
