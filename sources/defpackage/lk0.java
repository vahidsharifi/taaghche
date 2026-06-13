package defpackage;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.card.MaterialCardView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class lk0 extends j1 {
    @Override // defpackage.j1
    public final void d(ViewBinding viewBinding, FragmentActivity fragmentActivity) {
        super.d(viewBinding, fragmentActivity);
        int iH1 = a().H1(c());
        AppCompatTextView appCompatTextView = (AppCompatTextView) b().getRoot().findViewById(R.id.txtRateDialogTitle);
        kb.e(appCompatTextView, "binding.root.txtRateDialogTitle");
        TextView[] textViewArr = {appCompatTextView};
        for (int i = 0; i < 1; i++) {
            textViewArr[i].setTextColor(iH1);
        }
        int iO1 = a().o1(c());
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) b().getRoot().findViewById(R.id.txtRateDialogSubtitle);
        kb.e(appCompatTextView2, "binding.root.txtRateDialogSubtitle");
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) b().getRoot().findViewById(R.id.txtWriteComment);
        kb.e(appCompatTextView3, "binding.root.txtWriteComment");
        TextView[] textViewArr2 = {appCompatTextView2, appCompatTextView3};
        for (int i2 = 0; i2 < 2; i2++) {
            textViewArr2[i2].setTextColor(iO1);
        }
        int iV = a().v(c());
        AppCompatImageView appCompatImageView = (AppCompatImageView) b().getRoot().findViewById(R.id.imgCancelDialog);
        kb.e(appCompatImageView, "binding.root.imgCancelDialog");
        ImageView[] imageViewArr = {appCompatImageView};
        for (int i3 = 0; i3 < 1; i3++) {
            imageViewArr[i3].setColorFilter(iV);
        }
        ((AppCompatImageView) b().getRoot().findViewById(R.id.imgCancelDialog)).setBackground(a().Z1(c()));
        ((ConstraintLayout) b().getRoot().findViewById(R.id.clRateDialogContainer)).setBackground(a().R1(c()));
        ((MaterialCardView) b().getRoot().findViewById(R.id.cvSubmitRate)).setCardBackgroundColor(a().w1(c()));
        ((MaterialCardView) b().getRoot().findViewById(R.id.cvSubmitRate)).setStrokeColor(a().Y(c()));
        ((AppCompatTextView) b().getRoot().findViewById(R.id.txtSubmitRate)).setTextColor(a().Y(c()));
    }
}
