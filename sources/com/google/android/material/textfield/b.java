package com.google.android.material.textfield;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.et;
import defpackage.g93;
import defpackage.j02;
import defpackage.j8;
import defpackage.lk3;
import defpackage.oq0;
import defpackage.po0;
import defpackage.qo0;
import defpackage.ro0;
import defpackage.z02;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends oq0 {
    public static final boolean r;
    public final a e;
    public final c f;
    public final d g;
    public final e h;

    @SuppressLint({"ClickableViewAccessibility"})
    public final f i;
    public boolean j;
    public boolean k;
    public long l;
    public StateListDrawable m;
    public z02 n;

    @Nullable
    public AccessibilityManager o;
    public ValueAnimator p;
    public ValueAnimator q;

    public class a extends lk3 {

        /* JADX INFO: renamed from: com.google.android.material.textfield.b$a$a, reason: collision with other inner class name */
        public class RunnableC0086a implements Runnable {
            public final /* synthetic */ AutoCompleteTextView a;

            public RunnableC0086a(AutoCompleteTextView autoCompleteTextView) {
                this.a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean zIsPopupShowing = this.a.isPopupShowing();
                b.f(b.this, zIsPopupShowing);
                b.this.j = zIsPopupShowing;
            }
        }

        public a() {
        }

        @Override // defpackage.lk3, android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            AutoCompleteTextView autoCompleteTextViewD = b.d(b.this.a.getEditText());
            if (b.this.o.isTouchExplorationEnabled() && b.e(autoCompleteTextViewD) && !b.this.c.hasFocus()) {
                autoCompleteTextViewD.dismissDropDown();
            }
            autoCompleteTextViewD.post(new RunnableC0086a(autoCompleteTextViewD));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.b$b, reason: collision with other inner class name */
    public class C0087b implements ValueAnimator.AnimatorUpdateListener {
        public C0087b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            b.this.c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public class c implements View.OnFocusChangeListener {
        public c() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z) {
            b.this.a.setEndIconActivated(z);
            if (z) {
                return;
            }
            b.f(b.this, false);
            b.this.j = false;
        }
    }

    public class d extends TextInputLayout.e {
        public d(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.e, androidx.core.view.AccessibilityDelegateCompat
        public final void onInitializeAccessibilityNodeInfo(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            if (!b.e(b.this.a.getEditText())) {
                accessibilityNodeInfoCompat.setClassName(Spinner.class.getName());
            }
            if (accessibilityNodeInfoCompat.isShowingHintText()) {
                accessibilityNodeInfoCompat.setHintText(null);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void onPopulateAccessibilityEvent(View view, @NonNull AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            AutoCompleteTextView autoCompleteTextViewD = b.d(b.this.a.getEditText());
            if (accessibilityEvent.getEventType() == 1 && b.this.o.isTouchExplorationEnabled() && !b.e(b.this.a.getEditText())) {
                b.g(b.this, autoCompleteTextViewD);
            }
        }
    }

    public class e implements TextInputLayout.f {
        public e() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public final void a(@NonNull TextInputLayout textInputLayout) {
            AutoCompleteTextView autoCompleteTextViewD = b.d(textInputLayout.getEditText());
            b bVar = b.this;
            bVar.getClass();
            if (b.r) {
                int boxBackgroundMode = bVar.a.getBoxBackgroundMode();
                if (boxBackgroundMode == 2) {
                    autoCompleteTextViewD.setDropDownBackgroundDrawable(bVar.n);
                } else if (boxBackgroundMode == 1) {
                    autoCompleteTextViewD.setDropDownBackgroundDrawable(bVar.m);
                }
            }
            b.h(b.this, autoCompleteTextViewD);
            b.i(b.this, autoCompleteTextViewD);
            autoCompleteTextViewD.setThreshold(0);
            autoCompleteTextViewD.removeTextChangedListener(b.this.e);
            autoCompleteTextViewD.addTextChangedListener(b.this.e);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (!(autoCompleteTextViewD.getKeyListener() != null)) {
                ViewCompat.setImportantForAccessibility(b.this.c, 2);
            }
            textInputLayout.setTextInputAccessibilityDelegate(b.this.g);
            textInputLayout.setEndIconVisible(true);
        }
    }

    public class f implements TextInputLayout.g {

        public class a implements Runnable {
            public final /* synthetic */ AutoCompleteTextView a;

            public a(AutoCompleteTextView autoCompleteTextView) {
                this.a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.removeTextChangedListener(b.this.e);
            }
        }

        public f() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public final void a(@NonNull TextInputLayout textInputLayout, int i) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView == null || i != 3) {
                return;
            }
            autoCompleteTextView.post(new a(autoCompleteTextView));
            if (autoCompleteTextView.getOnFocusChangeListener() == b.this.f) {
                autoCompleteTextView.setOnFocusChangeListener(null);
            }
            autoCompleteTextView.setOnTouchListener(null);
            if (b.r) {
                autoCompleteTextView.setOnDismissListener(null);
            }
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b.g(b.this, (AutoCompleteTextView) b.this.a.getEditText());
        }
    }

    static {
        r = Build.VERSION.SDK_INT >= 21;
    }

    public b(@NonNull TextInputLayout textInputLayout, @DrawableRes int i) {
        super(textInputLayout, i);
        this.e = new a();
        this.f = new c();
        this.g = new d(this.a);
        this.h = new e();
        this.i = new f();
        this.j = false;
        this.k = false;
        this.l = Long.MAX_VALUE;
    }

    public static AutoCompleteTextView d(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    public static boolean e(EditText editText) {
        return editText.getKeyListener() != null;
    }

    public static void f(b bVar, boolean z) {
        if (bVar.k != z) {
            bVar.k = z;
            bVar.q.cancel();
            bVar.p.start();
        }
    }

    public static void g(b bVar, AutoCompleteTextView autoCompleteTextView) {
        bVar.getClass();
        if (autoCompleteTextView == null) {
            return;
        }
        if (bVar.l()) {
            bVar.j = false;
        }
        if (bVar.j) {
            bVar.j = false;
            return;
        }
        if (r) {
            boolean z = bVar.k;
            boolean z2 = !z;
            if (z != z2) {
                bVar.k = z2;
                bVar.q.cancel();
                bVar.p.start();
            }
        } else {
            bVar.k = !bVar.k;
            bVar.c.toggle();
        }
        if (!bVar.k) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    public static void h(b bVar, AutoCompleteTextView autoCompleteTextView) {
        LayerDrawable layerDrawable;
        bVar.getClass();
        if (autoCompleteTextView.getKeyListener() != null) {
            return;
        }
        int boxBackgroundMode = bVar.a.getBoxBackgroundMode();
        z02 boxBackground = bVar.a.getBoxBackground();
        int iF = et.f(autoCompleteTextView, R.attr.colorControlHighlight);
        int[][] iArr = {new int[]{android.R.attr.state_pressed}, new int[0]};
        if (boxBackgroundMode == 2) {
            int iF2 = et.f(autoCompleteTextView, R.attr.colorSurface);
            z02 z02Var = new z02(boxBackground.a.a);
            int iG = et.g(iF, iF2, 0.1f);
            z02Var.r(new ColorStateList(iArr, new int[]{iG, 0}));
            if (r) {
                z02Var.setTint(iF2);
                ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iG, iF2});
                z02 z02Var2 = new z02(boxBackground.a.a);
                z02Var2.setTint(-1);
                layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, z02Var, z02Var2), boxBackground});
            } else {
                layerDrawable = new LayerDrawable(new Drawable[]{z02Var, boxBackground});
            }
            ViewCompat.setBackground(autoCompleteTextView, layerDrawable);
            return;
        }
        if (boxBackgroundMode == 1) {
            int boxBackgroundColor = bVar.a.getBoxBackgroundColor();
            int[] iArr2 = {et.g(iF, boxBackgroundColor, 0.1f), boxBackgroundColor};
            if (r) {
                ViewCompat.setBackground(autoCompleteTextView, new RippleDrawable(new ColorStateList(iArr, iArr2), boxBackground, boxBackground));
                return;
            }
            z02 z02Var3 = new z02(boxBackground.a.a);
            z02Var3.r(new ColorStateList(iArr, iArr2));
            LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{boxBackground, z02Var3});
            int paddingStart = ViewCompat.getPaddingStart(autoCompleteTextView);
            int paddingTop = autoCompleteTextView.getPaddingTop();
            int paddingEnd = ViewCompat.getPaddingEnd(autoCompleteTextView);
            int paddingBottom = autoCompleteTextView.getPaddingBottom();
            ViewCompat.setBackground(autoCompleteTextView, layerDrawable2);
            ViewCompat.setPaddingRelative(autoCompleteTextView, paddingStart, paddingTop, paddingEnd, paddingBottom);
        }
    }

    public static void i(b bVar, AutoCompleteTextView autoCompleteTextView) {
        bVar.getClass();
        autoCompleteTextView.setOnTouchListener(new po0(bVar, autoCompleteTextView));
        autoCompleteTextView.setOnFocusChangeListener(bVar.f);
        if (r) {
            autoCompleteTextView.setOnDismissListener(new qo0(bVar));
        }
    }

    @Override // defpackage.oq0
    public final void a() {
        float dimensionPixelOffset = this.b.getResources().getDimensionPixelOffset(R.dimen.mtrl_shape_corner_size_small_component);
        float dimensionPixelOffset2 = this.b.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        int dimensionPixelOffset3 = this.b.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        z02 z02VarK = k(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        z02 z02VarK2 = k(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.n = z02VarK;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.m = stateListDrawable;
        stateListDrawable.addState(new int[]{android.R.attr.state_above_anchor}, z02VarK);
        this.m.addState(new int[0], z02VarK2);
        int i = this.d;
        if (i == 0) {
            i = r ? R.drawable.mtrl_dropdown_arrow : R.drawable.mtrl_ic_arrow_drop_down;
        }
        this.a.setEndIconDrawable(i);
        TextInputLayout textInputLayout = this.a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.exposed_dropdown_menu_content_description));
        this.a.setEndIconOnClickListener(new g());
        this.a.a(this.h);
        this.a.b(this.i);
        this.q = j(67, 0.0f, 1.0f);
        ValueAnimator valueAnimatorJ = j(50, 1.0f, 0.0f);
        this.p = valueAnimatorJ;
        valueAnimatorJ.addListener(new ro0(this));
        this.o = (AccessibilityManager) this.b.getSystemService("accessibility");
    }

    @Override // defpackage.oq0
    public final boolean b(int i) {
        return i != 0;
    }

    public final ValueAnimator j(int i, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(j8.a);
        valueAnimatorOfFloat.setDuration(i);
        valueAnimatorOfFloat.addUpdateListener(new C0087b());
        return valueAnimatorOfFloat;
    }

    public final z02 k(float f2, float f3, float f4, int i) {
        g93.a aVar = new g93.a();
        aVar.i(f2);
        aVar.k(f2);
        aVar.e(f3);
        aVar.g(f3);
        g93 g93VarA = aVar.a();
        Context context = this.b;
        Paint paint = z02.C;
        int iB = j02.b(context, R.attr.colorSurface, z02.class.getSimpleName());
        z02 z02Var = new z02();
        z02Var.o(context);
        z02Var.r(ColorStateList.valueOf(iB));
        z02Var.q(f4);
        z02Var.setShapeAppearanceModel(g93VarA);
        z02.b bVar = z02Var.a;
        if (bVar.h == null) {
            bVar.h = new Rect();
        }
        z02Var.a.h.set(0, i, 0, i);
        z02Var.invalidateSelf();
        return z02Var;
    }

    public final boolean l() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.l;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }
}
