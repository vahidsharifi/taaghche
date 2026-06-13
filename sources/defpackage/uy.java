package defpackage;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import ir.mservices.mybook.databinding.FragmentChangeSubscriptionBookBinding;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class uy extends ha1 {
    public static final /* synthetic */ int k = 0;
    public FragmentChangeSubscriptionBookBinding g;
    public w31<jq3> h;
    public w31<jq3> i;
    public Map<Integer, View> j = new LinkedHashMap();

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        kb.f(layoutInflater, "inflater");
        FragmentChangeSubscriptionBookBinding fragmentChangeSubscriptionBookBindingInflate = FragmentChangeSubscriptionBookBinding.inflate(layoutInflater);
        kb.e(fragmentChangeSubscriptionBookBindingInflate, "inflate(inflater)");
        this.g = fragmentChangeSubscriptionBookBindingInflate;
        Dialog dialog = getDialog();
        int i = 0;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        x2().confirmButton.setOnClickListener(new ty(this, i));
        x2().cancelButton.setOnClickListener(new sy(this, i));
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        x2().dialogFrame.setBackground(mcVarB.d0(getContext()));
        x2().msgDialogDes.setTextColor(mcVarB.b1(getContext()));
        x2().bottomDivider.setBackgroundColor(mcVarB.u0(this.a));
        x2().topDivider.setBackgroundColor(mcVarB.u0(this.a));
        x2().confirmButton.setBackground(mcVarB.q1(getContext()));
        x2().cancelButton.setTextColor(mcVarB.b1(getContext()));
        x2().cancelButton.setBackground(mcVarB.n2(getContext()));
        View root = x2().getRoot();
        kb.e(root, "binding.root");
        return root;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.j.clear();
    }

    @Override // defpackage.s42
    public final CharSequence v2() {
        return "";
    }

    public final FragmentChangeSubscriptionBookBinding x2() {
        FragmentChangeSubscriptionBookBinding fragmentChangeSubscriptionBookBinding = this.g;
        if (fragmentChangeSubscriptionBookBinding != null) {
            return fragmentChangeSubscriptionBookBinding;
        }
        kb.m("binding");
        throw null;
    }
}
