package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class np2 extends fp1 implements y31<pq0, jq3> {
    public final /* synthetic */ jp2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np2(jp2 jp2Var) {
        super(1);
        this.a = jp2Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(pq0 pq0Var) {
        pq0 pq0Var2 = pq0Var;
        kb.f(pq0Var2, "it");
        jp jpVarA = this.a.b.a(pq0Var2.a);
        boolean z = false;
        if (jpVarA != null && jpVarA.isOnDesk()) {
            z = true;
        }
        if (z) {
            this.a.l(jpVarA);
            this.a.r(jpVarA, true);
        }
        return jq3.a;
    }
}
