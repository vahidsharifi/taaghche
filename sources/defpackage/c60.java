package defpackage;

import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import carbon.widget.RelativeLayout;
import ir.mservices.mybook.R;
import ir.mservices.mybook.viewholder.CommentViewHolder;
import ir.mservices.presentation.TextView;
import ir.taaghche.generics.base.MservicesActivity;
import java.util.ArrayList;
import java.util.List;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes2.dex */
public class c60 extends ta1<b60> {
    public static final /* synthetic */ int Z = 0;
    public String O;
    public int P;
    public jp Q;
    public LinearLayout R;
    public LayoutInflater S;
    public boolean T = false;
    public boolean U = false;
    public RatingBar V;
    public TextView W;
    public TextView X;
    public View Y;

    public class a implements uq0<b60> {
        public int a = 0;

        /* JADX INFO: renamed from: c60$a$a, reason: collision with other inner class name */
        public class C0056a implements Callback<e60> {
            public C0056a() {
            }

            @Override // retrofit.Callback
            public final void failure(RetrofitError retrofitError) {
                if (c60.this.isAdded()) {
                    a aVar = a.this;
                    c60.this.getResources().getString(R.string.server_error);
                    c60 c60Var = c60.this;
                    int i = c60.Z;
                    c60Var.p3();
                    if (aVar.a == 0) {
                        c60.this.P2();
                    }
                }
            }

            @Override // retrofit.Callback
            public final void success(e60 e60Var, Response response) {
                e60 e60Var2 = e60Var;
                if (!c60.this.isAdded()) {
                    c60 c60Var = c60.this;
                    int i = c60.Z;
                    c60Var.p3();
                    return;
                }
                if (e60Var2 == null) {
                    c60 c60Var2 = c60.this;
                    int i2 = c60.Z;
                    c60Var2.p3();
                    return;
                }
                List<b60> list = e60Var2.commentsList;
                if (list == null || list.size() == 0) {
                    a aVar = a.this;
                    if (aVar.a == 0) {
                        c60.this.t3();
                    }
                    c60 c60Var3 = c60.this;
                    int i3 = c60.Z;
                    c60Var3.p3();
                    return;
                }
                c60 c60Var4 = c60.this;
                List<b60> list2 = e60Var2.commentsList;
                int i4 = c60.Z;
                c60Var4.Q2(list2);
                int size = e60Var2.commentsList.size();
                a.this.getClass();
                if (size < 18) {
                    c60.this.p3();
                }
                a.this.a += 18;
            }
        }

        public a() {
        }

        @Override // defpackage.uq0
        public final void a() {
            c60 c60Var = c60.this;
            if (!c60Var.T) {
                c60Var.p3();
                return;
            }
            if (wv2.m()) {
                c60 c60Var2 = c60.this;
                c60Var2.U = true;
                c60Var2.a.b.B(this.a, new C0056a());
                return;
            }
            c60.this.getResources().getString(R.string.network_error);
            c60 c60Var3 = c60.this;
            int i = c60.Z;
            c60Var3.p3();
            if (this.a == 0) {
                c60.this.P2();
            }
        }

        @Override // defpackage.uq0
        public final List<b60> b() {
            return null;
        }

        @Override // defpackage.uq0
        public final void reset() {
            this.a = 0;
        }
    }

    public class b implements uq0<b60> {
        public int a = 0;

        public class a implements Callback<e60> {
            public a() {
            }

            @Override // retrofit.Callback
            public final void failure(RetrofitError retrofitError) {
                if (c60.this.isAdded()) {
                    b bVar = b.this;
                    c60.this.getResources().getString(R.string.server_error);
                    c60 c60Var = c60.this;
                    int i = c60.Z;
                    c60Var.p3();
                    if (bVar.a == 0) {
                        c60.this.P2();
                    }
                }
            }

