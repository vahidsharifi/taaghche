package defpackage;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.core.util.Pools;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.transition.AutoTransition;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.navigation.NavigationBarPresenter;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class r72 extends ViewGroup implements MenuView {
    public static final int[] G = {R.attr.state_checked};
    public static final int[] H = {-16842910};
    public int A;
    public int B;
    public g93 C;
    public ColorStateList D;
    public NavigationBarPresenter E;
    public MenuBuilder F;

    @NonNull
    public final AutoTransition a;

    @NonNull
    public final a b;
    public final Pools.Pool<o72> c;

    @NonNull
    public final SparseArray<View.OnTouchListener> d;
    public int e;

    @Nullable
    public o72[] f;
    public int g;
    public int h;

    @Nullable
    public ColorStateList i;

    @Dimension
    public int j;
    public ColorStateList k;

    @Nullable
    public final ColorStateList l;

    @StyleRes
    public int m;

    @StyleRes
    public int n;
    public Drawable o;
    public int p;

    @NonNull
    public SparseArray<BadgeDrawable> q;
    public int r;
    public int s;
    public boolean y;
    public int z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MenuItemImpl itemData = ((o72) view).getItemData();
            r72 r72Var = r72.this;
            if (r72Var.F.performItemAction(itemData, r72Var.E, 0)) {
                return;
            }
            itemData.setChecked(true);
        }
    }

    public r72(@NonNull Context context) {
        super(context);
        this.c = new Pools.SynchronizedPool(5);
        this.d = new SparseArray<>(5);
        this.g = 0;
        this.h = 0;
        this.q = new SparseArray<>(5);
        this.r = -1;
        this.s = -1;
        this.l = b();
        AutoTransition autoTransition = new AutoTransition();
        this.a = autoTransition;
        autoTransition.setOrdering(0);
        autoTransition.setDuration(h42.c(getContext(), getResources().getInteger(ir.mservices.mybook.R.integer.material_motion_duration_long_1)));
        autoTransition.setInterpolator(h42.d(getContext(), j8.b));
        autoTransition.addTransition(new jk3());
        this.b = new a();
        ViewCompat.setImportantForAccessibility(this, 1);
    }

    private o72 getNewItem() {
        o72 o72VarAcquire = this.c.acquire();
        return o72VarAcquire == null ? d(getContext()) : o72VarAcquire;
    }

    private void setBadgeIfNeeded(@NonNull o72 o72Var) {
        BadgeDrawable badgeDrawable;
        int id = o72Var.getId();
        if ((id != -1) && (badgeDrawable = this.q.get(id)) != null) {
            o72Var.setBadge(badgeDrawable);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void a() {
        removeAllViews();
        o72[] o72VarArr = this.f;
        if (o72VarArr != null) {
            for (o72 o72Var : o72VarArr) {
                if (o72Var != null) {
                    this.c.release(o72Var);
                    o72Var.d();
                }
            }
        }
        if (this.F.size() == 0) {
            this.g = 0;
            this.h = 0;
            this.f = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.F.size(); i++) {
            hashSet.add(Integer.valueOf(this.F.getItem(i).getItemId()));
        }
        for (int i2 = 0; i2 < this.q.size(); i2++) {
            int iKeyAt = this.q.keyAt(i2);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                this.q.delete(iKeyAt);
            }
        }
        this.f = new o72[this.F.size()];
        boolean zF = f(this.e, this.F.getVisibleItems().size());
        for (int i3 = 0; i3 < this.F.size(); i3++) {
            this.E.b = true;
            this.F.getItem(i3).setCheckable(true);
            this.E.b = false;
            o72 newItem = getNewItem();
            this.f[i3] = newItem;
            newItem.setIconTintList(this.i);
            newItem.setIconSize(this.j);
            newItem.setTextColor(this.l);
            newItem.setTextAppearanceInactive(this.m);
            newItem.setTextAppearanceActive(this.n);
            newItem.setTextColor(this.k);
            int i4 = this.r;
            if (i4 != -1) {
                newItem.setItemPaddingTop(i4);
            }
            int i5 = this.s;
            if (i5 != -1) {
                newItem.setItemPaddingBottom(i5);
            }
            newItem.setActiveIndicatorWidth(this.z);
            newItem.setActiveIndicatorHeight(this.A);
            newItem.setActiveIndicatorMarginHorizontal(this.B);
            newItem.setActiveIndicatorDrawable(c());
            newItem.setActiveIndicatorEnabled(this.y);
            Drawable drawable = this.o;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.p);
            }
            newItem.setShifting(zF);
            newItem.setLabelVisibilityMode(this.e);
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.F.getItem(i3);
            newItem.initialize(menuItemImpl, 0);
            newItem.setItemPosition(i3);
            int itemId = menuItemImpl.getItemId();
            newItem.setOnTouchListener(this.d.get(itemId));
            newItem.setOnClickListener(this.b);
            int i6 = this.g;
            if (i6 != 0 && itemId == i6) {
                this.h = i3;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.F.size() - 1, this.h);
        this.h = iMin;
        this.F.getItem(iMin).setChecked(true);
    }

    @Nullable
    public final ColorStateList b() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateList = AppCompatResources.getColorStateList(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(androidx.appcompat.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = H;
        return new ColorStateList(new int[][]{iArr, G, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), i, defaultColor});
    }

    @Nullable
    public final Drawable c() {
        if (this.C == null || this.D == null) {
            return null;
        }
        z02 z02Var = new z02(this.C);
        z02Var.r(this.D);
        return z02Var;
    }

    @NonNull
    public abstract o72 d(@NonNull Context context);

    @Nullable
    public final o72 e() {
        o72[] o72VarArr = this.f;
        if (o72VarArr == null) {
            return null;
        }
        for (o72 o72Var : o72VarArr) {
            if (o72Var.getId() == ir.mservices.mybook.R.id.bottom_navigation_profile) {
                return o72Var;
            }
        }
        return null;
    }

    public final boolean f(int i, int i2) {
        if (i == -1) {
            if (i2 > 3) {
                return true;
            }
        } else if (i == 0) {
            return true;
        }
        return false;
    }

    public SparseArray<BadgeDrawable> getBadgeDrawables() {
        return this.q;
    }

    @Nullable
    public ColorStateList getIconTintList() {
        return this.i;
    }

    @Nullable
    public ColorStateList getItemActiveIndicatorColor() {
        return this.D;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.y;
    }

    @Px
    public int getItemActiveIndicatorHeight() {
        return this.A;
    }

    @Px
    public int getItemActiveIndicatorMarginHorizontal() {
        return this.B;
    }

    @Nullable
    public g93 getItemActiveIndicatorShapeAppearance() {
        return this.C;
    }

    @Px
    public int getItemActiveIndicatorWidth() {
        return this.z;
    }

    @Nullable
    public Drawable getItemBackground() {
        o72[] o72VarArr = this.f;
        return (o72VarArr == null || o72VarArr.length <= 0) ? this.o : o72VarArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.p;
    }

    @Dimension
    public int getItemIconSize() {
        return this.j;
    }

    @Px
    public int getItemPaddingBottom() {
        return this.s;
    }

    @Px
    public int getItemPaddingTop() {
        return this.r;
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.n;
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.m;
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.k;
    }

    public int getLabelVisibilityMode() {
        return this.e;
    }

    @Nullable
    public MenuBuilder getMenu() {
        return this.F;
    }

    public int getSelectedItemId() {
        return this.g;
    }

    public int getSelectedItemPosition() {
        return this.h;
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public final void initialize(@NonNull MenuBuilder menuBuilder) {
        this.F = menuBuilder;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(1, this.F.getVisibleItems().size(), false, 1));
    }

    public void setBadgeDrawables(SparseArray<BadgeDrawable> sparseArray) {
        this.q = sparseArray;
        o72[] o72VarArr = this.f;
        if (o72VarArr != null) {
            for (o72 o72Var : o72VarArr) {
                o72Var.setBadge(sparseArray.get(o72Var.getId()));
            }
        }
    }

    public void setIconTintList(@Nullable ColorStateList colorStateList) {
        this.i = colorStateList;
        o72[] o72VarArr = this.f;
        if (o72VarArr != null) {
            for (o72 o72Var : o72VarArr) {
                o72Var.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(@Nullable ColorStateList colorStateList) {
        this.D = colorStateList;
        o72[] o72VarArr = this.f;
        if (o72VarArr != null) {
            for (o72 o72Var : o72VarArr) {
                o72Var.setActiveIndicatorDrawable(c());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.y = z;
        o72[] o72VarArr = this.f;
        if (o72VarArr != null) {
            for (o72 o72Var : o72VarArr) {
                o72Var.setActiveIndicatorEnabled(z);
            }
        }
    }

    public void setItemActiveIndicatorHeight(@Px int i) {
        this.A = i;
        o72[] o72VarArr = this.f;
        if (o72VarArr != null) {
            for (o72 o72Var : o72VarArr) {
                o72Var.setActiveIndicatorHeight(i);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(@Px int i) {
        this.B = i;
        o72[] o72VarArr = this.f;
        if (o72VarArr != null) {
            for (o72 o72Var : o72VarArr) {
                o72Var.setActiveIndicatorMarginHorizontal(i);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(@Nullable g93 g93Var) {
        this.C = g93Var;
        o72[] o72VarArr = this.f;
        if (o72VarArr != null) {
            for (o72 o72Var : o72VarArr) {
                o72Var.setActiveIndicatorDrawable(c());
            }
        }
    }

    public void setItemActiveIndicatorWidth(@Px int i) {
        this.z = i;
        o72[] o72VarArr = this.f;
        if (o72VarArr != null) {
            for (o72 o72Var : o72VarArr) {
                o72Var.setActiveIndicatorWidth(i);
            }
        }
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.o = drawable;
        o72[] o72VarArr = this.f;
        if (o72VarArr != null) {
            for (o72 o72Var : o72VarArr) {
                o72Var.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.p = i;
        o72[] o72VarArr = this.f;
        if (o72VarArr != null) {
            for (o72 o72Var : o72VarArr) {
                o72Var.setItemBackground(i);
            }
        }
    }

    public void setItemIconSize(@Dimension int i) {
        this.j = i;
        o72[] o72VarArr = this.f;
        if (o72VarArr != null) {
            for (o72 o72Var : o72VarArr) {
                o72Var.setIconSize(i);
            }
        }
    }

    public void setItemPaddingBottom(@Px int i) {
        this.s = i;
        o72[] o72VarArr = this.f;
        if (o72VarArr != null) {
            for (o72 o72Var : o72VarArr) {
                o72Var.setItemPaddingBottom(i);
            }
        }
    }

    public void setItemPaddingTop(@Px int i) {
        this.r = i;
        o72[] o72VarArr = this.f;
        if (o72VarArr != null) {
            for (o72 o72Var : o72VarArr) {
                o72Var.setItemPaddingTop(i);
            }
        }
    }

    public void setItemTextAppearanceActive(@StyleRes int i) {
        this.n = i;
        o72[] o72VarArr = this.f;
        if (o72VarArr != null) {
            for (o72 o72Var : o72VarArr) {
                o72Var.setTextAppearanceActive(i);
                ColorStateList colorStateList = this.k;
                if (colorStateList != null) {
                    o72Var.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(@StyleRes int i) {
        this.m = i;
        o72[] o72VarArr = this.f;
        if (o72VarArr != null) {
            for (o72 o72Var : o72VarArr) {
                o72Var.setTextAppearanceInactive(i);
                ColorStateList colorStateList = this.k;
                if (colorStateList != null) {
                    o72Var.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.k = colorStateList;
        o72[] o72VarArr = this.f;
        if (o72VarArr != null) {
            for (o72 o72Var : o72VarArr) {
                o72Var.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.e = i;
    }

    public void setPresenter(@NonNull NavigationBarPresenter navigationBarPresenter) {
        this.E = navigationBarPresenter;
    }
}
