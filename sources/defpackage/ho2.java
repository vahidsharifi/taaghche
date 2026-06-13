package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ho2 extends fp1 implements y31<ub2, jq3> {
    public final /* synthetic */ io2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho2(io2 io2Var) {
        super(1);
        this.a = io2Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(ub2 ub2Var) {
        kb.f(ub2Var, "it");
        z6.b(this.a.k.f.a, "PREFS_BD_SWIPE_VIEW_FLAG", true);
        z6.b(this.a.k.f.a, "PREFS_BD_TAGS_END_FLAG", true);
        z6.b(this.a.k.f.a, "PREFS_BD_REVIEW_END_FLAG", true);
        z6.b(this.a.k.f.a, "PREFS_BD_QUOTE_END_FLAG", true);
        z6.b(this.a.k.f.a, "PREFS_BD_SCROLL_END_FLAG", true);
        return jq3.a;
    }
}
