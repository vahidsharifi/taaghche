package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.RelativeSizeSpan;
import android.view.animation.AlphaAnimation;
import androidx.viewpager2.widget.ViewPager2;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.taaghche.register.RegisterActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class it2 extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ RegisterActivity a;

    public it2(RegisterActivity registerActivity) {
        this.a = registerActivity;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i, float f, int i2) {
        RegisterActivity registerActivity = this.a;
        RegisterActivity.a aVar = RegisterActivity.z;
        registerActivity.getClass();
        double d = 2;
        double d2 = f;
        Double.isNaN(d2);
        Double.isNaN(d2);
        Double.isNaN(d2);
        Double.isNaN(d2);
        Double.isNaN(d);
        Double.isNaN(d);
        Double.isNaN(d);
        Double.isNaN(d);
        float fAbs = (float) Math.abs((0.5d - d2) * d);
        if (d2 > 0.5d) {
            String string = registerActivity.getResources().getString(R.string.second_login_description);
            kb.e(string, "resources.getString(R.st…second_login_description)");
            String string2 = registerActivity.getResources().getString(R.string.second_login_description_part_1);
            kb.e(string2, "resources.getString(R.st…login_description_part_1)");
            String string3 = registerActivity.getResources().getString(R.string.second_login_description_part_2);
            kb.e(string3, "resources.getString(R.st…login_description_part_2)");
            int length = string2.length();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tf3.b(string));
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.6f), length + 2, string3.length() + length + 2, 33);
            TextView textView = registerActivity.N().frameLayout.txtDescription;
            if (textView != null) {
                textView.setSpannableStringBuilder(spannableStringBuilder);
            }
        } else if (i == 0 || f > 0.0f) {
            String string4 = registerActivity.getResources().getString(R.string.first_login_description);
            kb.e(string4, "resources.getString(R.st….first_login_description)");
            String string5 = registerActivity.getResources().getString(R.string.first_login_description_part_1);
            kb.e(string5, "resources.getString(R.st…login_description_part_1)");
            String string6 = registerActivity.getResources().getString(R.string.first_login_description_part_2);
            kb.e(string6, "resources.getString(R.st…login_description_part_2)");
            int length2 = string5.length();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tf3.b(string4));
            spannableStringBuilder2.setSpan(new RelativeSizeSpan(1.6f), length2 + 2, string6.length() + length2 + 2, 33);
            TextView textView2 = registerActivity.N().frameLayout.txtDescription;
            if (textView2 != null) {
                textView2.setSpannableStringBuilder(spannableStringBuilder2);
            }
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, fAbs);
        alphaAnimation.setDuration(0L);
        alphaAnimation.setFillAfter(true);
        TextView textView3 = registerActivity.N().frameLayout.txtDescription;
        if (textView3 != null) {
            textView3.startAnimation(alphaAnimation);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
    }
}
