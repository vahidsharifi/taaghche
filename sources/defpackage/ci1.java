package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class ci1 extends LinearLayout {
    public ci1(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt instanceof zh1) {
                zh1 zh1Var = (zh1) childAt;
                zh1Var.setIndicatorStayAlways(true);
                View indicatorContentView = zh1Var.getIndicatorContentView();
                if (indicatorContentView == null) {
                    throw new IllegalStateException("Can not find any indicator in the IndicatorSeekBar, please make sure you have called the attr: SHOW_INDICATOR_TYPE for IndicatorSeekBar and the value is not IndicatorType.NONE.");
                }
                if (indicatorContentView instanceof zh1) {
                    throw new IllegalStateException("IndicatorSeekBar can not be a contentView for Indicator in case this inflating loop.");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, l.d(zh1Var.getContext(), 2.0f) - zh1Var.getPaddingTop());
                addView(indicatorContentView, childCount, marginLayoutParams);
                zh1Var.b0.setVisibility(4);
                zh1Var.postDelayed(new bi1(zh1Var), 300L);
            }
        }
        super.onFinishInflate();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i != 1) {
            throw new IllegalArgumentException("IndicatorStayLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i);
    }

    public ci1(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setOrientation(1);
    }
}