            @Override // retrofit.Callback
            public final void success(e60 e60Var, Response response) {
                e60 e60Var2 = e60Var;
                if (!c60.this.isAdded()) {
                    c60 c60Var = c60.this;
                    int i = c60.Z;
                    c60Var.p3();
                    return;
                }
                if (e60Var2 == null) {
                    c60 c60Var2 = c60.this;
                    int i2 = c60.Z;
                    c60Var2.p3();
                    return;
                }
                List<b60> list = e60Var2.commentsList;
                if (list == null || list.size() == 0) {
                    b bVar = b.this;
                    if (bVar.a == 0) {
                        c60.this.t3();
                    }
                    c60 c60Var3 = c60.this;
                    int i3 = c60.Z;
                    c60Var3.p3();
                    return;
                }
                c60 c60Var4 = c60.this;
                List<b60> list2 = e60Var2.commentsList;
                int i4 = c60.Z;
                c60Var4.Q2(list2);
                int size = e60Var2.commentsList.size();
                b.this.getClass();
                if (size < 18) {
                    c60.this.p3();
                }
                b.this.a += 18;
            }
        }

        public b() {
        }

        @Override // defpackage.uq0
        public final void a() {
            c60 c60Var = c60.this;
            if (!c60Var.T) {
                c60Var.p3();
                return;
            }
            if (wv2.m()) {
                c60 c60Var2 = c60.this;
                c60Var2.U = true;
                c60Var2.a.b.H(c60Var2.P, this.a, new a());
                return;
            }
            c60.this.getResources().getString(R.string.network_error);
            c60 c60Var3 = c60.this;
            int i = c60.Z;
            c60Var3.p3();
            if (this.a == 0) {
                c60.this.P2();
            }
        }

        @Override // defpackage.uq0
        public final List<b60> b() {
            return null;
        }

        @Override // defpackage.uq0
        public final void reset() {
            this.a = 0;
        }
    }

    public class c implements uq0<b60> {
        public int a = 0;

        public class a implements Callback<e60> {
            public a() {
            }

            @Override // retrofit.Callback
            public final void failure(RetrofitError retrofitError) {
                if (c60.this.isAdded()) {
                    c cVar = c.this;
                    c60.this.getResources().getString(R.string.server_error);
                    c60 c60Var = c60.this;
                    int i = c60.Z;
                    c60Var.p3();
                    if (cVar.a == 0) {
                        c60.this.P2();
                    }
                }
            }

            @Override // retrofit.Callback
            public final void success(e60 e60Var, Response response) {
                e60 e60Var2 = e60Var;
                if (!c60.this.isAdded()) {
                    c60 c60Var = c60.this;
                    int i = c60.Z;
                    c60Var.p3();
                    return;
                }
                if (e60Var2 == null) {
                    c60 c60Var2 = c60.this;
                    int i2 = c60.Z;
                    c60Var2.p3();
                    return;
                }
                List<b60> list = e60Var2.commentsList;
                if (list == null || list.size() == 0) {
                    c cVar = c.this;
                    if (cVar.a == 0) {
                        c60.this.t3();
                    }
                    c60 c60Var3 = c60.this;
                    int i3 = c60.Z;
                    c60Var3.p3();
                    return;
                }
                c60 c60Var4 = c60.this;
                List<b60> list2 = e60Var2.commentsList;
                int i4 = c60.Z;
                c60Var4.Q2(list2);
                int size = e60Var2.commentsList.size();
                c.this.getClass();
                if (size < 18) {
                    c60.this.p3();
                }
                c.this.a += 18;
            }
        }

        public c() {
        }

        @Override // defpackage.uq0
        public final void a() {
            c60 c60Var = c60.this;
            if (!c60Var.T) {
                c60Var.p3();
                return;
            }
            if (wv2.m()) {
                c60 c60Var2 = c60.this;
                c60Var2.U = true;
                jp jpVar = c60Var2.Q;
                if (jpVar != null) {
                    c60Var2.a.b.c0(jpVar.getId(), this.a, new a());
                    return;
                }
                return;
            }
            c60.this.getResources().getString(R.string.network_error);
            c60 c60Var3 = c60.this;
            int i = c60.Z;
            c60Var3.p3();
            if (this.a == 0) {
                c60.this.P2();
            }
        }

