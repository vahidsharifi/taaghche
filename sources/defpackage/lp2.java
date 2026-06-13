package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lp2 extends fp1 implements y31<rm, jq3> {
    public final /* synthetic */ jp2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp2(jp2 jp2Var) {
        super(1);
        this.a = jp2Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(rm rmVar) {
        rm rmVar2 = rmVar;
        kb.f(rmVar2, "event");
        if (rmVar2.a.isOnDesk()) {
            if (rmVar2.b) {
                this.a.c(rmVar2.a);
            } else {
                this.a.l(rmVar2.a);
            }
        }
        return jq3.a;
    }
}
