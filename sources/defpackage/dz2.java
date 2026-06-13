package defpackage;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.FragmentIntroRooyeshBinding;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class dz2 extends dd1 {
    public static final /* synthetic */ int y = 0;
    public rt0 p;
    public FragmentIntroRooyeshBinding q;
    public FrameLayout r;
    public Map<Integer, View> s = new LinkedHashMap();

    @Override // defpackage.t42
    public final boolean H2() {
        return true;
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        kb.f(mcVar, "appTheme");
        FragmentIntroRooyeshBinding fragmentIntroRooyeshBindingP2 = P2();
        fragmentIntroRooyeshBindingP2.txtTitle.setTextColor(mcVar.Q1(this.h));
        fragmentIntroRooyeshBindingP2.txtDescription.setTextColor(mcVar.Q1(this.h));
    }

    public final FragmentIntroRooyeshBinding P2() {
        FragmentIntroRooyeshBinding fragmentIntroRooyeshBinding = this.q;
        if (fragmentIntroRooyeshBinding != null) {
            return fragmentIntroRooyeshBinding;
        }
        kb.m("binding");
        throw null;
    }

    public final FrameLayout Q2() {
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            return frameLayout;
        }
        kb.m("frameLayout");
        throw null;
    }

    public final void R2() {
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_intro_rooyesh, null, false);
        kb.e(viewDataBindingInflate, "inflate(\n               …      false\n            )");
        this.q = (FragmentIntroRooyeshBinding) viewDataBindingInflate;
        P2().btnRegister.setText(this.h.getResources().getString(R.string.rooyesh_btn));
        P2().btnRegister.setOnClickListener(new i20(this, 9));
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        kb.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Q2().removeAllViews();
        R2();
        Q2().addView(P2().getRoot());
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        N2(mcVarB);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        this.r = new FrameLayout(this.h);
        Q2().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        R2();
        Q2().addView(P2().getRoot());
        return Q2();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.s.clear();
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        String string = this.h.getResources().getString(R.string.rooyesh);
        kb.e(string, "activity.resources.getString(R.string.rooyesh)");
        return string;
    }
}