        @Override // defpackage.uq0
        public final List<b60> b() {
            return null;
        }

        @Override // defpackage.uq0
        public final void reset() {
            this.a = 0;
        }
    }

    @Override // defpackage.xq0, defpackage.t42
    public final void J2(boolean z) {
        if (this.T) {
            super.J2(z);
        }
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        if (this.Y != null) {
            if (mcVar.id() == 2) {
                DrawableCompat.setTint(DrawableCompat.wrap(this.V.getProgressDrawable()), mcVar.A(this.h));
            } else {
                DrawableCompat.setTintList(DrawableCompat.wrap(this.V.getProgressDrawable()), null);
            }
            this.W.setTextColor(mcVar.I1(this.h));
            this.X.setTextColor(mcVar.I1(this.h));
            this.Y.setBackground(mcVar.L(this.h));
        }
    }

    @Override // defpackage.xq0
    public final int S2() {
        return 0;
    }

    @Override // defpackage.xq0
    public final View U2() {
        if (this.Q == null) {
            View view = new View(this.h);
            view.setLayoutParams(new AbsListView.LayoutParams(-1, qk2.c(8.0f, this.h)));
            return view;
        }
        LinearLayout linearLayout = this.R;
        if (linearLayout != null) {
            return linearLayout;
        }
        LinearLayout linearLayout2 = (LinearLayout) this.S.inflate(R.layout.layout_top_comments, (ViewGroup) null);
        this.R = linearLayout2;
        this.Y = linearLayout2.findViewById(R.id.comment_header_root);
        TextView textView = (TextView) this.R.findViewById(R.id.commentsRating);
        this.W = textView;
        textView.setText(tf3.b(String.format("%.1f", Float.valueOf(this.Q.getRating()))));
        TextView textView2 = (TextView) this.R.findViewById(R.id.totalRatesTextView);
        this.X = textView2;
        StringBuilder sb = new StringBuilder();
        StringBuilder sbA = p12.a("(");
        sbA.append(this.h.getResources().getString(R.string.from));
        sbA.append(" ");
        sbA.append(this.Q.getRatesCounts()[5]);
        sbA.append(" ");
        sbA.append(this.h.getResources().getString(R.string.person));
        sb.append(tf3.b(sbA.toString()));
        sb.append(")");
        textView2.setText(sb.toString());
        RatingBar ratingBar = (RatingBar) this.R.findViewById(R.id.sendCommentRatingBarSmall);
        this.V = ratingBar;
        ratingBar.setRating(this.Q.getRating());
        this.V.setIsIndicator(true);
        LinearLayout linearLayout3 = (LinearLayout) this.R.findViewById(R.id.commentListRecommendPanel);
        if (ma0.m(this.Q.getRecommendation())) {
            linearLayout3.setVisibility(8);
        } else {
            linearLayout3.setVisibility(0);
            ((android.widget.TextView) this.R.findViewById(R.id.commentListRecommendText)).setText(this.Q.getRecommendation() + " " + getResources().getString(R.string.recommend_book_completion));
        }
        LinearLayout linearLayout4 = (LinearLayout) this.R.findViewById(R.id.seeksLayout);
        LinearLayout linearLayout5 = (LinearLayout) this.R.findViewById(R.id.textLayout);
        if (this.Q.getRateDetails() != null && this.Q.getRateDetails().length > 0) {
            for (po2 po2Var : this.Q.getRateDetails()) {
                MservicesActivity mservicesActivity = this.h;
                int i = zh1.K0;
                ks ksVar = new ks(mservicesActivity);
                ksVar.b = po2Var.point * 20.0f;
                ksVar.c = true;
                ksVar.f = 0;
                ksVar.u = 3;
                ksVar.p = ContextCompat.getColor(this.h, R.color.transparent);
                ksVar.a(20);
                ksVar.m = ContextCompat.getColor(this.h, R.color.green);
                ksVar.v = -1;
                ksVar.t = 6;
                ksVar.k = ContextCompat.getColor(this.h, R.color.text_third);
                ksVar.b();
                ksVar.c();
                ksVar.d = false;
                if (qk3.b().id() != 1) {
                    ksVar.k = qk3.b().S(this.h);
                }
                zh1 zh1Var = new zh1(ksVar);
                zh1Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                zh1Var.setPadding(0, 0, 0, 0);
                TextView textView3 = new TextView(this.h);
                textView3.setLayoutParams(new LinearLayout.LayoutParams(-2, qk2.c(24.0f, this.h)));
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                textView3.setMaxLines(1);
                textView3.setText(po2Var.title);
                textView3.setGravity(21);
                textView3.setTextColor(ContextCompat.getColor(this.h, R.color.text_secondary));
                textView3.setTextSize(0, this.h.getResources().getDimension(R.dimen.text_size_mini));
                if (po2Var.point > 0.0f) {
                    linearLayout4.addView(zh1Var);
                    linearLayout5.addView(textView3);
                }
            }
        }
        return this.R;
    }

