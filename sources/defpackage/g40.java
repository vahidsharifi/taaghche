package defpackage;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import ir.taaghche.features.search.databinding.DialogFragmentClearSearchHistoryBinding;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class g40 extends sa1 {
    public static final /* synthetic */ int j = 0;
    public DialogFragmentClearSearchHistoryBinding g;
    public w31<jq3> h;
    public Map<Integer, View> i = new LinkedHashMap();

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        kb.f(layoutInflater, "inflater");
        DialogFragmentClearSearchHistoryBinding dialogFragmentClearSearchHistoryBindingInflate = DialogFragmentClearSearchHistoryBinding.inflate(layoutInflater);
        kb.e(dialogFragmentClearSearchHistoryBindingInflate, "inflate(inflater)");
        this.g = dialogFragmentClearSearchHistoryBindingInflate;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        x2().clearButton.setOnClickListener(new vq1(this, 5));
        x2().cancelButton.setOnClickListener(new jm3(this, 7));
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        x2().dialogFrame.setBackground(mcVarB.d0(getContext()));
        x2().msgDialogTitle.setTextColor(mcVarB.Q1(this.a));
        x2().bottomDivider.setBackgroundColor(mcVarB.u0(this.a));
        x2().topDivider.setBackgroundColor(mcVarB.u0(this.a));
        x2().clearButton.setBackground(mcVarB.q1(getContext()));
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
        this.i.clear();
    }

    @Override // defpackage.s42
    public final CharSequence v2() {
        return "";
    }

    public final DialogFragmentClearSearchHistoryBinding x2() {
        DialogFragmentClearSearchHistoryBinding dialogFragmentClearSearchHistoryBinding = this.g;
        if (dialogFragmentClearSearchHistoryBinding != null) {
            return dialogFragmentClearSearchHistoryBinding;
        }
        kb.m("binding");
        throw null;
    }
}
