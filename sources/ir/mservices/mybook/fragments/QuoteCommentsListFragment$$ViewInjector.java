package ir.mservices.mybook.fragments;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import butterknife.ButterKnife;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.EditText;

/* JADX INFO: loaded from: classes2.dex */
public class QuoteCommentsListFragment$$ViewInjector {

    public class a implements View.OnClickListener {
        public final /* synthetic */ QuoteCommentsListFragment a;

        public a(QuoteCommentsListFragment quoteCommentsListFragment) {
            this.a = quoteCommentsListFragment;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onBackPressed();
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ QuoteCommentsListFragment a;

        public b(QuoteCommentsListFragment quoteCommentsListFragment) {
            this.a = quoteCommentsListFragment;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onShareClicked();
        }
    }

    public static void inject(ButterKnife.Finder finder, QuoteCommentsListFragment quoteCommentsListFragment, Object obj) {
        quoteCommentsListFragment.listView = (ListView) finder.findOptionalView(obj, R.id.quoteCommentsList);
        quoteCommentsListFragment.actionBar = finder.findOptionalView(obj, R.id.quoteCommentsActionBar);
        quoteCommentsListFragment.divider = finder.findOptionalView(obj, R.id.divider);
        View viewFindOptionalView = finder.findOptionalView(obj, R.id.quoteCommentsLeftArrow);
        quoteCommentsListFragment.leftArrow = (ImageView) viewFindOptionalView;
        if (viewFindOptionalView != null) {
            viewFindOptionalView.setOnClickListener(new a(quoteCommentsListFragment));
        }
        View viewFindOptionalView2 = finder.findOptionalView(obj, R.id.quoteCommentsShareBtn);
        quoteCommentsListFragment.shareBtn = viewFindOptionalView2;
        if (viewFindOptionalView2 != null) {
            viewFindOptionalView2.setOnClickListener(new b(quoteCommentsListFragment));
        }
        quoteCommentsListFragment.actionBarTitle = (TextView) finder.findOptionalView(obj, R.id.quoteCommentsActionBarTitle);
        quoteCommentsListFragment.txtComment = (EditText) finder.findOptionalView(obj, R.id.txtCommentReply);
        quoteCommentsListFragment.btnReply = (Button) finder.findOptionalView(obj, R.id.btnReplyComment);
        quoteCommentsListFragment.progressReply = finder.findOptionalView(obj, R.id.btnReplyProgress);
        quoteCommentsListFragment.replyView = finder.findOptionalView(obj, R.id.quoteCommentsReplyLayout);
    }

    public static void reset(QuoteCommentsListFragment quoteCommentsListFragment) {
        quoteCommentsListFragment.listView = null;
        quoteCommentsListFragment.actionBar = null;
        quoteCommentsListFragment.divider = null;
        quoteCommentsListFragment.leftArrow = null;
        quoteCommentsListFragment.shareBtn = null;
        quoteCommentsListFragment.actionBarTitle = null;
        quoteCommentsListFragment.txtComment = null;
        quoteCommentsListFragment.btnReply = null;
        quoteCommentsListFragment.progressReply = null;
        quoteCommentsListFragment.replyView = null;
    }
}
