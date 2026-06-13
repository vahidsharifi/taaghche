package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import carbon.widget.FrameLayout;
import defpackage.ti3;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.core.MyBookApplication;
import ir.mservices.mybook.databinding.ItemPriceBinding;
import ir.mservices.presentation.TextView;
import ir.taaghche.generics.base.MservicesActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class to extends ca1<vt1> implements ko {
    public static boolean l0 = false;
    public pk2 O;
    public kh3 P;
    public um1 R;
    public um1 S;
    public jo T;
    public b U;
    public ry0 W;
    public LayoutInflater X;
    public a Y;
    public int Z;
    public FrameLayout d0;
    public View e0;
    public TextView f0;
    public ImageView g0;
    public String i0;
    public int j0;
    public ut1 k0;
    public final n70 Q = new n70();
    public boolean V = false;
    public boolean a0 = false;
    public boolean b0 = false;
    public boolean c0 = false;
    public int h0 = 0;

    public class a extends ap {
        public a(int i, String str, pk2 pk2Var) {
            super(i, str, pk2Var);
        }
    }

    public interface b {
    }

    public static Bundle w3(ry0 ry0Var, int i, String str, int i2, kh3 kh3Var) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("FILTERS", ry0Var);
        bundle.putInt("ORDER", i);
        bundle.putString("TITLE", str);
        bundle.putInt("DESTINATION", i2);
        bundle.putSerializable("GET_EVERYTHING_RESPONSE", kh3Var);
        bundle.putBoolean("HAS_TAB_SEPARATED", true);
        return bundle;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.widget.BaseAdapter, es, es<Item>, yq0] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void A3() {
        l80.a("list");
        ?? r0 = this.p;
        r0.h = 15;
        int i = r0.b;
        r0.j();
        r0.notifyDataSetChanged();
        r0.n(i, r0.b);
        this.Z = 15;
        this.O.j(15);
    }

    @Override // defpackage.t42
    public final boolean G2() {
        return this.V;
    }

    @Override // defpackage.ko
    public final void H0(boolean z) {
        this.h.p.a0.setVisibility(0);
        if (z) {
            this.o.e(true);
        }
    }

    @Override // defpackage.ko
    public final void I(String str, boolean z) {
        if (!(this instanceof ch3) && !(this instanceof bz0)) {
            this.h.p.a0.setVisibility(8);
        }
        if (!z) {
            b bVar = this.U;
            if (bVar != null) {
                ti3.a aVar = (ti3.a) bVar;
                ti3.this.P2();
                ti3.this.getClass();
                new Handler().postDelayed(new ng3(this, 1), 300L);
            } else {
                P2();
            }
        }
        p3();
    }

    @Override // defpackage.t42
    public void I2(View view, int i) {
        if (i == 1) {
            if (this.p.h == 15) {
                z3();
            } else {
                A3();
            }
            this.h.M();
        }
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        View view = this.e0;
        if (view != null) {
            view.setBackground(mcVar.P(this.h));
            this.f0.setTextColor(mcVar.A(this.h));
            this.g0.setColorFilter(mcVar.A(this.h));
        }
    }

    public void P1() {
        Q2(null);
    }

    @Override // defpackage.xq0
    public final int R2() {
        return ContextCompat.getColor(this.h, R.color.transparent);
    }

    @Override // defpackage.xq0
    public final int S2() {
        return this.O.a.getInt("PREFS_VIEW_TYPE_ID", 16);
    }

    @Override // defpackage.xq0
    public final View T2(Object obj, View view) {
        ItemPriceBinding itemPriceBindingBind;
        vt1 vt1Var = (vt1) obj;
        if (view == null) {
            itemPriceBindingBind = ItemPriceBinding.inflate(this.X);
            itemPriceBindingBind.bookCoverPrice.setTextColor(qk3.b().A(this.h));
            itemPriceBindingBind.bookCoverPrice.setBackground(qk3.b().N0(this.h));
            itemPriceBindingBind.bookCoverBeforeOffPrice.setTextColor(qk3.b().I1(this.h));
        } else {
            itemPriceBindingBind = ItemPriceBinding.bind(view);
        }
        if ((((MainActivity) this.h).A.getSelectedItemId() == R.id.bottom_navigation_unlimited) && vt1Var.a.isSubscriptionAvailable()) {
            itemPriceBindingBind.bookCoverBeforeOffPrice.setVisibility(8);
            itemPriceBindingBind.bookCoverPrice.setVisibility(8);
        } else {
            if (vt1Var.a.getCurrentBeforeOffPrice(this.d.e()) != 0.0f) {
                uf3 uf3Var = new uf3();
                StringBuilder sb = new StringBuilder();
                xx2 xx2Var = this.d;
                sb.append(xx2Var.b(vt1Var.a.getCurrentBeforeOffPrice(xx2Var.e())));
                sb.append(" ");
                sb.append(this.d.a());
                uf3Var.a(tf3.c(sb.toString(), this.d.e()), ContextCompat.getColor(this.h, R.color.text_secondary), (int) this.h.getResources().getDimension(R.dimen.text_size_mini));
                itemPriceBindingBind.bookCoverBeforeOffPrice.setSpannableStringBuilder(uf3Var.c());
                itemPriceBindingBind.bookCoverBeforeOffPrice.setVisibility(0);
            } else {
                itemPriceBindingBind.bookCoverBeforeOffPrice.setVisibility(8);
            }
            itemPriceBindingBind.bookCoverPrice.setVisibility(0);
            uf3 uf3Var2 = new uf3();
            if (vt1Var.a.getCurrentPrice(this.d.e()) == 0.0f) {
                uf3Var2.b(this.h.getResources().getString(R.string.free), !ma0.m(vt1Var.a.getPriceColor()) ? ma0.o(vt1Var.a.getPriceColor()) : qk3.b().A(this.h), (int) this.h.getResources().getDimension(R.dimen.text_size_mini));
            } else {
                xx2 xx2Var2 = this.d;
                uf3Var2.b(tf3.c(xx2Var2.b(vt1Var.a.getCurrentPrice(xx2Var2.e())), this.d.e()), !ma0.m(vt1Var.a.getPriceColor()) ? ma0.o(vt1Var.a.getPriceColor()) : qk3.b().A(this.h), (int) this.h.getResources().getDimension(R.dimen.text_size_mini));
                uf3Var2.b(" ", ContextCompat.getColor(this.h, R.color.transparent), (int) this.h.getResources().getDimension(R.dimen.text_size_mini));
                uf3Var2.b(this.d.a(), !ma0.m(vt1Var.a.getPriceColor()) ? ma0.o(vt1Var.a.getPriceColor()) : qk3.b().A(this.h), (int) (this.d.e() ? this.h.getResources().getDimension(R.dimen.text_size_mini) : this.h.getResources().getDimension(R.dimen.text_size_micro)));
            }
            itemPriceBindingBind.bookCoverPrice.setSpannableStringBuilder(uf3Var2.c());
        }
        itemPriceBindingBind.getRoot().setOnClickListener(new li(this, vt1Var, 2));
        return itemPriceBindingBind.getRoot();
    }

    @Override // defpackage.xq0
    public View U2() {
        FrameLayout frameLayout = this.d0;
        if (frameLayout != null) {
            return frameLayout;
        }
        this.d0 = new FrameLayout(this.h);
        this.d0.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        this.d0.setPadding(0, 0, 0, 0);
        View viewInflate = this.X.inflate(R.layout.item_list_filter_btn, (ViewGroup) null, false);
        this.e0 = viewInflate;
        this.f0 = (TextView) viewInflate.findViewById(R.id.itemListFilterBtnTitle);
        this.g0 = (ImageView) this.e0.findViewById(R.id.itemListFilterBtnIcon);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 5;
        layoutParams.setMargins(0, (int) this.h.getResources().getDimension(R.dimen.new_half_large_padding), (int) this.h.getResources().getDimension(R.dimen.new_large_padding), (int) this.h.getResources().getDimension(R.dimen.new_small_padding));
        this.e0.setLayoutParams(layoutParams);
        this.e0.setVisibility(8);
        this.d0.addView(this.e0);
        return this.d0;
    }

    @Override // defpackage.xq0
    public final View V2(Object obj, View view, int i, int i2, ViewGroup viewGroup) {
        vt1 vt1Var = (vt1) obj;
        if (view == null) {
            eu3 eu3VarS = this.Y.s(viewGroup, i2);
            view = eu3VarS.a();
            view.setTag(eu3VarS);
        }
        this.Y.r((eu3) view.getTag(), i, i2, vt1Var, (jo) Z2(), new lo(this, vt1Var, view, i), new nu1(this, vt1Var, 1));
        return view;
    }

    @Override // defpackage.xq0
    public final int W2(Object obj) {
        vt1 vt1Var = (vt1) obj;
        iq iqVar = vt1Var.c;
        if (iqVar != null) {
            this.k.b = true;
            return iqVar.listType;
        }
        if (vt1Var.b != null) {
            return 7;
        }
        if (vt1Var.d != null) {
            return 17;
        }
        if (vt1Var.e != null) {
            return 21;
        }
        if (vt1Var.f != null) {
            return 20;
        }
        return this.Z;
    }

    @Override // defpackage.ko
    public final void Y1(ut1 ut1Var) {
        u3(ut1Var);
    }

    @Override // defpackage.xq0
    public final uq0<vt1> Z2() {
        jo joVar = this.T;
        if (joVar != null) {
            return joVar;
        }
        jo joVar2 = new jo(this.h, this.P, this.a, this.g, this.W, this.h0, this instanceof ch3);
        this.T = joVar2;
        if (!joVar2.p.contains(this)) {
            joVar2.p.add(this);
        }
        MainActivity mainActivity = (MainActivity) this.h;
        jo joVar3 = this.T;
        mainActivity.Y = joVar3;
        return joVar3;
    }

    @Override // defpackage.xq0
    public final int a3() {
        return this.T.l;
    }

    @Override // defpackage.xq0
    public final boolean c3() {
        return !this.V;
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
        cp cpVar = ap.g;
        arrayList.add(new gv3(mservicesActivity, 15, cpVar == null ? 0 : cpVar.j() ? 2 : 1, 0));
        arrayList.add(new gv3(this.h, 16, ap.h(), this.h.getResources().getDimensionPixelSize(R.dimen.new_large_padding) / 2, true, 53));
        return arrayList;
    }

    @Override // defpackage.xq0
    public final void n3() {
        super.n3();
    }

    @Override // defpackage.ca1, defpackage.t42, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.X = LayoutInflater.from(context);
    }

    @Override // defpackage.xq0, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (wv2.m()) {
            return;
        }
        P2();
    }

    @Override // defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        v3();
        this.Z = S2();
        super.onCreate(bundle);
        this.Y = new a(this.j0, (String) z2(), this.O);
    }

    @Override // defpackage.xq0, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.Y.d = this.k;
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        jo joVar = this.T;
        if (joVar.p.contains(this)) {
            joVar.p.remove(this);
        }
        this.T.h();
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.Q.a();
        this.g.a(this.R);
        this.g.a(this.S);
        ((MainActivity) this.h).z0(null);
    }

    @Override // defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ut1 ut1Var = this.k0;
        if (ut1Var != null) {
            u3(ut1Var);
            this.k0 = null;
        }
        int i = 0;
        MyBookApplication.p.post(new so(this, i));
        this.Q.b(this.g.b(t82.class).a(new oo(this, i)));
        this.Q.b(this.g.b(wy.class).a(new mo(this, i)));
        this.Q.b(this.g.b(gt2.class).a(new no(this, i)));
        n70 n70Var = this.Q;
        ot0 ot0VarC = this.g.c(ht2.class);
        ot0VarC.b.f = true;
        n70Var.b(ot0VarC.a(new po(this, i)));
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z && this.i) {
            ((MainActivity) this.h).z0(this.W);
        }
    }

    public void u3(ut1 ut1Var) {
        if (!isAdded()) {
            this.k0 = ut1Var;
            return;
        }
        if (!ut1Var.d) {
            if (ma0.m(this.i0)) {
                this.i0 = this.T.n;
                this.a0 = true;
            }
            if (!ma0.m(this.i0)) {
                y3(this.i0);
            } else if (ma0.m((String) z2())) {
                y3(getResources().getString(R.string.store_first_page));
            } else {
                y3((String) z2());
            }
            if (ut1Var.e) {
                this.Z = S2();
                this.b0 = true;
            }
            ArrayList<md3> arrayList = ut1Var.b;
            int i = 0;
            if (arrayList != null && arrayList.size() != 0 && !this.c0) {
                b bVar = this.U;
                if (bVar != null) {
                    ti3 ti3Var = ti3.this;
                    if (!ti3Var.O) {
                        ti3Var.O = true;
                        if (ut1Var.c >= ut1Var.b.size()) {
                            ti3Var.A.setText(ut1Var.b.get(0).title);
                            ti3Var.G = ut1Var.b.get(0).id;
                        } else {
                            ti3Var.A.setText(ut1Var.b.get(ut1Var.c).title);
                            ti3Var.G = ut1Var.b.get(ut1Var.c).id;
                        }
                        if (ti3Var.L.p.h == 15) {
                            ti3Var.C.setVisibility(0);
                            ti3Var.D.setVisibility(8);
                        } else {
                            ti3Var.C.setVisibility(8);
                            ti3Var.D.setVisibility(0);
                        }
                        ti3Var.Q2();
                        ti3Var.y.setOnClickListener(new t31(ti3Var, ut1Var, 3));
                        ti3Var.B.setOnClickListener(new tq1(ti3Var, 7));
                        ti3Var.h.M();
                    }
                }
                if (this.V) {
                    this.e0.setVisibility(8);
                } else {
                    this.e0.setVisibility(0);
                }
                if (ut1Var.c >= ut1Var.b.size()) {
                    this.f0.setText(ut1Var.b.get(0).title);
                    this.h0 = ut1Var.b.get(0).id;
                } else {
                    this.f0.setText(ut1Var.b.get(ut1Var.c).title);
                    this.h0 = ut1Var.b.get(ut1Var.c).id;
                }
                if (!this.V) {
                    this.e0.setOnClickListener(new ro(this, ut1Var, i));
                }
                this.c0 = true;
            }
            ArrayList<vt1> arrayList2 = ut1Var.a;
            if (arrayList2 == null || arrayList2.size() == 0) {
                TextView textView = new TextView(this.h);
                textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                textView.setText(getResources().getString(R.string.empty_book_list));
                textView.setGravity(17);
                textView.setTextColor(qk3.b().S(this.h));
                textView.setTextSize(0, getResources().getDimension(R.dimen.text_size_medium));
                O2(textView);
                return;
            }
            if (this.a0 || this.b0) {
                this.h.M();
            }
        }
        Q2(ut1Var.a);
    }

    public void v3() {
        Bundle arguments = getArguments();
        this.h0 = arguments.getInt("ORDER");
        this.W = (ry0) arguments.getSerializable("FILTERS");
        this.i0 = arguments.getString("TITLE");
        arguments.getInt("DESTINATION");
        this.W.getFiltersString();
        if (this.W == null) {
            this.W = new ry0();
        }
        this.j0 = 3;
        this.V = arguments.getBoolean("HAS_TAB_SEPARATED");
        this.P = (kh3) arguments.getSerializable("GET_EVERYTHING_RESPONSE");
    }

    @Override // defpackage.t42
    public ArrayList<q1> w2() {
        if (!this.b0) {
            return null;
        }
        int iC = qk2.c(13.0f, this.h);
        carbon.widget.ImageView imageView = new carbon.widget.ImageView(this.h);
        imageView.setLayoutParams(new FrameLayout.d(getResources().getDimensionPixelSize(R.dimen.action_bar_height), getResources().getDimensionPixelSize(R.dimen.action_bar_height)));
        FrameLayout.d dVar = new FrameLayout.d(getResources().getDimensionPixelSize(R.dimen.action_bar_height), getResources().getDimensionPixelSize(R.dimen.action_bar_height));
        dVar.setMargins(getResources().getDimensionPixelSize(R.dimen.new_half_large_padding), 0, 0, 0);
        imageView.setLayoutParams(dVar);
        qk2.f(this.h).m(Integer.valueOf(R.drawable.ic_view_type_row_gray)).B(imageView);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setPadding(iC, iC, iC, iC);
        carbon.widget.ImageView imageView2 = new carbon.widget.ImageView(this.h);
        FrameLayout.d dVar2 = new FrameLayout.d(getResources().getDimensionPixelSize(R.dimen.action_bar_height), getResources().getDimensionPixelSize(R.dimen.action_bar_height));
        dVar2.setMargins(getResources().getDimensionPixelSize(R.dimen.new_half_large_padding), 0, 0, 0);
        imageView2.setLayoutParams(dVar2);
        qk2.f(this.h).m(Integer.valueOf(R.drawable.ic_view_type_cell_gray)).B(imageView2);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setPadding(iC, iC, iC, iC);
        ArrayList<q1> arrayList = new ArrayList<>();
        int i = zo1.e0;
        q1 q1Var = new q1(1, 1, imageView);
        q1 q1Var2 = new q1(1, 1, imageView2);
        if (this.Z == 16) {
            arrayList.add(q1Var2);
        } else {
            arrayList.add(q1Var);
        }
        return arrayList;
    }

    public final void x3(String str) {
        io ioVar = l80.a;
        if (ioVar != null) {
            new Bundle().putString("selected", str);
            ioVar.c("booklist_change_order", null);
        }
    }

    @Override // defpackage.t42
    public CharSequence y2() {
        return getResources().getString(R.string.book_list);
    }

    public final void y3(String str) {
        l80.b(str);
        ry0 ry0Var = this.W;
        if (ry0Var != null) {
            ArrayList<qy0> arrayList = ry0Var.list;
        }
    }

    @Override // defpackage.t42
    public CharSequence z2() {
        return !ma0.m(this.i0) ? this.i0 : "";
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.widget.BaseAdapter, es, es<Item>, yq0] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void z3() {
        l80.a("grid");
        ?? r0 = this.p;
        r0.h = 16;
        int i = r0.b;
        r0.j();
        r0.notifyDataSetChanged();
        r0.n(i, r0.b);
        this.Z = 16;
        this.O.j(16);
    }
}
