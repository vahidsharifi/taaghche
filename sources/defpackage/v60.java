package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class v60 {
    public final Object a;
    public final y31<Throwable, jq3> b;

    /* JADX WARN: Multi-variable type inference failed */
    public v60(Object obj, y31<? super Throwable, jq3> y31Var) {
        this.a = obj;
        this.b = y31Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v60)) {
            return false;
        }
        v60 v60Var = (v60) obj;
        return kb.a(this.a, v60Var.a) && kb.a(this.b, v60Var.b);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("CompletedWithCancellation(result=");
        sbA.append(this.a);
        sbA.append(", onCancellation=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}
