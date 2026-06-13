package defpackage;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.views.ButtonWithLoading;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes2.dex */
public class tj3 extends pd1 {
    public static final /* synthetic */ int G = 0;
    public View A;
    public TextView B;
    public FrameLayout F;
    public ry0 p;
    public int q;
    public String r;
    public int s;
    public View z;
    public String y = "";
    public boolean C = true;
    public String D = null;
    public kh3 E = null;

    public class a implements Callback<kh3> {
        public a() {
        }

        @Override // retrofit.Callback
        public final void failure(RetrofitError retrofitError) {
            tj3 tj3Var = tj3.this;
            int i = tj3.G;
            tj3Var.D = tj3Var.h.getResources().getString(R.string.network_connection_error);
            if (tj3.this.isAdded()) {
                tj3.this.T2();
            }
        }

        @Override // retrofit.Callback
        public final void success(kh3 kh3Var, Response response) {
            kh3 kh3Var2 = kh3Var;
            if (!tj3.this.isAdded()) {
                tj3.this.E = kh3Var2;
                return;
            }
            tj3 tj3Var = tj3.this;
            int i = tj3.G;
            tj3Var.R2(kh3Var2);
        }
    }

    @Override // defpackage.t42
    public final boolean H2() {
        return true;
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        this.B.setTextColor(mcVar.Q1(this.h));
    }

    public final void P2(ry0 ry0Var, int i, String str, int i2) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("BUNDLE_FILTER", ry0Var);
        bundle.putInt("BUNDLE_ORDER", i);
        bundle.putString("BUNDLE_TITLE", str);
        bundle.putInt("BUNDLE_DESTINATION", i2);
        setArguments(bundle);
    }

    public final void Q2() {
        View viewInflate = LayoutInflater.from(this.h).inflate(R.layout.fragment_inner_page_no_connection, (ViewGroup) null, false);
        this.A = viewInflate;
        viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.A.setBackgroundColor(qk3.b().S1(this.h));
        TextView textView = (TextView) this.A.findViewById(R.id.title);
        this.B = textView;
        textView.setTextColor(qk3.b().Q1(this.h));
        ((ButtonWithLoading) this.A.findViewById(R.id.retry)).setOnClickListener(new hm3(this, 3));
    }

    public final void R2(kh3 kh3Var) {
        if (ma0.m(this.r)) {
            this.r = kh3Var.title;
        }
        if (kh3Var.getBookList() != null) {
            if (kh3Var.getBookList().isTabSeparated()) {
                MainActivity mainActivity = (MainActivity) this.h;
                ry0 ry0Var = this.p;
                int i = this.q;
                String str = this.r;
                int i2 = this.s;
                mainActivity.getClass();
                ti3 ti3Var = new ti3();
                Bundle bundle = new Bundle();
                bundle.putSerializable("FILTERS", ry0Var);
                bundle.putInt("ORDER", i);
                bundle.putString("TITLE", str);
                bundle.putInt("DESTINATION", i2);
                bundle.putSerializable("GET_EVERYTHING_RESPONSE", kh3Var);
                ti3Var.setArguments(bundle);
                mainActivity.V(ti3Var);
                return;
            }
            MainActivity mainActivity2 = (MainActivity) this.h;
            ry0 ry0Var2 = this.p;
            int i3 = this.q;
            String str2 = this.r;
            int i4 = this.s;
            mainActivity2.getClass();
            to toVar = new to();
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable("FILTERS", ry0Var2);
            bundle2.putInt("ORDER", i3);
            bundle2.putString("TITLE", str2);
            bundle2.putInt("DESTINATION", i4);
            bundle2.putSerializable("GET_EVERYTHING_RESPONSE", kh3Var);
            toVar.setArguments(bundle2);
            mainActivity2.V(toVar);
        }
    }

    public final void S2() {
        this.a.b.N(new y71().h(this.p), this.q, this.y, new a());
    }

    public final void T2() {
        if (ma0.m(this.D)) {
            this.z.setVisibility(0);
            this.A.setVisibility(4);
        } else {
            this.z.setVisibility(4);
            this.B.setText(this.D);
            this.A.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        FrameLayout frameLayout = this.F;
        if (frameLayout != null) {
            frameLayout.removeViewAt(1);
            Q2();
            this.F.addView(this.A, 1);
        }
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.p = (ry0) arguments.getSerializable("BUNDLE_FILTER");
        this.q = arguments.getInt("BUNDLE_ORDER");
        this.r = arguments.getString("BUNDLE_TITLE");
        this.s = arguments.getInt("BUNDLE_DESTINATION");
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.row_loading_big_dark, viewGroup, false);
        this.z = viewInflate;
        viewInflate.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
        Q2();
        FrameLayout frameLayout = new FrameLayout(this.h);
        this.F = frameLayout;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.F.addView(this.z, 0);
        this.F.addView(this.A, 1);
        T2();
        if (this.C) {
            S2();
            this.C = false;
        }
        this.h.Z();
        return this.F;
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.E != null) {
            new Handler().post(new lr0(this, 2));
        }
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return null;
    }
}
