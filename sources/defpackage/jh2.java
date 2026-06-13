package defpackage;

import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBindings;
import com.google.android.gms.analytics.ecommerce.Promotion;
import ir.mservices.mybook.R;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class jh2 extends oc1 {
    public static final /* synthetic */ int k = 0;
    public br h;
    public a i;
    public Map<Integer, View> j = new LinkedHashMap();

    public interface a extends Serializable {
        void k(View view, jh2 jh2Var);

        void y0(View view, jh2 jh2Var);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.PlayerBottomSheetDialogTheme);
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable("ArgsButtonActions") : null;
            kb.d(serializable, "null cannot be cast to non-null type ir.taaghche.player.ui.bottomsheet.PlayerConfirmBottomSheetFragment.Callback");
            this.i = (a) serializable;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.bottom_sheet_delete_download, (ViewGroup) null, false);
        int i = R.id.layoutConfirmButtons;
        View viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, R.id.layoutConfirmButtons);
        if (viewFindChildViewById != null) {
            int i2 = R.id.txtCancelDialog;
            if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, R.id.txtCancelDialog)) != null) {
                i2 = R.id.txtConfirmDialog;
                if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, R.id.txtConfirmDialog)) != null) {
                    i2 = R.id.vSeprator;
                    if (ViewBindings.findChildViewById(viewFindChildViewById, R.id.vSeprator) != null) {
                        LinearLayout linearLayout = (LinearLayout) viewInflate;
                        if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtDeleteDownloadConfirmation)) != null) {
                            this.h = new br(linearLayout);
                            kb.e(linearLayout, "mBinding.root");
                            return linearLayout;
                        }
                        i = R.id.txtDeleteDownloadConfirmation;
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(viewFindChildViewById.getResources().getResourceName(i2)));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.zg2, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.j.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        br brVar = this.h;
        if (brVar == null) {
            kb.m("mBinding");
            throw null;
        }
        ((LinearLayout) brVar.a.findViewById(R.id.llConfirmBottomSheet)).setBackground(mcVarB.x1(requireContext()));
        if (Build.VERSION.SDK_INT >= 21) {
            Dialog dialog = getDialog();
            Window window = dialog != null ? dialog.getWindow() : null;
            if (window != null) {
                window.setNavigationBarColor(mcVarB.Q0(getActivity()));
            }
        }
        int iH1 = mcVarB.H1(requireContext());
        TextView[] textViewArr = new TextView[1];
        br brVar2 = this.h;
        if (brVar2 == null) {
            kb.m("mBinding");
            throw null;
        }
        textViewArr[0] = (AppCompatTextView) brVar2.a.findViewById(R.id.txtDeleteDownloadConfirmation);
        for (int i = 0; i < 1; i++) {
            TextView textView = textViewArr[i];
            if (textView != null) {
                textView.setTextColor(iH1);
            }
        }
        int iO1 = mcVarB.o1(requireContext());
        TextView[] textViewArr2 = new TextView[1];
        br brVar3 = this.h;
        if (brVar3 == null) {
            kb.m("mBinding");
            throw null;
        }
        textViewArr2[0] = (AppCompatTextView) brVar3.a.findViewById(R.id.txtCancelDialog);
        for (int i2 = 0; i2 < 1; i2++) {
            TextView textView2 = textViewArr2[i2];
            if (textView2 != null) {
                textView2.setTextColor(iO1);
            }
        }
        int iY = mcVarB.Y(requireContext());
        TextView[] textViewArr3 = new TextView[1];
        br brVar4 = this.h;
        if (brVar4 == null) {
            kb.m("mBinding");
            throw null;
        }
        textViewArr3[0] = (AppCompatTextView) brVar4.a.findViewById(R.id.txtConfirmDialog);
        for (int i3 = 0; i3 < 1; i3++) {
            TextView textView3 = textViewArr3[i3];
            if (textView3 != null) {
                textView3.setTextColor(iY);
            }
        }
        br brVar5 = this.h;
        if (brVar5 == null) {
            kb.m("mBinding");
            throw null;
        }
        brVar5.a.findViewById(R.id.vSeprator).setBackgroundColor(mcVarB.r1(requireContext()));
    }

    @Override // defpackage.zg2, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        kb.f(view, Promotion.ACTION_VIEW);
        super.onViewCreated(view, bundle);
        br brVar = this.h;
        if (brVar == null) {
            kb.m("mBinding");
            throw null;
        }
        ((AppCompatTextView) brVar.a.findViewById(R.id.txtConfirmDialog)).setOnClickListener(new im3(this, 6));
        br brVar2 = this.h;
        if (brVar2 != null) {
            ((AppCompatTextView) brVar2.a.findViewById(R.id.txtCancelDialog)).setOnClickListener(new hm3(this, 6));
        } else {
            kb.m("mBinding");
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.zg2
    public final void v2() {
        this.j.clear();
    }
}
