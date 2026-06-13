package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.SeekBar;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.google.android.material.slider.BaseSlider;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.ad0;
import defpackage.b50;
import defpackage.cm3;
import defpackage.dp1;
import defpackage.e12;
import defpackage.g93;
import defpackage.j02;
import defpackage.j8;
import defpackage.kv3;
import defpackage.lj0;
import defpackage.oa0;
import defpackage.oj;
import defpackage.ok3;
import defpackage.pj;
import defpackage.vj3;
import defpackage.vn0;
import defpackage.wu3;
import defpackage.y02;
import defpackage.y53;
import defpackage.z02;
import ir.mservices.mybook.R;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
abstract class BaseSlider<S extends BaseSlider<S, L, T>, L extends oj<S>, T extends pj<S>> extends View {
    public static final /* synthetic */ int g0 = 0;
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public float G;
    public MotionEvent H;
    public dp1 I;
    public boolean J;
    public float K;
    public float L;
    public ArrayList<Float> M;
    public int N;
    public int O;
    public float P;
    public float[] Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;

    @NonNull
    public ColorStateList V;

    @NonNull
    public ColorStateList W;

    @NonNull
    public final Paint a;

    @NonNull
    public ColorStateList a0;

    @NonNull
    public final Paint b;

    @NonNull
    public ColorStateList b0;

    @NonNull
    public final Paint c;

    @NonNull
    public ColorStateList c0;

    @NonNull
    public final Paint d;

    @NonNull
    public final z02 d0;

    @NonNull
    public final Paint e;
    public float e0;

    @NonNull
    public final Paint f;
    public int f0;

    @NonNull
    public final e g;
    public final AccessibilityManager h;
    public BaseSlider<S, L, T>.d i;

    @NonNull
    public final a j;

    @NonNull
    public final List<cm3> k;

    @NonNull
    public final List<L> l;

    @NonNull
    public final List<T> m;
    public boolean n;
    public ValueAnimator o;
    public ValueAnimator p;
    public final int q;
    public int r;
    public int s;
    public int y;
    public int z;

    public static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new a();
        public float a;
        public float b;
        public ArrayList<Float> c;
        public float d;
        public boolean e;

        public static class a implements Parcelable.Creator<SliderState> {
            @Override // android.os.Parcelable.Creator
            @NonNull
            public final SliderState createFromParcel(@NonNull Parcel parcel) {
                return new SliderState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final SliderState[] newArray(int i) {
                return new SliderState[i];
            }
        }

