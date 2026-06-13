package defpackage;

import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import defpackage.dg1;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.SwitchButton;
import ir.mservices.presentation.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class es1 extends wb1<jp> implements dg1.b, nm0 {
    public static int x0 = 20;
    public int Q;
    public String R;
    public int S;
    public View W;
    public View X;
    public TextView Y;
    public View Z;
    public SwitchButton a0;
    public View b0;
    public ImageView c0;
    public TextView d0;
    public View e0;
    public View f0;
    public TextView g0;
    public TextView h0;
    public TextView i0;
    public ImageView j0;
    public View k0;
    public TextView l0;
    public ImageView m0;
    public List<md3> n0;
    public md3 o0;
    public boolean p0;
    public hq0 q0;
    public oi3 s0;
    public om t0;
    public rm0 u0;
    public pk2 v0;
    public rt0 w0;
    public final n70 O = new n70();
    public int P = -1;
    public int T = 0;
    public boolean U = false;
    public boolean V = false;
    public int r0 = -1;

    public class a implements uq0<jp> {
        public a() {
        }

        @Override // defpackage.uq0
        public final void a() {
        }

        @Override // defpackage.uq0
        public final List<jp> b() {
            List<jp> listL;
            es1 es1Var = es1.this;
            int i = es1Var.P;
            if (i > 0) {
                listL = ((he0) es1Var.s0.c).w(i, es1Var.T, es1.x0, es1Var.p0, es1Var.o0.id);
            } else {
                int i2 = es1Var.Q;
                if (i2 == 4) {
                    listL = ((he0) es1Var.s0.c).o(es1Var.T, es1.x0);
                } else if (i2 == 5) {
                    listL = ((he0) es1Var.s0.c).j(es1Var.T, es1.x0);
                } else if (i2 == 7) {
                    listL = ((he0) es1Var.s0.c).h(es1Var.T, es1.x0, es1Var.p0, es1Var.o0.id);
                } else if (i2 == 10) {
                    listL = ((he0) es1Var.s0.c).n(es1Var.T, es1.x0, es1Var.o0.id);
                } else {
                    listL = ((he0) es1Var.s0.c).l(es1Var.T, es1.x0, es1Var.S, es1Var.p0, es1Var.o0.id);
                }
            }
            Iterator<jp> it = listL.iterator();
            while (it.hasNext()) {
                es1.this.A3(it.next());
            }
            es1 es1Var2 = es1.this;
            es1Var2.T = listL.size() + es1Var2.T;
            es1 es1Var3 = es1.this;
            if (!es1Var3.p0 && es1Var3.T == 0 && es1Var3.Q != 1) {
                es1Var3.h.runOnUiThread(new p90(this, 6));
            }
            return listL;
        }

        @Override // defpackage.uq0
        public final void reset() {
            es1.this.T = 0;
        }
    }

    @Override // defpackage.t42
    public int A2() {
        return 17;
    }

    public final void A3(jp jpVar) {
        if (jpVar.isAudioBook()) {
            jpVar.setAreAudioFilesDownloaded(this.u0.l(jpVar));
        }
    }

    public final void B3() {
        int iH = ap.h() * 10;
        x0 = iH;
        if (iH > 40) {
            x0 = ap.h() * 8;
        }
    }

    @Override // defpackage.t42
    public boolean D2() {
        return true;
    }

    @Override // defpackage.nm0
    public final void G0(wm0 wm0Var) {
    }

    @Override // dg1.b
    public void K0(jp jpVar, int i) {
        if (jpVar == null) {
            return;
        }
        A3(jpVar);
        jpVar.getId();
        if (i == 1) {
            q3(jpVar);
            g3();
            return;
        }
        if (i == 2) {
            if (this.V) {
                this.U = true;
                return;
            } else {
                o3();
                return;
            }
        }
        if (i != 3) {
            return;
        }
        k3(jpVar);
        if (X2() == 0) {
            o3();
        } else {
            g3();
        }
    }

    @Override // defpackage.t42
    public boolean K2() {
        return !(this instanceof as1);
    }

    @Override // defpackage.t42
    public void N2(mc mcVar) {
        View view = this.W;
        if (view != null) {
            view.setBackgroundColor(mcVar.S1(this.h));
            this.X.setBackground(mcVar.P(this.h));
            this.Y.setTextColor(mcVar.Q1(this.h));
            this.Z.setBackgroundColor(mcVar.S1(this.h));
            this.b0.setBackground(mcVar.P(this.h));
            this.c0.setColorFilter(mcVar.Q1(this.h));
            this.d0.setTextColor(mcVar.Q1(this.h));
            this.k0.setBackground(mcVar.f(this.h));
            this.m0.setColorFilter(mcVar.Q1(this.h));
            this.l0.setTextColor(mcVar.Q1(this.h));
        }
        hq0 hq0Var = this.q0;
        if (hq0Var != null) {
            hq0Var.b(this.h, mcVar);
        }
    }

    @Override // defpackage.xq0
    public final int S2() {
        return 0;
    }

    @Override // defpackage.xq0
    public View U2() {
        if (this.W == null) {
            View viewInflate = this.h.n.inflate(R.layout.item_library_list_header, (ViewGroup) null);
            this.W = viewInflate;
            this.X = viewInflate.findViewById(R.id.libraryListHeaderSortPanel);
            this.Y = (TextView) this.W.findViewById(R.id.libraryListHeaderSortTxt);
            this.Z = this.W.findViewById(R.id.libraryListHeaderFilterPanel);
            this.a0 = (SwitchButton) this.W.findViewById(R.id.libraryListHeaderFilterSwitch);
            this.b0 = this.W.findViewById(R.id.libraryListHeaderDeletePanel);
            this.c0 = (ImageView) this.W.findViewById(R.id.icRemoveAll);
            this.d0 = (TextView) this.W.findViewById(R.id.txtRemoveAll);
            this.a0 = (SwitchButton) this.W.findViewById(R.id.libraryListHeaderFilterSwitch);
            this.k0 = this.W.findViewById(R.id.vHeaderBottomSeparator);
            this.m0 = (ImageView) this.W.findViewById(R.id.libIcSort);
            this.l0 = (TextView) this.W.findViewById(R.id.libraryListHeaderFilterTxt);
            this.a0.setOnCheckedChangeListener(new s0(this));
            int i = 7;
            this.X.setOnClickListener(new ty(this, i));
            this.b0.setOnClickListener(new sy(this, i));
            this.l0.setOnClickListener(new yy(this, 10));
            int i2 = this.Q;
            if (i2 == 4) {
                this.X.setVisibility(8);
                this.Z.setVisibility(8);
                this.b0.setVisibility(0);
            } else if (i2 == 3 || i2 == 7 || this.P > 0) {
                this.X.setVisibility(0);
                this.Z.setVisibility(8);
                this.b0.setVisibility(8);
            } else {
                this.X.setVisibility(0);
                this.Z.setVisibility(0);
                this.b0.setVisibility(8);
            }
        }
        TextView textView = this.Y;
        if (textView != null) {
            textView.setText(this.o0.title);
        }
        this.a0.setChecked(this.p0);
        return this.W;
    }

    @Override // defpackage.xq0
    public final View Y2(ViewGroup viewGroup) {
        return this.h.n.inflate(R.layout.row_loading_small_dark, viewGroup, false);
    }

    @Override // defpackage.xq0
    public uq0<jp> Z2() {
        return new a();
    }

    @Override // defpackage.xq0
    public final boolean e3() {
        return true;
    }

    @Override // defpackage.xq0
    public boolean f3() {
        return true;
    }

    @Override // defpackage.xq0
    public List<gv3> h3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gv3(this.h, 0, ap.h(), this.h.getResources().getDimensionPixelSize(R.dimen.new_large_padding) / 2, false, 85));
        return arrayList;
    }

    @Override // defpackage.xq0
    public boolean i3() {
        this.m.setRefreshing(false);
        v3();
        return false;
    }

    @Override // defpackage.nm0
    public final void n0(wm0 wm0Var, int i) {
        if (wm0Var.getStatus() != 140 || i == 252) {
            return;
        }
        jp jpVarP = ((he0) this.s0.c).p(this.u0.e(wm0Var).intValue());
        if (jpVarP == null) {
            return;
        }
        K0(jpVarP, 1);
    }

    @Override // defpackage.xq0, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        B3();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<md3>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<md3>] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<md3>] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList, java.util.List<md3>] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.ArrayList, java.util.List<md3>] */
    @Override // defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        x3();
        B3();
        ArrayList arrayList = new ArrayList();
        this.n0 = arrayList;
        arrayList.add(new md3(5, getString(R.string.last_activity)));
        this.n0.add(new md3(1, getString(R.string.last_buy)));
        this.n0.add(new md3(2, getString(R.string.last_study)));
        this.n0.add(new md3(3, getString(R.string.alphabet_sort)));
        this.n0.add(new md3(4, getString(R.string.progress_percentage)));
        md3 md3Var = (md3) new y71().c(this.v0.a.getString("PREFS_LIBRARY_SORT_FIELD_NEW", ""), md3.class);
        this.o0 = md3Var;
        if (md3Var == null || md3Var.title.equalsIgnoreCase(getString(R.string.author_name))) {
            this.o0 = (md3) this.n0.get(0);
        }
        int i = this.Q;
        if (i == 2 || i == 9) {
            this.p0 = this.v0.a.getInt("PREFS_LIBRARY_DOWNLOAD_FILTER", 0) != 0;
        } else {
            this.p0 = false;
        }
        this.z = false;
        super.onCreate(bundle);
    }

    @Override // defpackage.xq0, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.O.b(this.w0.c(pq0.class).a(new iy1(this, 3)));
        int i = 2;
        this.O.b(this.w0.b(v2.class).a(new jy1(this, i)));
        this.O.b(this.w0.b(hv2.class).a(new bz1(this, i)));
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        he0 he0Var = (he0) this.s0.c;
        if (he0Var.c.contains(this)) {
            he0Var.c.remove(this);
        }
        this.u0.u(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.O.a();
        super.onDestroyView();
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.V = true;
    }

    @Override // defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.V = false;
        if (this.U) {
            this.U = false;
            o3();
        }
        v3();
        String str = this.R;
        if (TextUtils.isEmpty(str)) {
            l80.b(getResources().getString(R.string.library));
        } else {
            l80.b(str);
        }
        this.u0.q(this);
        he0 he0Var = (he0) this.s0.c;
        he0Var.getClass();
        ArrayList<dg1.b> arrayList = new ArrayList<>();
        he0Var.c = arrayList;
        if (arrayList.contains(this)) {
            return;
        }
        he0Var.c.add(this);
    }

    public final boolean u3() {
        hq0 hq0VarW3 = w3();
        this.q0 = hq0VarW3;
        hq0VarW3.a(this.h);
        this.q0.b(this.h, qk3.b());
        O2(this.q0.getView());
        return true;
    }

    public final boolean v3() {
        if (wv2.l() || this.Q == 4) {
            l3();
            return false;
        }
        View viewInflate = this.h.getLayoutInflater().inflate(R.layout.layout_library_logout, (ViewGroup) null, false);
        this.e0 = viewInflate;
        this.i0 = (TextView) viewInflate.findViewById(R.id.sample);
        this.f0 = this.e0.findViewById(R.id.logoutRoot);
        this.j0 = (ImageView) this.e0.findViewById(R.id.igmNotLoggedIn);
        int i = 5;
        this.i0.setOnClickListener(new lg3(this, i));
        this.g0 = (TextView) this.e0.findViewById(R.id.login);
        this.h0 = (TextView) this.e0.findViewById(R.id.txtNotLoggedIn);
        this.g0.setOnClickListener(new kg3(this, i));
        this.f0.setBackgroundColor(qk3.b().S1(this.h));
        this.i0.setBackground(qk3.b().s2(this.h));
        this.i0.setTextColor(qk3.b().A(this.h));
        this.j0.setColorFilter(qk3.b().A(this.h));
        this.h0.setTextColor(qk3.b().Q1(this.h));
        O2(this.e0);
        return true;
    }

    public hq0 w3() {
        return new ch0();
    }

    public void x3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.Q = ((Integer) arguments.getSerializable("COLLECTION_ID")).intValue();
            this.R = (String) arguments.getSerializable("COLLECTION_TITLE");
            this.P = arguments.getInt("USER_CATEGORY");
            int i = this.Q;
            if (i == 1) {
                this.S = 0;
                return;
            }
            if (i == 2) {
                this.S = 1;
                return;
            }
            if (i == 3) {
                this.S = 2;
            } else if (i == 7) {
                this.S = 3;
            } else {
                if (i != 9) {
                    return;
                }
                this.S = 4;
            }
        }
    }

    @Override // defpackage.xq0
    /* JADX INFO: renamed from: y3, reason: merged with bridge method [inline-methods] */
    public View V2(jp jpVar, View view, int i, int i2, ViewGroup viewGroup) {
        View view2;
        jr1 jr1Var;
        if (view == null) {
            jr1 jr1Var2 = new jr1((MainActivity) this.h, 5, this.P);
            jr1Var2.setTag(jr1Var2);
            view2 = jr1Var2;
            jr1Var = jr1Var2;
        } else {
            view2 = view;
            jr1Var = (jr1) view.getTag();
        }
        jr1Var.setBook(jpVar);
        try {
            jpVar.getLocalFile(false).getDownloadId();
        } catch (Exception unused) {
        }
        return view2;
    }

    @Override // defpackage.t42
    public CharSequence z2() {
        return this.R;
    }

    public final void z3(int i, String str, int i2) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("COLLECTION_ID", Integer.valueOf(i));
        bundle.putSerializable("COLLECTION_TITLE", str);
        bundle.putInt("USER_CATEGORY", i2);
        setArguments(bundle);
    }
}
