package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class op2 extends fp1 implements y31<mv2, jq3> {
    public final /* synthetic */ jp2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op2(jp2 jp2Var) {
        super(1);
        this.a = jp2Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(mv2 mv2Var) {
        mv2 mv2Var2 = mv2Var;
        kb.f(mv2Var2, "event");
        if (mv2Var2.a.isOnDesk()) {
            this.a.l(mv2Var2.a);
        }
        return jq3.a;
    }
}