        public SliderState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.a);
            parcel.writeFloat(this.b);
            parcel.writeList(this.c);
            parcel.writeFloat(this.d);
            parcel.writeBooleanArray(new boolean[]{this.e});
        }

        public SliderState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readFloat();
            this.b = parcel.readFloat();
            ArrayList<Float> arrayList = new ArrayList<>();
            this.c = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.d = parcel.readFloat();
            this.e = parcel.createBooleanArray()[0];
        }
    }

    public class a {
        public final /* synthetic */ AttributeSet a;
        public final /* synthetic */ int b;

        public a(AttributeSet attributeSet, int i) {
            this.a = attributeSet;
            this.b = i;
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<cm3>] */
        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            for (cm3 cm3Var : BaseSlider.this.k) {
                cm3Var.R = 1.2f;
                cm3Var.P = fFloatValue;
                cm3Var.Q = fFloatValue;
                cm3Var.S = j8.a(0.0f, 1.0f, 0.19f, 1.0f, fFloatValue);
                cm3Var.invalidateSelf();
            }
            ViewCompat.postInvalidateOnAnimation(BaseSlider.this);
        }
    }

    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList, java.util.List<cm3>] */
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            Iterator it = BaseSlider.this.k.iterator();
            while (it.hasNext()) {
                kv3.d(BaseSlider.this).remove((cm3) it.next());
            }
        }
    }

    public class d implements Runnable {
        public int a = -1;

        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseSlider.this.g.sendEventForVirtualView(this.a, 4);
        }
    }

    public static class e extends ExploreByTouchHelper {
        public final BaseSlider<?, ?, ?> a;
        public Rect b;

        public e(BaseSlider<?, ?, ?> baseSlider) {
            super(baseSlider);
            this.b = new Rect();
            this.a = baseSlider;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final int getVirtualViewAt(float f, float f2) {
            for (int i = 0; i < this.a.getValues().size(); i++) {
                this.a.v(i, this.b);
                if (this.b.contains((int) f, (int) f2)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void getVisibleVirtualViews(List<Integer> list) {
            for (int i = 0; i < this.a.getValues().size(); i++) {
                list.add(Integer.valueOf(i));
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (!this.a.isEnabled()) {
                return false;
            }
            if (i2 != 4096 && i2 != 8192) {
                if (i2 == 16908349 && bundle != null && bundle.containsKey(AccessibilityNodeInfoCompat.ACTION_ARGUMENT_PROGRESS_VALUE)) {
                    float f = bundle.getFloat(AccessibilityNodeInfoCompat.ACTION_ARGUMENT_PROGRESS_VALUE);
                    BaseSlider<?, ?, ?> baseSlider = this.a;
                    int i3 = BaseSlider.g0;
                    if (baseSlider.t(i, f)) {
                        this.a.w();
                        this.a.postInvalidate();
                        invalidateVirtualView(i);
                        return true;
                    }
                }
                return false;
            }
            BaseSlider<?, ?, ?> baseSlider2 = this.a;
            int i4 = BaseSlider.g0;
            float fB = baseSlider2.b();
            if (i2 == 8192) {
                fB = -fB;
            }
            if (this.a.k()) {
                fB = -fB;
            }
            if (!this.a.t(i, MathUtils.clamp(this.a.getValues().get(i).floatValue() + fB, this.a.getValueFrom(), this.a.getValueTo()))) {
                return false;
            }
            this.a.w();
            this.a.postInvalidate();
            invalidateVirtualView(i);
            return true;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SET_PROGRESS);
            List<Float> values = this.a.getValues();
            float fFloatValue = values.get(i).floatValue();
            float valueFrom = this.a.getValueFrom();
            float valueTo = this.a.getValueTo();
            if (this.a.isEnabled()) {
                if (fFloatValue > valueFrom) {
                    accessibilityNodeInfoCompat.addAction(8192);
                }
                if (fFloatValue < valueTo) {
                    accessibilityNodeInfoCompat.addAction(4096);
                }
            }
            accessibilityNodeInfoCompat.setRangeInfo(AccessibilityNodeInfoCompat.RangeInfoCompat.obtain(1, valueFrom, valueTo, fFloatValue));
            accessibilityNodeInfoCompat.setClassName(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.a.getContentDescription() != null) {
                sb.append(this.a.getContentDescription());
                sb.append(",");
            }
            if (values.size() > 1) {
                sb.append(i == this.a.getValues().size() + (-1) ? this.a.getContext().getString(R.string.material_slider_range_end) : i == 0 ? this.a.getContext().getString(R.string.material_slider_range_start) : "");
                sb.append(this.a.g(fFloatValue));
            }
            accessibilityNodeInfoCompat.setContentDescription(sb.toString());
            this.a.v(i, this.b);
            accessibilityNodeInfoCompat.setBoundsInParent(this.b);
        }
    }

    public BaseSlider(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.sliderStyle);
    }

    private float[] getActiveRange() {
        float fFloatValue = ((Float) Collections.max(getValues())).floatValue();
        float fFloatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.M.size() == 1) {
            fFloatValue2 = this.K;
        }
        float fO = o(fFloatValue2);
        float fO2 = o(fFloatValue);
        return k() ? new float[]{fO2, fO} : new float[]{fO, fO2};
    }

    private float getValueOfTouchPosition() {
        double d2;
        float f = this.e0;
        float f2 = this.P;
        if (f2 > 0.0f) {
            int i = (int) ((this.L - this.K) / f2);
            double dRound = Math.round(f * i);
            double d3 = i;
            Double.isNaN(dRound);
            Double.isNaN(d3);
            Double.isNaN(dRound);
            Double.isNaN(d3);
            d2 = dRound / d3;
        } else {
            d2 = f;
        }
        if (k()) {
            d2 = 1.0d - d2;
        }
        float f3 = this.L;
        float f4 = this.K;
        double d4 = f3 - f4;
        Double.isNaN(d4);
        double d5 = f4;
        Double.isNaN(d5);
        return (float) ((d2 * d4) + d5);
    }

    private float getValueOfTouchPositionAbsolute() {
        float f = this.e0;
        if (k()) {
            f = 1.0f - f;
        }
        float f2 = this.L;
        float f3 = this.K;
        return ad0.b(f2, f3, f, f3);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList, java.util.List<cm3>] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<cm3>] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.util.ArrayList, java.util.List<cm3>] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.ArrayList, java.util.List<cm3>] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList, java.util.List<cm3>] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList, java.util.List<cm3>] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList, java.util.List<cm3>] */
    private void setValuesInternal(@NonNull ArrayList<Float> arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.M.size() == arrayList.size() && this.M.equals(arrayList)) {
            return;
        }
        this.M = arrayList;
        this.U = true;
        this.O = 0;
        w();
        if (this.k.size() > this.M.size()) {
            List<cm3> listSubList = this.k.subList(this.M.size(), this.k.size());
            for (cm3 cm3Var : listSubList) {
                if (ViewCompat.isAttachedToWindow(this)) {
                    e(cm3Var);
                }
            }
            listSubList.clear();
        }
        while (this.k.size() < this.M.size()) {
            a aVar = this.j;
            TypedArray typedArrayD = ok3.d(BaseSlider.this.getContext(), aVar.a, b50.c0, aVar.b, R.style.Widget_MaterialComponents_Slider, new int[0]);
            Context context = BaseSlider.this.getContext();
            int resourceId = typedArrayD.getResourceId(8, R.style.Widget_MaterialComponents_Tooltip);
            cm3 cm3Var2 = new cm3(context, resourceId);
            TypedArray typedArrayD2 = ok3.d(cm3Var2.E, null, b50.l0, 0, resourceId, new int[0]);
            cm3Var2.N = cm3Var2.E.getResources().getDimensionPixelSize(R.dimen.mtrl_tooltip_arrowSize);
            g93 g93Var = cm3Var2.a.a;
            g93Var.getClass();
            g93.a aVar2 = new g93.a(g93Var);
            aVar2.k = cm3Var2.F();
            cm3Var2.setShapeAppearanceModel(new g93(aVar2));
            CharSequence text = typedArrayD2.getText(6);
            if (!TextUtils.equals(cm3Var2.D, text)) {
                cm3Var2.D = text;
                cm3Var2.G.d = true;
                cm3Var2.invalidateSelf();
            }
            vj3 vj3VarE = y02.e(cm3Var2.E, typedArrayD2);
            if (vj3VarE != null && typedArrayD2.hasValue(1)) {
                vj3VarE.j = y02.a(cm3Var2.E, typedArrayD2, 1);
            }
            cm3Var2.G.b(vj3VarE, cm3Var2.E);
            cm3Var2.r(ColorStateList.valueOf(typedArrayD2.getColor(7, ColorUtils.compositeColors(ColorUtils.setAlphaComponent(j02.b(cm3Var2.E, R.attr.colorOnBackground, cm3.class.getCanonicalName()), 153), ColorUtils.setAlphaComponent(j02.b(cm3Var2.E, android.R.attr.colorBackground, cm3.class.getCanonicalName()), 229)))));
            cm3Var2.z(ColorStateList.valueOf(j02.b(cm3Var2.E, R.attr.colorSurface, cm3.class.getCanonicalName())));
            cm3Var2.J = typedArrayD2.getDimensionPixelSize(2, 0);
            cm3Var2.K = typedArrayD2.getDimensionPixelSize(4, 0);
            cm3Var2.L = typedArrayD2.getDimensionPixelSize(5, 0);
            cm3Var2.M = typedArrayD2.getDimensionPixelSize(3, 0);
            typedArrayD2.recycle();
            typedArrayD.recycle();
            this.k.add(cm3Var2);
            if (ViewCompat.isAttachedToWindow(this)) {
                a(cm3Var2);
            }
        }
        int i = this.k.size() == 1 ? 0 : 1;
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((cm3) it.next()).A(i);
        }
        for (L l : this.l) {
            Iterator<Float> it2 = this.M.iterator();
            while (it2.hasNext()) {
                it2.next().floatValue();
                l.a();
            }
        }
        postInvalidate();
    }

    public final void a(cm3 cm3Var) {
        ViewGroup viewGroupC = kv3.c(this);
        cm3Var.getClass();
        if (viewGroupC == null) {
            return;
        }
        int[] iArr = new int[2];
        viewGroupC.getLocationOnScreen(iArr);
        cm3Var.O = iArr[0];
        viewGroupC.getWindowVisibleDisplayFrame(cm3Var.I);
        viewGroupC.addOnLayoutChangeListener(cm3Var.H);
    }

    public final float b() {
        float f = this.P;
        if (f == 0.0f) {
            f = 1.0f;
        }
        return (this.L - this.K) / f <= 20 ? f : Math.round(r1 / r2) * f;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<cm3>] */
    public final int c() {
        return this.C + (this.z == 1 ? ((cm3) this.k.get(0)).getIntrinsicHeight() : 0);
    }

    public final ValueAnimator d(boolean z) {
        float fFloatValue = z ? 0.0f : 1.0f;
        ValueAnimator valueAnimator = z ? this.p : this.o;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, z ? 1.0f : 0.0f);
        valueAnimatorOfFloat.setDuration(z ? 83L : 117L);
        valueAnimatorOfFloat.setInterpolator(z ? j8.e : j8.c);
        valueAnimatorOfFloat.addUpdateListener(new b());
        return valueAnimatorOfFloat;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(@NonNull MotionEvent motionEvent) {
        return this.g.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(@NonNull KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList, java.util.List<cm3>] */
    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.a.setColor(h(this.c0));
        this.b.setColor(h(this.b0));
        this.e.setColor(h(this.a0));
        this.f.setColor(h(this.W));
        for (cm3 cm3Var : this.k) {
            if (cm3Var.isStateful()) {
                cm3Var.setState(getDrawableState());
            }
        }
        if (this.d0.isStateful()) {
            this.d0.setState(getDrawableState());
        }
        this.d.setColor(h(this.V));
        this.d.setAlpha(63);
    }

    public final void e(cm3 cm3Var) {
        wu3 wu3VarD = kv3.d(this);
        if (wu3VarD != null) {
            wu3VarD.remove(cm3Var);
            ViewGroup viewGroupC = kv3.c(this);
            cm3Var.getClass();
            if (viewGroupC == null) {
                return;
            }
            viewGroupC.removeOnLayoutChangeListener(cm3Var.H);
        }
    }

    public final void f() {
        if (this.n) {
            this.n = false;
            ValueAnimator valueAnimatorD = d(false);
            this.p = valueAnimatorD;
            this.o = null;
            valueAnimatorD.addListener(new c());
            this.p.start();
        }
    }

    public final String g(float f) {
        dp1 dp1Var = this.I;
        if (dp1Var != null) {
            return dp1Var.a();
        }
        return String.format(((float) ((int) f)) == f ? "%.0f" : "%.2f", Float.valueOf(f));
    }

    @Override // android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    @VisibleForTesting
    public final int getAccessibilityFocusedVirtualViewId() {
        return this.g.getAccessibilityFocusedVirtualViewId();
    }

    public int getActiveThumbIndex() {
        return this.N;
    }

    public int getFocusedThumbIndex() {
        return this.O;
    }

    @Dimension
    public int getHaloRadius() {
        return this.E;
    }

    @NonNull
    public ColorStateList getHaloTintList() {
        return this.V;
    }

    public int getLabelBehavior() {
        return this.z;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.P;
    }

    public float getThumbElevation() {
        return this.d0.a.n;
    }

    @Dimension
    public int getThumbRadius() {
        return this.D;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.d0.a.d;
    }

    public float getThumbStrokeWidth() {
        return this.d0.a.k;
    }

    @NonNull
    public ColorStateList getThumbTintList() {
        return this.d0.a.c;
    }

    @NonNull
    public ColorStateList getTickActiveTintList() {
        return this.W;
    }

    @NonNull
    public ColorStateList getTickInactiveTintList() {
        return this.a0;
    }

    @NonNull
    public ColorStateList getTickTintList() {
        if (this.a0.equals(this.W)) {
            return this.W;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    @NonNull
    public ColorStateList getTrackActiveTintList() {
        return this.b0;
    }

    @Dimension
    public int getTrackHeight() {
        return this.A;
    }

    @NonNull
    public ColorStateList getTrackInactiveTintList() {
        return this.c0;
    }

    @Dimension
    public int getTrackSidePadding() {
        return this.B;
    }

    @NonNull
    public ColorStateList getTrackTintList() {
        if (this.c0.equals(this.b0)) {
            return this.b0;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    @Dimension
    public int getTrackWidth() {
        return this.S;
    }

    public float getValueFrom() {
        return this.K;
    }

    public float getValueTo() {
        return this.L;
    }

    @NonNull
    public List<Float> getValues() {
        return new ArrayList(this.M);
    }

    @ColorInt
    public final int h(@NonNull ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    public final boolean i() {
        ViewParent parent = getParent();
        while (true) {
            if (!(parent instanceof ViewGroup)) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = parent.getParent();
        }
    }

    public final boolean j(float f) {
        double dDoubleValue = new BigDecimal(Float.toString(f)).divide(new BigDecimal(Float.toString(this.P)), MathContext.DECIMAL64).doubleValue();
        double dRound = Math.round(dDoubleValue);
        Double.isNaN(dRound);
        return Math.abs(dRound - dDoubleValue) < 1.0E-4d;
    }

    public final boolean k() {
        return ViewCompat.getLayoutDirection(this) == 1;
    }

    public final void l() {
        if (this.P <= 0.0f) {
            return;
        }
        x();
        int iMin = Math.min((int) (((this.L - this.K) / this.P) + 1.0f), (this.S / (this.A * 2)) + 1);
        float[] fArr = this.Q;
        if (fArr == null || fArr.length != iMin * 2) {
            this.Q = new float[iMin * 2];
        }
        float f = this.S / (iMin - 1);
        for (int i = 0; i < iMin * 2; i += 2) {
            float[] fArr2 = this.Q;
            fArr2[i] = ((i / 2) * f) + this.B;
            fArr2[i + 1] = c();
        }
    }

    public final boolean m(int i) {
        int i2 = this.O;
        int iClamp = (int) MathUtils.clamp(((long) i2) + ((long) i), 0L, this.M.size() - 1);
        this.O = iClamp;
        if (iClamp == i2) {
            return false;
        }
        if (this.N != -1) {
            this.N = iClamp;
        }
        w();
        postInvalidate();
        return true;
    }

    public final boolean n(int i) {
        if (k()) {
            i = i == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i;
        }
        return m(i);
    }

    public final float o(float f) {
        float f2 = this.K;
        float f3 = (f - f2) / (this.L - f2);
        return k() ? 1.0f - f3 : f3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<cm3>] */
    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            a((cm3) it.next());
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<cm3>] */
    @Override // android.view.View
    public final void onDetachedFromWindow() {
        BaseSlider<S, L, T>.d dVar = this.i;
        if (dVar != null) {
            removeCallbacks(dVar);
        }
        this.n = false;
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            e((cm3) it.next());
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Type inference failed for: r2v16, types: [java.util.ArrayList, java.util.List<cm3>] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.ArrayList, java.util.List<cm3>] */
    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        if (this.U) {
            x();
            l();
        }
        super.onDraw(canvas);
        int iC = c();
        int i = this.S;
        float[] activeRange = getActiveRange();
        int i2 = this.B;
        float f = i;
        float f2 = (activeRange[1] * f) + i2;
        float f3 = i2 + i;
        if (f2 < f3) {
            float f4 = iC;
            canvas.drawLine(f2, f4, f3, f4, this.a);
        }
        float f5 = this.B;
        float f6 = (activeRange[0] * f) + f5;
        if (f6 > f5) {
            float f7 = iC;
            canvas.drawLine(f5, f7, f6, f7, this.a);
        }
        if (((Float) Collections.max(getValues())).floatValue() > this.K) {
            int i3 = this.S;
            float[] activeRange2 = getActiveRange();
            float f8 = this.B;
            float f9 = i3;
            float f10 = iC;
            canvas.drawLine((activeRange2[0] * f9) + f8, f10, (activeRange2[1] * f9) + f8, f10, this.b);
        }
        if (this.R && this.P > 0.0f) {
            float[] activeRange3 = getActiveRange();
            int iRound = Math.round(activeRange3[0] * ((this.Q.length / 2) - 1));
            int iRound2 = Math.round(activeRange3[1] * ((this.Q.length / 2) - 1));
            int i4 = iRound * 2;
            canvas.drawPoints(this.Q, 0, i4, this.e);
            int i5 = iRound2 * 2;
            canvas.drawPoints(this.Q, i4, i5 - i4, this.f);
            float[] fArr = this.Q;
            canvas.drawPoints(fArr, i5, fArr.length - i5, this.e);
        }
        if ((this.J || isFocused()) && isEnabled()) {
            int i6 = this.S;
            if (s()) {
                int iO = (int) ((o(this.M.get(this.O).floatValue()) * i6) + this.B);
                if (Build.VERSION.SDK_INT < 28) {
                    int i7 = this.E;
                    canvas.clipRect(iO - i7, iC - i7, iO + i7, i7 + iC, Region.Op.UNION);
                }
                canvas.drawCircle(iO, iC, this.E, this.d);
            }
            if (this.N != -1 && this.z != 2) {
                if (!this.n) {
                    this.n = true;
                    ValueAnimator valueAnimatorD = d(true);
                    this.o = valueAnimatorD;
                    this.p = null;
                    valueAnimatorD.start();
                }
                Iterator it = this.k.iterator();
                for (int i8 = 0; i8 < this.M.size() && it.hasNext(); i8++) {
                    if (i8 != this.O) {
                        r((cm3) it.next(), this.M.get(i8).floatValue());
                    }
                }
                if (!it.hasNext()) {
                    throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.k.size()), Integer.valueOf(this.M.size())));
                }
                r((cm3) it.next(), this.M.get(this.O).floatValue());
            }
        }
        int i9 = this.S;
        if (!isEnabled()) {
            Iterator<Float> it2 = this.M.iterator();
            while (it2.hasNext()) {
                canvas.drawCircle((o(it2.next().floatValue()) * i9) + this.B, iC, this.D, this.c);
            }
        }
        for (Float f11 : this.M) {
            canvas.save();
            int iO2 = this.B + ((int) (o(f11.floatValue()) * i9));
            int i10 = this.D;
            canvas.translate(iO2 - i10, iC - i10);
            this.d0.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, @Nullable Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!z) {
            this.N = -1;
            f();
            this.g.clearKeyboardFocusForVirtualView(this.O);
            return;
        }
        if (i == 1) {
            m(Integer.MAX_VALUE);
        } else if (i == 2) {
            m(Integer.MIN_VALUE);
        } else if (i == 17) {
            n(Integer.MAX_VALUE);
        } else if (i == 66) {
            n(Integer.MIN_VALUE);
        }
        this.g.requestKeyboardFocusForVirtualView(this.O);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onKeyDown(int r12, @androidx.annotation.NonNull android.view.KeyEvent r13) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.slider.BaseSlider.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, @NonNull KeyEvent keyEvent) {
        this.T = false;
        return super.onKeyUp(i, keyEvent);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<cm3>] */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.y + (this.z == 1 ? ((cm3) this.k.get(0)).getIntrinsicHeight() : 0), 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.K = sliderState.a;
        this.L = sliderState.b;
        setValuesInternal(sliderState.c);
        this.P = sliderState.d;
        if (sliderState.e) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.a = this.K;
        sliderState.b = this.L;
        sliderState.c = new ArrayList<>(this.M);
        sliderState.d = this.P;
        sliderState.e = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        this.S = Math.max(i - (this.B * 2), 0);
        l();
        w();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        float x = motionEvent.getX();
        float f = (x - this.B) / this.S;
        this.e0 = f;
        float fMax = Math.max(0.0f, f);
        this.e0 = fMax;
        this.e0 = Math.min(1.0f, fMax);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.G = x;
            if (!i()) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (q()) {
                    requestFocus();
                    this.J = true;
                    u();
                    w();
                    invalidate();
                    p();
                }
            }
        } else if (actionMasked == 1) {
            this.J = false;
            MotionEvent motionEvent2 = this.H;
            if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.H.getX() - motionEvent.getX()) <= this.q && Math.abs(this.H.getY() - motionEvent.getY()) <= this.q && q()) {
                p();
            }
            if (this.N != -1) {
                u();
                this.N = -1;
                Iterator it = this.m.iterator();
                while (it.hasNext()) {
                    ((pj) it.next()).a();
                }
            }
            f();
            invalidate();
        } else if (actionMasked == 2) {
            if (!this.J) {
                if (i() && Math.abs(x - this.G) < this.q) {
                    return false;
                }
                getParent().requestDisallowInterceptTouchEvent(true);
                p();
            }
            if (q()) {
                this.J = true;
                u();
                w();
                invalidate();
            }
        }
        setPressed(this.J);
        this.H = MotionEvent.obtain(motionEvent);
        return true;
    }

    public final void p() {
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((pj) it.next()).b();
        }
    }

    public boolean q() {
        if (this.N != -1) {
            return true;
        }
        float valueOfTouchPositionAbsolute = getValueOfTouchPositionAbsolute();
        float fO = (o(valueOfTouchPositionAbsolute) * this.S) + this.B;
        this.N = 0;
        float fAbs = Math.abs(this.M.get(0).floatValue() - valueOfTouchPositionAbsolute);
        for (int i = 1; i < this.M.size(); i++) {
            float fAbs2 = Math.abs(this.M.get(i).floatValue() - valueOfTouchPositionAbsolute);
            float fO2 = (o(this.M.get(i).floatValue()) * this.S) + this.B;
            if (Float.compare(fAbs2, fAbs) > 1) {
                break;
            }
            boolean z = !k() ? fO2 - fO >= 0.0f : fO2 - fO <= 0.0f;
            if (Float.compare(fAbs2, fAbs) < 0) {
                this.N = i;
            } else {
                if (Float.compare(fAbs2, fAbs) != 0) {
                    continue;
                } else {
                    if (Math.abs(fO2 - fO) < this.q) {
                        this.N = -1;
                        return false;
                    }
                    if (z) {
                        this.N = i;
                    }
                }
            }
            fAbs = fAbs2;
        }
        return this.N != -1;
    }

    public final void r(cm3 cm3Var, float f) {
        String strG = g(f);
        if (!TextUtils.equals(cm3Var.D, strG)) {
            cm3Var.D = strG;
            cm3Var.G.d = true;
            cm3Var.invalidateSelf();
        }
        int iO = (this.B + ((int) (o(f) * this.S))) - (cm3Var.getIntrinsicWidth() / 2);
        int iC = c() - (this.F + this.D);
        cm3Var.setBounds(iO, iC - cm3Var.getIntrinsicHeight(), cm3Var.getIntrinsicWidth() + iO, iC);
        Rect rect = new Rect(cm3Var.getBounds());
        lj0.c(kv3.c(this), this, rect);
        cm3Var.setBounds(rect);
        kv3.d(this).add(cm3Var);
    }

    public final boolean s() {
        return Build.VERSION.SDK_INT < 21 || !(getBackground() instanceof RippleDrawable);
    }

    public void setActiveThumbIndex(int i) {
        this.N = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i) {
        if (i < 0 || i >= this.M.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.O = i;
        this.g.requestKeyboardFocusForVirtualView(i);
        postInvalidate();
    }

    public void setHaloRadius(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) @Dimension int i) {
        if (i == this.E) {
            return;
        }
        this.E = i;
        Drawable background = getBackground();
        if (s() || !(background instanceof RippleDrawable)) {
            postInvalidate();
        } else {
            vn0.a((RippleDrawable) background, this.E);
        }
    }

    public void setHaloRadiusResource(@DimenRes int i) {
        setHaloRadius(getResources().getDimensionPixelSize(i));
    }

    public void setHaloTintList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.equals(this.V)) {
            return;
        }
        this.V = colorStateList;
        Drawable background = getBackground();
        if (!s() && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        this.d.setColor(h(colorStateList));
        this.d.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i) {
        if (this.z != i) {
            this.z = i;
            requestLayout();
        }
    }

    public void setLabelFormatter(@Nullable dp1 dp1Var) {
        this.I = dp1Var;
    }

    public void setSeparationUnit(int i) {
        this.f0 = i;
        this.U = true;
        postInvalidate();
    }

    public void setStepSize(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(f), Float.valueOf(this.K), Float.valueOf(this.L)));
        }
        if (this.P != f) {
            this.P = f;
            this.U = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f) {
        this.d0.q(f);
    }

    public void setThumbElevationResource(@DimenRes int i) {
        setThumbElevation(getResources().getDimension(i));
    }

    public void setThumbRadius(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) @Dimension int i) {
        if (i == this.D) {
            return;
        }
        this.D = i;
        this.B = this.r + Math.max(i - this.s, 0);
        if (ViewCompat.isLaidOut(this)) {
            this.S = Math.max(getWidth() - (this.B * 2), 0);
            l();
        }
        z02 z02Var = this.d0;
        g93.a aVar = new g93.a();
        float f = this.D;
        oa0 oa0VarD = y53.d(0);
        aVar.a = oa0VarD;
        g93.a.b(oa0VarD);
        aVar.b = oa0VarD;
        g93.a.b(oa0VarD);
        aVar.c = oa0VarD;
        g93.a.b(oa0VarD);
        aVar.d = oa0VarD;
        g93.a.b(oa0VarD);
        aVar.c(f);
        z02Var.setShapeAppearanceModel(new g93(aVar));
        z02 z02Var2 = this.d0;
        int i2 = this.D * 2;
        z02Var2.setBounds(0, 0, i2, i2);
        postInvalidate();
    }

    public void setThumbRadiusResource(@DimenRes int i) {
        setThumbRadius(getResources().getDimensionPixelSize(i));
    }

    public void setThumbStrokeColor(@Nullable ColorStateList colorStateList) {
        this.d0.z(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(@ColorRes int i) {
        if (i != 0) {
            setThumbStrokeColor(AppCompatResources.getColorStateList(getContext(), i));
        }
    }

    public void setThumbStrokeWidth(float f) {
        this.d0.A(f);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(@DimenRes int i) {
        if (i != 0) {
            setThumbStrokeWidth(getResources().getDimension(i));
        }
    }

    public void setThumbTintList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.equals(this.d0.a.c)) {
            return;
        }
        this.d0.r(colorStateList);
        invalidate();
    }

    public void setTickActiveTintList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.equals(this.W)) {
            return;
        }
        this.W = colorStateList;
        this.f.setColor(h(colorStateList));
        invalidate();
    }

    public void setTickInactiveTintList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.equals(this.a0)) {
            return;
        }
        this.a0 = colorStateList;
        this.e.setColor(h(colorStateList));
        invalidate();
    }

    public void setTickTintList(@NonNull ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z) {
        if (this.R != z) {
            this.R = z;
            postInvalidate();
        }
    }

    public void setTrackActiveTintList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.equals(this.b0)) {
            return;
        }
        this.b0 = colorStateList;
        this.b.setColor(h(colorStateList));
        invalidate();
    }

    public void setTrackHeight(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) @Dimension int i) {
        if (this.A != i) {
            this.A = i;
            this.a.setStrokeWidth(i);
            this.b.setStrokeWidth(this.A);
            this.e.setStrokeWidth(this.A / 2.0f);
            this.f.setStrokeWidth(this.A / 2.0f);
            postInvalidate();
        }
    }

    public void setTrackInactiveTintList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.equals(this.c0)) {
            return;
        }
        this.c0 = colorStateList;
        this.a.setColor(h(colorStateList));
        invalidate();
    }

    public void setTrackTintList(@NonNull ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f) {
        this.K = f;
        this.U = true;
        postInvalidate();
    }

    public void setValueTo(float f) {
        this.L = f;
        this.U = true;
        postInvalidate();
    }

    public void setValues(@NonNull Float... fArr) {
        ArrayList<Float> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, fArr);
        setValuesInternal(arrayList);
    }

    public final boolean t(int i, float f) {
        this.O = i;
        if (Math.abs(f - this.M.get(i).floatValue()) < 1.0E-4d) {
            return false;
        }
        float minSeparation = getMinSeparation();
        if (this.f0 == 0) {
            if (minSeparation == 0.0f) {
                minSeparation = 0.0f;
            } else {
                float f2 = this.K;
                minSeparation = ad0.b(f2, this.L, (minSeparation - this.B) / this.S, f2);
            }
        }
        if (k()) {
            minSeparation = -minSeparation;
        }
        int i2 = i + 1;
        int i3 = i - 1;
        this.M.set(i, Float.valueOf(MathUtils.clamp(f, i3 < 0 ? this.K : minSeparation + this.M.get(i3).floatValue(), i2 >= this.M.size() ? this.L : this.M.get(i2).floatValue() - minSeparation)));
        for (L l : this.l) {
            this.M.get(i).floatValue();
            l.a();
        }
        AccessibilityManager accessibilityManager = this.h;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return true;
        }
        BaseSlider<S, L, T>.d dVar = this.i;
        if (dVar == null) {
            this.i = new d();
        } else {
            removeCallbacks(dVar);
        }
        BaseSlider<S, L, T>.d dVar2 = this.i;
        dVar2.a = i;
        postDelayed(dVar2, 200L);
        return true;
    }

    public final boolean u() {
        return t(this.N, getValueOfTouchPosition());
    }

    public final void v(int i, Rect rect) {
        int iO = this.B + ((int) (o(getValues().get(i).floatValue()) * this.S));
        int iC = c();
        int i2 = this.D;
        rect.set(iO - i2, iC - i2, iO + i2, iC + i2);
    }

    public final void w() {
        if (s() || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iO = (int) ((o(this.M.get(this.O).floatValue()) * this.S) + this.B);
            int iC = c();
            int i = this.E;
            DrawableCompat.setHotspotBounds(background, iO - i, iC - i, iO + i, iC + i);
        }
    }

    public final void x() {
        if (this.U) {
            float f = this.K;
            float f2 = this.L;
            if (f >= f2) {
                throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.valueOf(this.K), Float.valueOf(this.L)));
            }
            if (f2 <= f) {
                throw new IllegalStateException(String.format("valueTo(%s) must be greater than valueFrom(%s)", Float.valueOf(this.L), Float.valueOf(this.K)));
            }
            if (this.P > 0.0f && !j(f2 - f)) {
                throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(this.P), Float.valueOf(this.K), Float.valueOf(this.L)));
            }
            for (Float f3 : this.M) {
                if (f3.floatValue() < this.K || f3.floatValue() > this.L) {
                    throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", f3, Float.valueOf(this.K), Float.valueOf(this.L)));
                }
                if (this.P > 0.0f && !j(f3.floatValue() - this.K)) {
                    throw new IllegalStateException(String.format("Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)", f3, Float.valueOf(this.K), Float.valueOf(this.P), Float.valueOf(this.P)));
                }
            }
            float minSeparation = getMinSeparation();
            if (minSeparation < 0.0f) {
                throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal to 0", Float.valueOf(minSeparation)));
            }
            float f4 = this.P;
            if (f4 > 0.0f && minSeparation > 0.0f) {
                if (this.f0 != 1) {
                    throw new IllegalStateException(String.format("minSeparation(%s) cannot be set as a dimension when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.P)));
                }
                if (minSeparation < f4 || !j(minSeparation)) {
                    throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.P), Float.valueOf(this.P)));
                }
            }
            float f5 = this.P;
            if (f5 != 0.0f) {
                if (((int) f5) != f5) {
                    String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "stepSize", Float.valueOf(f5));
                }
                float f6 = this.K;
                if (((int) f6) != f6) {
                    String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueFrom", Float.valueOf(f6));
                }
                float f7 = this.L;
                if (((int) f7) != f7) {
                    String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueTo", Float.valueOf(f7));
                }
            }
            this.U = false;
        }
    }

    public BaseSlider(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(e12.a(context, attributeSet, i, R.style.Widget_MaterialComponents_Slider), attributeSet, i);
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = false;
        this.J = false;
        this.M = new ArrayList<>();
        this.N = -1;
        this.O = -1;
        this.P = 0.0f;
        this.R = true;
        this.T = false;
        z02 z02Var = new z02();
        this.d0 = z02Var;
        this.f0 = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.a = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        Paint paint3 = new Paint(1);
        this.c = paint3;
        paint3.setStyle(Paint.Style.FILL);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.d = paint4;
        paint4.setStyle(Paint.Style.FILL);
        Paint paint5 = new Paint();
        this.e = paint5;
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setStrokeCap(Paint.Cap.ROUND);
        Paint paint6 = new Paint();
        this.f = paint6;
        paint6.setStyle(Paint.Style.STROKE);
        paint6.setStrokeCap(Paint.Cap.ROUND);
        Resources resources = context2.getResources();
        this.y = resources.getDimensionPixelSize(R.dimen.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_slider_track_side_padding);
        this.r = dimensionPixelOffset;
        this.B = dimensionPixelOffset;
        this.s = resources.getDimensionPixelSize(R.dimen.mtrl_slider_thumb_radius);
        this.C = resources.getDimensionPixelOffset(R.dimen.mtrl_slider_track_top);
        this.F = resources.getDimensionPixelSize(R.dimen.mtrl_slider_label_padding);
        this.j = new a(attributeSet, i);
        TypedArray typedArrayD = ok3.d(context2, attributeSet, b50.c0, i, R.style.Widget_MaterialComponents_Slider, new int[0]);
        this.K = typedArrayD.getFloat(3, 0.0f);
        this.L = typedArrayD.getFloat(4, 1.0f);
        setValues(Float.valueOf(this.K));
        this.P = typedArrayD.getFloat(2, 0.0f);
        boolean zHasValue = typedArrayD.hasValue(18);
        int i2 = zHasValue ? 18 : 20;
        int i3 = zHasValue ? 18 : 19;
        ColorStateList colorStateListA = y02.a(context2, typedArrayD, i2);
        setTrackInactiveTintList(colorStateListA == null ? AppCompatResources.getColorStateList(context2, R.color.material_slider_inactive_track_color) : colorStateListA);
        ColorStateList colorStateListA2 = y02.a(context2, typedArrayD, i3);
        setTrackActiveTintList(colorStateListA2 == null ? AppCompatResources.getColorStateList(context2, R.color.material_slider_active_track_color) : colorStateListA2);
        z02Var.r(y02.a(context2, typedArrayD, 9));
        if (typedArrayD.hasValue(12)) {
            setThumbStrokeColor(y02.a(context2, typedArrayD, 12));
        }
        setThumbStrokeWidth(typedArrayD.getDimension(13, 0.0f));
        ColorStateList colorStateListA3 = y02.a(context2, typedArrayD, 5);
        setHaloTintList(colorStateListA3 == null ? AppCompatResources.getColorStateList(context2, R.color.material_slider_halo_color) : colorStateListA3);
        this.R = typedArrayD.getBoolean(17, true);
        boolean zHasValue2 = typedArrayD.hasValue(14);
        int i4 = zHasValue2 ? 14 : 16;
        int i5 = zHasValue2 ? 14 : 15;
        ColorStateList colorStateListA4 = y02.a(context2, typedArrayD, i4);
        setTickInactiveTintList(colorStateListA4 == null ? AppCompatResources.getColorStateList(context2, R.color.material_slider_inactive_tick_marks_color) : colorStateListA4);
        ColorStateList colorStateListA5 = y02.a(context2, typedArrayD, i5);
        setTickActiveTintList(colorStateListA5 == null ? AppCompatResources.getColorStateList(context2, R.color.material_slider_active_tick_marks_color) : colorStateListA5);
        setThumbRadius(typedArrayD.getDimensionPixelSize(11, 0));
        setHaloRadius(typedArrayD.getDimensionPixelSize(6, 0));
        setThumbElevation(typedArrayD.getDimension(10, 0.0f));
        setTrackHeight(typedArrayD.getDimensionPixelSize(21, 0));
        this.z = typedArrayD.getInt(7, 0);
        if (!typedArrayD.getBoolean(0, true)) {
            setEnabled(false);
        }
        typedArrayD.recycle();
        setFocusable(true);
        setClickable(true);
        z02Var.w();
        this.q = ViewConfiguration.get(context2).getScaledTouchSlop();
        e eVar = new e(this);
        this.g = eVar;
        ViewCompat.setAccessibilityDelegate(this, eVar);
        this.h = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    public void setValues(@NonNull List<Float> list) {
        setValuesInternal(new ArrayList<>(list));
    }
}
