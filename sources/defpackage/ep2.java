package defpackage;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;
import carbon.widget.LinearLayout;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.LayoutReadingDeskErrorBinding;
import ir.mservices.mybook.databinding.LayoutReadingDeskNoBookBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class ep2 extends j1 {
    @Override // defpackage.j1
    public final void d(ViewBinding viewBinding, FragmentActivity fragmentActivity) {
        kb.f(fragmentActivity, "activity");
        super.d(viewBinding, fragmentActivity);
        int iH1 = a().H1(c());
        TextView[] textViewArr = {(AppCompatTextView) b().getRoot().findViewById(R.id.txtDeskHeaderTitle)};
        for (int i = 0; i < 1; i++) {
            TextView textView = textViewArr[i];
            if (textView != null) {
                textView.setTextColor(iH1);
            }
        }
        int iO1 = a().o1(c());
        TextView[] textViewArr2 = {(AppCompatTextView) b().getRoot().findViewById(R.id.txtDeskHeaderSubtitle), (AppCompatTextView) b().getRoot().findViewById(R.id.txtDeskBooksNumber)};
        for (int i2 = 0; i2 < 2; i2++) {
            TextView textView2 = textViewArr2[i2];
            if (textView2 != null) {
                textView2.setTextColor(iO1);
            }
        }
        int iH12 = a().H1(c());
        ImageView[] imageViewArr = {(AppCompatImageView) b().getRoot().findViewById(R.id.imgDeskCollapseIcon)};
        for (int i3 = 0; i3 < 1; i3++) {
            ImageView imageView = imageViewArr[i3];
            if (imageView != null) {
                imageView.setColorFilter(iH12);
            }
        }
        int iH13 = a().H1(c());
        ImageView[] imageViewArr2 = {(AppCompatImageView) b().getRoot().findViewById(R.id.imgDeskSync)};
        for (int i4 = 0; i4 < 1; i4++) {
            ImageView imageView2 = imageViewArr2[i4];
            if (imageView2 != null) {
                imageView2.setColorFilter(iH13);
            }
        }
        LinearLayout linearLayout = (LinearLayout) b().getRoot().findViewById(R.id.llReadingDeskContainer);
        if (linearLayout != null) {
            linearLayout.setBackgroundColor(a().w1(c()));
        }
    }

    public final void e(LayoutReadingDeskErrorBinding layoutReadingDeskErrorBinding, FragmentActivity fragmentActivity) {
        kb.f(layoutReadingDeskErrorBinding, "binding");
        kb.f(fragmentActivity, "activity");
        super.d(layoutReadingDeskErrorBinding, fragmentActivity);
        AppCompatImageView appCompatImageView = (AppCompatImageView) layoutReadingDeskErrorBinding.getRoot().findViewById(R.id.imgNoConnection);
        if (appCompatImageView != null) {
            mc mcVarA = a();
            c();
            appCompatImageView.setImageResource(mcVarA.h0());
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) layoutReadingDeskErrorBinding.getRoot().findViewById(R.id.txtReadingDeskErrorTitle);
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(a().H1(c()));
        }
    }

    public final void f(LayoutReadingDeskNoBookBinding layoutReadingDeskNoBookBinding, FragmentActivity fragmentActivity) {
        kb.f(layoutReadingDeskNoBookBinding, "binding");
        kb.f(fragmentActivity, "activity");
        super.d(layoutReadingDeskNoBookBinding, fragmentActivity);
        AppCompatImageView appCompatImageView = (AppCompatImageView) layoutReadingDeskNoBookBinding.getRoot().findViewById(R.id.imgNoReadingBooks);
        if (appCompatImageView != null) {
            mc mcVarA = a();
            c();
            appCompatImageView.setImageResource(mcVarA.Z());
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) layoutReadingDeskNoBookBinding.getRoot().findViewById(R.id.txtNoReadingBooksTitle);
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(a().H1(c()));
        }
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) layoutReadingDeskNoBookBinding.getRoot().findViewById(R.id.txtNoReadingBooksSubtitle);
        if (appCompatTextView2 != null) {
            appCompatTextView2.setTextColor(a().o1(c()));
        }
    }
}
