package defpackage;

import ir.mservices.mybook.fragments.bookDetails.viewHolders.BookDetailsInsertCommentViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class fn implements vv1 {
    public final /* synthetic */ float a;
    public final /* synthetic */ BookDetailsInsertCommentViewHolder b;

    public fn(BookDetailsInsertCommentViewHolder bookDetailsInsertCommentViewHolder, float f) {
        this.b = bookDetailsInsertCommentViewHolder;
        this.a = f;
    }

    @Override // defpackage.vv1
    public final void m() {
        BookDetailsInsertCommentViewHolder bookDetailsInsertCommentViewHolder = this.b;
        float f = this.a;
        int i = BookDetailsInsertCommentViewHolder.h;
        bookDetailsInsertCommentViewHolder.b(f);
    }

    @Override // defpackage.vv1
    public final void o() {
        this.b.insertCommentRatingBar.setRating(0.0f);
    }
}
