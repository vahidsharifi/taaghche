package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.Openable;
import androidx.navigation.ui.NavigationUI;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.NavigationMenuView;
import defpackage.b50;
import defpackage.b82;
import defpackage.e12;
import defpackage.g93;
import defpackage.n23;
import defpackage.ok3;
import defpackage.t72;
import defpackage.u72;
import defpackage.y02;
import defpackage.y53;
import defpackage.z02;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationView extends n23 {
    public static final int[] m = {R.attr.state_checked};
    public static final int[] n = {-16842910};

    @NonNull
    public final t72 f;
    public final u72 g;
    public b h;
    public final int i;
    public final int[] j;
    public SupportMenuInflater k;
    public b82 l;

    public class a implements MenuBuilder.Callback {
        public a() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public final boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
            b bVar = NavigationView.this.h;
            if (bVar != null) {
                NavigationUI.c cVar = (NavigationUI.c) bVar;
                boolean zOnNavDestinationSelected = NavigationUI.onNavDestinationSelected(menuItem, cVar.a);
                if (zOnNavDestinationSelected) {
                    ViewParent parent = cVar.b.getParent();
                    if (parent instanceof Openable) {
                        ((Openable) parent).close();
                    } else {
                        BottomSheetBehavior bottomSheetBehaviorFindBottomSheetBehavior = NavigationUI.findBottomSheetBehavior(cVar.b);
                        if (bottomSheetBehaviorFindBottomSheetBehavior != null) {
                            bottomSheetBehaviorFindBottomSheetBehavior.m(5);
                        }
                    }
                }
                if (zOnNavDestinationSelected) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public final void onMenuModeChange(MenuBuilder menuBuilder) {
        }
    }

    public interface b {
    }

    public NavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, ir.mservices.mybook.R.attr.navigationViewStyle);
    }

    private MenuInflater getMenuInflater() {
        if (this.k == null) {
            this.k = new SupportMenuInflater(getContext());
        }
        return this.k;
    }

    @Override // defpackage.n23
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void a(@NonNull WindowInsetsCompat windowInsetsCompat) {
        u72 u72Var = this.g;
        u72Var.getClass();
        int systemWindowInsetTop = windowInsetsCompat.getSystemWindowInsetTop();
        if (u72Var.y != systemWindowInsetTop) {
            u72Var.y = systemWindowInsetTop;
            u72Var.d();
        }
        NavigationMenuView navigationMenuView = u72Var.a;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, windowInsetsCompat.getSystemWindowInsetBottom());
        ViewCompat.dispatchApplyWindowInsets(u72Var.b, windowInsetsCompat);
    }

    @Nullable
    public final ColorStateList b(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateList = AppCompatResources.getColorStateList(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(androidx.appcompat.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = n;
        return new ColorStateList(new int[][]{iArr, m, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    @Nullable
    public MenuItem getCheckedItem() {
        return this.g.f.b;
    }

    public int getHeaderCount() {
        return this.g.b.getChildCount();
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.g.m;
    }

    @Dimension
    public int getItemHorizontalPadding() {
        return this.g.n;
    }

    @Dimension
    public int getItemIconPadding() {
        return this.g.o;
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.g.l;
    }

    public int getItemMaxLines() {
        return this.g.s;
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.g.k;
    }

    @NonNull
    public Menu getMenu() {
        return this.f;
    }

    @Override // defpackage.n23, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        y53.n(this);
    }

    @Override // defpackage.n23, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.l);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.i), 1073741824);
        } else if (mode == 0) {
            i = View.MeasureSpec.makeMeasureSpec(this.i, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f.restorePresenterStates(savedState.a);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.a = bundle;
        this.f.savePresenterStates(bundle);
        return savedState;
    }

    public void setCheckedItem(@IdRes int i) {
        MenuItem menuItemFindItem = this.f.findItem(i);
        if (menuItemFindItem != null) {
            this.g.f.c((MenuItemImpl) menuItemFindItem);
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.setElevation(f);
        }
        y53.m(this, f);
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        u72 u72Var = this.g;
        u72Var.m = drawable;
        u72Var.updateMenuView(false);
    }

    public void setItemBackgroundResource(@DrawableRes int i) {
        setItemBackground(ContextCompat.getDrawable(getContext(), i));
    }

    public void setItemHorizontalPadding(@Dimension int i) {
        this.g.a(i);
    }

    public void setItemHorizontalPaddingResource(@DimenRes int i) {
        this.g.a(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconPadding(@Dimension int i) {
        this.g.b(i);
    }

    public void setItemIconPaddingResource(int i) {
        this.g.b(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconSize(@Dimension int i) {
        u72 u72Var = this.g;
        if (u72Var.p != i) {
            u72Var.p = i;
            u72Var.q = true;
            u72Var.updateMenuView(false);
        }
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        u72 u72Var = this.g;
        u72Var.l = colorStateList;
        u72Var.updateMenuView(false);
    }

    public void setItemMaxLines(int i) {
        u72 u72Var = this.g;
        u72Var.s = i;
        u72Var.updateMenuView(false);
    }

    public void setItemTextAppearance(@StyleRes int i) {
        u72 u72Var = this.g;
        u72Var.j = i;
        u72Var.updateMenuView(false);
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        u72 u72Var = this.g;
        u72Var.k = colorStateList;
        u72Var.updateMenuView(false);
    }

    public void setNavigationItemSelectedListener(@Nullable b bVar) {
        this.h = bVar;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        super.setOverScrollMode(i);
        u72 u72Var = this.g;
        if (u72Var != null) {
            u72Var.A = i;
            NavigationMenuView navigationMenuView = u72Var.a;
            if (navigationMenuView != null) {
                navigationMenuView.setOverScrollMode(i);
            }
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        @Nullable
        public Bundle a;

        public static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public final SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            @Nullable
            public final Object createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(@NonNull Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.a);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public NavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(e12.a(context, attributeSet, i, 2132017931), attributeSet, i);
        u72 u72Var = new u72();
        this.g = u72Var;
        this.j = new int[2];
        Context context2 = getContext();
        t72 t72Var = new t72(context2);
        this.f = t72Var;
        TintTypedArray tintTypedArrayE = ok3.e(context2, attributeSet, b50.V, i, 2132017931, new int[0]);
        if (tintTypedArrayE.hasValue(0)) {
            ViewCompat.setBackground(this, tintTypedArrayE.getDrawable(0));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            g93 g93Var = new g93(g93.c(context2, attributeSet, i, 2132017931));
            Drawable background = getBackground();
            z02 z02Var = new z02(g93Var);
            if (background instanceof ColorDrawable) {
                z02Var.r(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            z02Var.o(context2);
            ViewCompat.setBackground(this, z02Var);
        }
        if (tintTypedArrayE.hasValue(4)) {
            setElevation(tintTypedArrayE.getDimensionPixelSize(4, 0));
        }
        setFitsSystemWindows(tintTypedArrayE.getBoolean(1, false));
        this.i = tintTypedArrayE.getDimensionPixelSize(2, 0);
        ColorStateList colorStateList = tintTypedArrayE.hasValue(24) ? tintTypedArrayE.getColorStateList(24) : null;
        int resourceId = tintTypedArrayE.hasValue(25) ? tintTypedArrayE.getResourceId(25, 0) : 0;
        if (resourceId == 0 && colorStateList == null) {
            colorStateList = b(R.attr.textColorSecondary);
        }
        ColorStateList colorStateList2 = tintTypedArrayE.hasValue(10) ? tintTypedArrayE.getColorStateList(10) : b(R.attr.textColorSecondary);
        int resourceId2 = tintTypedArrayE.hasValue(19) ? tintTypedArrayE.getResourceId(19, 0) : 0;
        if (tintTypedArrayE.hasValue(9)) {
            setItemIconSize(tintTypedArrayE.getDimensionPixelSize(9, 0));
        }
        ColorStateList colorStateList3 = tintTypedArrayE.hasValue(20) ? tintTypedArrayE.getColorStateList(20) : null;
        if (resourceId2 == 0 && colorStateList3 == null) {
            colorStateList3 = b(R.attr.textColorPrimary);
        }
        Drawable drawable = tintTypedArrayE.getDrawable(6);
        if (drawable == null) {
            if (tintTypedArrayE.hasValue(12) || tintTypedArrayE.hasValue(13)) {
                z02 z02Var2 = new z02(new g93(g93.a(getContext(), tintTypedArrayE.getResourceId(12, 0), tintTypedArrayE.getResourceId(13, 0))));
                z02Var2.r(y02.b(getContext(), tintTypedArrayE, 14));
                drawable = new InsetDrawable((Drawable) z02Var2, tintTypedArrayE.getDimensionPixelSize(17, 0), tintTypedArrayE.getDimensionPixelSize(18, 0), tintTypedArrayE.getDimensionPixelSize(16, 0), tintTypedArrayE.getDimensionPixelSize(15, 0));
            }
        }
        if (tintTypedArrayE.hasValue(7)) {
            u72Var.a(tintTypedArrayE.getDimensionPixelSize(7, 0));
        }
        int dimensionPixelSize = tintTypedArrayE.getDimensionPixelSize(8, 0);
        setItemMaxLines(tintTypedArrayE.getInt(11, 1));
        t72Var.setCallback(new a());
        u72Var.e = 1;
        u72Var.initForMenu(context2, t72Var);
        if (resourceId != 0) {
            u72Var.h = resourceId;
            u72Var.updateMenuView(false);
        }
        u72Var.i = colorStateList;
        u72Var.updateMenuView(false);
        u72Var.l = colorStateList2;
        u72Var.updateMenuView(false);
        int overScrollMode = getOverScrollMode();
        u72Var.A = overScrollMode;
        NavigationMenuView navigationMenuView = u72Var.a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(overScrollMode);
        }
        if (resourceId2 != 0) {
            u72Var.j = resourceId2;
            u72Var.updateMenuView(false);
        }
        u72Var.k = colorStateList3;
        u72Var.updateMenuView(false);
        u72Var.m = drawable;
        u72Var.updateMenuView(false);
        u72Var.b(dimensionPixelSize);
        t72Var.addMenuPresenter(u72Var);
        addView((View) u72Var.getMenuView(this));
        if (tintTypedArrayE.hasValue(21)) {
            int resourceId3 = tintTypedArrayE.getResourceId(21, 0);
            u72Var.c(true);
            getMenuInflater().inflate(resourceId3, t72Var);
            u72Var.c(false);
            u72Var.updateMenuView(false);
        }
        if (tintTypedArrayE.hasValue(5)) {
            u72Var.b.addView(u72Var.g.inflate(tintTypedArrayE.getResourceId(5, 0), (ViewGroup) u72Var.b, false));
            NavigationMenuView navigationMenuView2 = u72Var.a;
            navigationMenuView2.setPadding(0, 0, 0, navigationMenuView2.getPaddingBottom());
        }
        tintTypedArrayE.recycle();
        this.l = new b82(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.l);
    }

    public void setCheckedItem(@NonNull MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.g.f.c((MenuItemImpl) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
