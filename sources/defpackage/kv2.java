package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class kv2 extends cl {
    public final av1 a;

    public kv2(av1 av1Var) {
        this.a = av1Var;
    }

    @Override // defpackage.qu
    public final void a(Throwable th) {
        this.a.o();
    }

    @Override // defpackage.y31
    public final jq3 invoke(Throwable th) {
        this.a.o();
        return jq3.a;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("RemoveOnCancel[");
        sbA.append(this.a);
        sbA.append(']');
        return sbA.toString();
    }
}
