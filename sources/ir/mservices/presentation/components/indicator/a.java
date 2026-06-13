package ir.mservices.presentation.components.indicator;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import defpackage.fm1;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
class a extends LinearLayout {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public Animator f;
    public Animator g;
    public Animator h;
    public Animator i;
    public int j;

    @Nullable
    public InterfaceC0149a k;

    /* JADX INFO: renamed from: ir.mservices.presentation.components.indicator.a$a, reason: collision with other inner class name */
    public interface InterfaceC0149a {
        void a();
    }

    public class b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            return Math.abs(1.0f - f);
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1;
        this.b = -1;
        this.c = -1;
        this.j = -1;
        b(context, attributeSet);
    }

    public final void a(int i, int i2) {
        if (this.h.isRunning()) {
            this.h.end();
            this.h.cancel();
        }
        if (this.i.isRunning()) {
            this.i.end();
            this.i.cancel();
        }
        int childCount = getChildCount();
        if (i < childCount) {
            removeViews(i, childCount - i);
        } else if (i > childCount) {
            int i3 = i - childCount;
            int orientation = getOrientation();
            for (int i4 = 0; i4 < i3; i4++) {
                View view = new View(getContext());
                LinearLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
                layoutParamsGenerateDefaultLayoutParams.width = this.b;
                layoutParamsGenerateDefaultLayoutParams.height = this.c;
                if (orientation == 0) {
                    int i5 = this.a;
                    layoutParamsGenerateDefaultLayoutParams.leftMargin = i5;
                    layoutParamsGenerateDefaultLayoutParams.rightMargin = i5;
                } else {
                    int i6 = this.a;
                    layoutParamsGenerateDefaultLayoutParams.topMargin = i6;
                    layoutParamsGenerateDefaultLayoutParams.bottomMargin = i6;
                }
                addView(view, layoutParamsGenerateDefaultLayoutParams);
            }
        }
        for (int i7 = 0; i7 < i; i7++) {
            View childAt = getChildAt(i7);
            if (i2 == i7) {
                childAt.setBackgroundResource(this.d);
                this.h.setTarget(childAt);
                this.h.start();
                this.h.end();
            } else {
                childAt.setBackgroundResource(this.e);
                this.i.setTarget(childAt);
                this.i.start();
                this.i.end();
            }
            InterfaceC0149a interfaceC0149a = this.k;
            if (interfaceC0149a != null) {
                interfaceC0149a.a();
            }
        }
        this.j = i2;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int resourceId;
        int resourceId2;
        int resourceId3;
        int i;
        int i2;
        Animator animatorLoadAnimator;
        Animator animatorLoadAnimator2;
        int i3 = R.drawable.white_radius;
        int i4 = -1;
        int resourceId4 = R.animator.scale_with_alpha;
        if (attributeSet == null) {
            i2 = 17;
            dimensionPixelSize = -1;
            dimensionPixelSize2 = -1;
            resourceId = 0;
            resourceId2 = R.drawable.white_radius;
            resourceId3 = 0;
            i = 0;
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fm1.a);
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, -1);
            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, -1);
            dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, -1);
            resourceId4 = typedArrayObtainStyledAttributes.getResourceId(0, R.animator.scale_with_alpha);
            resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            resourceId2 = typedArrayObtainStyledAttributes.getResourceId(2, R.drawable.white_radius);
            resourceId3 = typedArrayObtainStyledAttributes.getResourceId(3, resourceId2);
            i = typedArrayObtainStyledAttributes.getInt(7, -1);
            i2 = typedArrayObtainStyledAttributes.getInt(4, -1);
            typedArrayObtainStyledAttributes.recycle();
            i4 = dimensionPixelSize3;
        }
        int iApplyDimension = (int) (TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics()) + 0.5f);
        if (i4 < 0) {
            i4 = iApplyDimension;
        }
        this.b = i4;
        if (dimensionPixelSize < 0) {
            dimensionPixelSize = iApplyDimension;
        }
        this.c = dimensionPixelSize;
        if (dimensionPixelSize2 < 0) {
            dimensionPixelSize2 = iApplyDimension;
        }
        this.a = dimensionPixelSize2;
        this.f = AnimatorInflater.loadAnimator(getContext(), resourceId4);
        Animator animatorLoadAnimator3 = AnimatorInflater.loadAnimator(getContext(), resourceId4);
        this.h = animatorLoadAnimator3;
        animatorLoadAnimator3.setDuration(0L);
        if (resourceId == 0) {
            animatorLoadAnimator = AnimatorInflater.loadAnimator(getContext(), resourceId4);
            animatorLoadAnimator.setInterpolator(new b());
        } else {
            animatorLoadAnimator = AnimatorInflater.loadAnimator(getContext(), resourceId);
        }
        this.g = animatorLoadAnimator;
        if (resourceId == 0) {
            animatorLoadAnimator2 = AnimatorInflater.loadAnimator(getContext(), resourceId4);
            animatorLoadAnimator2.setInterpolator(new b());
        } else {
            animatorLoadAnimator2 = AnimatorInflater.loadAnimator(getContext(), resourceId);
        }
        this.i = animatorLoadAnimator2;
        animatorLoadAnimator2.setDuration(0L);
        if (resourceId2 != 0) {
            i3 = resourceId2;
        }
        this.d = i3;
        if (resourceId3 != 0) {
            resourceId2 = resourceId3;
        }
        this.e = resourceId2;
        setOrientation(i == 1 ? 1 : 0);
        if (i2 < 0) {
            i2 = 17;
        }
        setGravity(i2);
        if (isInEditMode()) {
            a(3, 1);
        }
    }

    public void setIndicatorCreatedListener(@Nullable InterfaceC0149a interfaceC0149a) {
        this.k = interfaceC0149a;
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = -1;
        this.b = -1;
        this.c = -1;
        this.j = -1;
        b(context, attributeSet);
    }
}
