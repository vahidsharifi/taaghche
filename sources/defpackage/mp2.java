package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mp2 extends fp1 implements y31<yn, jq3> {
    public final /* synthetic */ jp2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp2(jp2 jp2Var) {
        super(1);
        this.a = jp2Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(yn ynVar) {
        yn ynVar2 = ynVar;
        kb.f(ynVar2, "event");
        jp jpVarA = this.a.b.a(ynVar2.a);
        if (jpVarA != null && jpVarA.isOnDesk()) {
            this.a.l(jpVarA);
        }
        return jq3.a;
    }
}