    @Override // defpackage.xq0
    public final View V2(Object obj, View view, int i, int i2, ViewGroup viewGroup) {
        CommentViewHolder commentViewHolder;
        b60 b60Var = (b60) obj;
        if (view != null) {
            commentViewHolder = (CommentViewHolder) view.getTag();
        } else {
            CommentViewHolder commentViewHolder2 = new CommentViewHolder(this.a, (RelativeLayout) this.S.inflate(R.layout.item_comment, (ViewGroup) null, false), this.Q == null ? 5 : 0);
            view = commentViewHolder2.f;
            view.setTag(commentViewHolder2);
            view.setClickable(true);
            commentViewHolder = commentViewHolder2;
        }
        commentViewHolder.g(b60Var, new n83(this, b60Var, 2));
        return view;
    }

    @Override // defpackage.xq0
    public final uq0<b60> Z2() {
        a aVar = new a();
        b bVar = new b();
        c cVar = new c();
        if (this.Q == null) {
            return this.P == -1 ? aVar : bVar;
        }
        this.T = true;
        return cVar;
    }

    @Override // defpackage.xq0
    public final boolean e3() {
        return false;
    }

    @Override // defpackage.xq0
    public final boolean f3() {
        return true;
    }

    @Override // defpackage.xq0
    public final List<gv3> h3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gv3(this.h, 0, 1, 0));
        return arrayList;
    }

    @Override // defpackage.xq0, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (wv2.m() && !this.U) {
            n3();
        } else {
            if (wv2.m()) {
                return;
            }
            this.U = false;
            P2();
        }
    }

    @Override // defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        try {
            Bundle arguments = getArguments();
            this.P = arguments.getInt("ACCOUNT_ID", -1);
            this.Q = (jp) arguments.getSerializable("BOOK_WRAPPER_KEY");
            this.O = arguments.getString("TITLE", "");
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.S = LayoutInflater.from(this.h);
        super.onCreate(bundle);
        this.z = false;
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.T = z;
        if (!z || this.U) {
            return;
        }
        n3();
    }

    public final void t3() {
        TextView textView = new TextView(this.h);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        textView.setText(getResources().getString(R.string.empty_comment_list));
        textView.setGravity(17);
        textView.setTextColor(ContextCompat.getColor(this.h, R.color.text_secondary));
        textView.setTextSize(0, getResources().getDimension(R.dimen.text_size_medium));
        O2(textView);
    }

    @Override // defpackage.t42
    public final CharSequence y2() {
        return this.Q != null ? getResources().getString(R.string.book_comments) : this.P == -1 ? getResources().getString(R.string.last_comment_list) : getResources().getString(R.string.user_comment_list);
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        jp jpVar = this.Q;
        if (jpVar != null) {
            return jpVar.getTitle();
        }
        String str = this.O;
        if (str != null) {
            return str;
        }
        return null;
    }
}
