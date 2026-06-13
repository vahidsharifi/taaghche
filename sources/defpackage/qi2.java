package defpackage;

import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.player.ui.fragments.index.PlayerIndexFragment$updateCover$1", f = "PlayerIndexFragment.kt", l = {}, m = "invokeSuspend")
public final class qi2 extends xh3 implements y31<x90<? super jq3>, Object> {
    public final /* synthetic */ ii2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi2(ii2 ii2Var, x90<? super qi2> x90Var) {
        super(1, x90Var);
        this.a = ii2Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(x90<?> x90Var) {
        return new qi2(this.a, x90Var);
    }

    @Override // defpackage.y31
    public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
        qi2 qi2Var = (qi2) create(x90Var);
        jq3 jq3Var = jq3.a;
        qi2Var.invokeSuspend(jq3Var);
        return jq3Var;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        jk2.r(obj);
        e31 e31Var = this.a.C;
        kb.c(e31Var);
        BookCoverImageView bookCoverImageView = (BookCoverImageView) e31Var.a.findViewById(R.id.imgIndexCover);
        if (bookCoverImageView != null) {
            bookCoverImageView.y(this.a.E2().f.b(this.a.b3().isAudioBook(), this.a.b3().getId(), this.a.b3().getCoverUri()), false);
        }
        return jq3.a;
    }
}
