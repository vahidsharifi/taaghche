package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MyBookApplication;
import ir.mservices.mybook.viewholder.QuoteViewHolder;
import ir.mservices.presentation.TextView;
import ir.taaghche.generics.base.MservicesActivity;
import java.util.ArrayList;
import java.util.List;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes2.dex */
public class on2 extends vc1<eo2> {
    public static final /* synthetic */ int Y = 0;
    public TextView O;
    public LayoutInflater Q;
    public int R;
    public int S;
    public int T;
    public String U;
    public b X;
    public String P = "";
    public boolean V = false;
    public boolean W = false;

    public class a implements uq0<eo2> {
        public String a = "";

        /* JADX INFO: renamed from: on2$a$a, reason: collision with other inner class name */
        public class C0165a implements Callback<qn2> {
            public C0165a() {
            }

            @Override // retrofit.Callback
            public final void failure(RetrofitError retrofitError) {
                if (on2.this.isAdded()) {
                    a aVar = a.this;
                    aVar.d(on2.this.getResources().getString(R.string.server_error));
                }
            }

            @Override // retrofit.Callback
            public final void success(qn2 qn2Var, Response response) {
                a.c(a.this, qn2Var);
            }
        }

        public class b implements Callback<qn2> {
            public b() {
            }

            @Override // retrofit.Callback
            public final void failure(RetrofitError retrofitError) {
                on2 on2Var = on2.this;
                int i = on2.Y;
                if (on2Var.h == null || !on2Var.isAdded()) {
                    return;
                }
                a aVar = a.this;
                aVar.d(on2.this.getResources().getString(R.string.server_error));
            }

            @Override // retrofit.Callback
            public final void success(qn2 qn2Var, Response response) {
                a.c(a.this, qn2Var);
            }
        }

        public class c implements Callback<qn2> {
            public c() {
            }

            @Override // retrofit.Callback
            public final void failure(RetrofitError retrofitError) {
                on2 on2Var = on2.this;
                int i = on2.Y;
                if (on2Var.h == null || !on2Var.isAdded()) {
                    return;
                }
                a aVar = a.this;
                aVar.d(on2.this.getResources().getString(R.string.server_error));
            }

            @Override // retrofit.Callback
            public final void success(qn2 qn2Var, Response response) {
                qn2 qn2Var2 = qn2Var;
                on2 on2Var = on2.this;
                int i = on2.Y;
                if (on2Var.h == null || !on2Var.isAdded()) {
                    return;
                }
                a.c(a.this, qn2Var2);
            }
        }

        public class d implements Callback<qn2> {
            public d() {
            }

            @Override // retrofit.Callback
            public final void failure(RetrofitError retrofitError) {
                if (on2.this.isAdded()) {
                    a aVar = a.this;
                    aVar.d(on2.this.getResources().getString(R.string.server_error));
                }
            }

            @Override // retrofit.Callback
            public final void success(qn2 qn2Var, Response response) {
                a.c(a.this, qn2Var);
            }
        }

        public a() {
        }

