package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public class qw0 extends lb1 {
    public static final /* synthetic */ int D = 0;
    public TextView A;
    public ImageView C;
    public String p;
    public String q;
    public View y;
    public View z;
    public String r = null;
    public pk0 s = null;
    public boolean B = true;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            qw0 qw0Var = qw0.this;
            qw0Var.r = null;
            qw0Var.a.b.e0(qw0Var.p, new rw0(qw0Var));
            qw0.this.R2();
        }
    }

    public static Bundle Q2(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTERNAL_URL", str);
        bundle.putString("EXTERNAL_TITLE", null);
        return bundle;
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        this.A.setTextColor(mcVar.Q1(this.h));
        this.C.setColorFilter(mcVar.I1(this.h));
    }

    public final void P2(pk0 pk0Var) {
        if (pk0Var.type == 11) {
            this.h.onBackPressed();
        }
        ((MainActivity) this.h).l0(pk0Var, null, false);
        if (pk0Var.type == 3) {
            this.h.onBackPressed();
        }
    }

    public final void R2() {
        if (ma0.m(this.r)) {
            this.y.setVisibility(0);
            this.z.setVisibility(4);
        } else {
            this.y.setVisibility(4);
            this.A.setText(this.r);
            this.z.setVisibility(0);
        }
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.p = arguments.getString("EXTERNAL_URL");
        this.q = arguments.getString("EXTERNAL_TITLE");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.row_loading_big_dark, viewGroup, false);
        this.y = viewInflate;
        viewInflate.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
        View viewInflate2 = layoutInflater.inflate(R.layout.item_first_page_error, (ViewGroup) null, false);
        this.z = viewInflate2;
        viewInflate2.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.A = (TextView) this.z.findViewById(R.id.firstPageErrorTitle);
        ImageView imageView = (ImageView) this.z.findViewById(R.id.firstPageErrorRetryBtn);
        this.C = imageView;
        imageView.setOnClickListener(new a());
        FrameLayout frameLayout = new FrameLayout(this.h);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.addView(this.y);
        frameLayout.addView(this.z);
        R2();
        if (this.B) {
            this.r = null;
            this.a.b.e0(this.p, new rw0(this));
            this.B = false;
        }
        return frameLayout;
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.s != null) {
            new Handler().post(new qz0(this, 2));
        }
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return this.q;
    }
}
