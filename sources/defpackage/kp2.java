package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kp2 extends fp1 implements y31<pj0, jq3> {
    public final /* synthetic */ jp2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp2(jp2 jp2Var) {
        super(1);
        this.a = jp2Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(pj0 pj0Var) {
        pj0 pj0Var2 = pj0Var;
        kb.f(pj0Var2, "event");
        jp jpVarA = this.a.b.a(pj0Var2.a);
        if (jpVarA != null) {
            jp2 jp2Var = this.a;
            if (pj0Var2.b) {
                jp2.e(jp2Var, jpVarA, false);
            }
        }
        return jq3.a;
    }
}
