package carbon.animation;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.StateSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import carbon.animation.AnimatedColorStateList;
import defpackage.bd;
import java.lang.reflect.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class AnimatedColorStateList extends ColorStateList {
    public static final Parcelable.Creator<AnimatedColorStateList> CREATOR;
    public static Field e;
    public static Field f;
    public static Field g;
    public final int[][] a;
    public int[] b;
    public ValueAnimator c;
    public int d;

    public static class a implements Parcelable.Creator<AnimatedColorStateList> {
        @Override // android.os.Parcelable.Creator
        public final AnimatedColorStateList createFromParcel(Parcel parcel) {
            int i = parcel.readInt();
            int[][] iArr = new int[i][];
            for (int i2 = 0; i2 < i; i2++) {
                iArr[i2] = parcel.createIntArray();
            }
            return AnimatedColorStateList.a(new ColorStateList(iArr, parcel.createIntArray()), null);
        }

        @Override // android.os.Parcelable.Creator
        public final AnimatedColorStateList[] newArray(int i) {
            return new AnimatedColorStateList[i];
        }
    }

    static {
        try {
            Field declaredField = ColorStateList.class.getDeclaredField("mStateSpecs");
            e = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = ColorStateList.class.getDeclaredField("mColors");
            f = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = ColorStateList.class.getDeclaredField("mDefaultColor");
            g = declaredField3;
            declaredField3.setAccessible(true);
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
        CREATOR = new a();
    }

    public AnimatedColorStateList(int[][] iArr, int[] iArr2, final ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        super(iArr, iArr2);
        this.b = null;
        this.c = null;
        this.a = iArr;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        this.c = valueAnimatorOfInt;
        valueAnimatorOfInt.setEvaluator(new bd());
        this.c.setDuration(200L);
        this.c.setInterpolator(new AccelerateDecelerateInterpolator());
        this.c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimatedColorStateList animatedColorStateList = this.a;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener2 = animatorUpdateListener;
                Field field = AnimatedColorStateList.e;
                synchronized (animatedColorStateList) {
                    animatedColorStateList.d = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    animatorUpdateListener2.onAnimationUpdate(valueAnimator);
                }
            }
        });
    }

    public static AnimatedColorStateList a(ColorStateList colorStateList, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        try {
            int[][] iArr = (int[][]) e.get(colorStateList);
            int[] iArr2 = (int[]) f.get(colorStateList);
            int iIntValue = ((Integer) g.get(colorStateList)).intValue();
            AnimatedColorStateList animatedColorStateList = new AnimatedColorStateList(iArr, iArr2, animatorUpdateListener);
            g.set(animatedColorStateList, Integer.valueOf(iIntValue));
            return animatedColorStateList;
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final void c(int[] iArr) {
        if (Arrays.equals(iArr, this.b)) {
            return;
        }
        if (this.b != null) {
            this.c.cancel();
        }
        for (int[] iArr2 : this.a) {
            if (StateSet.stateSetMatches(iArr2, iArr)) {
                int colorForState = super.getColorForState(this.b, getDefaultColor());
                this.c.setIntValues(colorForState, super.getColorForState(iArr, getDefaultColor()));
                this.b = iArr;
                this.d = colorForState;
                this.c.start();
                return;
            }
        }
        this.b = iArr;
    }

    @Override // android.content.res.ColorStateList
    public final int getColorForState(int[] iArr, int i) {
        synchronized (this) {
            if (!Arrays.equals(iArr, this.b)) {
                return super.getColorForState(iArr, i);
            }
            return this.d;
        }
    }
}
