package defpackage;

import android.view.View;
import android.widget.Toast;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.viewholder.CommentViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class w50 implements View.OnClickListener {
    public final /* synthetic */ CommentViewHolder a;

    public class a implements dk2 {
        public a() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            ((MainActivity) w50.this.a.c).Y();
            if (ma0.m(str)) {
                return;
            }
            Toast.makeText(w50.this.a.c, str, 0);
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            ((MainActivity) w50.this.a.c).Y();
            if (!ma0.m(str)) {
                Toast.makeText(w50.this.a.c, str, 0);
            }
            Runnable runnable = w50.this.a.e;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public class b implements dk2 {
        public b() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            ((MainActivity) w50.this.a.c).Y();
            if (ma0.m(str)) {
                return;
            }
            Toast.makeText(w50.this.a.c, str, 0);
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            ((MainActivity) w50.this.a.c).Y();
            if (!ma0.m(str)) {
                Toast.makeText(w50.this.a.c, str, 0);
            }
            Runnable runnable = w50.this.a.e;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public w50(CommentViewHolder commentViewHolder) {
        this.a = commentViewHolder;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((MainActivity) this.a.c).W();
        CommentViewHolder commentViewHolder = this.a;
        if (commentViewHolder.b != 3) {
            commentViewHolder.g.b.D(commentViewHolder.d.id, new a());
        } else {
            commentViewHolder.g.b.m(commentViewHolder.d.id, new b());
        }
    }
}
