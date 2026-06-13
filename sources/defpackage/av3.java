package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.analytics.ecommerce.Promotion;

/* JADX INFO: loaded from: classes.dex */
public final class av3 implements ix {
    public final ViewPager2 a;

    public av3(ViewPager2 viewPager2) {
        kb.f(viewPager2, "viewPager2");
        this.a = viewPager2;
    }

    @Override // defpackage.ix
    public final void a(final int i) {
        DisplayMetrics displayMetrics;
        Context context = this.a.getContext();
        kb.e(context, "viewPager2.context");
        float f = 25;
        if (Build.VERSION.SDK_INT > 23) {
            displayMetrics = context.getResources().getDisplayMetrics();
        } else {
            if (rk2.b == null) {
                rk2.b = context.getResources().getDisplayMetrics();
            }
            displayMetrics = rk2.b;
        }
        kb.c(displayMetrics);
        final int iG = nu.g((displayMetrics.densityDpi / 160.0f) * f);
        this.a.setPageTransformer(new ViewPager2.PageTransformer() { // from class: zu3
            @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
            public final void transformPage(View view, float f2) {
                int i2 = iG;
                int i3 = i;
                kb.f(view, Promotion.ACTION_VIEW);
                float f3 = (f2 < -1.0f || f2 > 1.0f) ? 0.0f : (-i2) * f2;
                if (f2 > 0.0f) {
                    f3 += i3 / 3;
                } else if (f2 < 0.0f) {
                    f3 -= i3 / 3;
                }
                view.setTranslationX(f3);
            }
        });
    }

    @Override // defpackage.ix
    public final void b(boolean z) {
        this.a.setUserInputEnabled(!z);
    }
}
