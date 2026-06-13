package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import carbon.widget.FrameLayout;
import defpackage.ps1;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.SwitchButton;
import ir.mservices.presentation.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class as1 extends vb1 implements ps1.a {
    public static final /* synthetic */ int T0 = 0;
    public g60 B0;
    public ps1 C0;
    public View D0;
    public View E0;
    public View F0;
    public TextView G0;
    public ImageView H0;
    public ImageView I0;
    public View J0;
    public TextView K0;
    public ImageView L0;
    public View M0;
    public SwitchButton N0;
    public TextView O0;
    public md3 P0;
    public List<md3> Q0;
    public final n70 R0 = new n70();
    public Boolean S0 = Boolean.TRUE;

    public class a implements uq0<jp> {
        public a() {
        }

        @Override // defpackage.uq0
        public final void a() {
        }

        @Override // defpackage.uq0
        public final List<jp> b() {
            List<jp> listL;
            as1 as1Var = as1.this;
            int i = as1Var.P;
            if (i > 0) {
                listL = ((he0) as1Var.s0.c).w(i, as1Var.T, es1.x0, as1Var.p0, as1Var.P0.id);
            } else {
                int i2 = as1Var.Q;
                if (i2 == 4) {
                    listL = ((he0) as1Var.s0.c).o(as1Var.T, es1.x0);
                } else if (i2 == 5) {
                    listL = ((he0) as1Var.s0.c).j(as1Var.T, es1.x0);
                } else if (i2 == 7) {
                    listL = ((he0) as1Var.s0.c).h(as1Var.T, es1.x0, as1Var.p0, as1Var.P0.id);
                } else if (i2 == 10) {
                    listL = ((he0) as1Var.s0.c).n(as1Var.T, es1.x0, as1Var.P0.id);
                } else {
                    listL = ((he0) as1Var.s0.c).l(as1Var.T, es1.x0, as1Var.S, as1Var.p0, as1Var.P0.id);
                }
            }
            Iterator<jp> it = listL.iterator();
            while (it.hasNext()) {
                as1.this.A3(it.next());
            }
            as1 as1Var2 = as1.this;
            as1Var2.T = listL.size() + as1Var2.T;
            as1 as1Var3 = as1.this;
            if (!as1Var3.p0 && as1Var3.T == 0 && as1Var3.Q != 1) {
                int i3 = as1.T0;
                as1Var3.h.runOnUiThread(new qy1(this, 3));
            }
            return listL;
        }

        @Override // defpackage.uq0
        public final void reset() {
            as1.this.T = 0;
        }
    }

    @Override // defpackage.es1, defpackage.t42
    public final int A2() {
        return 5;
    }

    @Override // defpackage.t42
    public final void I2(View view, int i) {
        if (i == 1) {
            MainActivity mainActivity = (MainActivity) this.h;
            mainActivity.getClass();
            ks1 ks1Var = new ks1();
            Bundle bundle = new Bundle();
            bundle.putSerializable("COLLECTION_QUERY", "");
            ks1Var.setArguments(bundle);
            mainActivity.V(ks1Var);
            kr1 kr1Var = ic.b;
            if (kr1Var != null) {
                kr1Var.c("lb_click_search", null);
            }
        }
    }

    @Override // ps1.a
    public final void L0(boolean z) {
        if (this.V && z) {
            this.U = true;
        } else if (!z) {
            this.E0.animate().alpha(0.0f).setDuration(200L);
        } else {
            this.E0.animate().alpha(0.0f).setDuration(200L);
            o3();
        }
    }

    @Override // defpackage.es1, defpackage.t42
    public final void N2(mc mcVar) {
        TextView textView = this.G0;
        if (textView != null) {
            textView.setTextColor(mcVar.Q1(this.h));
            this.H0.setColorFilter(mcVar.A(this.h));
            this.I0.setColorFilter(mcVar.Q1(this.h));
            this.F0.setBackgroundColor(mcVar.u0(this.h));
            this.L0.setColorFilter(mcVar.Q1(this.h));
        }
        this.J0.setBackground(mcVar.P(this.h));
        this.K0.setTextColor(mcVar.Q1(this.h));
        this.O0.setTextColor(mcVar.Q1(this.h));
    }

    @Override // defpackage.es1, defpackage.xq0
    public final View U2() {
        if (this.D0 == null) {
            View viewInflate = this.h.n.inflate(R.layout.item_library_collection_btn, (ViewGroup) null);
            this.D0 = viewInflate;
            View viewFindViewById = viewInflate.findViewById(R.id.libraryCategoryPanel);
            this.H0 = (ImageView) this.D0.findViewById(R.id.libCatIcon);
            this.I0 = (ImageView) this.D0.findViewById(R.id.arrow);
            this.G0 = (TextView) this.D0.findViewById(R.id.txtLibCat);
            this.F0 = this.D0.findViewById(R.id.dividerLibCat);
            this.E0 = this.D0.findViewById(R.id.loading);
            this.J0 = this.D0.findViewById(R.id.libraryListHeaderSortPanel);
            this.K0 = (TextView) this.D0.findViewById(R.id.libraryListHeaderSortTxt);
            this.K0 = (TextView) this.D0.findViewById(R.id.libraryListHeaderSortTxt);
            this.L0 = (ImageView) this.D0.findViewById(R.id.libIcSort);
            this.M0 = this.D0.findViewById(R.id.libraryListHeaderFilterPanel);
            this.N0 = (SwitchButton) this.D0.findViewById(R.id.libraryListHeaderShowReadSwitch);
            this.O0 = (TextView) this.D0.findViewById(R.id.libraryListHeaderShowReadTxt);
            this.N0.setOnCheckedChangeListener(new qq1(this));
            int i = 5;
            this.O0.setOnClickListener(new i20(this, i));
            viewFindViewById.setOnClickListener(new kz0(this, 6));
            this.J0.setOnClickListener(new lz0(this, i));
        }
        TextView textView = this.K0;
        if (textView != null) {
            textView.setText(this.P0.title);
        }
        return this.D0;
    }

    @Override // ps1.a
    public final void Z0() {
        if (this.V) {
            return;
        }
        this.E0.animate().alpha(1.0f).setDuration(200L);
    }

    @Override // defpackage.es1, defpackage.xq0
    public final uq0<jp> Z2() {
        return new a();
    }

    @Override // defpackage.es1, defpackage.xq0
    public final boolean i3() {
        this.m.setRefreshing(false);
        v3();
        this.C0.b(true);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<md3>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<md3>] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<md3>] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList, java.util.List<md3>] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.ArrayList, java.util.List<md3>] */
    @Override // defpackage.es1, defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        this.Q0 = arrayList;
        arrayList.add(new md3(5, getString(R.string.last_activity)));
        this.Q0.add(new md3(1, getString(R.string.last_buy)));
        this.Q0.add(new md3(2, getString(R.string.last_study)));
        this.Q0.add(new md3(3, getString(R.string.alphabet_sort)));
        this.Q0.add(new md3(4, getString(R.string.progress_percentage)));
        md3 md3Var = new md3(5, getString(R.string.last_activity));
        this.P0 = md3Var;
        if (md3Var.title.equalsIgnoreCase(getString(R.string.author_name))) {
            this.P0 = (md3) this.Q0.get(0);
        }
        super.onCreate(bundle);
        this.Q = 1;
        this.p0 = false;
    }

    @Override // defpackage.es1, defpackage.xq0, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.R0.b(this.w0.c(w2.class).a(new mx(this, 4)));
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // defpackage.es1, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ps1 ps1Var = this.C0;
        if (ps1Var.d.contains(this)) {
            ps1Var.d.remove(this);
        }
    }

    @Override // defpackage.es1, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.R0.a();
        super.onDestroyView();
    }

    @Override // defpackage.es1, defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ps1 ps1Var = this.C0;
        if (!ps1Var.d.contains(this)) {
            ps1Var.d.add(this);
        }
        if (wv2.l()) {
            this.C0.b(true);
            new Handler().postDelayed(new u0(this, 3), 700L);
        }
    }

    @Override // ps1.a
    public final void q0(boolean z) {
        if (this.V && z) {
            this.U = true;
        } else if (!z) {
            this.E0.animate().alpha(0.0f).setDuration(200L);
        } else {
            this.E0.animate().alpha(0.0f).setDuration(200L);
            o3();
        }
    }

    @Override // defpackage.t42
    public final ArrayList<q1> w2() {
        if (!wv2.l()) {
            return null;
        }
        ArrayList<q1> arrayList = new ArrayList<>();
        ImageView imageView = new ImageView(this.h);
        new AppCompatImageView(this.h);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.action_bar_height);
        FrameLayout.d dVar = new FrameLayout.d(dimensionPixelSize, dimensionPixelSize);
        ((FrameLayout.LayoutParams) dVar).leftMargin = qk2.c(6.0f, this.h);
        imageView.setPadding(qk2.c(16.0f, this.h), qk2.c(16.0f, this.h), qk2.c(16.0f, this.h), qk2.c(16.0f, this.h));
        imageView.setLayoutParams(dVar);
        imageView.setContentDescription(getResources().getString(R.string.search));
        imageView.setImageResource(R.drawable.bottom_navigation_search);
        imageView.setColorFilter(qk3.b().A(this.h));
        int i = zo1.e0;
        arrayList.add(new q1(1, 1, imageView));
        return arrayList;
    }

    @Override // defpackage.es1
    public final hq0 w3() {
        return new ch0();
    }

    @Override // defpackage.t42
    public final CharSequence y2() {
        return getResources().getString(R.string.all_my_books);
    }

    @Override // defpackage.es1, defpackage.t42
    public final CharSequence z2() {
        return getResources().getString(R.string.my_books);
    }
}
