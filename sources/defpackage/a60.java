package defpackage;

import android.widget.Toast;
import ir.mservices.mybook.viewholder.CommentViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class a60 implements dk2 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ CommentViewHolder b;

    public a60(CommentViewHolder commentViewHolder, boolean z) {
        this.b = commentViewHolder;
        this.a = z;
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        CommentViewHolder commentViewHolder = this.b;
        b60 b60Var = commentViewHolder.d;
        b60Var.isLocked = false;
        b60Var.isDisliked = false;
        b60Var.dislikeCount--;
        if (this.a) {
            b60Var.isLiked = true;
            b60Var.likeCount++;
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
