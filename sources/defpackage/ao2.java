package defpackage;

import android.widget.Toast;
import ir.mservices.mybook.viewholder.QuoteViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class ao2 implements dk2 {
    public final /* synthetic */ eo2 a;
    public final /* synthetic */ QuoteViewHolder b;

    public ao2(QuoteViewHolder quoteViewHolder, eo2 eo2Var) {
        this.b = quoteViewHolder;
        this.a = eo2Var;
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        eo2 eo2Var = this.a;
        eo2Var.isLocked = false;
        eo2Var.isLiked = false;
        eo2Var.likeCount--;
        if (ma0.m(str)) {
            return;
        }
        Toast.makeText(this.b.c, str, 0).show();
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        this.a.isLocked = false;
        if (ma0.m(str)) {
            return;
        }
        Toast.makeText(this.b.c, str, 0).show();
    }
}
