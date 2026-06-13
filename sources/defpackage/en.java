package defpackage;

import android.view.View;
import ir.mservices.mybook.R;
import ir.mservices.mybook.fragments.bookDetails.viewHolders.BookDetailsInsertCommentViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class en implements View.OnLongClickListener {
    public final /* synthetic */ g1 a;
    public final /* synthetic */ BookDetailsInsertCommentViewHolder b;

    public en(BookDetailsInsertCommentViewHolder bookDetailsInsertCommentViewHolder, g1 g1Var) {
        this.b = bookDetailsInsertCommentViewHolder;
        this.a = g1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        hl hlVar = new hl();
        BookDetailsInsertCommentViewHolder bookDetailsInsertCommentViewHolder = this.b;
        hlVar.y = bookDetailsInsertCommentViewHolder;
        hlVar.y2(ap.k(this.a.profileImageUri), ma0.d(this.a.profileImageUri), qk2.p(bookDetailsInsertCommentViewHolder.userImage), true);
        hlVar.show(this.b.b.getSupportFragmentManager(), this.b.b.getResources().getString(R.string.profile));
        return false;
    }
}
