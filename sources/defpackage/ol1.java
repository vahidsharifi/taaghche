package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ol1 extends pu {
    public final y31<Throwable, jq3> a;

    /* JADX WARN: Multi-variable type inference failed */
    public ol1(y31<? super Throwable, jq3> y31Var) {
        this.a = y31Var;
    }

    @Override // defpackage.qu
    public final void a(Throwable th) {
        this.a.invoke(th);
    }

    @Override // defpackage.y31
    public final jq3 invoke(Throwable th) {
        this.a.invoke(th);
        return jq3.a;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("InvokeOnCancel[");
        sbA.append(je0.r(this.a));
        sbA.append('@');
        sbA.append(je0.s(this));
        sbA.append(']');
        return sbA.toString();
    }
}
