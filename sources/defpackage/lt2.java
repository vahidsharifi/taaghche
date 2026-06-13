package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.a;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.taaghche.register.databinding.BottomsheetRegisterBinding;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class lt2 extends yc1 {
    public static final /* synthetic */ int n = 0;
    public ot2 i;
    public vv1 j;
    public boolean k;
    public BottomsheetRegisterBinding l;
    public Map<Integer, View> m = new LinkedHashMap();

    public final BottomsheetRegisterBinding B2() {
        BottomsheetRegisterBinding bottomsheetRegisterBinding = this.l;
        if (bottomsheetRegisterBinding != null) {
            return bottomsheetRegisterBinding;
        }
        kb.m("binding");
        throw null;
    }

    public final ot2 C2() {
        ot2 ot2Var = this.i;
        if (ot2Var != null) {
            return ot2Var;
        }
        kb.m("registerProvider");
        throw null;
    }

    @Override // defpackage.r42, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        vv1 vv1Var = this.j;
        if (vv1Var != null) {
            C2().a(vv1Var);
        }
    }

    @Override // defpackage.r42, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: kt2
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    int i = lt2.n;
                    kb.d(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                    View viewFindViewById = ((a) dialogInterface).findViewById(R.id.design_bottom_sheet);
                    kb.d(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
                    FrameLayout frameLayout = (FrameLayout) viewFindViewById;
                    BottomSheetBehavior bottomSheetBehaviorG = BottomSheetBehavior.g(frameLayout);
                    kb.e(bottomSheetBehaviorG, "from(bottomSheet)");
                    bottomSheetBehaviorG.l(frameLayout.getHeight());
                    ViewParent parent = frameLayout.getParent();
                    kb.d(parent, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout");
                    ((CoordinatorLayout) parent).getParent().requestLayout();
                }
            });
        }
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (this.k || this.j == null) {
            return;
        }
        C2().c();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.m.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        kb.f(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        if (this.k) {
            return;
        }
        C2().d();
    }

    @Override // defpackage.r42
    public final View w2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        kb.f(layoutInflater, "inflater");
        BottomsheetRegisterBinding bottomsheetRegisterBindingInflate = BottomsheetRegisterBinding.inflate(layoutInflater);
        kb.e(bottomsheetRegisterBindingInflate, "inflate(inflater)");
        this.l = bottomsheetRegisterBindingInflate;
        BottomsheetRegisterBinding bottomsheetRegisterBindingB2 = B2();
        String str = requireActivity().getResources().getString(R.string.has_not_user_account) + ' ' + requireActivity().getResources().getString(R.string.register_user);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(requireActivity(), R.color.green)), str.length() - 7, str.length(), 33);
        B2().register.setSpannableStringBuilder(spannableStringBuilder);
        bottomsheetRegisterBindingB2.btnLoginLoading.setText(requireActivity().getResources().getString(R.string.sign_up_enter));
        bottomsheetRegisterBindingB2.btnLoginLoading.b(true);
        ButtonWithLoading buttonWithLoading = bottomsheetRegisterBindingB2.btnLoginLoading;
        kb.e(buttonWithLoading, "btnLoginLoading");
        je0.D(buttonWithLoading, new hm3(this, 8));
        TextView textView = bottomsheetRegisterBindingB2.register;
        kb.e(textView, "register");
        je0.D(textView, new hw0(this, 4));
        View root = B2().getRoot();
        kb.e(root, "binding.root");
        return root;
    }

    @Override // defpackage.r42
    public final View x2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    @Override // defpackage.r42
    public final void z2(mc mcVar) {
        kb.f(mcVar, "appTheme");
        BottomsheetRegisterBinding bottomsheetRegisterBindingB2 = B2();
        bottomsheetRegisterBindingB2.header.setTextColor(mcVar.Q1(getActivity()));
        bottomsheetRegisterBindingB2.register.setTextColor(mcVar.Q1(getActivity()));
    }
}
