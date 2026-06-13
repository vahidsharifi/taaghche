package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pp2 extends fp1 implements y31<ne3, jq3> {
    public final /* synthetic */ jp2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp2(jp2 jp2Var) {
        super(1);
        this.a = jp2Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(ne3 ne3Var) {
        ne3 ne3Var2 = ne3Var;
        kb.f(ne3Var2, "event");
        jp jpVarA = this.a.b.a(ne3Var2.a);
        if (jpVarA != null) {
            jp2.e(this.a, jpVarA, true);
        }
        return jq3.a;
    }
}
