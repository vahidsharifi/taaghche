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
import defpackage.sn;
import defpackage.tn;
import defpackage.wp;
import defpackage.xm;
import defpackage.z6;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BookDetailsQuoteViewHolder extends tn {
    public static final /* synthetic */ int g = 0;
    public MservicesActivity b;
    public View c;
    public jp d;

    @Optional
    @InjectView(R.id.divider_under_qoute)
    public View divider;
    public sn e;
    public boolean f;

    @Optional
    @InjectView(R.id.moreQuotes)
    public TextView moreQuotes;

    @Optional
    @InjectView(R.id.quote_recycler_view)
    public RecyclerView quote_recycler_view;

    @Optional
    @InjectView(R.id.quotesTitle)
    public TextView quotesTitle;

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            BookDetailsQuoteViewHolder.this.a(i);
            if (BookDetailsQuoteViewHolder.this.f || recyclerView.computeHorizontalScrollOffset() != 0) {
                return;
            }
            BookDetailsQuoteViewHolder bookDetailsQuoteViewHolder = BookDetailsQuoteViewHolder.this;
            bookDetailsQuoteViewHolder.f = true;
            if (bookDetailsQuoteViewHolder.b.f.a.getBoolean("PREFS_BD_QUOTE_END_FLAG", false)) {
                z6.b(bookDetailsQuoteViewHolder.b.f.a, "PREFS_BD_QUOTE_END_FLAG", false);
                return;
            }
            String str = bookDetailsQuoteViewHolder.d.isAudioBook() ? "Audio" : "Text";
            int id = bookDetailsQuoteViewHolder.d.getId();
            int i3 = bookDetailsQuoteViewHolder.b.e.d().id;
            xm xmVar = da.e;
            if (xmVar != null) {
                xmVar.c("bd_scroll_quotesend", xmVar.d(id, i3, str));
            }
        }
    }

    public BookDetailsQuoteViewHolder(MservicesActivity mservicesActivity, View view, oi3 oi3Var) {
        super(view);
        this.b = mservicesActivity;
        this.c = view;
        ButterKnife.inject(this, view);
        this.quote_recycler_view.addItemDecoration(new wp(mservicesActivity));
        this.quote_recycler_view.setNestedScrollingEnabled(true);
        this.quote_recycler_view.setLayoutManager(new LinearLayoutManager(mservicesActivity, 0, true));
        sn snVar = new sn(mservicesActivity, oi3Var);
        this.e = snVar;
        this.quote_recycler_view.setAdapter(snVar);
        this.quote_recycler_view.addOnScrollListener(new a());
        mc mcVarB = qk3.b();
        this.quotesTitle.setTextColor(mcVarB.A(this.c.getContext()));
        this.moreQuotes.setTextColor(mcVarB.S(this.c.getContext()));
        View view2 = this.divider;
        view2.setBackgroundColor(mcVarB.u0(view2.getContext()));
    }

    public abstract void a(int i);
}