        public static void c(a aVar, qn2 qn2Var) {
            kn2[] kn2VarArr;
            if (!on2.this.isAdded()) {
                on2 on2Var = on2.this;
                int i = on2.Y;
                on2Var.p3();
                return;
            }
            if (qn2Var == null) {
                on2 on2Var2 = on2.this;
                int i2 = on2.Y;
                on2Var2.p3();
                return;
            }
            on2 on2Var3 = on2.this;
            if (on2Var3.S == 3 && (kn2VarArr = qn2Var.filters) != null && kn2VarArr.length > 0) {
                if (!ma0.m(on2Var3.P)) {
                    kn2[] kn2VarArr2 = qn2Var.filters;
                    int length = kn2VarArr2.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            break;
                        }
                        kn2 kn2Var = kn2VarArr2[i3];
                        if (on2.this.P.equalsIgnoreCase(kn2Var.id)) {
                            kn2Var.selected = true;
                            break;
                        }
                        i3++;
                    }
                } else {
                    kn2[] kn2VarArr3 = qn2Var.filters;
                    int length2 = kn2VarArr3.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length2) {
                            break;
                        }
                        kn2 kn2Var2 = kn2VarArr3[i4];
                        if (ma0.m(kn2Var2.id)) {
                            kn2Var2.selected = true;
                            break;
                        }
                        i4++;
                    }
                }
                b bVar = on2.this.X;
                kn2[] kn2VarArr4 = qn2Var.filters;
                if (kn2VarArr4 == null) {
                    kn2VarArr4 = new kn2[0];
                }
                bVar.h = kn2VarArr4;
                d dVar = bVar.d;
                dVar.a = kn2VarArr4;
                dVar.notifyDataSetChanged();
                bVar.b.setVisibility(bVar.h.length > 0 ? 0 : 8);
                final on2 on2Var4 = on2.this;
                on2Var4.getClass();
                new Handler().post(new Runnable() { // from class: wq0
                    public final /* synthetic */ int b = 0;
                    public final /* synthetic */ int c = 0;
                    public final /* synthetic */ int d = 100;

                    @Override // java.lang.Runnable
                    public final void run() {
                        xq0 xq0Var = on2Var4;
                        xq0Var.k.smoothScrollToPositionFromTop(this.b, this.c, this.d);
                    }
                });
                if (ma0.m(on2.this.P)) {
                    on2.this.X.c.scrollToPosition(0);
                }
            } else if (ma0.m(aVar.a)) {
                on2.this.m3();
            }
            if (qn2Var.quotes == null) {
                if (ma0.m(aVar.a)) {
                    on2.this.t3();
                }
                on2.this.p3();
                return;
            }
            if (!qn2Var.hasMore) {
                on2.this.p3();
            }
            if (qn2Var.quotes.size() > 0) {
                aVar.a = qn2Var.lastId;
                on2.this.Q2(qn2Var.quotes);
            } else {
                if (ma0.m(aVar.a)) {
                    on2.this.t3();
                }
                on2.this.p3();
            }
        }

        @Override // defpackage.uq0
        public final void a() {
            int i;
            int i2;
            on2 on2Var = on2.this;
            if (!on2Var.V) {
                on2Var.p3();
                return;
            }
            if (!wv2.m()) {
                d(on2.this.getResources().getString(R.string.network_error));
                return;
            }
            on2 on2Var2 = on2.this;
            on2Var2.W = true;
            int i3 = on2Var2.S;
            if (i3 == 0 && (i2 = on2Var2.T) != 0) {
                on2Var2.a.b.p(i2, this.a, new C0165a());
                return;
            }
            if (i3 == 1 && (i = on2Var2.R) != -1) {
                on2Var2.a.b.q0(i, this.a, new b());
            } else if (i3 == 2) {
                on2Var2.a.b.l0(this.a, new c());
            } else if (i3 == 3) {
                on2Var2.a.b.n0(this.a, on2Var2.P, new d());
            }
        }

        @Override // defpackage.uq0
        public final List<eo2> b() {
            return null;
        }

        public final void d(String str) {
            if (on2.this.isAdded()) {
                on2 on2Var = on2.this;
                int i = on2.Y;
                on2Var.p3();
                if (ma0.m(this.a)) {
                    on2.this.P2();
                }
            }
        }

        @Override // defpackage.uq0
        public final void reset() {
            this.a = "";
        }
    }

    public static class b extends eu3 {
        public FrameLayout b;
        public RecyclerView c;
        public d d;
        public LinearLayoutManager e;
        public View f;
        public e g;
        public kn2[] h;
        public Context i;

        public class a implements RecyclerView.OnItemTouchListener {
            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 2 || recyclerView.getParent() == null) {
                    return false;
                }
                recyclerView.getParent().requestDisallowInterceptTouchEvent(true);
                if (recyclerView.getParent().getParent() == null) {
                    return false;
                }
                recyclerView.getParent().getParent().requestDisallowInterceptTouchEvent(true);
                return false;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public final void onRequestDisallowInterceptTouchEvent(boolean z) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public final void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            }
        }

        public b(Context context) {
            super(context);
            this.h = new kn2[0];
            this.i = context;
            FrameLayout frameLayout = (FrameLayout) this.a.inflate(R.layout.item_quote_filters, (ViewGroup) null, false);
            this.b = frameLayout;
            this.f = frameLayout.findViewById(R.id.dividerExploreBook);
            this.b.setVisibility(8);
            this.c = (RecyclerView) this.b.findViewById(R.id.list);
            this.d = new d(context, this.h);
            this.e = new LinearLayoutManager(context, 0, true);
            this.g = new e((int) context.getResources().getDimension(R.dimen.small_padding));
            this.c.setClickable(true);
            this.c.setAdapter(this.d);
            this.c.setLayoutManager(this.e);
            this.c.addItemDecoration(this.g);
            this.c.addOnItemTouchListener(new a());
            mc mcVarB = qk3.b();
            if (mcVarB.id() != 1) {
                this.b.setBackgroundColor(mcVarB.S1(this.i));
                this.f.setBackgroundColor(mcVarB.u0(this.i));
            }
        }

        @Override // defpackage.eu3
        public final View a() {
            return this.b;
        }
    }

    public static class c extends RecyclerView.ViewHolder {
        public TextView a;

        public c(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.text);
            this.a.setTextColor(qk3.b().S(MyBookApplication.o));
        }
    }

    public static class d extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        public kn2[] a;
        public Context b;
        public b c;

        public class a implements View.OnClickListener {
            public final /* synthetic */ c a;

            public a(c cVar) {
                this.a = cVar;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int adapterPosition = this.a.getAdapterPosition();
                d dVar = d.this;
                if (dVar.c == null || adapterPosition < 0) {
                    return;
                }
                kn2[] kn2VarArr = dVar.a;
                if (adapterPosition < kn2VarArr.length) {
                    for (kn2 kn2Var : kn2VarArr) {
                        kn2Var.selected = false;
                    }
                    d dVar2 = d.this;
                    kn2[] kn2VarArr2 = dVar2.a;
                    kn2VarArr2[adapterPosition].selected = true;
                    dVar2.notifyItemRangeChanged(0, kn2VarArr2.length);
                    b bVar = d.this.c;
                    String str = ((kn2) view.getTag()).id;
                    on2 on2Var = (on2) ((ln2) bVar).a;
                    on2Var.P = str;
                    on2Var.n3();
                }
            }
        }

        public interface b {
        }

        public d(Context context, kn2[] kn2VarArr) {
            this.b = context;
            this.a = kn2VarArr == null ? new kn2[0] : kn2VarArr;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.a.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            c cVar = (c) viewHolder;
            cVar.itemView.setTag(this.a[i]);
            cVar.a.setText(this.a[i].text);
            cVar.itemView.setOnClickListener(new a(cVar));
            if (this.a[i].selected) {
                cVar.a.setBackground(ContextCompat.getDrawable(this.b, R.drawable.design_quote_filter));
                cVar.a.setTextColor(ContextCompat.getColor(this.b, R.color.white));
                cVar.a.setTypeFaceStyle(1);
            } else {
                cVar.a.setBackground(null);
                cVar.a.setTextColor(ContextCompat.getColor(this.b, R.color.text_third));
                cVar.a.setTypeFaceStyle(0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new c(LayoutInflater.from(this.b).inflate(R.layout.item_quote_filter, viewGroup, false));
        }
    }

    public static class e extends RecyclerView.ItemDecoration {
        public boolean a = true;
        public final int b;

        public e(int i) {
            this.b = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            if (recyclerView.getChildAdapterPosition(view) == 0) {
                if (this.a) {
                    int i = this.b;
                    rect.right = i;
                    rect.left = i;
                    return;
                } else {
                    int i2 = this.b;
                    rect.left = i2;
                    rect.right = i2;
                    return;
                }
            }
            if (recyclerView.getChildAdapterPosition(view) == recyclerView.getAdapter().getItemCount() - 1) {
                if (this.a) {
                    rect.left = this.b;
                    return;
                } else {
                    rect.right = this.b;
                    return;
                }
            }
            if (this.a) {
                rect.left = this.b;
            } else {
                rect.right = this.b;
            }
        }
    }

    public static Bundle u3(int i, int i2, int i3, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("TYPE", i);
        bundle.putInt("ACCOUNT_ID", i2);
        bundle.putInt("BOOK_ID", i3);
        bundle.putString("TITLE", str);
        return bundle;
    }

    @Override // defpackage.xq0, defpackage.t42
    public final void J2(boolean z) {
        if (this.V) {
            super.J2(z);
        }
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        TextView textView = this.O;
        if (textView != null) {
            textView.setTextColor(mcVar.S(this.h));
            this.O.setBackgroundColor(mcVar.S1(this.h));
        }
    }

    @Override // defpackage.xq0
    public final int S2() {
        return -1;
    }

    @Override // defpackage.xq0
    public final View U2() {
        if (this.S != 3) {
            return null;
        }
        if (this.X == null) {
            b bVar = new b(this.h);
            this.X = bVar;
            bVar.d.c = new ln2(this);
        }
        return this.X.b;
    }

    @Override // defpackage.xq0
    public final View V2(Object obj, View view, int i, int i2, ViewGroup viewGroup) {
        QuoteViewHolder quoteViewHolder;
        eo2 eo2Var = (eo2) obj;
        if (view != null) {
            quoteViewHolder = (QuoteViewHolder) view.getTag();
        } else {
            int i3 = 0;
            view = this.Q.inflate(R.layout.item_quote, viewGroup, false);
            int i4 = this.S;
            if (i4 == 0) {
                i3 = 1;
            } else if (i4 == 1) {
                i3 = 2;
            } else if (i4 == 2 || i4 == 3) {
                i3 = 3;
            }
            quoteViewHolder = new QuoteViewHolder(this.h, this.a, view, i3);
            view.setTag(quoteViewHolder);
        }
        quoteViewHolder.d(eo2Var, new mn2(this, eo2Var), new nn2(this));
        return view;
    }

    @Override // defpackage.xq0
    public final uq0<eo2> Z2() {
        return new a();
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
        MservicesActivity mservicesActivity = this.h;
        arrayList.add(new gv3(mservicesActivity, 0, 1, mservicesActivity.getResources().getDimensionPixelSize(R.dimen.new_large_padding) / 2));
        return arrayList;
    }

    @Override // defpackage.xq0, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (wv2.m() && !this.W) {
            n3();
        } else {
            if (wv2.m()) {
                return;
            }
            this.W = false;
            P2();
        }
    }

    @Override // defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Bundle arguments = getArguments();
        this.S = arguments.getInt("TYPE", -1);
        this.R = arguments.getInt("ACCOUNT_ID", -1);
        this.T = arguments.getInt("BOOK_ID", 0);
        this.U = arguments.getString("TITLE", "");
        super.onCreate(bundle);
        this.Q = LayoutInflater.from(this.h);
        this.z = false;
    }

    @Override // defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.V = z;
        if (!z || this.W) {
            return;
        }
        n3();
    }

    public final void t3() {
        int dimension = (int) getResources().getDimension(R.dimen.xlarge_padding);
        TextView textView = new TextView(this.h);
        this.O = textView;
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.O.setBackgroundColor(qk3.b().S1(this.h));
        this.O.setPadding(dimension, dimension, dimension, dimension);
        this.O.setGravity(17);
        if (this.R == this.a.g.d().id && wv2.l()) {
            this.O.setText(getResources().getString(R.string.events_quote_hint));
        } else {
            this.O.setText(getResources().getString(R.string.empty_quote_list));
        }
        this.O.setTextColor(qk3.b().S(this.h));
        this.O.setTextSize(0, getResources().getDimension(R.dimen.text_size_medium));
        O2(this.O);
    }

    @Override // defpackage.t42
    public final CharSequence y2() {
        int i = this.S;
        return i == 0 ? getResources().getString(R.string.book_quote_list) : i == 2 ? getResources().getString(R.string.user_liked_quote_list) : i == 1 ? getResources().getString(R.string.user_quote_list) : getResources().getString(R.string.quotes);
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return this.U;
    }
}
