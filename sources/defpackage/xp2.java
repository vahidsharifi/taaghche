package defpackage;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;
import carbon.widget.LinearLayout;
import com.google.android.material.card.MaterialCardView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class xp2 extends j1 {
    @Override // defpackage.j1
    public final void d(ViewBinding viewBinding, FragmentActivity fragmentActivity) {
        kb.f(fragmentActivity, "activity");
        super.d(viewBinding, fragmentActivity);
        int iY = a().Y(c());
        TextView[] textViewArr = {(AppCompatTextView) ad0.c(this, R.id.txtReadingReminderTitle), (AppCompatTextView) ad0.c(this, R.id.txtEditReminder), (AppCompatTextView) ad0.c(this, R.id.txtReadingReportTitle), (AppCompatTextView) ad0.c(this, R.id.txtSeeFullReport)};
        for (int i = 0; i < 4; i++) {
            TextView textView = textViewArr[i];
            if (textView != null) {
                textView.setTextColor(iY);
            }
        }
        int iH1 = a().H1(c());
        TextView[] textViewArr2 = {(AppCompatTextView) ad0.c(this, R.id.txtReadingReportPartIValue), (AppCompatTextView) ad0.c(this, R.id.txtReadingReportPartIText), (AppCompatTextView) ad0.c(this, R.id.txtReadingReportAndText), (AppCompatTextView) ad0.c(this, R.id.txtReadingReportPartIIValue), (AppCompatTextView) ad0.c(this, R.id.txtReadingReportPartIIText), (AppCompatTextView) ad0.c(this, R.id.txtNoReportForToday), (AppCompatTextView) ad0.c(this, R.id.txtNoReportEver), (AppCompatTextView) ad0.c(this, R.id.txtReportHeaderTitle)};
        for (int i2 = 0; i2 < 8; i2++) {
            TextView textView2 = textViewArr2[i2];
            if (textView2 != null) {
                textView2.setTextColor(iH1);
            }
        }
        int iO1 = a().o1(c());
        TextView[] textViewArr3 = {(AppCompatTextView) ad0.c(this, R.id.txtReportHeaderSubtitle)};
        for (int i3 = 0; i3 < 1; i3++) {
            TextView textView3 = textViewArr3[i3];
            if (textView3 != null) {
                textView3.setTextColor(iO1);
            }
        }
        int iY2 = a().Y(c());
        ImageView[] imageViewArr = {(AppCompatImageView) ad0.c(this, R.id.imgReadingReminderIcon), (AppCompatImageView) ad0.c(this, R.id.imgEditReminderIcon), (AppCompatImageView) ad0.c(this, R.id.imgReportIcon), (AppCompatImageView) ad0.c(this, R.id.imgShowFullReport)};
        for (int i4 = 0; i4 < 4; i4++) {
            ImageView imageView = imageViewArr[i4];
            if (imageView != null) {
                imageView.setColorFilter(iY2);
            }
        }
        int iH12 = a().H1(c());
        ImageView[] imageViewArr2 = {(AppCompatImageView) ad0.c(this, R.id.imgReportCollapseIcon)};
        for (int i5 = 0; i5 < 1; i5++) {
            ImageView imageView2 = imageViewArr2[i5];
            if (imageView2 != null) {
                imageView2.setColorFilter(iH12);
            }
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) ad0.c(this, R.id.imgNoReportIcon);
        if (appCompatImageView != null) {
            mc mcVarA = a();
            c();
            appCompatImageView.setImageResource(mcVarA.V1());
        }
        ((MaterialCardView) ad0.c(this, R.id.cvReadingReminderCard)).setCardBackgroundColor(a().w1(c()));
        ((MaterialCardView) b().getRoot().findViewById(R.id.cvReadingReportCard)).setCardBackgroundColor(a().w1(c()));
        ((LinearLayout) b().getRoot().findViewById(R.id.llReadingReportContainer)).setBackgroundColor(a().l0(c()));
    }
}
