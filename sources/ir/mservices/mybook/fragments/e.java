package ir.mservices.mybook.fragments;

import ir.mservices.mybook.fragments.SendCommentNewFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements SendCommentNewFragment.c {
    public final /* synthetic */ SendCommentNewFragment a;

    public e(SendCommentNewFragment sendCommentNewFragment) {
        this.a = sendCommentNewFragment;
    }

    @Override // ir.mservices.mybook.fragments.SendCommentNewFragment.c
    public final void a() {
        SendCommentNewFragment sendCommentNewFragment = this.a;
        sendCommentNewFragment.ratingBarL2.setRating(sendCommentNewFragment.O);
    }

    @Override // ir.mservices.mybook.fragments.SendCommentNewFragment.c
    public final void delete() {
        this.a.ratingBarL2.setRating(0.0f);
    }
}
