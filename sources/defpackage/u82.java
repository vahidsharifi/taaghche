package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class u82 {
    private final boolean isSuccess;
    private final String message;
    private final int status;

    public u82(int i, boolean z, String str) {
        kb.f(str, "message");
        this.status = i;
        this.isSuccess = z;
        this.message = str;
    }

    public static /* synthetic */ u82 copy$default(u82 u82Var, int i, boolean z, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = u82Var.status;
        }
        if ((i2 & 2) != 0) {
            z = u82Var.isSuccess;
        }
        if ((i2 & 4) != 0) {
            str = u82Var.message;
        }
        return u82Var.copy(i, z, str);
    }

    public final int component1() {
        return this.status;
    }

    public final boolean component2() {
        return this.isSuccess;
    }

    public final String component3() {
        return this.message;
    }

    public final u82 copy(int i, boolean z, String str) {
        kb.f(str, "message");
        return new u82(i, z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u82)) {
            return false;
        }
        u82 u82Var = (u82) obj;
        return this.status == u82Var.status && this.isSuccess == u82Var.isSuccess && kb.a(this.message, u82Var.message);
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getStatus() {
        return this.status;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        int i = this.status * 31;
        boolean z = this.isSuccess;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return this.message.hashCode() + ((i + r1) * 31);
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public String toString() {
        StringBuilder sbA = p12.a("NewGenericResponse(status=");
        sbA.append(this.status);
        sbA.append(", isSuccess=");
        sbA.append(this.isSuccess);
        sbA.append(", message=");
        return b7.a(sbA, this.message, ')');
    }
}
