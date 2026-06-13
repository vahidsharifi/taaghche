package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class s60 {
    public final Object a;
    public final pu b;
    public final y31<Throwable, jq3> c;
    public final Object d;
    public final Throwable e;

    /* JADX WARN: Multi-variable type inference failed */
    public s60(Object obj, pu puVar, y31<? super Throwable, jq3> y31Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = puVar;
        this.c = y31Var;
        this.d = obj2;
        this.e = th;
    }

    public static s60 a(s60 s60Var, pu puVar, Throwable th, int i) {
        Object obj = (i & 1) != 0 ? s60Var.a : null;
        if ((i & 2) != 0) {
            puVar = s60Var.b;
        }
        pu puVar2 = puVar;
        y31<Throwable, jq3> y31Var = (i & 4) != 0 ? s60Var.c : null;
        Object obj2 = (i & 8) != 0 ? s60Var.d : null;
        if ((i & 16) != 0) {
            th = s60Var.e;
        }
        s60Var.getClass();
        return new s60(obj, puVar2, y31Var, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s60)) {
            return false;
        }
        s60 s60Var = (s60) obj;
        return kb.a(this.a, s60Var.a) && kb.a(this.b, s60Var.b) && kb.a(this.c, s60Var.c) && kb.a(this.d, s60Var.d) && kb.a(this.e, s60Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        pu puVar = this.b;
        int iHashCode2 = (iHashCode + (puVar == null ? 0 : puVar.hashCode())) * 31;
        y31<Throwable, jq3> y31Var = this.c;
        int iHashCode3 = (iHashCode2 + (y31Var == null ? 0 : y31Var.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("CompletedContinuation(result=");
        sbA.append(this.a);
        sbA.append(", cancelHandler=");
        sbA.append(this.b);
        sbA.append(", onCancellation=");
        sbA.append(this.c);
        sbA.append(", idempotentResume=");
        sbA.append(this.d);
        sbA.append(", cancelCause=");
        sbA.append(this.e);
        sbA.append(')');
        return sbA.toString();
    }

    public s60(Object obj, pu puVar, y31 y31Var, Object obj2, Throwable th, int i) {
        puVar = (i & 2) != 0 ? null : puVar;
        y31Var = (i & 4) != 0 ? null : y31Var;
        obj2 = (i & 8) != 0 ? null : obj2;
        th = (i & 16) != 0 ? null : th;
        this.a = obj;
        this.b = puVar;
        this.c = y31Var;
        this.d = obj2;
        this.e = th;
    }
}
