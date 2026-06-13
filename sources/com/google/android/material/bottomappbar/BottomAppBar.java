package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.MenuRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.motion.widget.Key;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import defpackage.b50;
import defpackage.e12;
import defpackage.g93;
import defpackage.jv3;
import defpackage.kv3;
import defpackage.mq;
import defpackage.nq;
import defpackage.ok3;
import defpackage.oq;
import defpackage.qq;
import defpackage.rq;
import defpackage.y02;
import defpackage.y53;
import defpackage.z02;
import defpackage.zn3;
import ir.mservices.mybook.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.AttachedBehavior {
    public static final /* synthetic */ int z = 0;

    @Nullable
    public Integer a;
    public final int b;
    public final z02 c;

    @Nullable
    public Animator d;

    @Nullable
    public Animator e;
    public int f;
    public int g;
    public boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    @MenuRes
    public int l;
    public boolean m;
    public boolean n;
    public Behavior o;
    public int p;
    public int q;
    public int r;

    @NonNull
    public a s;

    @NonNull
    public zn3<FloatingActionButton> y;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;
        public boolean b;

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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeInt(this.b ? 1 : 0);
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readInt();
            this.b = parcel.readInt() != 0;
        }
    }

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            BottomAppBar bottomAppBar = BottomAppBar.this;
            if (bottomAppBar.m) {
                return;
            }
            bottomAppBar.n(bottomAppBar.f, bottomAppBar.n);
        }
    }

    public class b implements zn3<FloatingActionButton> {
        public b() {
        }
    }

    public class c implements kv3.b {
        public c() {
        }

        @Override // kv3.b
        @NonNull
        public final WindowInsetsCompat a(View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull kv3.c cVar) {
            boolean z;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            if (bottomAppBar.i) {
                bottomAppBar.p = windowInsetsCompat.getSystemWindowInsetBottom();
            }
            BottomAppBar bottomAppBar2 = BottomAppBar.this;
            boolean z2 = false;
            if (bottomAppBar2.j) {
                z = bottomAppBar2.r != windowInsetsCompat.getSystemWindowInsetLeft();
                BottomAppBar.this.r = windowInsetsCompat.getSystemWindowInsetLeft();
            } else {
                z = false;
            }
            BottomAppBar bottomAppBar3 = BottomAppBar.this;
            if (bottomAppBar3.k) {
                boolean z3 = bottomAppBar3.q != windowInsetsCompat.getSystemWindowInsetRight();
                BottomAppBar.this.q = windowInsetsCompat.getSystemWindowInsetRight();
                z2 = z3;
            }
            if (z || z2) {
                BottomAppBar bottomAppBar4 = BottomAppBar.this;
                Animator animator = bottomAppBar4.e;
                if (animator != null) {
                    animator.cancel();
                }
                Animator animator2 = bottomAppBar4.d;
                if (animator2 != null) {
                    animator2.cancel();
                }
                BottomAppBar.this.p();
                BottomAppBar.this.o();
            }
            return windowInsetsCompat;
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            BottomAppBar bottomAppBar = BottomAppBar.this;
            int i = BottomAppBar.z;
            bottomAppBar.getClass();
            BottomAppBar bottomAppBar2 = BottomAppBar.this;
            bottomAppBar2.m = false;
            bottomAppBar2.e = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            BottomAppBar.this.getClass();
        }
    }

    public BottomAppBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomAppBarStyle);
    }

    @Nullable
    private ActionMenuView getActionMenuView() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return l(this.f);
    }

    private float getFabTranslationY() {
        return -getTopEdgeTreatment().e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public rq getTopEdgeTreatment() {
        return (rq) this.c.a.a.i;
    }

    @Nullable
    public ColorStateList getBackgroundTint() {
        return this.c.a.f;
    }

    @Dimension
    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().e;
    }

    public int getFabAlignmentMode() {
        return this.f;
    }

    public int getFabAnimationMode() {
        return this.g;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().c;
    }

    @Dimension
    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().b;
    }

    public boolean getHideOnScroll() {
        return this.h;
    }

    @Nullable
    public final FloatingActionButton i() {
        View viewJ = j();
        if (viewJ instanceof FloatingActionButton) {
            return (FloatingActionButton) viewJ;
        }
        return null;
    }

    @Nullable
    public final View j() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).getDependents(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    public final int k(@NonNull ActionMenuView actionMenuView, int i, boolean z2) {
        if (i != 1 || !z2) {
            return 0;
        }
        boolean zF = kv3.f(this);
        int measuredWidth = zF ? getMeasuredWidth() : 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if ((childAt.getLayoutParams() instanceof Toolbar.LayoutParams) && (((Toolbar.LayoutParams) childAt.getLayoutParams()).gravity & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK) == 8388611) {
                measuredWidth = zF ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        return measuredWidth - ((zF ? actionMenuView.getRight() : actionMenuView.getLeft()) + (zF ? this.q : -this.r));
    }

    public final float l(int i) {
        boolean zF = kv3.f(this);
        if (i == 1) {
            return ((getMeasuredWidth() / 2) - (this.b + (zF ? this.r : this.q))) * (zF ? -1 : 1);
        }
        return 0.0f;
    }

    public final boolean m() {
        FloatingActionButton floatingActionButtonI = i();
        return floatingActionButtonI != null && floatingActionButtonI.k();
    }

    public final void n(int i, boolean z2) {
        if (!ViewCompat.isLaidOut(this)) {
            this.m = false;
            int i2 = this.l;
            if (i2 != 0) {
                this.l = 0;
                getMenu().clear();
                inflateMenu(i2);
                return;
            }
            return;
        }
        Animator animator = this.e;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!m()) {
            i = 0;
            z2 = false;
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, Key.ALPHA, 1.0f);
            if (Math.abs(actionMenuView.getTranslationX() - k(actionMenuView, i, z2)) > 1.0f) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, Key.ALPHA, 0.0f);
                objectAnimatorOfFloat2.addListener(new oq(this, actionMenuView, i, z2));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(150L);
                animatorSet.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
                arrayList.add(animatorSet);
            } else if (actionMenuView.getAlpha() < 1.0f) {
                arrayList.add(objectAnimatorOfFloat);
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(arrayList);
        this.e = animatorSet2;
        animatorSet2.addListener(new d());
        this.e.start();
    }

    public final void o() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.e != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (m()) {
            actionMenuView.setTranslationX(k(actionMenuView, this.f, this.n));
        } else {
            actionMenuView.setTranslationX(k(actionMenuView, 0, false));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        y53.o(this, this.c);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        super.onLayout(z2, i, i2, i3, i4);
        if (z2) {
            Animator animator = this.e;
            if (animator != null) {
                animator.cancel();
            }
            Animator animator2 = this.d;
            if (animator2 != null) {
                animator2.cancel();
            }
            p();
        }
        o();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f = savedState.a;
        this.n = savedState.b;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    @NonNull
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.f;
        savedState.b = this.n;
        return savedState;
    }

    public final void p() {
        getTopEdgeTreatment().f = getFabTranslationX();
        View viewJ = j();
        this.c.s((this.n && m()) ? 1.0f : 0.0f);
        if (viewJ != null) {
            viewJ.setTranslationY(getFabTranslationY());
            viewJ.setTranslationX(getFabTranslationX());
        }
    }

    public final boolean q(@Px int i) {
        float f = i;
        if (f == getTopEdgeTreatment().d) {
            return false;
        }
        getTopEdgeTreatment().d = f;
        this.c.invalidateSelf();
        return true;
    }

    public void setBackgroundTint(@Nullable ColorStateList colorStateList) {
        DrawableCompat.setTintList(this.c, colorStateList);
    }

    public void setCradleVerticalOffset(@Dimension float f) {
        if (f != getCradleVerticalOffset()) {
            getTopEdgeTreatment().x(f);
            this.c.invalidateSelf();
            p();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        this.c.q(f);
        z02 z02Var = this.c;
        int iL = z02Var.a.q - z02Var.l();
        Behavior behavior = getBehavior();
        behavior.c = iL;
        if (behavior.b == 1) {
            setTranslationY(behavior.a + iL);
        }
    }

    public void setFabAlignmentMode(int i) {
        this.l = 0;
        this.m = true;
        n(i, this.n);
        if (this.f != i && ViewCompat.isLaidOut(this)) {
            Animator animator = this.d;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            if (this.g == 1) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(i(), Key.TRANSLATION_X, l(i));
                objectAnimatorOfFloat.setDuration(300L);
                arrayList.add(objectAnimatorOfFloat);
            } else {
                FloatingActionButton floatingActionButtonI = i();
                if (floatingActionButtonI != null && !floatingActionButtonI.j()) {
                    floatingActionButtonI.i(new nq(this, i), true);
                }
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            this.d = animatorSet;
            animatorSet.addListener(new mq(this));
            this.d.start();
        }
        this.f = i;
    }

    public void setFabAnimationMode(int i) {
        this.g = i;
    }

    public void setFabCornerSize(@Dimension float f) {
        if (f != getTopEdgeTreatment().g) {
            getTopEdgeTreatment().g = f;
            this.c.invalidateSelf();
        }
    }

    public void setFabCradleMargin(@Dimension float f) {
        if (f != getFabCradleMargin()) {
            getTopEdgeTreatment().c = f;
            this.c.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(@Dimension float f) {
        if (f != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().b = f;
            this.c.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z2) {
        this.h = z2;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable drawable) {
        if (drawable != null && this.a != null) {
            drawable = DrawableCompat.wrap(drawable.mutate());
            DrawableCompat.setTint(drawable, this.a.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(@ColorInt int i) {
        this.a = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public BottomAppBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(e12.a(context, attributeSet, i, 2132017949), attributeSet, i);
        z02 z02Var = new z02();
        this.c = z02Var;
        this.l = 0;
        this.m = false;
        this.n = true;
        this.s = new a();
        this.y = new b();
        Context context2 = getContext();
        TypedArray typedArrayD = ok3.d(context2, attributeSet, b50.h, i, 2132017949, new int[0]);
        ColorStateList colorStateListA = y02.a(context2, typedArrayD, 0);
        if (typedArrayD.hasValue(8)) {
            setNavigationIconTint(typedArrayD.getColor(8, -1));
        }
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(1, 0);
        float dimensionPixelOffset = typedArrayD.getDimensionPixelOffset(4, 0);
        float dimensionPixelOffset2 = typedArrayD.getDimensionPixelOffset(5, 0);
        float dimensionPixelOffset3 = typedArrayD.getDimensionPixelOffset(6, 0);
        this.f = typedArrayD.getInt(2, 0);
        this.g = typedArrayD.getInt(3, 0);
        this.h = typedArrayD.getBoolean(7, false);
        this.i = typedArrayD.getBoolean(9, false);
        this.j = typedArrayD.getBoolean(10, false);
        this.k = typedArrayD.getBoolean(11, false);
        typedArrayD.recycle();
        this.b = getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fabOffsetEndMode);
        rq rqVar = new rq(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        g93.a aVar = new g93.a();
        aVar.i = rqVar;
        z02Var.setShapeAppearanceModel(new g93(aVar));
        z02Var.w();
        z02Var.t(Paint.Style.FILL);
        z02Var.o(context2);
        setElevation(dimensionPixelSize);
        DrawableCompat.setTintList(z02Var, colorStateListA);
        ViewCompat.setBackground(this, z02Var);
        c cVar = new c();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b50.D, i, 2132017949);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        kv3.a(this, new jv3(z2, z3, z4, cVar));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NonNull
    public Behavior getBehavior() {
        if (this.o == null) {
            this.o = new Behavior();
        }
        return this.o;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        @NonNull
        public final Rect e;
        public WeakReference<BottomAppBar> f;
        public int g;
        public final a h;

        public class a implements View.OnLayoutChangeListener {
            public a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                BottomAppBar bottomAppBar = Behavior.this.f.get();
                if (bottomAppBar == null || !(view instanceof FloatingActionButton)) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                Rect rect = Behavior.this.e;
                rect.set(0, 0, floatingActionButton.getMeasuredWidth(), floatingActionButton.getMeasuredHeight());
                floatingActionButton.l(rect);
                int iHeight = Behavior.this.e.height();
                bottomAppBar.q(iHeight);
                bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().e.a(new RectF(Behavior.this.e)));
                CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
                if (Behavior.this.g == 0) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fab_bottom_margin) - ((floatingActionButton.getMeasuredHeight() - iHeight) / 2));
                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = bottomAppBar.getRightInset();
                    if (kv3.f(floatingActionButton)) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin += bottomAppBar.b;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin += bottomAppBar.b;
                    }
                }
            }
        }

        public Behavior() {
            this.h = new a();
            this.e = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            this.f = new WeakReference<>(bottomAppBar);
            int i2 = BottomAppBar.z;
            View viewJ = bottomAppBar.j();
            if (viewJ != null && !ViewCompat.isLaidOut(viewJ)) {
                CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) viewJ.getLayoutParams();
                layoutParams.anchorGravity = 49;
                this.g = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                if (viewJ instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewJ;
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(R.animator.mtrl_fab_show_motion_spec);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(R.animator.mtrl_fab_hide_motion_spec);
                    }
                    floatingActionButton.addOnLayoutChangeListener(this.h);
                    floatingActionButton.d(bottomAppBar.s);
                    floatingActionButton.e(new qq(bottomAppBar));
                    floatingActionButton.f(bottomAppBar.y);
                }
                bottomAppBar.p();
            }
            coordinatorLayout.onLayoutChild(bottomAppBar, i);
            return super.onLayoutChild(coordinatorLayout, bottomAppBar, i);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean onStartNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2, @NonNull View view3, int i, int i2) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            return bottomAppBar.getHideOnScroll() && super.onStartNestedScroll(coordinatorLayout, bottomAppBar, view2, view3, i, i2);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.h = new a();
            this.e = new Rect();
        }
    }
}
