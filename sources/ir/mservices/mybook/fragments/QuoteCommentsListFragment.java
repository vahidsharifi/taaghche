package ir.mservices.mybook.fragments;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.OnClick;
import butterknife.Optional;
import carbon.widget.RelativeLayout;
import defpackage.b60;
import defpackage.eo2;
import defpackage.fn2;
import defpackage.gn2;
import defpackage.im3;
import defpackage.mc;
import defpackage.qk3;
import defpackage.uc1;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.viewholder.CommentViewHolder;
import ir.mservices.mybook.viewholder.QuoteViewHolder;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.EditText;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class QuoteCommentsListFragment extends uc1 {

    @Optional
    @InjectView(R.id.quoteCommentsActionBar)
    public View actionBar;

    @Optional
    @InjectView(R.id.quoteCommentsActionBarTitle)
    public TextView actionBarTitle;

    @Optional
    @InjectView(R.id.btnReplyComment)
    public Button btnReply;

    @Optional
    @InjectView(R.id.divider)
    public View divider;

    @Optional
    @InjectView(R.id.quoteCommentsLeftArrow)
    public ImageView leftArrow;

    @Optional
    @InjectView(R.id.quoteCommentsList)
    public ListView listView;
    public LayoutInflater p;

    @Optional
    @InjectView(R.id.btnReplyProgress)
    public View progressReply;
    public c q;
    public eo2 r;

    @Optional
    @InjectView(R.id.quoteCommentsReplyLayout)
    public View replyView;
    public boolean s = false;

    @Optional
    @InjectView(R.id.quoteCommentsShareBtn)
    public View shareBtn;

    @Optional
    @InjectView(R.id.txtCommentReply)
    public EditText txtComment;
    public int y;
    public QuoteViewHolder z;

    public class a implements AbsListView.OnScrollListener {
        public a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
            View childAt;
            QuoteCommentsListFragment quoteCommentsListFragment = QuoteCommentsListFragment.this;
            ListView listView = quoteCommentsListFragment.listView;
            int iAbs = Math.abs((listView == null || (childAt = listView.getChildAt(0)) == null) ? 0 : childAt.getTop() - quoteCommentsListFragment.listView.getPaddingTop());
            QuoteCommentsListFragment quoteCommentsListFragment2 = QuoteCommentsListFragment.this;
            int i4 = quoteCommentsListFragment2.y;
            if (i == 0 && iAbs < i4) {
                quoteCommentsListFragment2.actionBar.setBackgroundColor((Math.min(255, Math.max(0, (int) ((iAbs / i4) * 255.0f))) << 24) + (qk3.b().S1(QuoteCommentsListFragment.this.h) & ViewCompat.MEASURED_SIZE_MASK));
                QuoteCommentsListFragment.this.divider.setVisibility(8);
                QuoteCommentsListFragment.this.actionBarTitle.setVisibility(8);
            } else if (i4 > 0 || i > 0) {
                quoteCommentsListFragment2.actionBar.setBackgroundColor(qk3.b().S1(QuoteCommentsListFragment.this.h));
                QuoteCommentsListFragment.this.divider.setVisibility(0);
                QuoteCommentsListFragment.this.actionBarTitle.setVisibility(0);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i) {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            QuoteCommentsListFragment quoteCommentsListFragment = QuoteCommentsListFragment.this;
            quoteCommentsListFragment.actionBarTitle.setText(quoteCommentsListFragment.r.bookName);
            QuoteCommentsListFragment quoteCommentsListFragment2 = QuoteCommentsListFragment.this;
            ListView listView = quoteCommentsListFragment2.listView;
            LinearLayout linearLayout = new LinearLayout(quoteCommentsListFragment2.h);
            linearLayout.setGravity(1);
            linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
            View viewInflate = quoteCommentsListFragment2.p.inflate(R.layout.item_quote, (ViewGroup) null, false);
            QuoteViewHolder quoteViewHolder = new QuoteViewHolder(quoteCommentsListFragment2.h, quoteCommentsListFragment2.a, viewInflate, 5);
            quoteCommentsListFragment2.z = quoteViewHolder;
            quoteViewHolder.d(quoteCommentsListFragment2.r, null, null);
            linearLayout.addView(viewInflate);
            listView.addHeaderView(linearLayout);
            QuoteCommentsListFragment quoteCommentsListFragment3 = QuoteCommentsListFragment.this;
            quoteCommentsListFragment3.listView.setAdapter((ListAdapter) quoteCommentsListFragment3.q);
        }
    }

    public class c extends BaseAdapter {
        public Context a;
        public LayoutInflater b;
        public boolean e = true;
        public boolean f = false;
        public ArrayList<b60> c = new ArrayList<>();
        public C0146c d = new C0146c();

        public class a implements Runnable {
            public final /* synthetic */ b60 a;

            public a(b60 b60Var) {
                this.a = b60Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                c.this.c.remove(this.a);
                QuoteCommentsListFragment.this.q.notifyDataSetChanged();
            }
        }

        public class b implements View.OnClickListener {
            public final /* synthetic */ b60 a;

            public b(b60 b60Var) {
                this.a = b60Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b60 b60Var = this.a;
                int i = b60Var.accountId;
                if (i == -1) {
                    return;
                }
                ((MainActivity) c.this.a).b1(ProfilePagerFragment.C, i, b60Var.profileImageUri, b60Var.nickname, b60Var.verifiedAccount);
            }
        }

        /* JADX INFO: renamed from: ir.mservices.mybook.fragments.QuoteCommentsListFragment$c$c, reason: collision with other inner class name */
        public class C0146c {
            public String a = "";

            public C0146c() {
            }

            public static void a(C0146c c0146c) {
                c.this.e = false;
            }
        }

        public c(Context context) {
            this.a = context;
            this.b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            int size = this.c.size();
            return this.e ? size + 1 : size;
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            return null;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public final int getItemViewType(int i) {
            if (!this.e || i < this.c.size()) {
                return this.c.size() > 0 ? 1 : 0;
            }
            return 2;
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i);
            CommentViewHolder commentViewHolder = null;
            if (view == null) {
                if (itemViewType == 1) {
                    view = this.b.inflate(R.layout.item_comment, viewGroup, false);
                    CommentViewHolder commentViewHolder2 = new CommentViewHolder(QuoteCommentsListFragment.this.a, (RelativeLayout) view, 3);
                    view.setTag(commentViewHolder2);
                    view.setClickable(true);
                    commentViewHolder = commentViewHolder2;
                } else if (itemViewType == 2) {
                    view = this.b.inflate(R.layout.row_loading_small_dark, viewGroup, false);
                }
            } else if (itemViewType == 1) {
                commentViewHolder = (CommentViewHolder) view.getTag();
            }
            if (itemViewType == 1) {
                b60 b60Var = this.c.get(i);
                commentViewHolder.g(b60Var, new a(b60Var));
                if (b60Var.comment != null) {
                    view.setVisibility(0);
                } else {
                    view.setVisibility(8);
                }
                commentViewHolder.profileImage.setOnClickListener(new b(b60Var));
            } else if (itemViewType == 2) {
                C0146c c0146c = this.d;
                c cVar = c.this;
                if (!cVar.f) {
                    cVar.f = true;
                    QuoteCommentsListFragment quoteCommentsListFragment = QuoteCommentsListFragment.this;
                    quoteCommentsListFragment.a.b.h(quoteCommentsListFragment.r.id, c0146c.a, new d(c0146c));
                }
            }
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public final int getViewTypeCount() {
            return 4;
        }
    }

    @Override // defpackage.t42
    public final boolean D2() {
        return false;
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        this.leftArrow.setColorFilter(mcVar.I1(this.h));
        if (mcVar.id() != 1) {
            this.txtComment.setBackgroundColor(mcVar.O0(this.h));
            this.txtComment.setTextColor(mcVar.Q1(this.h));
        }
        this.actionBar.setBackgroundColor(mcVar.S1(this.h));
        this.actionBarTitle.setTextColor(mcVar.Q1(this.h));
        this.leftArrow.setColorFilter(mcVar.f2(this.h));
    }

    @Override // defpackage.uc1, defpackage.t42, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        this.p = LayoutInflater.from(context);
    }

    @OnClick({R.id.quoteCommentsLeftArrow})
    @Optional
    public void onBackPressed() {
        this.h.onBackPressed();
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        this.r = eo2.deserialize(getArguments());
        super.onCreate(bundle);
        this.q = new c(this.h);
        ContextCompat.getColor(this.h, R.color.background_color);
        this.y = ((int) this.h.getResources().getDimension(R.dimen.height_row_list_book_cover)) + ((int) this.h.getResources().getDimension(R.dimen.text_size_medium));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_quote_comments, viewGroup, false);
        ButterKnife.inject(this, viewInflate);
        if (this.r.showComment) {
            if (this.s) {
                this.btnReply.setEnabled(false);
                this.txtComment.setEnabled(false);
            } else {
                this.replyView.setVisibility(4);
                new Handler().post(new fn2(this));
            }
            this.txtComment.addTextChangedListener(new gn2(this));
            this.btnReply.setOnClickListener(new im3(this, 2));
        } else {
            this.replyView.setVisibility(8);
        }
        this.listView.setOnScrollListener(new a());
        viewInflate.post(new b());
        return viewInflate;
    }

    @OnClick({R.id.quoteCommentsShareBtn})
    @Optional
    public void onShareClicked() {
        QuoteViewHolder.e(this.h, this.r);
    }

    @Override // defpackage.t42
    public final CharSequence y2() {
        return getResources().getString(R.string.quote_comments);
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return "";
    }
}
