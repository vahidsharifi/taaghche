package defpackage;

import android.view.View;
import ir.mservices.mybook.fragments.bookDetails.viewHolders.BookDetailsInsertCommentViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class hn implements View.OnClickListener {
    public final /* synthetic */ BookDetailsInsertCommentViewHolder a;

    public hn(BookDetailsInsertCommentViewHolder bookDetailsInsertCommentViewHolder) {
        this.a = bookDetailsInsertCommentViewHolder;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.a.sendReviewBtnClick();
    }
}
