package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ey2 extends zm1 {
    public final x90<jq3> e;

    /* JADX WARN: Multi-variable type inference failed */
    public ey2(x90<? super jq3> x90Var) {
        this.e = x90Var;
    }

    @Override // defpackage.y31
    public final /* bridge */ /* synthetic */ jq3 invoke(Throwable th) {
        r(th);
        return jq3.a;
    }

    @Override // defpackage.w60
    public final void r(Throwable th) {
        this.e.resumeWith(jq3.a);
    }
}
