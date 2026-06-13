package ir.taaghche.register.bottomSheet;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavArgsLazy;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.a;
import defpackage.at2;
import defpackage.cb1;
import defpackage.fp1;
import defpackage.je0;
import defpackage.kb;
import defpackage.mc;
import defpackage.p12;
import defpackage.tf3;
import defpackage.tq1;
import defpackage.uo0;
import defpackage.w31;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.taaghche.register.bottomSheet.DuplicateAccountBottomSheet;
import ir.taaghche.register.databinding.BottomsheetDuplicateAccountBinding;
import ir.taaghche.register.databinding.ItemLoginHeaderBinding;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class DuplicateAccountBottomSheet extends cb1 {
    public static final /* synthetic */ int r = 0;
    public ItemLoginHeaderBinding l;
    public BottomsheetDuplicateAccountBinding m;
    public boolean o;
    public boolean p;
    public Map<Integer, View> q = new LinkedHashMap();
    public final NavArgsLazy k = new NavArgsLazy(at2.a(uo0.class), new a(this));
    public String n = "";

    public static final class a extends fp1 implements w31<Bundle> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final Bundle invoke() {
            Bundle arguments = this.a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            StringBuilder sbA = p12.a("Fragment ");
            sbA.append(this.a);
            sbA.append(" has null arguments");
            throw new IllegalStateException(sbA.toString());
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.hj
    public final void A2() {
        this.q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final uo0 D2() {
        return (uo0) this.k.getValue();
    }

    @Override // defpackage.hj, defpackage.r42, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String strA = D2().a();
        kb.e(strA, "args.contact");
        this.n = strA;
        this.o = D2().b();
        this.p = D2().c();
        super.onCreate(bundle);
    }

    @Override // defpackage.r42, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: to0
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    int i = DuplicateAccountBottomSheet.r;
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

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.hj, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.q.clear();
    }

    @Override // defpackage.r42
    public final View w2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        kb.f(layoutInflater, "inflater");
        BottomsheetDuplicateAccountBinding bottomsheetDuplicateAccountBindingInflate = BottomsheetDuplicateAccountBinding.inflate(layoutInflater);
        kb.e(bottomsheetDuplicateAccountBindingInflate, "inflate(inflater)");
        this.m = bottomsheetDuplicateAccountBindingInflate;
        if (tf3.g(this.n)) {
            String string = requireActivity().getString(R.string.sign_up_duplicate_account_email);
            kb.e(string, "requireActivity().getStr…_duplicate_account_email)");
            String str = String.format(string, Arrays.copyOf(new Object[]{this.n}, 1));
            kb.e(str, "format(format, *args)");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.setSpan(new StyleSpan(1), 13, this.n.length() + 13 + 1, 33);
            bottomsheetDuplicateAccountBindingInflate.header.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        } else {
            String string2 = requireActivity().getString(R.string.sign_up_duplicate_account_phone);
            kb.e(string2, "requireActivity().getStr…_duplicate_account_phone)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{tf3.b(this.n)}, 1));
            kb.e(str2, "format(format, *args)");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str2);
            spannableStringBuilder2.setSpan(new StyleSpan(1), 14, this.n.length() + 14 + 1, 33);
            bottomsheetDuplicateAccountBindingInflate.header.setText(spannableStringBuilder2, TextView.BufferType.SPANNABLE);
        }
        bottomsheetDuplicateAccountBindingInflate.btnLoginLoading.setText(requireActivity().getResources().getString(R.string.login_welcome_subtitle));
        bottomsheetDuplicateAccountBindingInflate.btnLoginLoading.b(true);
        ButtonWithLoading buttonWithLoading = bottomsheetDuplicateAccountBindingInflate.btnLoginLoading;
        kb.e(buttonWithLoading, "btnLoginLoading");
        je0.D(buttonWithLoading, new tq1(this, 10));
        BottomsheetDuplicateAccountBinding bottomsheetDuplicateAccountBinding = this.m;
        if (bottomsheetDuplicateAccountBinding == null) {
            kb.m("binding");
            throw null;
        }
        View root = bottomsheetDuplicateAccountBinding.getRoot();
        kb.e(root, "binding.root");
        return root;
    }

    @Override // defpackage.r42
    public final View x2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        kb.f(layoutInflater, "inflater");
        ItemLoginHeaderBinding itemLoginHeaderBindingInflate = ItemLoginHeaderBinding.inflate(layoutInflater);
        kb.e(itemLoginHeaderBindingInflate, "inflate(inflater)");
        this.l = itemLoginHeaderBindingInflate;
        String string = requireActivity().getString(R.string.sign_up_duplicate_account_title);
        kb.e(string, "requireActivity().getStr…_duplicate_account_title)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        spannableStringBuilder.setSpan(new StyleSpan(1), 0, string.length(), 33);
        ItemLoginHeaderBinding itemLoginHeaderBinding = this.l;
        if (itemLoginHeaderBinding == null) {
            kb.m("headerBinding");
            throw null;
        }
        itemLoginHeaderBinding.header.setTextColor(ContextCompat.getColor(this.b, R.color.red));
        ItemLoginHeaderBinding itemLoginHeaderBinding2 = this.l;
        if (itemLoginHeaderBinding2 == null) {
            kb.m("headerBinding");
            throw null;
        }
        itemLoginHeaderBinding2.header.setSpannableStringBuilder(spannableStringBuilder);
        ItemLoginHeaderBinding itemLoginHeaderBinding3 = this.l;
        if (itemLoginHeaderBinding3 == null) {
            kb.m("headerBinding");
            throw null;
        }
        View root = itemLoginHeaderBinding3.getRoot();
        kb.e(root, "headerBinding.root");
        return root;
    }

    @Override // defpackage.r42
    public final void z2(mc mcVar) {
        kb.f(mcVar, "appTheme");
        ItemLoginHeaderBinding itemLoginHeaderBinding = this.l;
        if (itemLoginHeaderBinding == null) {
            kb.m("headerBinding");
            throw null;
        }
        itemLoginHeaderBinding.header.setTextColor(ContextCompat.getColor(this.b, R.color.red));
        BottomsheetDuplicateAccountBinding bottomsheetDuplicateAccountBinding = this.m;
        if (bottomsheetDuplicateAccountBinding != null) {
            bottomsheetDuplicateAccountBinding.header.setTextColor(mcVar.Q1(getActivity()));
        } else {
            kb.m("binding");
            throw null;
        }
    }
}
