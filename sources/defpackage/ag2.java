package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public final class ag2 {
    public final ViewGroup a;

    public static class a {
        public float i;
        public float a = -1.0f;
        public float b = -1.0f;
        public float c = -1.0f;
        public float d = -1.0f;
        public float e = -1.0f;
        public float f = -1.0f;
        public float g = -1.0f;
        public float h = -1.0f;
        public final ViewGroup.MarginLayoutParams j = new ViewGroup.MarginLayoutParams(0, 0);

        public final void a(ViewGroup.LayoutParams layoutParams, int i, int i2) {
            ViewGroup.MarginLayoutParams marginLayoutParams = this.j;
            marginLayoutParams.width = layoutParams.width;
            marginLayoutParams.height = layoutParams.height;
            boolean z = layoutParams.width == 0 && this.a < 0.0f;
            boolean z2 = layoutParams.height == 0 && this.b < 0.0f;
            float f = this.a;
            if (f >= 0.0f) {
                layoutParams.width = (int) (i * f);
            }
            float f2 = this.b;
            if (f2 >= 0.0f) {
                layoutParams.height = (int) (i2 * f2);
            }
            float f3 = this.i;
            if (f3 >= 0.0f) {
                if (z) {
                    layoutParams.width = (int) (layoutParams.height * f3);
                }
                if (z2) {
                    layoutParams.height = (int) (layoutParams.width / f3);
                }
            }
        }

        public final String toString() {
            return String.format("PercentLayoutInformation width: %f height %f, margins (%f, %f,  %f, %f, %f, %f)", Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c), Float.valueOf(this.d), Float.valueOf(this.e), Float.valueOf(this.f), Float.valueOf(this.g), Float.valueOf(this.h));
        }
    }

    public interface b {
        a a();
    }

    public ag2(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    public static a b(Context context, AttributeSet attributeSet) {
        a aVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h61.g);
        float fraction = typedArrayObtainStyledAttributes.getFraction(36, 1, 1, -1.0f);
        if (fraction != -1.0f) {
            aVar = new a();
            aVar.a = fraction;
        } else {
            aVar = null;
        }
        float fraction2 = typedArrayObtainStyledAttributes.getFraction(8, 1, 1, -1.0f);
        if (fraction2 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.b = fraction2;
        }
        float fraction3 = typedArrayObtainStyledAttributes.getFraction(16, 1, 1, -1.0f);
        if (fraction3 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.c = fraction3;
            aVar.d = fraction3;
            aVar.e = fraction3;
            aVar.f = fraction3;
        }
        float fraction4 = typedArrayObtainStyledAttributes.getFraction(15, 1, 1, -1.0f);
        if (fraction4 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.c = fraction4;
        }
        float fraction5 = typedArrayObtainStyledAttributes.getFraction(19, 1, 1, -1.0f);
        if (fraction5 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.d = fraction5;
        }
        float fraction6 = typedArrayObtainStyledAttributes.getFraction(17, 1, 1, -1.0f);
        if (fraction6 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.e = fraction6;
        }
        float fraction7 = typedArrayObtainStyledAttributes.getFraction(13, 1, 1, -1.0f);
        if (fraction7 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.f = fraction7;
        }
        float fraction8 = typedArrayObtainStyledAttributes.getFraction(18, 1, 1, -1.0f);
        if (fraction8 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.g = fraction8;
        }
        float fraction9 = typedArrayObtainStyledAttributes.getFraction(14, 1, 1, -1.0f);
        if (fraction9 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.h = fraction9;
        }
        float fraction10 = typedArrayObtainStyledAttributes.getFraction(0, 1, 1, -1.0f);
        if (fraction10 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.i = fraction10;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (Log.isLoggable("PercentLayout", 3)) {
            l2.c(aVar);
        }
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, int i2) {
        if (Log.isLoggable("PercentLayout", 3)) {
            l2.c(this.a);
            View.MeasureSpec.toString(i);
            View.MeasureSpec.toString(i2);
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int childCount = this.a.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = this.a.getChildAt(i3);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (Log.isLoggable("PercentLayout", 3)) {
                childAt.toString();
                l2.c(layoutParams);
            }
            if (layoutParams instanceof b) {
                a aVarA = ((b) layoutParams).a();
                if (Log.isLoggable("PercentLayout", 3)) {
                    l2.c(aVarA);
                }
                if (aVarA != null) {
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        aVarA.a(marginLayoutParams, size, size2);
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = aVarA.j;
                        marginLayoutParams2.leftMargin = marginLayoutParams.leftMargin;
                        marginLayoutParams2.topMargin = marginLayoutParams.topMargin;
                        marginLayoutParams2.rightMargin = marginLayoutParams.rightMargin;
                        marginLayoutParams2.bottomMargin = marginLayoutParams.bottomMargin;
                        MarginLayoutParamsCompat.setMarginStart(marginLayoutParams2, MarginLayoutParamsCompat.getMarginStart(marginLayoutParams));
                        MarginLayoutParamsCompat.setMarginEnd(aVarA.j, MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams));
                        float f = aVarA.c;
                        if (f >= 0.0f) {
                            marginLayoutParams.leftMargin = (int) (size * f);
                        }
                        float f2 = aVarA.d;
                        if (f2 >= 0.0f) {
                            marginLayoutParams.topMargin = (int) (size2 * f2);
                        }
                        float f3 = aVarA.e;
                        if (f3 >= 0.0f) {
                            marginLayoutParams.rightMargin = (int) (size * f3);
                        }
                        float f4 = aVarA.f;
                        if (f4 >= 0.0f) {
                            marginLayoutParams.bottomMargin = (int) (size2 * f4);
                        }
                        float f5 = aVarA.g;
                        if (f5 >= 0.0f) {
                            MarginLayoutParamsCompat.setMarginStart(marginLayoutParams, (int) (size * f5));
                        }
                        float f6 = aVarA.h;
                        if (f6 >= 0.0f) {
                            MarginLayoutParamsCompat.setMarginEnd(marginLayoutParams, (int) (size * f6));
                        }
                    } else {
                        aVarA.a(layoutParams, size, size2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c() {
        a aVarA;
        int childCount = this.a.getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = this.a.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (Log.isLoggable("PercentLayout", 3)) {
                childAt.toString();
                l2.c(layoutParams);
            }
            if ((layoutParams instanceof b) && (aVarA = ((b) layoutParams).a()) != null) {
                if ((childAt.getMeasuredWidthAndState() & ViewCompat.MEASURED_STATE_MASK) == 16777216 && aVarA.a >= 0.0f && aVarA.j.width == -2) {
                    layoutParams.width = -2;
                    z = true;
                }
                if ((childAt.getMeasuredHeightAndState() & ViewCompat.MEASURED_STATE_MASK) == 16777216 && aVarA.b >= 0.0f && aVarA.j.height == -2) {
                    layoutParams.height = -2;
                    z = true;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        int childCount = this.a.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.a.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (Log.isLoggable("PercentLayout", 3)) {
                childAt.toString();
                l2.c(layoutParams);
            }
            if (layoutParams instanceof b) {
                a aVarA = ((b) layoutParams).a();
                if (Log.isLoggable("PercentLayout", 3)) {
                    l2.c(aVarA);
                }
                if (aVarA != null) {
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = aVarA.j;
                        ((ViewGroup.LayoutParams) marginLayoutParams).width = marginLayoutParams2.width;
                        ((ViewGroup.LayoutParams) marginLayoutParams).height = marginLayoutParams2.height;
                        marginLayoutParams.leftMargin = marginLayoutParams2.leftMargin;
                        marginLayoutParams.topMargin = marginLayoutParams2.topMargin;
                        marginLayoutParams.rightMargin = marginLayoutParams2.rightMargin;
                        marginLayoutParams.bottomMargin = marginLayoutParams2.bottomMargin;
                        MarginLayoutParamsCompat.setMarginStart(marginLayoutParams, MarginLayoutParamsCompat.getMarginStart(marginLayoutParams2));
                        MarginLayoutParamsCompat.setMarginEnd(marginLayoutParams, MarginLayoutParamsCompat.getMarginEnd(aVarA.j));
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = aVarA.j;
                        layoutParams.width = marginLayoutParams3.width;
                        layoutParams.height = marginLayoutParams3.height;
                    }
                }
            }
        }
    }
}
