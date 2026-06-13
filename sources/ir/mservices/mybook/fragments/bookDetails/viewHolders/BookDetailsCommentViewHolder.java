package ir.mservices.mybook.fragments.bookDetails.viewHolders;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.da;
import defpackage.jp;
import defpackage.mc;
import defpackage.oi3;
import defpackage.qk3;
import defpackage.tn;
import defpackage.wp;
import defpackage.xm;
import defpackage.z6;
import defpackage.zm;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BookDetailsCommentViewHolder extends tn {
    public static final /* synthetic */ int h = 0;
    public MservicesActivity b;
    public View c;

    @Optional
    @InjectView(R.id.comment_recycler_view)
    public RecyclerView comment_recycler_view;

    @Optional
    @InjectView(R.id.commentsTitle)
    public TextView commentsTitle;
    public oi3 d;

    @Optional
    @InjectView(R.id.divider_under_bookdetails_comment)
    public View divider;
    public jp e;
    public zm f;
    public boolean g;

    @Optional
    @InjectView(R.id.moreComments)
    public TextView moreComments;

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            BookDetailsCommentViewHolder.this.a(i);
            if (BookDetailsCommentViewHolder.this.g || recyclerView.computeHorizontalScrollOffset() != 0) {
                return;
            }
            BookDetailsCommentViewHolder bookDetailsCommentViewHolder = BookDetailsCommentViewHolder.this;
            bookDetailsCommentViewHolder.g = true;
            if (bookDetailsCommentViewHolder.b.f.a.getBoolean("PREFS_BD_REVIEW_END_FLAG", false)) {
                z6.b(bookDetailsCommentViewHolder.b.f.a, "PREFS_BD_REVIEW_END_FLAG", false);
                return;
            }
            String str = bookDetailsCommentViewHolder.e.isAudioBook() ? "Audio" : "Text";
            int id = bookDetailsCommentViewHolder.e.getId();
            int i3 = bookDetailsCommentViewHolder.b.e.d().id;
            xm xmVar = da.e;
            if (xmVar != null) {
                xmVar.c("bd_scroll_reviewend", xmVar.d(id, i3, str));
            }
        }
    }

    public BookDetailsCommentViewHolder(MservicesActivity mservicesActivity, View view, oi3 oi3Var) {
        super(view);
        this.b = mservicesActivity;
        this.c = view;
        this.d = oi3Var;
        ButterKnife.inject(this, view);
        this.comment_recycler_view.addItemDecoration(new wp(mservicesActivity));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(mservicesActivity, 0, false);
        linearLayoutManager.setReverseLayout(true);
        this.comment_recycler_view.setLayoutManager(linearLayoutManager);
        this.comment_recycler_view.setNestedScrollingEnabled(false);
        zm zmVar = new zm(mservicesActivity, oi3Var);
        this.f = zmVar;
        this.comment_recycler_view.setAdapter(zmVar);
        this.comment_recycler_view.addOnScrollListener(new a());
        mc mcVarB = qk3.b();
        this.commentsTitle.setTextColor(mcVarB.A(this.c.getContext()));
        this.moreComments.setTextColor(mcVarB.S(this.c.getContext()));
        this.divider.setBackgroundColor(mcVarB.u0(this.c.getContext()));
    }

    public abstract void a(int i);
}
