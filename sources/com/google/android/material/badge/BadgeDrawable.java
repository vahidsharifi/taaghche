package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.PluralsRes;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.core.view.ViewCompat;
import defpackage.b50;
import defpackage.ci;
import defpackage.gk3;
import defpackage.ok3;
import defpackage.vj3;
import defpackage.y02;
import defpackage.z02;
import ir.mservices.mybook.R;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;

/* JADX INFO: loaded from: classes2.dex */
public final class BadgeDrawable extends Drawable implements gk3.b {

    @NonNull
    public final WeakReference<Context> a;

    @NonNull
    public final z02 b;

    @NonNull
    public final gk3 c;

    @NonNull
    public final Rect d;
    public float e;
    public float f;
    public float g;

    @NonNull
    public final SavedState h;
    public float i;
    public float j;
    public int k;
    public float l;
    public float m;
    public float n;

    @Nullable
    public WeakReference<View> o;

    @Nullable
    public WeakReference<FrameLayout> p;

    public BadgeDrawable(@NonNull Context context) {
        vj3 vj3Var;
        Context context2;
        WeakReference<Context> weakReference = new WeakReference<>(context);
        this.a = weakReference;
        ok3.c(context, ok3.b, "Theme.MaterialComponents");
        Resources resources = context.getResources();
        this.d = new Rect();
        this.b = new z02();
        this.e = resources.getDimensionPixelSize(R.dimen.mtrl_badge_radius);
        this.g = resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding);
        this.f = resources.getDimensionPixelSize(R.dimen.mtrl_badge_with_text_radius);
        gk3 gk3Var = new gk3(this);
        this.c = gk3Var;
        gk3Var.a.setTextAlign(Paint.Align.CENTER);
        this.h = new SavedState(context);
        Context context3 = weakReference.get();
        if (context3 == null || gk3Var.f == (vj3Var = new vj3(context3, R.style.TextAppearance_MaterialComponents_Badge)) || (context2 = weakReference.get()) == null) {
            return;
        }
        gk3Var.b(vj3Var, context2);
        n();
    }

    @NonNull
    public static BadgeDrawable a(@NonNull Context context) {
        BadgeDrawable badgeDrawable = new BadgeDrawable(context);
        TypedArray typedArrayD = ok3.d(context, null, b50.f, R.attr.badgeStyle, R.style.Widget_MaterialComponents_Badge, new int[0]);
        badgeDrawable.k(typedArrayD.getInt(8, 4));
        if (typedArrayD.hasValue(9)) {
            badgeDrawable.l(typedArrayD.getInt(9, 0));
        }
        badgeDrawable.h(y02.a(context, typedArrayD, 0).getDefaultColor());
        if (typedArrayD.hasValue(3)) {
            badgeDrawable.j(y02.a(context, typedArrayD, 3).getDefaultColor());
        }
        badgeDrawable.i(typedArrayD.getInt(1, 8388661));
        badgeDrawable.h.k = typedArrayD.getDimensionPixelOffset(6, 0);
        badgeDrawable.n();
        badgeDrawable.h.l = typedArrayD.getDimensionPixelOffset(10, 0);
        badgeDrawable.n();
        badgeDrawable.h.m = typedArrayD.getDimensionPixelOffset(7, badgeDrawable.h.k);
        badgeDrawable.n();
        badgeDrawable.h.n = typedArrayD.getDimensionPixelOffset(11, badgeDrawable.h.l);
        badgeDrawable.n();
        if (typedArrayD.hasValue(2)) {
            badgeDrawable.e = typedArrayD.getDimensionPixelSize(2, (int) badgeDrawable.e);
        }
        if (typedArrayD.hasValue(4)) {
            badgeDrawable.g = typedArrayD.getDimensionPixelSize(4, (int) badgeDrawable.g);
        }
        if (typedArrayD.hasValue(5)) {
            badgeDrawable.f = typedArrayD.getDimensionPixelSize(5, (int) badgeDrawable.f);
        }
        typedArrayD.recycle();
        return badgeDrawable;
    }

    @Override // gk3.b
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void b() {
        invalidateSelf();
    }

    @NonNull
    public final String c() {
        if (f() <= this.k) {
            return NumberFormat.getInstance().format(f());
        }
        Context context = this.a.get();
        return context == null ? "" : context.getString(R.string.mtrl_exceed_max_badge_number_suffix, Integer.valueOf(this.k), "+");
    }

    @Nullable
    public final CharSequence d() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (!g()) {
            return this.h.f;
        }
        if (this.h.g <= 0 || (context = this.a.get()) == null) {
            return null;
        }
        int iF = f();
        int i = this.k;
        return iF <= i ? context.getResources().getQuantityString(this.h.g, f(), Integer.valueOf(f())) : context.getString(this.h.h, Integer.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        if (getBounds().isEmpty() || this.h.c == 0 || !isVisible()) {
            return;
        }
        this.b.draw(canvas);
        if (g()) {
            Rect rect = new Rect();
            String strC = c();
            this.c.a.getTextBounds(strC, 0, strC.length(), rect);
            canvas.drawText(strC, this.i, this.j + (rect.height() / 2), this.c.a);
        }
    }

    @Nullable
    public final FrameLayout e() {
        WeakReference<FrameLayout> weakReference = this.p;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final int f() {
        if (g()) {
            return this.h.d;
        }
        return 0;
    }

    public final boolean g() {
        return this.h.d != -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.h.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h(@ColorInt int i) {
        this.h.a = i;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        z02 z02Var = this.b;
        if (z02Var.a.c != colorStateListValueOf) {
            z02Var.r(colorStateListValueOf);
            invalidateSelf();
        }
    }

    public final void i(int i) {
        SavedState savedState = this.h;
        if (savedState.i != i) {
            savedState.i = i;
            WeakReference<View> weakReference = this.o;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            View view = this.o.get();
            WeakReference<FrameLayout> weakReference2 = this.p;
            m(view, weakReference2 != null ? weakReference2.get() : null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    public final void j(@ColorInt int i) {
        this.h.b = i;
        if (this.c.a.getColor() != i) {
            this.c.a.setColor(i);
            invalidateSelf();
        }
    }

    public final void k(int i) {
        SavedState savedState = this.h;
        if (savedState.e != i) {
            savedState.e = i;
            double d = i;
            Double.isNaN(d);
            Double.isNaN(d);
            this.k = ((int) Math.pow(10.0d, d - 1.0d)) - 1;
            this.c.d = true;
            n();
            invalidateSelf();
        }
    }

    public final void l(int i) {
        int iMax = Math.max(0, i);
        SavedState savedState = this.h;
        if (savedState.d != iMax) {
            savedState.d = iMax;
            this.c.d = true;
            n();
            invalidateSelf();
        }
    }

    public final void m(@NonNull View view, @Nullable FrameLayout frameLayout) {
        WeakReference<FrameLayout> weakReference;
        this.o = new WeakReference<>(view);
        boolean z = a.a;
        if (z && frameLayout == null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if ((viewGroup == null || viewGroup.getId() != R.id.mtrl_anchor_parent) && ((weakReference = this.p) == null || weakReference.get() != viewGroup)) {
                ViewGroup viewGroup2 = (ViewGroup) view.getParent();
                viewGroup2.setClipChildren(false);
                viewGroup2.setClipToPadding(false);
                FrameLayout frameLayout2 = new FrameLayout(view.getContext());
                frameLayout2.setId(R.id.mtrl_anchor_parent);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.setLayoutParams(view.getLayoutParams());
                frameLayout2.setMinimumWidth(view.getWidth());
                frameLayout2.setMinimumHeight(view.getHeight());
                int iIndexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(iIndexOfChild);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout2.addView(view);
                viewGroup.addView(frameLayout2, iIndexOfChild);
                this.p = new WeakReference<>(frameLayout2);
                frameLayout2.post(new ci(this, view, frameLayout2));
            }
        } else {
            this.p = new WeakReference<>(frameLayout);
        }
        if (!z) {
            ViewGroup viewGroup3 = (ViewGroup) view.getParent();
            viewGroup3.setClipChildren(false);
            viewGroup3.setClipToPadding(false);
        }
        n();
        invalidateSelf();
    }

    public final void n() {
        Context context = this.a.get();
        WeakReference<View> weakReference = this.o;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.d);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<FrameLayout> weakReference2 = this.p;
        FrameLayout frameLayout = weakReference2 != null ? weakReference2.get() : null;
        if (frameLayout != null || a.a) {
            if (frameLayout == null) {
                frameLayout = (ViewGroup) view.getParent();
            }
            frameLayout.offsetDescendantRectToMyCoords(view, rect2);
        }
        int i = g() ? this.h.n : this.h.l;
        SavedState savedState = this.h;
        int i2 = i + savedState.p;
        int i3 = savedState.i;
        if (i3 == 8388691 || i3 == 8388693) {
            this.j = rect2.bottom - i2;
        } else {
            this.j = rect2.top + i2;
        }
        if (f() <= 9) {
            float f = !g() ? this.e : this.f;
            this.l = f;
            this.n = f;
            this.m = f;
        } else {
            float f2 = this.f;
            this.l = f2;
            this.n = f2;
            this.m = (this.c.a(c()) / 2.0f) + this.g;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(g() ? R.dimen.mtrl_badge_text_horizontal_edge_offset : R.dimen.mtrl_badge_horizontal_edge_offset);
        int i4 = g() ? this.h.m : this.h.k;
        SavedState savedState2 = this.h;
        int i5 = i4 + savedState2.o;
        int i6 = savedState2.i;
        if (i6 == 8388659 || i6 == 8388691) {
            this.i = ViewCompat.getLayoutDirection(view) == 0 ? (rect2.left - this.m) + dimensionPixelSize + i5 : ((rect2.right + this.m) - dimensionPixelSize) - i5;
        } else {
            this.i = ViewCompat.getLayoutDirection(view) == 0 ? ((rect2.right + this.m) - dimensionPixelSize) - i5 : (rect2.left - this.m) + dimensionPixelSize + i5;
        }
        Rect rect3 = this.d;
        float f3 = this.i;
        float f4 = this.j;
        float f5 = this.m;
        float f6 = this.n;
        boolean z = a.a;
        rect3.set((int) (f3 - f5), (int) (f4 - f6), (int) (f3 + f5), (int) (f4 + f6));
        z02 z02Var = this.b;
        z02Var.setShapeAppearanceModel(z02Var.a.a.g(this.l));
        if (rect.equals(this.d)) {
            return;
        }
        this.b.setBounds(this.d);
    }

    @Override // android.graphics.drawable.Drawable, gk3.b
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.h.c = i;
        this.c.a.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        @ColorInt
        public int a;

        @ColorInt
        public int b;
        public int c;
        public int d;
        public int e;

        @Nullable
        public String f;

        @PluralsRes
        public int g;

        @StringRes
        public int h;
        public int i;
        public boolean j;

        @Dimension(unit = 1)
        public int k;

        @Dimension(unit = 1)
        public int l;

        @Dimension(unit = 1)
        public int m;

        @Dimension(unit = 1)
        public int n;

        @Dimension(unit = 1)
        public int o;

        @Dimension(unit = 1)
        public int p;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            @NonNull
            public final SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(@NonNull Context context) {
            this.c = 255;
            this.d = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.TextAppearance_MaterialComponents_Badge, b50.h0);
            typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList colorStateListA = y02.a(context, typedArrayObtainStyledAttributes, 3);
            y02.a(context, typedArrayObtainStyledAttributes, 4);
            y02.a(context, typedArrayObtainStyledAttributes, 5);
            typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.getInt(1, 1);
            int i = typedArrayObtainStyledAttributes.hasValue(16) ? 16 : 11;
            typedArrayObtainStyledAttributes.getResourceId(i, 0);
            typedArrayObtainStyledAttributes.getString(i);
            typedArrayObtainStyledAttributes.getBoolean(18, false);
            y02.a(context, typedArrayObtainStyledAttributes, 6);
            typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            if (Build.VERSION.SDK_INT >= 21) {
                TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(R.style.TextAppearance_MaterialComponents_Badge, b50.P);
                typedArrayObtainStyledAttributes2.hasValue(0);
                typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
                typedArrayObtainStyledAttributes2.recycle();
            }
            this.b = colorStateListA.getDefaultColor();
            this.f = context.getString(R.string.mtrl_badge_numberless_content_description);
            this.g = R.plurals.mtrl_badge_content_description;
            this.h = R.string.mtrl_exceed_max_badge_number_content_description;
            this.j = true;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e);
            parcel.writeString(this.f.toString());
            parcel.writeInt(this.g);
            parcel.writeInt(this.i);
            parcel.writeInt(this.k);
            parcel.writeInt(this.l);
            parcel.writeInt(this.m);
            parcel.writeInt(this.n);
            parcel.writeInt(this.o);
            parcel.writeInt(this.p);
            parcel.writeInt(this.j ? 1 : 0);
        }

        public SavedState(@NonNull Parcel parcel) {
            this.c = 255;
            this.d = -1;
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            this.c = parcel.readInt();
            this.d = parcel.readInt();
            this.e = parcel.readInt();
            this.f = parcel.readString();
            this.g = parcel.readInt();
            this.i = parcel.readInt();
            this.k = parcel.readInt();
            this.l = parcel.readInt();
            this.m = parcel.readInt();
            this.n = parcel.readInt();
            this.o = parcel.readInt();
            this.p = parcel.readInt();
            this.j = parcel.readInt() != 0;
        }
    }
}
