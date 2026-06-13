package defpackage;

import ir.mservices.mybook.fragments.bookDetails.viewHolders.BookDetailsInsertCommentViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class gn extends m62<ly2> {
    public final /* synthetic */ BookDetailsInsertCommentViewHolder c;

    public gn(BookDetailsInsertCommentViewHolder bookDetailsInsertCommentViewHolder) {
        this.c = bookDetailsInsertCommentViewHolder;
    }

    @Override // defpackage.m62
    public final void e(String str) {
        BookDetailsInsertCommentViewHolder.a(this.c);
    }

    @Override // defpackage.m62
    public final void f(ly2 ly2Var) {
        BookDetailsInsertCommentViewHolder bookDetailsInsertCommentViewHolder = this.c;
        bookDetailsInsertCommentViewHolder.e = ly2Var.comment;
        BookDetailsInsertCommentViewHolder.a(bookDetailsInsertCommentViewHolder);
    }
}
