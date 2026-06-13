package com.google.android.material.chip;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.AnimatorRes;
import androidx.annotation.BoolRes;
import androidx.annotation.CallSuper;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.text.BidiFormatter;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import butterknife.internal.ButterKnifeProcessor;
import com.google.android.material.chip.a;
import defpackage.az2;
import defpackage.b50;
import defpackage.e12;
import defpackage.e42;
import defpackage.ea3;
import defpackage.g93;
import defpackage.j20;
import defpackage.kv3;
import defpackage.ok3;
import defpackage.vj3;
import defpackage.xj3;
import defpackage.y02;
import defpackage.y53;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Chip extends AppCompatCheckBox implements a.InterfaceC0078a, ea3 {
    public static final Rect r = new Rect();
    public static final int[] s = {R.attr.state_selected};
    public static final int[] y = {R.attr.state_checkable};

    @Nullable
    public com.google.android.material.chip.a a;

    @Nullable
    public InsetDrawable b;

    @Nullable
    public RippleDrawable c;

    @Nullable
    public View.OnClickListener d;

    @Nullable
    public CompoundButton.OnCheckedChangeListener e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;

    @Dimension(unit = 1)
    public int l;

    @NonNull
    public final b m;
    public boolean n;
    public final Rect o;
    public final RectF p;
    public final a q;

    public class a extends xj3 {
        public a() {
        }

        @Override // defpackage.xj3
        public final void a(int i) {
        }

        @Override // defpackage.xj3
        public final void b(@NonNull Typeface typeface, boolean z) {
            Chip chip = Chip.this;
            com.google.android.material.chip.a aVar = chip.a;
            chip.setText(aVar.J0 ? aVar.K : chip.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    public class b extends ExploreByTouchHelper {
        public b(Chip chip) {
            super(chip);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final int getVirtualViewAt(float f, float f2) {
            Chip chip = Chip.this;
            Rect rect = Chip.r;
            return (chip.e() && Chip.this.getCloseIconTouchBounds().contains(f, f2)) ? 1 : 0;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void getVisibleVirtualViews(@NonNull List<Integer> list) {
            boolean z = false;
            list.add(0);
            Chip chip = Chip.this;
            Rect rect = Chip.r;
            if (chip.e()) {
                Chip chip2 = Chip.this;
                com.google.android.material.chip.a aVar = chip2.a;
                if (aVar != null && aVar.Q) {
                    z = true;
                }
                if (!z || chip2.d == null) {
                    return;
                }
                list.add(1);
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            if (i == 0) {
                return Chip.this.performClick();
            }
            if (i == 1) {
                return Chip.this.g();
            }
            return false;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateNodeForHost(@NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.setCheckable(Chip.this.f());
            accessibilityNodeInfoCompat.setClickable(Chip.this.isClickable());
            accessibilityNodeInfoCompat.setClassName(Chip.this.getAccessibilityClassName());
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                accessibilityNodeInfoCompat.setText(text);
            } else {
                accessibilityNodeInfoCompat.setContentDescription(text);
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateNodeForVirtualView(int i, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (i != 1) {
                accessibilityNodeInfoCompat.setContentDescription("");
                accessibilityNodeInfoCompat.setBoundsInParent(Chip.r);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                accessibilityNodeInfoCompat.setContentDescription(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                Context context = Chip.this.getContext();
                Object[] objArr = new Object[1];
                objArr[0] = TextUtils.isEmpty(text) ? "" : text;
                accessibilityNodeInfoCompat.setContentDescription(context.getString(ir.mservices.mybook.R.string.mtrl_chip_close_icon_content_description, objArr).trim());
            }
            accessibilityNodeInfoCompat.setBoundsInParent(Chip.this.getCloseIconTouchBoundsInt());
            accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
            accessibilityNodeInfoCompat.setEnabled(Chip.this.isEnabled());
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onVirtualViewKeyboardFocusChanged(int i, boolean z) {
            if (i == 1) {
                Chip chip = Chip.this;
                chip.i = z;
                chip.refreshDrawableState();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, ir.mservices.mybook.R.attr.chipStyle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public RectF getCloseIconTouchBounds() {
        this.p.setEmpty();
        if (e() && this.d != null) {
            com.google.android.material.chip.a aVar = this.a;
            aVar.I(aVar.getBounds(), this.p);
        }
        return this.p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.o.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.o;
    }

    @Nullable
    private vj3 getTextAppearance() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.q0.f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.h != z) {
            this.h = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.g != z) {
            this.g = z;
            refreshDrawableState();
        }
    }

    @Override // com.google.android.material.chip.a.InterfaceC0078a
    public final void a() {
        d(this.l);
        requestLayout();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public final boolean d(@Dimension int i) {
        this.l = i;
        if (!this.j) {
            if (this.b != null) {
                h();
            } else {
                j();
            }
            return false;
        }
        int iMax = Math.max(0, i - ((int) this.a.F));
        int iMax2 = Math.max(0, i - this.a.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.b != null) {
                h();
            } else {
                j();
            }
            return false;
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.b != null) {
            Rect rect = new Rect();
            this.b.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                j();
                return true;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        this.b = new InsetDrawable((Drawable) this.a, i2, i3, i2, i3);
        j();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchHoverEvent(@androidx.annotation.NonNull android.view.MotionEvent r8) {
        /*
            r7 = this;
            boolean r0 = r7.n
            if (r0 != 0) goto L9
            boolean r8 = super.dispatchHoverEvent(r8)
            return r8
        L9:
            java.lang.Class<androidx.customview.widget.ExploreByTouchHelper> r0 = androidx.customview.widget.ExploreByTouchHelper.class
            int r1 = r8.getAction()
            r2 = 10
            r3 = 1
            r4 = 0
            if (r1 != r2) goto L4c
            java.lang.String r1 = "mHoveredVirtualViewId"
            java.lang.reflect.Field r1 = r0.getDeclaredField(r1)     // Catch: java.lang.Throwable -> L4c
            r1.setAccessible(r3)     // Catch: java.lang.Throwable -> L4c
            com.google.android.material.chip.Chip$b r2 = r7.m     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L4c
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L4c
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L4c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r2) goto L4c
            java.lang.String r1 = "updateHoveredVirtualView"
            java.lang.Class[] r5 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L4c
            java.lang.Class r6 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L4c
            r5[r4] = r6     // Catch: java.lang.Throwable -> L4c
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r5)     // Catch: java.lang.Throwable -> L4c
            r0.setAccessible(r3)     // Catch: java.lang.Throwable -> L4c
            com.google.android.material.chip.Chip$b r1 = r7.m     // Catch: java.lang.Throwable -> L4c
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L4c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L4c
            r5[r4] = r2     // Catch: java.lang.Throwable -> L4c
            r0.invoke(r1, r5)     // Catch: java.lang.Throwable -> L4c
            r0 = 1
            goto L4d
        L4c:
            r0 = 0
        L4d:
            if (r0 != 0) goto L5f
            com.google.android.material.chip.Chip$b r0 = r7.m
            boolean r0 = r0.dispatchHoverEvent(r8)
            if (r0 != 0) goto L5f
            boolean r8 = super.dispatchHoverEvent(r8)
            if (r8 == 0) goto L5e
            goto L5f
        L5e:
            r3 = 0
        L5f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.n) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.m.dispatchKeyEvent(keyEvent) || this.m.getKeyboardFocusedVirtualViewId() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.chip.a aVar = this.a;
        boolean zK0 = false;
        int i = 0;
        zK0 = false;
        if (aVar != null && com.google.android.material.chip.a.O(aVar.R)) {
            com.google.android.material.chip.a aVar2 = this.a;
            ?? IsEnabled = isEnabled();
            int i2 = IsEnabled;
            if (this.i) {
                i2 = IsEnabled + 1;
            }
            int i3 = i2;
            if (this.h) {
                i3 = i2 + 1;
            }
            int i4 = i3;
            if (this.g) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (isChecked()) {
                i5 = i4 + 1;
            }
            int[] iArr = new int[i5];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i = 1;
            }
            if (this.i) {
                iArr[i] = 16842908;
                i++;
            }
            if (this.h) {
                iArr[i] = 16843623;
                i++;
            }
            if (this.g) {
                iArr[i] = 16842919;
                i++;
            }
            if (isChecked()) {
                iArr[i] = 16842913;
            }
            zK0 = aVar2.k0(iArr);
        }
        if (zK0) {
            invalidate();
        }
    }

    public final boolean e() {
        com.google.android.material.chip.a aVar = this.a;
        return (aVar == null || aVar.L() == null) ? false : true;
    }

    public final boolean f() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null && aVar.W;
    }

    @CallSuper
    public final boolean g() {
        boolean z = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.d;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z = true;
        }
        if (this.n) {
            this.m.sendEventForVirtualView(1, 1);
        }
        return z;
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        if (!f()) {
            return isClickable() ? "android.widget.Button" : ButterKnifeProcessor.VIEW_TYPE;
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).g) ? "android.widget.RadioButton" : "android.widget.CompoundButton";
    }

    @Nullable
    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.b;
        return insetDrawable == null ? this.a : insetDrawable;
    }

    @Nullable
    public Drawable getCheckedIcon() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.Y;
        }
        return null;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.Z;
        }
        return null;
    }

    @Nullable
    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.E;
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return Math.max(0.0f, aVar.K());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.a;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.j0;
        }
        return 0.0f;
    }

    @Nullable
    public Drawable getChipIcon() {
        Drawable drawable;
        com.google.android.material.chip.a aVar = this.a;
        if (aVar == null || (drawable = aVar.M) == null) {
            return null;
        }
        return DrawableCompat.unwrap(drawable);
    }

    public float getChipIconSize() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.O;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.N;
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.F;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.c0;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.H;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.I;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    @Nullable
    public Drawable getCloseIcon() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.L();
        }
        return null;
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.V;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.i0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.U;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.h0;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.T;
        }
        return null;
    }

    @Override // android.widget.TextView
    @Nullable
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.I0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(@NonNull Rect rect) {
        if (this.n && (this.m.getKeyboardFocusedVirtualViewId() == 1 || this.m.getAccessibilityFocusedVirtualViewId() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    @Nullable
    public e42 getHideMotionSpec() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.b0;
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.e0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.d0;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getRippleColor() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.J;
        }
        return null;
    }

    @NonNull
    public g93 getShapeAppearanceModel() {
        return this.a.a.a;
    }

    @Nullable
    public e42 getShowMotionSpec() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.a0;
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.g0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.f0;
        }
        return 0.0f;
    }

    public final void h() {
        if (this.b != null) {
            this.b = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            j();
        }
    }

    public final void i() {
        if (e()) {
            com.google.android.material.chip.a aVar = this.a;
            if ((aVar != null && aVar.Q) && this.d != null) {
                ViewCompat.setAccessibilityDelegate(this, this.m);
                this.n = true;
                return;
            }
        }
        ViewCompat.setAccessibilityDelegate(this, null);
        this.n = false;
    }

    public final void j() {
        if (az2.a) {
            k();
            return;
        }
        this.a.u0(true);
        ViewCompat.setBackground(this, getBackgroundDrawable());
        l();
        if (getBackgroundDrawable() == this.b && this.a.getCallback() == null) {
            this.a.setCallback(this.b);
        }
    }

    public final void k() {
        this.c = new RippleDrawable(az2.c(this.a.J), getBackgroundDrawable(), null);
        this.a.u0(false);
        ViewCompat.setBackground(this, this.c);
        l();
    }

    public final void l() {
        com.google.android.material.chip.a aVar;
        if (TextUtils.isEmpty(getText()) || (aVar = this.a) == null) {
            return;
        }
        int iJ = (int) (aVar.J() + aVar.j0 + aVar.g0);
        com.google.android.material.chip.a aVar2 = this.a;
        int iG = (int) (aVar2.G() + aVar2.c0 + aVar2.f0);
        if (this.b != null) {
            Rect rect = new Rect();
            this.b.getPadding(rect);
            iG += rect.left;
            iJ += rect.right;
        }
        ViewCompat.setPaddingRelative(this, iG, getPaddingTop(), iJ, getPaddingBottom());
    }

    public final void m() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        vj3 textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.d(getContext(), paint, this.q);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        y53.o(this, this.a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, s);
        }
        if (f()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, y);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.n) {
            this.m.onFocusChanged(z, i, rect);
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(@NonNull MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(f());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatWrap = AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
            if (chipGroup.c) {
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i2 >= chipGroup.getChildCount()) {
                        i3 = -1;
                        break;
                    }
                    if (chipGroup.getChildAt(i2) instanceof Chip) {
                        if (((Chip) chipGroup.getChildAt(i2)) == this) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    i2++;
                }
                i = i3;
            } else {
                i = -1;
            }
            Object tag = getTag(ir.mservices.mybook.R.id.row_index_key);
            accessibilityNodeInfoCompatWrap.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(!(tag instanceof Integer) ? -1 : ((Integer) tag).intValue(), 1, i, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @Nullable
    @TargetApi(24)
    public final PointerIcon onResolvePointerIcon(@NonNull MotionEvent motionEvent, int i) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.k != i) {
            this.k = i;
            l();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0 != 3) goto L22;
     */
    @Override // android.widget.TextView, android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(@androidx.annotation.NonNull android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L39
            if (r0 == r3) goto L2b
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L34
            goto L40
        L21:
            boolean r0 = r5.g
            if (r0 == 0) goto L40
            if (r1 != 0) goto L3e
            r5.setCloseIconPressed(r2)
            goto L3e
        L2b:
            boolean r0 = r5.g
            if (r0 == 0) goto L34
            r5.g()
            r0 = 1
            goto L35
        L34:
            r0 = 0
        L35:
            r5.setCloseIconPressed(r2)
            goto L41
        L39:
            if (r1 == 0) goto L40
            r5.setCloseIconPressed(r3)
        L3e:
            r0 = 1
            goto L41
        L40:
            r0 = 0
        L41:
            if (r0 != 0) goto L49
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L4a
        L49:
            r2 = 1
        L4a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.c) {
            super.setBackground(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.c) {
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
    }

    public void setCheckable(boolean z) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.R(z);
        }
    }

    public void setCheckableResource(@BoolRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.R(aVar.k0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        com.google.android.material.chip.a aVar = this.a;
        if (aVar == null) {
            this.f = z;
            return;
        }
        if (aVar.W) {
            boolean zIsChecked = isChecked();
            super.setChecked(z);
            if (zIsChecked == z || (onCheckedChangeListener = this.e) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z);
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.S(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(@BoolRes int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(@DrawableRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.S(AppCompatResources.getDrawable(aVar.k0, i));
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.T(colorStateList);
        }
    }

    public void setCheckedIconTintResource(@ColorRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.T(AppCompatResources.getColorStateList(aVar.k0, i));
        }
    }

    public void setCheckedIconVisible(@BoolRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.U(aVar.k0.getResources().getBoolean(i));
        }
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.V(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(@ColorRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.V(AppCompatResources.getColorStateList(aVar.k0, i));
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.W(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.W(aVar.k0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(@NonNull com.google.android.material.chip.a aVar) {
        com.google.android.material.chip.a aVar2 = this.a;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.H0 = new WeakReference<>(null);
            }
            this.a = aVar;
            aVar.J0 = false;
            aVar.getClass();
            aVar.H0 = new WeakReference<>(this);
            d(this.l);
        }
    }

    public void setChipEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.X(f);
        }
    }

    public void setChipEndPaddingResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.X(aVar.k0.getResources().getDimension(i));
        }
    }

    public void setChipIcon(@Nullable Drawable drawable) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.Y(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(@BoolRes int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(@DrawableRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.Y(AppCompatResources.getDrawable(aVar.k0, i));
        }
    }

    public void setChipIconSize(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.Z(f);
        }
    }

    public void setChipIconSizeResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.Z(aVar.k0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.a0(colorStateList);
        }
    }

    public void setChipIconTintResource(@ColorRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.a0(AppCompatResources.getColorStateList(aVar.k0, i));
        }
    }

    public void setChipIconVisible(@BoolRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.b0(aVar.k0.getResources().getBoolean(i));
        }
    }

    public void setChipMinHeight(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.c0(f);
        }
    }

    public void setChipMinHeightResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.c0(aVar.k0.getResources().getDimension(i));
        }
    }

    public void setChipStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.d0(f);
        }
    }

    public void setChipStartPaddingResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.d0(aVar.k0.getResources().getDimension(i));
        }
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.e0(colorStateList);
        }
    }

    public void setChipStrokeColorResource(@ColorRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.e0(AppCompatResources.getColorStateList(aVar.k0, i));
        }
    }

    public void setChipStrokeWidth(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.f0(f);
        }
    }

    public void setChipStrokeWidthResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.f0(aVar.k0.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(@Nullable CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(@StringRes int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(@Nullable Drawable drawable) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.g0(drawable);
        }
        i();
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar == null || aVar.V == charSequence) {
            return;
        }
        aVar.V = BidiFormatter.getInstance().unicodeWrap(charSequence);
        aVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(@BoolRes int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.h0(f);
        }
    }

    public void setCloseIconEndPaddingResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.h0(aVar.k0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(@DrawableRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.g0(AppCompatResources.getDrawable(aVar.k0, i));
        }
        i();
    }

    public void setCloseIconSize(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.i0(f);
        }
    }

    public void setCloseIconSizeResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.i0(aVar.k0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.j0(f);
        }
    }

    public void setCloseIconStartPaddingResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.j0(aVar.k0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.l0(colorStateList);
        }
    }

    public void setCloseIconTintResource(@ColorRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.l0(AppCompatResources.getColorStateList(aVar.k0, i));
        }
    }

    public void setCloseIconVisible(@BoolRes int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.view.View
    @RequiresApi(21)
    public void setElevation(float f) {
        super.setElevation(f);
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.q(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.a == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.I0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.j = z;
        d(this.l);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            return;
        }
        super.setGravity(i);
    }

    public void setHideMotionSpec(@Nullable e42 e42Var) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.b0 = e42Var;
        }
    }

    public void setHideMotionSpecResource(@AnimatorRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.b0 = e42.b(aVar.k0, i);
        }
    }

    public void setIconEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.n0(f);
        }
    }

    public void setIconEndPaddingResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.n0(aVar.k0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.o0(f);
        }
    }

    public void setIconStartPaddingResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.o0(aVar.k0.getResources().getDimension(i));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.a != null && Build.VERSION.SDK_INT >= 17) {
            super.setLayoutDirection(i);
        }
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(@Px int i) {
        super.setMaxWidth(i);
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.K0 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i);
    }

    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.e = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.d = onClickListener;
        i();
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.p0(colorStateList);
        }
        if (this.a.F0) {
            return;
        }
        k();
    }

    public void setRippleColorResource(@ColorRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.p0(AppCompatResources.getColorStateList(aVar.k0, i));
            if (this.a.F0) {
                return;
            }
            k();
        }
    }

    @Override // defpackage.ea3
    public void setShapeAppearanceModel(@NonNull g93 g93Var) {
        this.a.setShapeAppearanceModel(g93Var);
    }

    public void setShowMotionSpec(@Nullable e42 e42Var) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.a0 = e42Var;
        }
    }

    public void setShowMotionSpecResource(@AnimatorRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.a0 = e42.b(aVar.k0, i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (!z) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(aVar.J0 ? null : charSequence, bufferType);
        com.google.android.material.chip.a aVar2 = this.a;
        if (aVar2 != null) {
            aVar2.q0(charSequence);
        }
    }

    public void setTextAppearance(@Nullable vj3 vj3Var) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.r0(vj3Var);
        }
        m();
    }

    public void setTextAppearanceResource(@StyleRes int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.s0(f);
        }
    }

    public void setTextEndPaddingResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.s0(aVar.k0.getResources().getDimension(i));
        }
    }

    public void setTextStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.t0(f);
        }
    }

    public void setTextStartPaddingResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.t0(aVar.k0.getResources().getDimension(i));
        }
    }

    public Chip(Context context, AttributeSet attributeSet, int i) {
        super(e12.a(context, attributeSet, i, 2132017971), attributeSet, i);
        this.o = new Rect();
        this.p = new RectF();
        this.q = new a();
        Context context2 = getContext();
        if (attributeSet != null) {
            attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background");
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627);
        }
        com.google.android.material.chip.a aVar = new com.google.android.material.chip.a(context2, attributeSet, i);
        Context context3 = aVar.k0;
        int[] iArr = b50.l;
        TypedArray typedArrayD = ok3.d(context3, attributeSet, iArr, i, 2132017971, new int[0]);
        aVar.L0 = typedArrayD.hasValue(52);
        ColorStateList colorStateListA = y02.a(aVar.k0, typedArrayD, 39);
        if (aVar.D != colorStateListA) {
            aVar.D = colorStateListA;
            aVar.onStateChange(aVar.getState());
        }
        aVar.V(y02.a(aVar.k0, typedArrayD, 26));
        aVar.c0(typedArrayD.getDimension(34, 0.0f));
        if (typedArrayD.hasValue(27)) {
            aVar.W(typedArrayD.getDimension(27, 0.0f));
        }
        aVar.e0(y02.a(aVar.k0, typedArrayD, 37));
        aVar.f0(typedArrayD.getDimension(38, 0.0f));
        aVar.p0(y02.a(aVar.k0, typedArrayD, 51));
        aVar.q0(typedArrayD.getText(6));
        vj3 vj3VarE = y02.e(aVar.k0, typedArrayD);
        vj3VarE.k = typedArrayD.getDimension(1, vj3VarE.k);
        aVar.r0(vj3VarE);
        int i2 = typedArrayD.getInt(3, 0);
        if (i2 == 1) {
            aVar.I0 = TextUtils.TruncateAt.START;
        } else if (i2 == 2) {
            aVar.I0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i2 == 3) {
            aVar.I0 = TextUtils.TruncateAt.END;
        }
        aVar.b0(typedArrayD.getBoolean(33, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            aVar.b0(typedArrayD.getBoolean(30, false));
        }
        aVar.Y(y02.d(aVar.k0, typedArrayD, 29));
        if (typedArrayD.hasValue(32)) {
            aVar.a0(y02.a(aVar.k0, typedArrayD, 32));
        }
        aVar.Z(typedArrayD.getDimension(31, -1.0f));
        aVar.m0(typedArrayD.getBoolean(46, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            aVar.m0(typedArrayD.getBoolean(41, false));
        }
        aVar.g0(y02.d(aVar.k0, typedArrayD, 40));
        aVar.l0(y02.a(aVar.k0, typedArrayD, 45));
        aVar.i0(typedArrayD.getDimension(43, 0.0f));
        aVar.R(typedArrayD.getBoolean(7, false));
        aVar.U(typedArrayD.getBoolean(25, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            aVar.U(typedArrayD.getBoolean(23, false));
        }
        aVar.S(y02.d(aVar.k0, typedArrayD, 22));
        if (typedArrayD.hasValue(24)) {
            aVar.T(y02.a(aVar.k0, typedArrayD, 24));
        }
        aVar.a0 = e42.a(aVar.k0, typedArrayD, 54);
        aVar.b0 = e42.a(aVar.k0, typedArrayD, 48);
        aVar.d0(typedArrayD.getDimension(36, 0.0f));
        aVar.o0(typedArrayD.getDimension(50, 0.0f));
        aVar.n0(typedArrayD.getDimension(49, 0.0f));
        aVar.t0(typedArrayD.getDimension(56, 0.0f));
        aVar.s0(typedArrayD.getDimension(55, 0.0f));
        aVar.j0(typedArrayD.getDimension(44, 0.0f));
        aVar.h0(typedArrayD.getDimension(42, 0.0f));
        aVar.X(typedArrayD.getDimension(28, 0.0f));
        aVar.K0 = typedArrayD.getDimensionPixelSize(5, Integer.MAX_VALUE);
        typedArrayD.recycle();
        TypedArray typedArrayD2 = ok3.d(context2, attributeSet, iArr, i, 2132017971, new int[0]);
        this.j = typedArrayD2.getBoolean(47, false);
        this.l = (int) Math.ceil(typedArrayD2.getDimension(35, (float) Math.ceil(kv3.b(getContext(), 48))));
        typedArrayD2.recycle();
        setChipDrawable(aVar);
        aVar.q(ViewCompat.getElevation(this));
        TypedArray typedArrayD3 = ok3.d(context2, attributeSet, iArr, i, 2132017971, new int[0]);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 23) {
            setTextColor(y02.a(context2, typedArrayD3, 2));
        }
        boolean zHasValue = typedArrayD3.hasValue(52);
        typedArrayD3.recycle();
        this.m = new b(this);
        i();
        if (!zHasValue && i3 >= 21) {
            setOutlineProvider(new j20(this));
        }
        setChecked(this.f);
        setText(aVar.K);
        setEllipsize(aVar.I0);
        m();
        if (!this.a.J0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        l();
        if (this.j) {
            setMinHeight(this.l);
        }
        this.k = ViewCompat.getLayoutDirection(this);
    }

    public void setCloseIconVisible(boolean z) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.m0(z);
        }
        i();
    }

    public void setCheckedIconVisible(boolean z) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.U(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.b0(z);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.r0(new vj3(aVar.k0, i));
        }
        m();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.r0(new vj3(aVar.k0, i));
        }
        m();
    }
}
