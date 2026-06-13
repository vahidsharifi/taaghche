package defpackage;

import android.view.animation.AlphaAnimation;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import defpackage.sd3;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nc3 extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ qc3 a;

    public nc3(qc3 qc3Var) {
        this.a = qc3Var;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i, float f, int i2) {
        sd3.a aVarB;
        sd3.a aVarB2;
        sd3.a aVarB3;
        sd3.a aVarB4;
        qc3 qc3Var = this.a;
        qc3Var.getClass();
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
        String str = null;
        if (d2 > 0.5d) {
            TextView textView = qc3Var.g;
            if (textView != null) {
                lc3 lc3Var = qc3Var.s;
                textView.setText((lc3Var == null || (aVarB4 = lc3Var.b(i + 1)) == null) ? null : aVarB4.title);
            }
            TextView textView2 = qc3Var.i;
            if (textView2 != null) {
                lc3 lc3Var2 = qc3Var.s;
                if (lc3Var2 != null && (aVarB3 = lc3Var2.b(i + 1)) != null) {
                    str = aVarB3.description;
                }
                textView2.setText(str);
            }
        } else {
            TextView textView3 = qc3Var.g;
            if (textView3 != null) {
                lc3 lc3Var3 = qc3Var.s;
                textView3.setText((lc3Var3 == null || (aVarB2 = lc3Var3.b(i)) == null) ? null : aVarB2.title);
            }
            TextView textView4 = qc3Var.i;
            if (textView4 != null) {
                lc3 lc3Var4 = qc3Var.s;
                if (lc3Var4 != null && (aVarB = lc3Var4.b(i)) != null) {
                    str = aVarB.description;
                }
                textView4.setText(str);
            }
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, fAbs);
        alphaAnimation.setDuration(0L);
        alphaAnimation.setFillAfter(true);
        LinearLayout linearLayout = qc3Var.e;
        if (linearLayout != null) {
            linearLayout.startAnimation(alphaAnimation);
        }
        if (i == 0) {
            if (qc3Var.b.slides.size() == 1) {
                return;
            }
            qc3Var.c(0.0f);
            qc3Var.d(0.0f);
            qc3Var.e(0.0f);
            return;
        }
        if (i != 1) {
            return;
        }
        qc3Var.c(f);
        qc3Var.d(f);
        qc3Var.e(f);
        if (d2 <= 0.5d) {
            TextView textView5 = qc3Var.j;
            if (textView5 != null) {
                textView5.setClickable(false);
            }
            TextView textView6 = qc3Var.h;
            if (textView6 != null) {
                textView6.setClickable(false);
            }
            ButtonWithLoading buttonWithLoading = qc3Var.k;
            if (buttonWithLoading != null) {
                buttonWithLoading.setClickable(false);
            }
            ButtonWithLoading buttonWithLoading2 = qc3Var.l;
            if (buttonWithLoading2 != null) {
                buttonWithLoading2.setText(qc3Var.b.nextText);
                return;
            }
            return;
        }
        if (!qc3Var.q) {
            ButtonWithLoading buttonWithLoading3 = qc3Var.l;
            if (buttonWithLoading3 != null) {
                buttonWithLoading3.setText(qc3Var.a.getString(R.string.login_enter));
                return;
            }
            return;
        }
        ButtonWithLoading buttonWithLoading4 = qc3Var.k;
        if (buttonWithLoading4 != null) {
            buttonWithLoading4.setClickable(true);
        }
        TextView textView7 = qc3Var.j;
        if (textView7 != null) {
            textView7.setClickable(true);
        }
        TextView textView8 = qc3Var.h;
        if (textView8 != null) {
            textView8.setClickable(true);
        }
        ButtonWithLoading buttonWithLoading5 = qc3Var.k;
        if (buttonWithLoading5 != null) {
            buttonWithLoading5.setText(qc3Var.b.genresText);
        }
        ButtonWithLoading buttonWithLoading6 = qc3Var.l;
        if (buttonWithLoading6 != null) {
            buttonWithLoading6.setText(qc3Var.a.getString(R.string.login_enter));
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        qc3 qc3Var = this.a;
        qc3Var.p = i;
        List<sd3.a> list = qc3Var.b.slides;
        if (!(list != null && list.size() == 1)) {
            if (i < qc3Var.b.slides.size() - 1) {
                ButtonWithLoading buttonWithLoading = qc3Var.k;
                if (buttonWithLoading != null) {
                    buttonWithLoading.setVisibility(8);
                }
                ButtonWithLoading buttonWithLoading2 = qc3Var.k;
                if (buttonWithLoading2 != null) {
                    buttonWithLoading2.setClickable(false);
                }
                TextView textView = qc3Var.j;
                if (textView != null) {
                    textView.setClickable(false);
                }
                TextView textView2 = qc3Var.j;
                if (textView2 != null) {
                    textView2.setVisibility(4);
                }
                TextView textView3 = qc3Var.h;
                if (textView3 != null) {
                    textView3.setClickable(false);
                }
                TextView textView4 = qc3Var.h;
                if (textView4 == null) {
                    return;
                }
                textView4.setVisibility(4);
                return;
            }
            return;
        }
        if (!qc3Var.q) {
            TextView textView5 = qc3Var.h;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            ButtonWithLoading buttonWithLoading3 = qc3Var.k;
            if (buttonWithLoading3 != null) {
                buttonWithLoading3.setVisibility(8);
            }
            ButtonWithLoading buttonWithLoading4 = qc3Var.l;
            if (buttonWithLoading4 != null) {
                buttonWithLoading4.setText(qc3Var.b.enterToAppText);
                return;
            }
            return;
        }
        ButtonWithLoading buttonWithLoading5 = qc3Var.k;
        if (buttonWithLoading5 != null) {
            buttonWithLoading5.setVisibility(0);
        }
        ButtonWithLoading buttonWithLoading6 = qc3Var.k;
        if (buttonWithLoading6 != null) {
            buttonWithLoading6.setClickable(true);
        }
        TextView textView6 = qc3Var.j;
        if (textView6 != null) {
            textView6.setClickable(true);
        }
        TextView textView7 = qc3Var.h;
        if (textView7 != null) {
            textView7.setClickable(true);
        }
        ButtonWithLoading buttonWithLoading7 = qc3Var.k;
        if (buttonWithLoading7 != null) {
            buttonWithLoading7.setText(qc3Var.b.genresText);
        }
        qc3Var.c(1.0f);
        ButtonWithLoading buttonWithLoading8 = qc3Var.l;
        if (buttonWithLoading8 != null) {
            buttonWithLoading8.setText(qc3Var.b.ignoreText);
        }
    }
}
