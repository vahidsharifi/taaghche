package defpackage;

import ir.mservices.mybook.selectgenre.SelectGenreViewModel;

/* JADX INFO: loaded from: classes2.dex */
public final class h63 extends fp1 implements y31<qv1, jq3> {
    public final /* synthetic */ g63 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h63(g63 g63Var) {
        super(1);
        this.a = g63Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(qv1 qv1Var) {
        kb.f(qv1Var, "it");
        if (wv2.m()) {
            g63 g63Var = this.a;
            int i = g63.y;
            SelectGenreViewModel selectGenreViewModelY2 = g63Var.y2();
            y51 y51Var = this.a.j;
            if (y51Var == null) {
                kb.m("response");
                throw null;
            }
            selectGenreViewModelY2.a(y51Var);
        }
        return jq3.a;
    }
}
