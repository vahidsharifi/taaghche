package defpackage;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import defpackage.mo3;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class eh extends mo3 {
    public final String a;
    public final byte[] b;
    public final uk2 c;

    public static final class a extends mo3.a {
        public String a;
        public byte[] b;
        public uk2 c;

        @Override // mo3.a
        public final mo3 a() {
            String strA = this.a == null ? " backendName" : "";
            if (this.c == null) {
                strA = th3.a(strA, " priority");
            }
            if (strA.isEmpty()) {
                return new eh(this.a, this.b, this.c);
            }
            throw new IllegalStateException(th3.a("Missing required properties:", strA));
        }

        @Override // mo3.a
        public final mo3.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.a = str;
            return this;
        }

        @Override // mo3.a
        public final mo3.a c(uk2 uk2Var) {
            if (uk2Var == null) {
                throw new NullPointerException("Null priority");
            }
            this.c = uk2Var;
            return this;
        }
    }

    public eh(String str, byte[] bArr, uk2 uk2Var) {
        this.a = str;
        this.b = bArr;
        this.c = uk2Var;
    }

    @Override // defpackage.mo3
    public final String b() {
        return this.a;
    }

    @Override // defpackage.mo3
    @Nullable
    public final byte[] c() {
        return this.b;
    }

    @Override // defpackage.mo3
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final uk2 d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mo3)) {
            return false;
        }
        mo3 mo3Var = (mo3) obj;
        if (this.a.equals(mo3Var.b())) {
            if (Arrays.equals(this.b, mo3Var instanceof eh ? ((eh) mo3Var).b : mo3Var.c()) && this.c.equals(mo3Var.d())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003) ^ this.c.hashCode();
    }
}
