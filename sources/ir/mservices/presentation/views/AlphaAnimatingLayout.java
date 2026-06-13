package ir.mservices.presentation.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import carbon.widget.LinearLayout;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public class AlphaAnimatingLayout extends LinearLayout {
    public Animation U;
    public Animation V;

    public AlphaAnimatingLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        n();
    }

    public void n() {
        this.U = AnimationUtils.loadAnimation(getContext(), R.anim.in_animation);
        this.V = AnimationUtils.loadAnimation(getContext(), R.anim.out_animation);
    }

    public final boolean o() {
        return getVisibility() == 0;
    }

    public final void p() {
        if (o()) {
            if (o()) {
                startAnimation(this.V);
                setVisibility(8);
                return;
            }
            return;
        }
        if (o()) {
            return;
        }
        setVisibility(0);
        startAnimation(this.U);
    }
}
