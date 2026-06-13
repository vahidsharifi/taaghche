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
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavArgsLazy;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.a;
import defpackage.at2;
import defpackage.bc1;
import defpackage.fp1;
import defpackage.je0;
import defpackage.kb;
import defpackage.m52;
import defpackage.mc;
import defpackage.p12;
import defpackage.qk3;
import defpackage.sq1;
import defpackage.tf3;
import defpackage.vq1;
import defpackage.w31;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.taaghche.register.bottomSheet.MultipleDeviceBottomSheet;
import ir.taaghche.register.databinding.BottomsheetMultipleDeviceBinding;
import ir.taaghche.register.databinding.ItemLoginHeaderBinding;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class MultipleDeviceBottomSheet extends bc1 {
    public static final /* synthetic */ int q = 0;
    public ItemLoginHeaderBinding k;
    public BottomsheetMultipleDeviceBinding l;
    public boolean n;
    public String o;
    public Map<Integer, View> p = new LinkedHashMap();
    public final NavArgsLazy m = new NavArgsLazy(at2.a(m52.class), new a(this));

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
        this.p.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.hj, defpackage.r42, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        this.n = ((m52) this.m.getValue()).b();
        this.o = ((m52) this.m.getValue()).a();
        super.onCreate(bundle);
    }

    @Override // defpackage.r42, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: l52
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    int i = MultipleDeviceBottomSheet.q;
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
        this.p.clear();
    }

    @Override // defpackage.r42
    public final View w2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        kb.f(layoutInflater, "inflater");
        BottomsheetMultipleDeviceBinding bottomsheetMultipleDeviceBindingInflate = BottomsheetMultipleDeviceBinding.inflate(layoutInflater);
        kb.e(bottomsheetMultipleDeviceBindingInflate, "inflate(inflater)");
        this.l = bottomsheetMultipleDeviceBindingInflate;
        TextView textView = bottomsheetMultipleDeviceBindingInflate.header;
        String string = this.o;
        if (string == null) {
            string = requireActivity().getString(R.string.login_multiple_device_email_desc);
        }
        textView.setText(string);
        bottomsheetMultipleDeviceBindingInflate.btnDeviceManagement.setText(requireActivity().getResources().getString(R.string.device_management));
        bottomsheetMultipleDeviceBindingInflate.btnLoginLoading.setText(requireActivity().getResources().getString(R.string.close));
        bottomsheetMultipleDeviceBindingInflate.btnDeviceManagement.b(true);
        ButtonWithLoading buttonWithLoading = bottomsheetMultipleDeviceBindingInflate.btnLoginLoading;
        kb.e(buttonWithLoading, "btnLoginLoading");
        je0.D(buttonWithLoading, new sq1(this, 7));
        ButtonWithLoading buttonWithLoading2 = bottomsheetMultipleDeviceBindingInflate.btnDeviceManagement;
        kb.e(buttonWithLoading2, "btnDeviceManagement");
        je0.D(buttonWithLoading2, new vq1(this, 8));
        BottomsheetMultipleDeviceBinding bottomsheetMultipleDeviceBinding = this.l;
        if (bottomsheetMultipleDeviceBinding == null) {
            kb.m("binding");
            throw null;
        }
        View root = bottomsheetMultipleDeviceBinding.getRoot();
        kb.e(root, "binding.root");
        return root;
    }

    @Override // defpackage.r42
    public final View x2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        kb.f(layoutInflater, "inflater");
        ItemLoginHeaderBinding itemLoginHeaderBindingInflate = ItemLoginHeaderBinding.inflate(layoutInflater);
        kb.e(itemLoginHeaderBindingInflate, "inflate(inflater)");
        this.k = itemLoginHeaderBindingInflate;
        String strB = tf3.b(requireActivity().getString(R.string.login_multiple_device_email_title));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strB);
        spannableStringBuilder.setSpan(new StyleSpan(1), 0, strB.length(), 33);
        ItemLoginHeaderBinding itemLoginHeaderBinding = this.k;
        if (itemLoginHeaderBinding == null) {
            kb.m("headerBinding");
            throw null;
        }
        itemLoginHeaderBinding.header.setTextColor(qk3.b().Q1(getActivity()));
        ItemLoginHeaderBinding itemLoginHeaderBinding2 = this.k;
        if (itemLoginHeaderBinding2 == null) {
            kb.m("headerBinding");
            throw null;
        }
        itemLoginHeaderBinding2.header.setSpannableStringBuilder(spannableStringBuilder);
        ItemLoginHeaderBinding itemLoginHeaderBinding3 = this.k;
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
        ItemLoginHeaderBinding itemLoginHeaderBinding = this.k;
        if (itemLoginHeaderBinding == null) {
            kb.m("headerBinding");
            throw null;
        }
        itemLoginHeaderBinding.header.setTextColor(mcVar.Q1(getActivity()));
        BottomsheetMultipleDeviceBinding bottomsheetMultipleDeviceBinding = this.l;
        if (bottomsheetMultipleDeviceBinding != null) {
            bottomsheetMultipleDeviceBinding.header.setTextColor(mcVar.Q1(getActivity()));
        } else {
            kb.m("binding");
            throw null;
        }
    }
}
