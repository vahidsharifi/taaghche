package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.b;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r42 extends b {
    public static final /* synthetic */ int c = 0;
    public LinearLayout a;
    public Context b;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.b = context;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.LoginBottomSheetStyle);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_bottom_sheet, viewGroup, false);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.bottomSheetPanel);
        this.a = linearLayout;
        linearLayout.setBackground(qk3.b().J(getActivity()));
        View viewX2 = x2(layoutInflater, viewGroup);
        if (viewX2 != null) {
            this.a.addView(viewX2);
        }
        View viewW2 = w2(layoutInflater, viewGroup);
        if (viewW2 != null) {
            this.a.addView(viewW2);
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        z2(qk3.b());
    }

    public String v2() {
        return null;
    }

    public View w2(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        return null;
    }

    public View x2(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        String strV2 = v2();
        if (strV2 == null) {
            return null;
        }
        View viewInflate = layoutInflater.inflate(R.layout.item_bottomsheet_header, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.title);
        View viewFindViewById = viewInflate.findViewById(R.id.divider);
        textView.setText(strV2);
        textView.setTextColor(qk3.b().A0(getContext()));
        viewFindViewById.setBackgroundColor(qk3.b().u0(getContext()));
        return viewInflate;
    }

    public final void y2(Dialog dialog) {
        dialog.getWindow().setSoftInputMode(21);
        new Handler().postDelayed(new su1(this, dialog, 6), 100L);
    }

    public abstract void z2(mc mcVar);
}
