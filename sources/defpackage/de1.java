package defpackage;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.dolatkia.horizontallycardslibrary.CardViewPager;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.FragmentHorizontalBookDetailsBinding;
import ir.taaghche.generics.base.MservicesActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class de1 extends nb1 {
    public ym D;
    public boolean E;
    public wn F;
    public FragmentHorizontalBookDetailsBinding p;
    public int r;
    public pk0 s;
    public jo y;
    public Map<Integer, View> G = new LinkedHashMap();
    public ArrayList<jp> q = new ArrayList<>();
    public final String z = "BUNDLE_START_BOOKS";
    public final String A = "BUNDLE_POSITION";
    public final String B = "BUNDLE_DES";
    public final String C = "BUNDLE_DATA_PROVIDER";

    @Override // defpackage.t42
    public final boolean D2() {
        return false;
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        if (mcVar != null) {
            int iF0 = mcVar.f0(this.h);
            qk3.j(this.h, iF0);
            Q2().cardViewPager.setBackgroundColor(iF0);
        }
    }

    public final ym P2() {
        ym ymVar = this.D;
        if (ymVar != null) {
            return ymVar;
        }
        kb.m("adapter");
        throw null;
    }

    public final FragmentHorizontalBookDetailsBinding Q2() {
        FragmentHorizontalBookDetailsBinding fragmentHorizontalBookDetailsBinding = this.p;
        if (fragmentHorizontalBookDetailsBinding != null) {
            return fragmentHorizontalBookDetailsBinding;
        }
        kb.m("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        kb.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        CardViewPager cardViewPager = Q2().cardViewPager;
        RecyclerView.Adapter adapter = cardViewPager.getViewPager2().getAdapter();
        int currentItem = cardViewPager.getViewPager2().getCurrentItem();
        cardViewPager.getViewPager2().setAdapter(null);
        cardViewPager.getViewPager2().setAdapter(adapter);
        cardViewPager.getViewPager2().setCurrentItem(currentItem, false);
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        ym sq0Var;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(this.z) : null;
        kb.d(serializable, "null cannot be cast to non-null type java.util.ArrayList<ir.taaghche.dataprovider.data.BookWrapper>");
        this.q = (ArrayList) serializable;
        this.r = arguments.getInt(this.A);
        Serializable serializable2 = arguments.getSerializable(this.B);
        this.s = serializable2 instanceof pk0 ? (pk0) serializable2 : null;
        Serializable serializable3 = arguments.getSerializable(this.C);
        this.y = serializable3 instanceof jo ? (jo) serializable3 : null;
        MservicesActivity mservicesActivity = this.h;
        kb.e(mservicesActivity, "activity");
        this.F = new wn(mservicesActivity);
        if (this.y == null) {
            this.E = false;
            MservicesActivity mservicesActivity2 = this.h;
            kb.d(mservicesActivity2, "null cannot be cast to non-null type ir.mservices.mybook.core.MainActivity");
            sq0Var = new io2((MainActivity) mservicesActivity2, this.q, this.s);
        } else {
            this.E = true;
            MservicesActivity mservicesActivity3 = this.h;
            kb.d(mservicesActivity3, "null cannot be cast to non-null type ir.mservices.mybook.core.MainActivity");
            ArrayList<jp> arrayList = this.q;
            jo joVar = this.y;
            kb.c(joVar);
            sq0Var = new sq0((MainActivity) mservicesActivity3, arrayList, joVar);
        }
        this.D = sq0Var;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        FragmentHorizontalBookDetailsBinding fragmentHorizontalBookDetailsBindingInflate = FragmentHorizontalBookDetailsBinding.inflate(LayoutInflater.from(this.h));
        kb.e(fragmentHorizontalBookDetailsBindingInflate, "inflate(LayoutInflater.from(activity))");
        this.p = fragmentHorizontalBookDetailsBindingInflate;
        if (this.E) {
            CardViewPager cardViewPager = Q2().cardViewPager;
            cardViewPager.c = true;
            cardViewPager.getViewPager2().setScaleX(-1.0f);
            Q2().cardViewPager.b(P2(), this.r);
        } else {
            Q2().cardViewPager.b(P2(), (this.q.size() - this.r) - (1 ^ (P2().s() ? 1 : 0)));
        }
        return Q2().getRoot();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.G.clear();
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onPause() {
        um1 um1Var;
        super.onPause();
        ym ymVarP2 = P2();
        wn wnVar = this.F;
        if (wnVar == null) {
            kb.m("bookDetailsViewPagerListener");
            throw null;
        }
        if (ymVarP2.b.contains(wnVar)) {
            ymVarP2.b.remove(wnVar);
        }
        if (P2() instanceof sq0) {
            sq0 sq0Var = (sq0) P2();
            jo joVar = sq0Var.k;
            if (joVar.p.contains(sq0Var)) {
                joVar.p.remove(sq0Var);
            }
        }
        if (this.D == null || !(P2() instanceof io2) || (um1Var = ((io2) P2()).n) == null) {
            return;
        }
        st0.a(um1Var);
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ym ymVarP2 = P2();
        wn wnVar = this.F;
        if (wnVar == null) {
            kb.m("bookDetailsViewPagerListener");
            throw null;
        }
        ymVarP2.r(wnVar);
        if (P2() instanceof sq0) {
            sq0 sq0Var = (sq0) P2();
            jo joVar = sq0Var.k;
            if (!joVar.p.contains(sq0Var)) {
                joVar.p.add(sq0Var);
            }
        }
        if (this.D == null || !(P2() instanceof io2)) {
            return;
        }
        io2 io2Var = (io2) P2();
        io2Var.n = io2Var.k.i.b(ub2.class).a(new ho2(io2Var));
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        String string = getString(R.string.book_details);
        kb.e(string, "getString(R.string.book_details)");
        return string;
    }
}
