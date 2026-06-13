package defpackage;

import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class sj0 extends j1 {
    @Override // defpackage.j1
    public final void d(ViewBinding viewBinding, FragmentActivity fragmentActivity) {
        super.d(viewBinding, fragmentActivity);
        int iH1 = a().H1(c());
        AppCompatTextView appCompatTextView = (AppCompatTextView) b().getRoot().findViewById(R.id.txtDialogTitle);
        kb.e(appCompatTextView, "binding.root.txtDialogTitle");
        TextView[] textViewArr = {appCompatTextView};
        for (int i = 0; i < 1; i++) {
            textViewArr[i].setTextColor(iH1);
        }
        int iO1 = a().o1(c());
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) b().getRoot().findViewById(R.id.txtDialogSubtitle);
        kb.e(appCompatTextView2, "binding.root.txtDialogSubtitle");
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) b().getRoot().findViewById(R.id.txtCancelDeskDialog);
        kb.e(appCompatTextView3, "binding.root.txtCancelDeskDialog");
        TextView[] textViewArr2 = {appCompatTextView2, appCompatTextView3};
        for (int i2 = 0; i2 < 2; i2++) {
            textViewArr2[i2].setTextColor(iO1);
        }
        int iY = a().Y(c());
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) b().getRoot().findViewById(R.id.txtConfirmDeskDialog);
        kb.e(appCompatTextView4, "binding.root.txtConfirmDeskDialog");
        TextView[] textViewArr3 = {appCompatTextView4};
        for (int i3 = 0; i3 < 1; i3++) {
            textViewArr3[i3].setTextColor(iY);
        }
        ((ConstraintLayout) b().getRoot().findViewById(R.id.clDeskBookDialogContainer)).setBackground(a().R1(c()));
        b().getRoot().findViewById(R.id.vSeprator).setBackground(a().f(c()));
        b().getRoot().findViewById(R.id.vReadingDeskDialogLineBottom).setBackground(a().f(c()));
    }
}
