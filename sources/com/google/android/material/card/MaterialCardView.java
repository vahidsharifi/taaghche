package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.b50;
import defpackage.e12;
import defpackage.ea3;
import defpackage.et;
import defpackage.g93;
import defpackage.ok3;
import defpackage.r02;
import defpackage.y02;
import defpackage.y53;
import defpackage.z02;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialCardView extends CardView implements Checkable, ea3 {
    public static final int[] f = {R.attr.state_checkable};
    public static final int[] g = {R.attr.state_checked};
    public static final int[] h = {ir.mservices.mybook.R.attr.state_dragged};

    @NonNull
    public final r02 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public a e;

    public interface a {
        void a();
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, ir.mservices.mybook.R.attr.materialCardViewStyle);
    }

    @NonNull
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.a.c.getBounds());
        return rectF;
    }

    public final void b() {
        r02 r02Var;
        Drawable drawable;
        if (Build.VERSION.SDK_INT <= 26 || (drawable = (r02Var = this.a).n) == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        int i = bounds.bottom;
        r02Var.n.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
        r02Var.n.setBounds(bounds.left, bounds.top, bounds.right, i);
    }

    public final boolean f() {
        r02 r02Var = this.a;
        return r02Var != null && r02Var.s;
    }

    public final void g(int i, int i2, int i3, int i4) {
        super.setContentPadding(i, i2, i3, i4);
    }

    @Override // androidx.cardview.widget.CardView
    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return this.a.c.a.c;
    }

    @NonNull
    public ColorStateList getCardForegroundColor() {
        return this.a.d.a.c;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    @Nullable
    public Drawable getCheckedIcon() {
        return this.a.i;
    }

    @Dimension
    public int getCheckedIconMargin() {
        return this.a.e;
    }

    @Dimension
    public int getCheckedIconSize() {
        return this.a.f;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        return this.a.k;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.a.b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.a.b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.a.b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.a.b.top;
    }

    @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d)
    public float getProgress() {
        return this.a.c.a.j;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.a.c.m();
    }

    public ColorStateList getRippleColor() {
        return this.a.j;
    }

    @NonNull
    public g93 getShapeAppearanceModel() {
        return this.a.l;
    }

    @ColorInt
    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.a.m;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    @Nullable
    public ColorStateList getStrokeColorStateList() {
        return this.a.m;
    }

    @Dimension
    public int getStrokeWidth() {
        return this.a.g;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        y53.o(this, this.a.c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 3);
        if (f()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, g);
        }
        if (this.d) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, h);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(f());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        super.onMeasure(i, i2);
        r02 r02Var = this.a;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (r02Var.o != null) {
            int i5 = r02Var.e;
            int i6 = r02Var.f;
            int iCeil = (measuredWidth - i5) - i6;
            int iCeil2 = (measuredHeight - i5) - i6;
            if ((Build.VERSION.SDK_INT < 21) || r02Var.a.getUseCompatPadding()) {
                iCeil2 -= (int) Math.ceil(r02Var.c() * 2.0f);
                iCeil -= (int) Math.ceil((r02Var.a.getMaxCardElevation() + (r02Var.j() ? r02Var.a() : 0.0f)) * 2.0f);
            }
            int i7 = iCeil2;
            int i8 = r02Var.e;
            if (ViewCompat.getLayoutDirection(r02Var.a) == 1) {
                i4 = iCeil;
                i3 = i8;
            } else {
                i3 = iCeil;
                i4 = i8;
            }
            r02Var.o.setLayerInset(2, i3, r02Var.e, i4, i7);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.b) {
            r02 r02Var = this.a;
            if (!r02Var.r) {
                r02Var.r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@ColorInt int i) {
        this.a.f(ColorStateList.valueOf(i));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f2) {
        super.setCardElevation(f2);
        r02 r02Var = this.a;
        r02Var.c.q(r02Var.a.getCardElevation());
    }

    public void setCardForegroundColor(@Nullable ColorStateList colorStateList) {
        z02 z02Var = this.a.d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        z02Var.r(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.a.s = z;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.c != z) {
            toggle();
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        this.a.g(drawable);
    }

    public void setCheckedIconMargin(@Dimension int i) {
        this.a.e = i;
    }

    public void setCheckedIconMarginResource(@DimenRes int i) {
        if (i != -1) {
            this.a.e = getResources().getDimensionPixelSize(i);
        }
    }

    public void setCheckedIconResource(@DrawableRes int i) {
        this.a.g(AppCompatResources.getDrawable(getContext(), i));
    }

    public void setCheckedIconSize(@Dimension int i) {
        this.a.f = i;
    }

    public void setCheckedIconSizeResource(@DimenRes int i) {
        if (i != 0) {
            this.a.f = getResources().getDimensionPixelSize(i);
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        r02 r02Var = this.a;
        r02Var.k = colorStateList;
        Drawable drawable = r02Var.i;
        if (drawable != null) {
            DrawableCompat.setTintList(drawable, colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        r02 r02Var = this.a;
        if (r02Var != null) {
            r02Var.k();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public final void setContentPadding(int i, int i2, int i3, int i4) {
        r02 r02Var = this.a;
        r02Var.b.set(i, i2, i3, i4);
        r02Var.l();
    }

    public void setDragged(boolean z) {
        if (this.d != z) {
            this.d = z;
            refreshDrawableState();
            b();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f2) {
        super.setMaxCardElevation(f2);
        this.a.m();
    }

    public void setOnCheckedChangeListener(@Nullable a aVar) {
        this.e = aVar;
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        this.a.m();
        this.a.l();
    }

    public void setProgress(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f2) {
        r02 r02Var = this.a;
        r02Var.c.s(f2);
        z02 z02Var = r02Var.d;
        if (z02Var != null) {
            z02Var.s(f2);
        }
        z02 z02Var2 = r02Var.q;
        if (z02Var2 != null) {
            z02Var2.s(f2);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f2) {
        super.setRadius(f2);
        r02 r02Var = this.a;
        r02Var.h(r02Var.l.g(f2));
        r02Var.h.invalidateSelf();
        if (r02Var.j() || r02Var.i()) {
            r02Var.l();
        }
        if (r02Var.j()) {
            r02Var.m();
        }
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        r02 r02Var = this.a;
        r02Var.j = colorStateList;
        r02Var.n();
    }

    public void setRippleColorResource(@ColorRes int i) {
        r02 r02Var = this.a;
        r02Var.j = AppCompatResources.getColorStateList(getContext(), i);
        r02Var.n();
    }

    @Override // defpackage.ea3
    public void setShapeAppearanceModel(@NonNull g93 g93Var) {
        if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(g93Var.f(getBoundsAsRectF()));
        }
        this.a.h(g93Var);
    }

    public void setStrokeColor(@ColorInt int i) {
        setStrokeColor(ColorStateList.valueOf(i));
    }

    public void setStrokeWidth(@Dimension int i) {
        r02 r02Var = this.a;
        if (i != r02Var.g) {
            r02Var.g = i;
            r02Var.o();
        }
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        this.a.m();
        this.a.l();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        if (f() && isEnabled()) {
            this.c = !this.c;
            refreshDrawableState();
            b();
            r02 r02Var = this.a;
            boolean z = this.c;
            Drawable drawable = r02Var.i;
            if (drawable != null) {
                drawable.setAlpha(z ? 255 : 0);
            }
            a aVar = this.e;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    public MaterialCardView(Context context, AttributeSet attributeSet, int i) {
        super(e12.a(context, attributeSet, i, 2132017969), attributeSet, i);
        this.c = false;
        this.d = false;
        this.b = true;
        TypedArray typedArrayD = ok3.d(getContext(), attributeSet, b50.K, i, 2132017969, new int[0]);
        r02 r02Var = new r02(this, attributeSet, i);
        this.a = r02Var;
        r02Var.f(super.getCardBackgroundColor());
        r02Var.b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        r02Var.l();
        ColorStateList colorStateListA = y02.a(r02Var.a.getContext(), typedArrayD, 10);
        r02Var.m = colorStateListA;
        if (colorStateListA == null) {
            r02Var.m = ColorStateList.valueOf(-1);
        }
        r02Var.g = typedArrayD.getDimensionPixelSize(11, 0);
        boolean z = typedArrayD.getBoolean(0, false);
        r02Var.s = z;
        r02Var.a.setLongClickable(z);
        r02Var.k = y02.a(r02Var.a.getContext(), typedArrayD, 5);
        r02Var.g(y02.d(r02Var.a.getContext(), typedArrayD, 2));
        r02Var.f = typedArrayD.getDimensionPixelSize(4, 0);
        r02Var.e = typedArrayD.getDimensionPixelSize(3, 0);
        ColorStateList colorStateListA2 = y02.a(r02Var.a.getContext(), typedArrayD, 6);
        r02Var.j = colorStateListA2;
        if (colorStateListA2 == null) {
            r02Var.j = ColorStateList.valueOf(et.f(r02Var.a, ir.mservices.mybook.R.attr.colorControlHighlight));
        }
        ColorStateList colorStateListA3 = y02.a(r02Var.a.getContext(), typedArrayD, 1);
        r02Var.d.r(colorStateListA3 == null ? ColorStateList.valueOf(0) : colorStateListA3);
        r02Var.n();
        r02Var.c.q(r02Var.a.getCardElevation());
        r02Var.o();
        r02Var.a.setBackgroundInternal(r02Var.e(r02Var.c));
        Drawable drawableD = r02Var.a.isClickable() ? r02Var.d() : r02Var.d;
        r02Var.h = drawableD;
        r02Var.a.setForeground(r02Var.e(drawableD));
        typedArrayD.recycle();
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        this.a.f(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        r02 r02Var = this.a;
        if (r02Var.m != colorStateList) {
            r02Var.m = colorStateList;
            r02Var.o();
        }
        invalidate();
    }
}
