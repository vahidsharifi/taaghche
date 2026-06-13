package defpackage;

/* JADX INFO: loaded from: classes2.dex */
@ie0(c = "ir.mservices.mybook.readingtime.ui.viewholder.DeskBookViewHolder$initTextBookController$2$1", f = "DeskBookViewHolder.kt", l = {}, m = "invokeSuspend")
public final class ak0 extends xh3 implements y31<x90<? super jq3>, Object> {
    public final /* synthetic */ ck0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak0(ck0 ck0Var, x90<? super ak0> x90Var) {
        super(1, x90Var);
        this.a = ck0Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(x90<?> x90Var) {
        return new ak0(this.a, x90Var);
    }

    @Override // defpackage.y31
    public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
        ak0 ak0Var = (ak0) create(x90Var);
        jq3 jq3Var = jq3.a;
        ak0Var.invokeSuspend(jq3Var);
        return jq3Var;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        jk2.r(obj);
        p62<nm> p62Var = this.a.m;
        if (p62Var != null) {
            p62Var.c();
            return jq3.a;
        }
        kb.m("bookController");
        throw null;
    }
}
