package defpackage;

import android.widget.Toast;
import ir.mservices.mybook.viewholder.CommentViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class y50 implements dk2 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ CommentViewHolder b;

    public y50(CommentViewHolder commentViewHolder, boolean z) {
        this.b = commentViewHolder;
        this.a = z;
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        CommentViewHolder commentViewHolder = this.b;
        b60 b60Var = commentViewHolder.d;
        b60Var.isLocked = false;
        b60Var.isLiked = false;
        b60Var.likeCount--;
        if (this.a) {
            b60Var.isDisliked = true;
            b60Var.dislikeCount++;
        }
        commentViewHolder.h();
        if (ma0.m(str)) {
            return;
        }
        Toast.makeText(this.b.c, str, 0).show();
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        this.b.d.isLocked = false;
        if (ma0.m(str)) {
            return;
        }
        Toast.makeText(this.b.c, str, 0).show();
    }
}
