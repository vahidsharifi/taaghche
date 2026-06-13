package com.google.android.material.textfield;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.DrawableUtils;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.text.BidiFormatter;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.transition.Fade;
import androidx.transition.TransitionManager;
import com.google.android.material.internal.CheckableImageButton;
import defpackage.b50;
import defpackage.di1;
import defpackage.e12;
import defpackage.g93;
import defpackage.j8;
import defpackage.kc0;
import defpackage.kv3;
import defpackage.lj0;
import defpackage.n92;
import defpackage.o12;
import defpackage.ok3;
import defpackage.oq0;
import defpackage.p12;
import defpackage.sc0;
import defpackage.y02;
import defpackage.z02;
import ir.mservices.mybook.R;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public class TextInputLayout extends LinearLayout {

    @Nullable
    public Fade A;
    public ColorStateList A0;

    @Nullable
    public ColorStateList B;
    public ColorStateList B0;

    @Nullable
    public ColorStateList C;
    public ColorStateList C0;

    @Nullable
    public CharSequence D;

    @ColorInt
    public int D0;

    @NonNull
    public final AppCompatTextView E;

    @ColorInt
    public int E0;

    @Nullable
    public CharSequence F;

    @ColorInt
    public int F0;

    @NonNull
    public final AppCompatTextView G;
    public ColorStateList G0;
    public boolean H;

    @ColorInt
    public int H0;
    public CharSequence I;

    @ColorInt
    public int I0;
    public boolean J;

    @ColorInt
    public int J0;

    @Nullable
    public z02 K;

    @ColorInt
    public int K0;

    @Nullable
    public z02 L;

    @ColorInt
    public int L0;

    @NonNull
    public g93 M;
    public boolean M0;
    public final int N;
    public final com.google.android.material.internal.a N0;
    public int O;
    public boolean O0;
    public int P;
    public boolean P0;
    public int Q;
    public ValueAnimator Q0;
    public int R;
    public boolean R0;
    public int S;
    public boolean S0;
    public int T;

    @ColorInt
    public int U;

    @ColorInt
    public int V;
    public final Rect W;

    @NonNull
    public final FrameLayout a;
    public final Rect a0;

    @NonNull
    public final LinearLayout b;
    public final RectF b0;

    @NonNull
    public final LinearLayout c;
    public Typeface c0;

    @NonNull
    public final FrameLayout d;

    @NonNull
    public final CheckableImageButton d0;
    public EditText e;
    public ColorStateList e0;
    public CharSequence f;
    public boolean f0;
    public int g;
    public PorterDuff.Mode g0;
    public int h;
    public boolean h0;
    public final di1 i;

    @Nullable
    public ColorDrawable i0;
    public boolean j;
    public int j0;
    public int k;
    public View.OnLongClickListener k0;
    public boolean l;
    public final LinkedHashSet<f> l0;

    @Nullable
    public AppCompatTextView m;
    public int m0;
    public int n;
    public final SparseArray<oq0> n0;
    public int o;

    @NonNull
    public final CheckableImageButton o0;
    public CharSequence p;
    public final LinkedHashSet<g> p0;
    public boolean q;
    public ColorStateList q0;
    public AppCompatTextView r;
    public boolean r0;

    @Nullable
    public ColorStateList s;
    public PorterDuff.Mode s0;
    public boolean t0;

    @Nullable
    public ColorDrawable u0;
    public int v0;
    public Drawable w0;
    public View.OnLongClickListener x0;
    public int y;
    public View.OnLongClickListener y0;

    @Nullable
    public Fade z;

    @NonNull
    public final CheckableImageButton z0;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        @Nullable
        public CharSequence a;
        public boolean b;

        @Nullable
        public CharSequence c;

        @Nullable
        public CharSequence d;

        @Nullable
        public CharSequence e;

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

        @NonNull
        public final String toString() {
            StringBuilder sbA = p12.a("TextInputLayout.SavedState{");
            sbA.append(Integer.toHexString(System.identityHashCode(this)));
            sbA.append(" error=");
            sbA.append((Object) this.a);
            sbA.append(" hint=");
            sbA.append((Object) this.c);
            sbA.append(" helperText=");
            sbA.append((Object) this.d);
            sbA.append(" placeholderText=");
            sbA.append((Object) this.e);
            sbA.append("}");
            return sbA.toString();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.a, parcel, i);
            parcel.writeInt(this.b ? 1 : 0);
            TextUtils.writeToParcel(this.c, parcel, i);
            TextUtils.writeToParcel(this.d, parcel, i);
            TextUtils.writeToParcel(this.e, parcel, i);
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.b = parcel.readInt() == 1;
            this.c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.d = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.e = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        }
    }

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@NonNull Editable editable) {
            TextInputLayout.this.D(!r0.S0, false);
            TextInputLayout textInputLayout = TextInputLayout.this;
            if (textInputLayout.j) {
                textInputLayout.y(editable.length());
            }
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.q) {
                textInputLayout2.E(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextInputLayout.this.o0.performClick();
            TextInputLayout.this.o0.jumpDrawablesToCurrentState();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextInputLayout.this.e.requestLayout();
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            TextInputLayout.this.N0.z(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends AccessibilityDelegateCompat {
        public final TextInputLayout a;

        public e(@NonNull TextInputLayout textInputLayout) {
            this.a = textInputLayout;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            EditText editText = this.a.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.a.getHint();
            CharSequence error = this.a.getError();
            CharSequence placeholderText = this.a.getPlaceholderText();
            int counterMaxLength = this.a.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.a.getCounterOverflowDescription();
            boolean z = !TextUtils.isEmpty(text);
            boolean z2 = !TextUtils.isEmpty(hint);
            boolean z3 = !this.a.M0;
            boolean z4 = !TextUtils.isEmpty(error);
            boolean z5 = z4 || !TextUtils.isEmpty(counterOverflowDescription);
            String string = z2 ? hint.toString() : "";
            if (z) {
                accessibilityNodeInfoCompat.setText(text);
            } else if (!TextUtils.isEmpty(string)) {
                accessibilityNodeInfoCompat.setText(string);
                if (z3 && placeholderText != null) {
                    accessibilityNodeInfoCompat.setText(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                accessibilityNodeInfoCompat.setText(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    accessibilityNodeInfoCompat.setHintText(string);
                } else {
                    if (z) {
                        string = ((Object) text) + ", " + string;
                    }
                    accessibilityNodeInfoCompat.setText(string);
                }
                accessibilityNodeInfoCompat.setShowingHintText(!z);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            accessibilityNodeInfoCompat.setMaxTextLength(counterMaxLength);
            if (z5) {
                if (!z4) {
                    error = counterOverflowDescription;
                }
                accessibilityNodeInfoCompat.setError(error);
            }
            if (Build.VERSION.SDK_INT < 17 || editText == null) {
                return;
            }
            editText.setLabelFor(R.id.textinput_helper_text);
        }
    }

    public interface f {
        void a(@NonNull TextInputLayout textInputLayout);
    }

    public interface g {
        void a(@NonNull TextInputLayout textInputLayout, int i);
    }

    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textInputStyle);
    }

    private oq0 getEndIconDelegate() {
        oq0 oq0Var = this.n0.get(this.m0);
        return oq0Var != null ? oq0Var : this.n0.get(0);
    }

    @Nullable
    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.z0.getVisibility() == 0) {
            return this.z0;
        }
        if (l() && n()) {
            return this.o0;
        }
        return null;
    }

    public static void q(@NonNull ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                q((ViewGroup) childAt, z);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.e != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.m0 != 3) {
            boolean z = editText instanceof TextInputEditText;
        }
        this.e = editText;
        setMinWidth(this.g);
        setMaxWidth(this.h);
        o();
        setTextInputAccessibilityDelegate(new e(this));
        this.N0.D(this.e.getTypeface());
        com.google.android.material.internal.a aVar = this.N0;
        float textSize = this.e.getTextSize();
        if (aVar.m != textSize) {
            aVar.m = textSize;
            aVar.o(false);
        }
        int gravity = this.e.getGravity();
        this.N0.s((gravity & (-113)) | 48);
        this.N0.x(gravity);
        this.e.addTextChangedListener(new a());
        if (this.B0 == null) {
            this.B0 = this.e.getHintTextColors();
        }
        if (this.H) {
            if (TextUtils.isEmpty(this.I)) {
                CharSequence hint = this.e.getHint();
                this.f = hint;
                setHint(hint);
                this.e.setHint((CharSequence) null);
            }
            this.J = true;
        }
        if (this.m != null) {
            y(this.e.getText().length());
        }
        B();
        this.i.b();
        this.b.bringToFront();
        this.c.bringToFront();
        this.d.bringToFront();
        this.z0.bringToFront();
        Iterator<f> it = this.l0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
        F();
        I();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        D(false, true);
    }

    private void setErrorIconVisible(boolean z) {
        this.z0.setVisibility(z ? 0 : 8);
        this.d.setVisibility(z ? 8 : 0);
        I();
        if (l()) {
            return;
        }
        A();
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.I)) {
            return;
        }
        this.I = charSequence;
        this.N0.C(charSequence);
        if (this.M0) {
            return;
        }
        p();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.q == z) {
            return;
        }
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.r = appCompatTextView;
            appCompatTextView.setId(R.id.textinput_placeholder);
            Fade fade = new Fade();
            fade.setDuration(87L);
            LinearInterpolator linearInterpolator = j8.a;
            fade.setInterpolator(linearInterpolator);
            this.z = fade;
            fade.setStartDelay(67L);
            Fade fade2 = new Fade();
            fade2.setDuration(87L);
            fade2.setInterpolator(linearInterpolator);
            this.A = fade2;
            ViewCompat.setAccessibilityLiveRegion(this.r, 1);
            setPlaceholderTextAppearance(this.y);
            setPlaceholderTextColor(this.s);
            AppCompatTextView appCompatTextView2 = this.r;
            if (appCompatTextView2 != null) {
                this.a.addView(appCompatTextView2);
                this.r.setVisibility(0);
            }
        } else {
            AppCompatTextView appCompatTextView3 = this.r;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setVisibility(8);
            }
            this.r = null;
        }
        this.q = z;
    }

    public static void t(@NonNull CheckableImageButton checkableImageButton, @Nullable View.OnLongClickListener onLongClickListener) {
        boolean zHasOnClickListeners = ViewCompat.hasOnClickListeners(checkableImageButton);
        boolean z = onLongClickListener != null;
        boolean z2 = zHasOnClickListeners || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z);
        ViewCompat.setImportantForAccessibility(checkableImageButton, z2 ? 1 : 2);
    }

    public static void u(@NonNull CheckableImageButton checkableImageButton, @Nullable View.OnClickListener onClickListener, @Nullable View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        t(checkableImageButton, onLongClickListener);
    }

    public static void v(@NonNull CheckableImageButton checkableImageButton, @Nullable View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        t(checkableImageButton, onLongClickListener);
    }

    public final boolean A() {
        boolean z;
        if (this.e == null) {
            return false;
        }
        boolean z2 = true;
        if (!(getStartIconDrawable() == null && this.D == null) && this.b.getMeasuredWidth() > 0) {
            int measuredWidth = this.b.getMeasuredWidth() - this.e.getPaddingLeft();
            if (this.i0 == null || this.j0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.i0 = colorDrawable;
                this.j0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] compoundDrawablesRelative = TextViewCompat.getCompoundDrawablesRelative(this.e);
            Drawable drawable = compoundDrawablesRelative[0];
            ColorDrawable colorDrawable2 = this.i0;
            if (drawable != colorDrawable2) {
                TextViewCompat.setCompoundDrawablesRelative(this.e, colorDrawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z = true;
            }
            z = false;
        } else {
            if (this.i0 != null) {
                Drawable[] compoundDrawablesRelative2 = TextViewCompat.getCompoundDrawablesRelative(this.e);
                TextViewCompat.setCompoundDrawablesRelative(this.e, null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.i0 = null;
                z = true;
            }
            z = false;
        }
        if ((this.z0.getVisibility() == 0 || ((l() && n()) || this.F != null)) && this.c.getMeasuredWidth() > 0) {
            int measuredWidth2 = this.G.getMeasuredWidth() - this.e.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams()) + endIconToUpdateDummyDrawable.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative3 = TextViewCompat.getCompoundDrawablesRelative(this.e);
            ColorDrawable colorDrawable3 = this.u0;
            if (colorDrawable3 == null || this.v0 == measuredWidth2) {
                if (colorDrawable3 == null) {
                    ColorDrawable colorDrawable4 = new ColorDrawable();
                    this.u0 = colorDrawable4;
                    this.v0 = measuredWidth2;
                    colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable2 = compoundDrawablesRelative3[2];
                ColorDrawable colorDrawable5 = this.u0;
                if (drawable2 != colorDrawable5) {
                    this.w0 = compoundDrawablesRelative3[2];
                    TextViewCompat.setCompoundDrawablesRelative(this.e, compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], colorDrawable5, compoundDrawablesRelative3[3]);
                } else {
                    z2 = z;
                }
            } else {
                this.v0 = measuredWidth2;
                colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                TextViewCompat.setCompoundDrawablesRelative(this.e, compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.u0, compoundDrawablesRelative3[3]);
            }
        } else {
            if (this.u0 == null) {
                return z;
            }
            Drawable[] compoundDrawablesRelative4 = TextViewCompat.getCompoundDrawablesRelative(this.e);
            if (compoundDrawablesRelative4[2] == this.u0) {
                TextViewCompat.setCompoundDrawablesRelative(this.e, compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.w0, compoundDrawablesRelative4[3]);
            } else {
                z2 = z;
            }
            this.u0 = null;
        }
        return z2;
    }

    public final void B() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        EditText editText = this.e;
        if (editText == null || this.P != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (DrawableUtils.canSafelyMutateDrawable(background)) {
            background = background.mutate();
        }
        if (this.i.e()) {
            background.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(this.i.g(), PorterDuff.Mode.SRC_IN));
        } else if (this.l && (appCompatTextView = this.m) != null) {
            background.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(appCompatTextView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            DrawableCompat.clearColorFilter(background);
            this.e.refreshDrawableState();
        }
    }

    public final void C() {
        if (this.P != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.a.getLayoutParams();
            int iH = h();
            if (iH != layoutParams.topMargin) {
                layoutParams.topMargin = iH;
                this.a.requestLayout();
            }
        }
    }

    public final void D(boolean z, boolean z2) {
        ColorStateList colorStateList;
        AppCompatTextView appCompatTextView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.e;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.e;
        boolean z4 = editText2 != null && editText2.hasFocus();
        boolean zE = this.i.e();
        ColorStateList colorStateList2 = this.B0;
        if (colorStateList2 != null) {
            this.N0.r(colorStateList2);
            this.N0.w(this.B0);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.B0;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.L0) : this.L0;
            this.N0.r(ColorStateList.valueOf(colorForState));
            this.N0.w(ColorStateList.valueOf(colorForState));
        } else if (zE) {
            com.google.android.material.internal.a aVar = this.N0;
            AppCompatTextView appCompatTextView2 = this.i.l;
            aVar.r(appCompatTextView2 != null ? appCompatTextView2.getTextColors() : null);
        } else if (this.l && (appCompatTextView = this.m) != null) {
            this.N0.r(appCompatTextView.getTextColors());
        } else if (z4 && (colorStateList = this.C0) != null) {
            this.N0.r(colorStateList);
        }
        if (z3 || !this.O0 || (isEnabled() && z4)) {
            if (z2 || this.M0) {
                ValueAnimator valueAnimator = this.Q0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.Q0.cancel();
                }
                if (z && this.P0) {
                    c(1.0f);
                } else {
                    this.N0.z(1.0f);
                }
                this.M0 = false;
                if (i()) {
                    p();
                }
                EditText editText3 = this.e;
                E(editText3 != null ? editText3.getText().length() : 0);
                G();
                J();
                return;
            }
            return;
        }
        if (z2 || !this.M0) {
            ValueAnimator valueAnimator2 = this.Q0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.Q0.cancel();
            }
            if (z && this.P0) {
                c(0.0f);
            } else {
                this.N0.z(0.0f);
            }
            if (i() && (!((sc0) this.K).E.isEmpty()) && i()) {
                ((sc0) this.K).E(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.M0 = true;
            m();
            G();
            J();
        }
    }

    public final void E(int i) {
        if (i != 0 || this.M0) {
            m();
            return;
        }
        AppCompatTextView appCompatTextView = this.r;
        if (appCompatTextView == null || !this.q) {
            return;
        }
        appCompatTextView.setText(this.p);
        TransitionManager.beginDelayedTransition(this.a, this.z);
        this.r.setVisibility(0);
        this.r.bringToFront();
    }

    public final void F() {
        if (this.e == null) {
            return;
        }
        ViewCompat.setPaddingRelative(this.E, this.d0.getVisibility() == 0 ? 0 : ViewCompat.getPaddingStart(this.e), this.e.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), this.e.getCompoundPaddingBottom());
    }

    public final void G() {
        this.E.setVisibility((this.D == null || this.M0) ? 8 : 0);
        A();
    }

    public final void H(boolean z, boolean z2) {
        int defaultColor = this.G0.getDefaultColor();
        int colorForState = this.G0.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.G0.getColorForState(new int[]{android.R.attr.state_activated, android.R.attr.state_enabled}, defaultColor);
        if (z) {
            this.U = colorForState2;
        } else if (z2) {
            this.U = colorForState;
        } else {
            this.U = defaultColor;
        }
    }

    public final void I() {
        if (this.e == null) {
            return;
        }
        int paddingEnd = 0;
        if (!n()) {
            if (!(this.z0.getVisibility() == 0)) {
                paddingEnd = ViewCompat.getPaddingEnd(this.e);
            }
        }
        ViewCompat.setPaddingRelative(this.G, getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), this.e.getPaddingTop(), paddingEnd, this.e.getPaddingBottom());
    }

    public final void J() {
        int visibility = this.G.getVisibility();
        boolean z = (this.F == null || this.M0) ? false : true;
        this.G.setVisibility(z ? 0 : 8);
        if (visibility != this.G.getVisibility()) {
            getEndIconDelegate().c(z);
        }
        A();
    }

    public final void K() {
        AppCompatTextView appCompatTextView;
        EditText editText;
        EditText editText2;
        if (this.K == null || this.P == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.e) != null && editText2.hasFocus());
        boolean z3 = isHovered() || ((editText = this.e) != null && editText.isHovered());
        if (!isEnabled()) {
            this.U = this.L0;
        } else if (this.i.e()) {
            if (this.G0 != null) {
                H(z2, z3);
            } else {
                this.U = this.i.g();
            }
        } else if (!this.l || (appCompatTextView = this.m) == null) {
            if (z2) {
                this.U = this.F0;
            } else if (z3) {
                this.U = this.E0;
            } else {
                this.U = this.D0;
            }
        } else if (this.G0 != null) {
            H(z2, z3);
        } else {
            this.U = appCompatTextView.getCurrentTextColor();
        }
        if (getErrorIconDrawable() != null) {
            di1 di1Var = this.i;
            if (di1Var.k && di1Var.e()) {
                z = true;
            }
        }
        setErrorIconVisible(z);
        s(this.z0, this.A0);
        s(this.d0, this.e0);
        r();
        oq0 endIconDelegate = getEndIconDelegate();
        endIconDelegate.getClass();
        if (endIconDelegate instanceof com.google.android.material.textfield.b) {
            if (!this.i.e() || getEndIconDrawable() == null) {
                e();
            } else {
                Drawable drawableMutate = DrawableCompat.wrap(getEndIconDrawable()).mutate();
                DrawableCompat.setTint(drawableMutate, this.i.g());
                this.o0.setImageDrawable(drawableMutate);
            }
        }
        if (z2 && isEnabled()) {
            this.R = this.T;
        } else {
            this.R = this.S;
        }
        if (this.P == 2 && i() && !this.M0 && this.O != this.R) {
            if (i()) {
                ((sc0) this.K).E(0.0f, 0.0f, 0.0f, 0.0f);
            }
            p();
        }
        if (this.P == 1) {
            if (!isEnabled()) {
                this.V = this.I0;
            } else if (z3 && !z2) {
                this.V = this.K0;
            } else if (z2) {
                this.V = this.J0;
            } else {
                this.V = this.H0;
            }
        }
        d();
    }

    public final void a(@NonNull f fVar) {
        this.l0.add(fVar);
        if (this.e != null) {
            fVar.a(this);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(@NonNull View view, int i, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.a.addView(view, layoutParams2);
        this.a.setLayoutParams(layoutParams);
        C();
        setEditText((EditText) view);
    }

    public final void b(@NonNull g gVar) {
        this.p0.add(gVar);
    }

    @VisibleForTesting
    public final void c(float f2) {
        if (this.N0.c == f2) {
            return;
        }
        if (this.Q0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.Q0 = valueAnimator;
            valueAnimator.setInterpolator(j8.b);
            this.Q0.setDuration(167L);
            this.Q0.addUpdateListener(new d());
        }
        this.Q0.setFloatValues(this.N0.c, f2);
        this.Q0.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            r6 = this;
            z02 r0 = r6.K
            if (r0 != 0) goto L5
            return
        L5:
            g93 r1 = r6.M
            r0.setShapeAppearanceModel(r1)
            int r0 = r6.P
            r1 = 2
            r2 = -1
            r3 = 0
            r4 = 1
            if (r0 != r1) goto L21
            int r0 = r6.R
            if (r0 <= r2) goto L1c
            int r0 = r6.U
            if (r0 == 0) goto L1c
            r0 = 1
            goto L1d
        L1c:
            r0 = 0
        L1d:
            if (r0 == 0) goto L21
            r0 = 1
            goto L22
        L21:
            r0 = 0
        L22:
            if (r0 == 0) goto L2e
            z02 r0 = r6.K
            int r1 = r6.R
            float r1 = (float) r1
            int r5 = r6.U
            r0.x(r1, r5)
        L2e:
            int r0 = r6.V
            int r1 = r6.P
            if (r1 != r4) goto L45
            r0 = 2130969067(0x7f0401eb, float:1.7546805E38)
            android.content.Context r1 = r6.getContext()
            int r0 = defpackage.et.c(r1, r0, r3)
            int r1 = r6.V
            int r0 = androidx.core.graphics.ColorUtils.compositeColors(r1, r0)
        L45:
            r6.V = r0
            z02 r1 = r6.K
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r1.r(r0)
            int r0 = r6.m0
            r1 = 3
            if (r0 != r1) goto L5e
            android.widget.EditText r0 = r6.e
            android.graphics.drawable.Drawable r0 = r0.getBackground()
            r0.invalidateSelf()
        L5e:
            z02 r0 = r6.L
            if (r0 != 0) goto L63
            goto L7a
        L63:
            int r1 = r6.R
            if (r1 <= r2) goto L6c
            int r1 = r6.U
            if (r1 == 0) goto L6c
            r3 = 1
        L6c:
            if (r3 == 0) goto L77
            int r1 = r6.U
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            r0.r(r1)
        L77:
            r6.invalidate()
        L7a:
            r6.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.d():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public final void dispatchProvideAutofillStructure(@NonNull ViewStructure viewStructure, int i) {
        EditText editText = this.e;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.f != null) {
            boolean z = this.J;
            this.J = false;
            CharSequence hint = editText.getHint();
            this.e.setHint(this.f);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.e.setHint(hint);
                this.J = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        viewStructure.setChildCount(this.a.getChildCount());
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.e) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(@NonNull SparseArray<Parcelable> sparseArray) {
        this.S0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.S0 = false;
    }

    @Override // android.view.View
    public final void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.H) {
            this.N0.g(canvas);
        }
        z02 z02Var = this.L;
        if (z02Var != null) {
            Rect bounds = z02Var.getBounds();
            bounds.top = bounds.bottom - this.R;
            this.L.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.R0) {
            return;
        }
        this.R0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.N0;
        boolean zB = aVar != null ? aVar.B(drawableState) | false : false;
        if (this.e != null) {
            D(ViewCompat.isLaidOut(this) && isEnabled(), false);
        }
        B();
        K();
        if (zB) {
            invalidate();
        }
        this.R0 = false;
    }

    public final void e() {
        f(this.o0, this.r0, this.q0, this.t0, this.s0);
    }

    public final void f(@NonNull CheckableImageButton checkableImageButton, boolean z, ColorStateList colorStateList, boolean z2, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z || z2)) {
            drawable = DrawableCompat.wrap(drawable).mutate();
            if (z) {
                DrawableCompat.setTintList(drawable, colorStateList);
            }
            if (z2) {
                DrawableCompat.setTintMode(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public final void g() {
        f(this.d0, this.f0, this.e0, this.h0, this.g0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.e;
        if (editText == null) {
            return super.getBaseline();
        }
        return h() + getPaddingTop() + editText.getBaseline();
    }

    @NonNull
    public z02 getBoxBackground() {
        int i = this.P;
        if (i == 1 || i == 2) {
            return this.K;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.V;
    }

    public int getBoxBackgroundMode() {
        return this.P;
    }

    public float getBoxCornerRadiusBottomEnd() {
        z02 z02Var = this.K;
        return z02Var.a.a.h.a(z02Var.i());
    }

    public float getBoxCornerRadiusBottomStart() {
        z02 z02Var = this.K;
        return z02Var.a.a.g.a(z02Var.i());
    }

    public float getBoxCornerRadiusTopEnd() {
        z02 z02Var = this.K;
        return z02Var.a.a.f.a(z02Var.i());
    }

    public float getBoxCornerRadiusTopStart() {
        return this.K.m();
    }

    public int getBoxStrokeColor() {
        return this.F0;
    }

    @Nullable
    public ColorStateList getBoxStrokeErrorColor() {
        return this.G0;
    }

    public int getBoxStrokeWidth() {
        return this.S;
    }

    public int getBoxStrokeWidthFocused() {
        return this.T;
    }

    public int getCounterMaxLength() {
        return this.k;
    }

    @Nullable
    public CharSequence getCounterOverflowDescription() {
        AppCompatTextView appCompatTextView;
        if (this.j && this.l && (appCompatTextView = this.m) != null) {
            return appCompatTextView.getContentDescription();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCounterOverflowTextColor() {
        return this.B;
    }

    @Nullable
    public ColorStateList getCounterTextColor() {
        return this.B;
    }

    @Nullable
    public ColorStateList getDefaultHintTextColor() {
        return this.B0;
    }

    @Nullable
    public EditText getEditText() {
        return this.e;
    }

    @Nullable
    public CharSequence getEndIconContentDescription() {
        return this.o0.getContentDescription();
    }

    @Nullable
    public Drawable getEndIconDrawable() {
        return this.o0.getDrawable();
    }

    public int getEndIconMode() {
        return this.m0;
    }

    @NonNull
    public CheckableImageButton getEndIconView() {
        return this.o0;
    }

    @Nullable
    public CharSequence getError() {
        di1 di1Var = this.i;
        if (di1Var.k) {
            return di1Var.j;
        }
        return null;
    }

    @Nullable
    public CharSequence getErrorContentDescription() {
        return this.i.m;
    }

    @ColorInt
    public int getErrorCurrentTextColors() {
        return this.i.g();
    }

    @Nullable
    public Drawable getErrorIconDrawable() {
        return this.z0.getDrawable();
    }

    @VisibleForTesting
    public final int getErrorTextCurrentColor() {
        return this.i.g();
    }

    @Nullable
    public CharSequence getHelperText() {
        di1 di1Var = this.i;
        if (di1Var.q) {
            return di1Var.p;
        }
        return null;
    }

    @ColorInt
    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView = this.i.r;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    @Nullable
    public CharSequence getHint() {
        if (this.H) {
            return this.I;
        }
        return null;
    }

    @VisibleForTesting
    public final float getHintCollapsedTextHeight() {
        return this.N0.h();
    }

    @VisibleForTesting
    public final int getHintCurrentCollapsedTextColor() {
        return this.N0.i();
    }

    @Nullable
    public ColorStateList getHintTextColor() {
        return this.C0;
    }

    @Px
    public int getMaxWidth() {
        return this.h;
    }

    @Px
    public int getMinWidth() {
        return this.g;
    }

    @Nullable
    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.o0.getContentDescription();
    }

    @Nullable
    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.o0.getDrawable();
    }

    @Nullable
    public CharSequence getPlaceholderText() {
        if (this.q) {
            return this.p;
        }
        return null;
    }

    @StyleRes
    public int getPlaceholderTextAppearance() {
        return this.y;
    }

    @Nullable
    public ColorStateList getPlaceholderTextColor() {
        return this.s;
    }

    @Nullable
    public CharSequence getPrefixText() {
        return this.D;
    }

    @Nullable
    public ColorStateList getPrefixTextColor() {
        return this.E.getTextColors();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.E;
    }

    @Nullable
    public CharSequence getStartIconContentDescription() {
        return this.d0.getContentDescription();
    }

    @Nullable
    public Drawable getStartIconDrawable() {
        return this.d0.getDrawable();
    }

    @Nullable
    public CharSequence getSuffixText() {
        return this.F;
    }

    @Nullable
    public ColorStateList getSuffixTextColor() {
        return this.G.getTextColors();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.G;
    }

    @Nullable
    public Typeface getTypeface() {
        return this.c0;
    }

    public final int h() {
        float fH;
        if (!this.H) {
            return 0;
        }
        int i = this.P;
        if (i == 0 || i == 1) {
            fH = this.N0.h();
        } else {
            if (i != 2) {
                return 0;
            }
            fH = this.N0.h() / 2.0f;
        }
        return (int) fH;
    }

    public final boolean i() {
        return this.H && !TextUtils.isEmpty(this.I) && (this.K instanceof sc0);
    }

    public final int j(int i, boolean z) {
        int compoundPaddingLeft = this.e.getCompoundPaddingLeft() + i;
        return (this.D == null || z) ? compoundPaddingLeft : (compoundPaddingLeft - this.E.getMeasuredWidth()) + this.E.getPaddingLeft();
    }

    public final int k(int i, boolean z) {
        int compoundPaddingRight = i - this.e.getCompoundPaddingRight();
        return (this.D == null || !z) ? compoundPaddingRight : compoundPaddingRight + (this.E.getMeasuredWidth() - this.E.getPaddingRight());
    }

    public final boolean l() {
        return this.m0 != 0;
    }

    public final void m() {
        AppCompatTextView appCompatTextView = this.r;
        if (appCompatTextView == null || !this.q) {
            return;
        }
        appCompatTextView.setText((CharSequence) null);
        TransitionManager.beginDelayedTransition(this.a, this.A);
        this.r.setVisibility(4);
    }

    public final boolean n() {
        return this.d.getVisibility() == 0 && this.o0.getVisibility() == 0;
    }

    public final void o() {
        int i = this.P;
        if (i == 0) {
            this.K = null;
            this.L = null;
        } else if (i == 1) {
            this.K = new z02(this.M);
            this.L = new z02();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(o12.a(new StringBuilder(), this.P, " is illegal; only @BoxBackgroundMode constants are supported."));
            }
            if (!this.H || (this.K instanceof sc0)) {
                this.K = new z02(this.M);
            } else {
                this.K = new sc0(this.M);
            }
            this.L = null;
        }
        EditText editText = this.e;
        if ((editText == null || this.K == null || editText.getBackground() != null || this.P == 0) ? false : true) {
            ViewCompat.setBackground(this.e, this.K);
        }
        K();
        if (this.P == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.Q = getResources().getDimensionPixelSize(R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (y02.f(getContext())) {
                this.Q = getResources().getDimensionPixelSize(R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.e != null && this.P == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText2 = this.e;
                ViewCompat.setPaddingRelative(editText2, ViewCompat.getPaddingStart(editText2), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_top), ViewCompat.getPaddingEnd(this.e), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (y02.f(getContext())) {
                EditText editText3 = this.e;
                ViewCompat.setPaddingRelative(editText3, ViewCompat.getPaddingStart(editText3), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_top), ViewCompat.getPaddingEnd(this.e), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.P != 0) {
            C();
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.e;
        if (editText != null) {
            Rect rect = this.W;
            lj0.a(this, editText, rect);
            z02 z02Var = this.L;
            if (z02Var != null) {
                int i5 = rect.bottom;
                z02Var.setBounds(rect.left, i5 - this.T, rect.right, i5);
            }
            if (this.H) {
                com.google.android.material.internal.a aVar = this.N0;
                float textSize = this.e.getTextSize();
                if (aVar.m != textSize) {
                    aVar.m = textSize;
                    aVar.o(false);
                }
                int gravity = this.e.getGravity();
                this.N0.s((gravity & (-113)) | 48);
                this.N0.x(gravity);
                com.google.android.material.internal.a aVar2 = this.N0;
                if (this.e == null) {
                    throw new IllegalStateException();
                }
                Rect rect2 = this.a0;
                boolean z2 = ViewCompat.getLayoutDirection(this) == 1;
                rect2.bottom = rect.bottom;
                int i6 = this.P;
                if (i6 == 1) {
                    rect2.left = j(rect.left, z2);
                    rect2.top = rect.top + this.Q;
                    rect2.right = k(rect.right, z2);
                } else if (i6 != 2) {
                    rect2.left = j(rect.left, z2);
                    rect2.top = getPaddingTop();
                    rect2.right = k(rect.right, z2);
                } else {
                    rect2.left = this.e.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - h();
                    rect2.right = rect.right - this.e.getPaddingRight();
                }
                aVar2.getClass();
                aVar2.p(rect2.left, rect2.top, rect2.right, rect2.bottom);
                com.google.android.material.internal.a aVar3 = this.N0;
                if (this.e == null) {
                    throw new IllegalStateException();
                }
                Rect rect3 = this.a0;
                aVar3.l(aVar3.N);
                float f2 = -aVar3.N.ascent();
                rect3.left = this.e.getCompoundPaddingLeft() + rect.left;
                rect3.top = this.P == 1 && this.e.getMinLines() <= 1 ? (int) (rect.centerY() - (f2 / 2.0f)) : rect.top + this.e.getCompoundPaddingTop();
                rect3.right = rect.right - this.e.getCompoundPaddingRight();
                rect3.bottom = this.P == 1 && this.e.getMinLines() <= 1 ? (int) (rect3.top + f2) : rect.bottom - this.e.getCompoundPaddingBottom();
                aVar3.getClass();
                aVar3.u(rect3.left, rect3.top, rect3.right, rect3.bottom);
                this.N0.o(false);
                if (!i() || this.M0) {
                    return;
                }
                p();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        EditText editText;
        int iMax;
        super.onMeasure(i, i2);
        if (this.e != null && this.e.getMeasuredHeight() < (iMax = Math.max(this.c.getMeasuredHeight(), this.b.getMeasuredHeight()))) {
            this.e.setMinimumHeight(iMax);
            z = true;
        } else {
            z = false;
        }
        boolean zA = A();
        if (z || zA) {
            this.e.post(new c());
        }
        if (this.r != null && (editText = this.e) != null) {
            this.r.setGravity(editText.getGravity());
            this.r.setPadding(this.e.getCompoundPaddingLeft(), this.e.getCompoundPaddingTop(), this.e.getCompoundPaddingRight(), this.e.getCompoundPaddingBottom());
        }
        F();
        I();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(@Nullable Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setError(savedState.a);
        if (savedState.b) {
            this.o0.post(new b());
        }
        setHint(savedState.c);
        setHelperText(savedState.d);
        setPlaceholderText(savedState.e);
        requestLayout();
    }

    @Override // android.view.View
    @Nullable
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (this.i.e()) {
            savedState.a = getError();
        }
        savedState.b = l() && this.o0.isChecked();
        savedState.c = getHint();
        savedState.d = getHelperText();
        savedState.e = getPlaceholderText();
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p() {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.p():void");
    }

    public final void r() {
        s(this.o0, this.q0);
    }

    public final void s(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = DrawableCompat.wrap(drawable).mutate();
        DrawableCompat.setTintList(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public void setBoxBackgroundColor(@ColorInt int i) {
        if (this.V != i) {
            this.V = i;
            this.H0 = i;
            this.J0 = i;
            this.K0 = i;
            d();
        }
    }

    public void setBoxBackgroundColorResource(@ColorRes int i) {
        setBoxBackgroundColor(ContextCompat.getColor(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.H0 = defaultColor;
        this.V = defaultColor;
        this.I0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.J0 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        this.K0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
        d();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.P) {
            return;
        }
        this.P = i;
        if (this.e != null) {
            o();
        }
    }

    public void setBoxStrokeColor(@ColorInt int i) {
        if (this.F0 != i) {
            this.F0 = i;
            K();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.D0 = colorStateList.getDefaultColor();
            this.L0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.E0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            this.F0 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        } else if (this.F0 != colorStateList.getDefaultColor()) {
            this.F0 = colorStateList.getDefaultColor();
        }
        K();
    }

    public void setBoxStrokeErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.G0 != colorStateList) {
            this.G0 = colorStateList;
            K();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.S = i;
        K();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.T = i;
        K();
    }

    public void setBoxStrokeWidthFocusedResource(@DimenRes int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(@DimenRes int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.j != z) {
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.m = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_counter);
                Typeface typeface = this.c0;
                if (typeface != null) {
                    this.m.setTypeface(typeface);
                }
                this.m.setMaxLines(1);
                this.i.a(this.m, 2);
                MarginLayoutParamsCompat.setMarginStart((ViewGroup.MarginLayoutParams) this.m.getLayoutParams(), getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_counter_margin_start));
                z();
                x();
            } else {
                this.i.j(this.m, 2);
                this.m = null;
            }
            this.j = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.k != i) {
            if (i > 0) {
                this.k = i;
            } else {
                this.k = -1;
            }
            if (this.j) {
                x();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.n != i) {
            this.n = i;
            z();
        }
    }

    public void setCounterOverflowTextColor(@Nullable ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            z();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.o != i) {
            this.o = i;
            z();
        }
    }

    public void setCounterTextColor(@Nullable ColorStateList colorStateList) {
        if (this.B != colorStateList) {
            this.B = colorStateList;
            z();
        }
    }

    public void setDefaultHintTextColor(@Nullable ColorStateList colorStateList) {
        this.B0 = colorStateList;
        this.C0 = colorStateList;
        if (this.e != null) {
            D(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        q(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.o0.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.o0.setCheckable(z);
    }

    public void setEndIconContentDescription(@StringRes int i) {
        setEndIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconDrawable(@DrawableRes int i) {
        setEndIconDrawable(i != 0 ? AppCompatResources.getDrawable(getContext(), i) : null);
    }

    public void setEndIconMode(int i) {
        int i2 = this.m0;
        this.m0 = i;
        Iterator<g> it = this.p0.iterator();
        while (it.hasNext()) {
            it.next().a(this, i2);
        }
        setEndIconVisible(i != 0);
        if (getEndIconDelegate().b(this.P)) {
            getEndIconDelegate().a();
            e();
        } else {
            StringBuilder sbA = p12.a("The current box background mode ");
            sbA.append(this.P);
            sbA.append(" is not supported by the end icon mode ");
            sbA.append(i);
            throw new IllegalStateException(sbA.toString());
        }
    }

    public void setEndIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        u(this.o0, onClickListener, this.x0);
    }

    public void setEndIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.x0 = onLongClickListener;
        v(this.o0, onLongClickListener);
    }

    public void setEndIconTintList(@Nullable ColorStateList colorStateList) {
        if (this.q0 != colorStateList) {
            this.q0 = colorStateList;
            this.r0 = true;
            e();
        }
    }

    public void setEndIconTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.s0 != mode) {
            this.s0 = mode;
            this.t0 = true;
            e();
        }
    }

    public void setEndIconVisible(boolean z) {
        if (n() != z) {
            this.o0.setVisibility(z ? 0 : 8);
            I();
            A();
        }
    }

    public void setError(@Nullable CharSequence charSequence) {
        if (!this.i.k) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.i.i();
            return;
        }
        di1 di1Var = this.i;
        di1Var.c();
        di1Var.j = charSequence;
        di1Var.l.setText(charSequence);
        int i = di1Var.h;
        if (i != 1) {
            di1Var.i = 1;
        }
        di1Var.n(i, di1Var.i, di1Var.m(di1Var.l, charSequence));
    }

    public void setErrorContentDescription(@Nullable CharSequence charSequence) {
        di1 di1Var = this.i;
        di1Var.m = charSequence;
        AppCompatTextView appCompatTextView = di1Var.l;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) {
        this.i.k(z);
    }

    public void setErrorIconDrawable(@DrawableRes int i) {
        setErrorIconDrawable(i != 0 ? AppCompatResources.getDrawable(getContext(), i) : null);
        s(this.z0, this.A0);
    }

    public void setErrorIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        u(this.z0, onClickListener, this.y0);
    }

    public void setErrorIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.y0 = onLongClickListener;
        v(this.z0, onLongClickListener);
    }

    public void setErrorIconTintList(@Nullable ColorStateList colorStateList) {
        this.A0 = colorStateList;
        Drawable drawable = this.z0.getDrawable();
        if (drawable != null) {
            drawable = DrawableCompat.wrap(drawable).mutate();
            DrawableCompat.setTintList(drawable, colorStateList);
        }
        if (this.z0.getDrawable() != drawable) {
            this.z0.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(@Nullable PorterDuff.Mode mode) {
        Drawable drawable = this.z0.getDrawable();
        if (drawable != null) {
            drawable = DrawableCompat.wrap(drawable).mutate();
            DrawableCompat.setTintMode(drawable, mode);
        }
        if (this.z0.getDrawable() != drawable) {
            this.z0.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(@StyleRes int i) {
        di1 di1Var = this.i;
        di1Var.n = i;
        AppCompatTextView appCompatTextView = di1Var.l;
        if (appCompatTextView != null) {
            di1Var.b.w(appCompatTextView, i);
        }
    }

    public void setErrorTextColor(@Nullable ColorStateList colorStateList) {
        di1 di1Var = this.i;
        di1Var.o = colorStateList;
        AppCompatTextView appCompatTextView = di1Var.l;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.O0 != z) {
            this.O0 = z;
            D(false, false);
        }
    }

    public void setHelperText(@Nullable CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (this.i.q) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!this.i.q) {
            setHelperTextEnabled(true);
        }
        di1 di1Var = this.i;
        di1Var.c();
        di1Var.p = charSequence;
        di1Var.r.setText(charSequence);
        int i = di1Var.h;
        if (i != 2) {
            di1Var.i = 2;
        }
        di1Var.n(i, di1Var.i, di1Var.m(di1Var.r, charSequence));
    }

    public void setHelperTextColor(@Nullable ColorStateList colorStateList) {
        di1 di1Var = this.i;
        di1Var.t = colorStateList;
        AppCompatTextView appCompatTextView = di1Var.r;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.i.l(z);
    }

    public void setHelperTextTextAppearance(@StyleRes int i) {
        di1 di1Var = this.i;
        di1Var.s = i;
        AppCompatTextView appCompatTextView = di1Var.r;
        if (appCompatTextView != null) {
            TextViewCompat.setTextAppearance(appCompatTextView, i);
        }
    }

    public void setHint(@Nullable CharSequence charSequence) {
        if (this.H) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.P0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.H) {
            this.H = z;
            if (z) {
                CharSequence hint = this.e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.I)) {
                        setHint(hint);
                    }
                    this.e.setHint((CharSequence) null);
                }
                this.J = true;
            } else {
                this.J = false;
                if (!TextUtils.isEmpty(this.I) && TextUtils.isEmpty(this.e.getHint())) {
                    this.e.setHint(this.I);
                }
                setHintInternal(null);
            }
            if (this.e != null) {
                C();
            }
        }
    }

    public void setHintTextAppearance(@StyleRes int i) {
        this.N0.q(i);
        this.C0 = this.N0.p;
        if (this.e != null) {
            D(false, false);
            C();
        }
    }

    public void setHintTextColor(@Nullable ColorStateList colorStateList) {
        if (this.C0 != colorStateList) {
            if (this.B0 == null) {
                this.N0.r(colorStateList);
            }
            this.C0 = colorStateList;
            if (this.e != null) {
                D(false, false);
            }
        }
    }

    public void setMaxWidth(@Px int i) {
        this.h = i;
        EditText editText = this.e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(@DimenRes int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinWidth(@Px int i) {
        this.g = i;
        EditText editText = this.e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(@DimenRes int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@StringRes int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@DrawableRes int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? AppCompatResources.getDrawable(getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        if (z && this.m0 != 1) {
            setEndIconMode(1);
        } else {
            if (z) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(@Nullable ColorStateList colorStateList) {
        this.q0 = colorStateList;
        this.r0 = true;
        e();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(@Nullable PorterDuff.Mode mode) {
        this.s0 = mode;
        this.t0 = true;
        e();
    }

    public void setPlaceholderText(@Nullable CharSequence charSequence) {
        if (this.q && TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.q) {
                setPlaceholderTextEnabled(true);
            }
            this.p = charSequence;
        }
        EditText editText = this.e;
        E(editText != null ? editText.getText().length() : 0);
    }

    public void setPlaceholderTextAppearance(@StyleRes int i) {
        this.y = i;
        AppCompatTextView appCompatTextView = this.r;
        if (appCompatTextView != null) {
            TextViewCompat.setTextAppearance(appCompatTextView, i);
        }
    }

    public void setPlaceholderTextColor(@Nullable ColorStateList colorStateList) {
        if (this.s != colorStateList) {
            this.s = colorStateList;
            AppCompatTextView appCompatTextView = this.r;
            if (appCompatTextView == null || colorStateList == null) {
                return;
            }
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(@Nullable CharSequence charSequence) {
        this.D = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.E.setText(charSequence);
        G();
    }

    public void setPrefixTextAppearance(@StyleRes int i) {
        TextViewCompat.setTextAppearance(this.E, i);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.E.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z) {
        this.d0.setCheckable(z);
    }

    public void setStartIconContentDescription(@StringRes int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(@DrawableRes int i) {
        setStartIconDrawable(i != 0 ? AppCompatResources.getDrawable(getContext(), i) : null);
    }

    public void setStartIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        u(this.d0, onClickListener, this.k0);
    }

    public void setStartIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.k0 = onLongClickListener;
        v(this.d0, onLongClickListener);
    }

    public void setStartIconTintList(@Nullable ColorStateList colorStateList) {
        if (this.e0 != colorStateList) {
            this.e0 = colorStateList;
            this.f0 = true;
            g();
        }
    }

    public void setStartIconTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.g0 != mode) {
            this.g0 = mode;
            this.h0 = true;
            g();
        }
    }

    public void setStartIconVisible(boolean z) {
        if ((this.d0.getVisibility() == 0) != z) {
            this.d0.setVisibility(z ? 0 : 8);
            F();
            A();
        }
    }

    public void setSuffixText(@Nullable CharSequence charSequence) {
        this.F = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.G.setText(charSequence);
        J();
    }

    public void setSuffixTextAppearance(@StyleRes int i) {
        TextViewCompat.setTextAppearance(this.G, i);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.G.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(@Nullable e eVar) {
        EditText editText = this.e;
        if (editText != null) {
            ViewCompat.setAccessibilityDelegate(editText, eVar);
        }
    }

    public void setTypeface(@Nullable Typeface typeface) {
        if (typeface != this.c0) {
            this.c0 = typeface;
            this.N0.D(typeface);
            di1 di1Var = this.i;
            if (typeface != di1Var.u) {
                di1Var.u = typeface;
                AppCompatTextView appCompatTextView = di1Var.l;
                if (appCompatTextView != null) {
                    appCompatTextView.setTypeface(typeface);
                }
                AppCompatTextView appCompatTextView2 = di1Var.r;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTypeface(typeface);
                }
            }
            AppCompatTextView appCompatTextView3 = this.m;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTypeface(typeface);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w(@androidx.annotation.NonNull android.widget.TextView r3, @androidx.annotation.StyleRes int r4) {
        /*
            r2 = this;
            r0 = 1
            androidx.core.widget.TextViewCompat.setTextAppearance(r3, r4)     // Catch: java.lang.Exception -> L1b
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L1b
            r1 = 23
            if (r4 < r1) goto L18
            android.content.res.ColorStateList r4 = r3.getTextColors()     // Catch: java.lang.Exception -> L1b
            int r4 = r4.getDefaultColor()     // Catch: java.lang.Exception -> L1b
            r1 = -65281(0xffffffffffff00ff, float:NaN)
            if (r4 != r1) goto L18
            goto L1c
        L18:
            r4 = 0
            r0 = 0
            goto L1c
        L1b:
        L1c:
            if (r0 == 0) goto L32
            r4 = 2132017618(0x7f1401d2, float:1.967352E38)
            androidx.core.widget.TextViewCompat.setTextAppearance(r3, r4)
            android.content.Context r4 = r2.getContext()
            r0 = 2131100148(0x7f0601f4, float:1.781267E38)
            int r4 = androidx.core.content.ContextCompat.getColor(r4, r0)
            r3.setTextColor(r4)
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.w(android.widget.TextView, int):void");
    }

    public final void x() {
        if (this.m != null) {
            EditText editText = this.e;
            y(editText == null ? 0 : editText.getText().length());
        }
    }

    public final void y(int i) {
        boolean z = this.l;
        int i2 = this.k;
        if (i2 == -1) {
            this.m.setText(String.valueOf(i));
            this.m.setContentDescription(null);
            this.l = false;
        } else {
            this.l = i > i2;
            Context context = getContext();
            this.m.setContentDescription(context.getString(this.l ? R.string.character_counter_overflowed_content_description : R.string.character_counter_content_description, Integer.valueOf(i), Integer.valueOf(this.k)));
            if (z != this.l) {
                z();
            }
            this.m.setText(BidiFormatter.getInstance().unicodeWrap(getContext().getString(R.string.character_counter_pattern, Integer.valueOf(i), Integer.valueOf(this.k))));
        }
        if (this.e == null || z == this.l) {
            return;
        }
        D(false, false);
        K();
        B();
    }

    public final void z() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.m;
        if (appCompatTextView != null) {
            w(appCompatTextView, this.l ? this.n : this.o);
            if (!this.l && (colorStateList2 = this.B) != null) {
                this.m.setTextColor(colorStateList2);
            }
            if (!this.l || (colorStateList = this.C) == null) {
                return;
            }
            this.m.setTextColor(colorStateList);
        }
    }

    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        boolean z;
        int resourceId;
        super(e12.a(context, attributeSet, i, 2132017936), attributeSet, i);
        this.g = -1;
        this.h = -1;
        this.i = new di1(this);
        this.W = new Rect();
        this.a0 = new Rect();
        this.b0 = new RectF();
        this.l0 = new LinkedHashSet<>();
        this.m0 = 0;
        SparseArray<oq0> sparseArray = new SparseArray<>();
        this.n0 = sparseArray;
        this.p0 = new LinkedHashSet<>();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.N0 = aVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, GravityCompat.START));
        frameLayout.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.c = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, GravityCompat.END));
        frameLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.d = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        LinearInterpolator linearInterpolator = j8.a;
        aVar.P = linearInterpolator;
        aVar.o(false);
        aVar.O = linearInterpolator;
        aVar.o(false);
        aVar.s(8388659);
        TintTypedArray tintTypedArrayE = ok3.e(context2, attributeSet, b50.j0, i, 2132017936, 20, 18, 33, 38, 42);
        this.H = tintTypedArrayE.getBoolean(41, true);
        setHint(tintTypedArrayE.getText(4));
        this.P0 = tintTypedArrayE.getBoolean(40, true);
        this.O0 = tintTypedArrayE.getBoolean(35, true);
        if (tintTypedArrayE.hasValue(3)) {
            setMinWidth(tintTypedArrayE.getDimensionPixelSize(3, -1));
        }
        if (tintTypedArrayE.hasValue(2)) {
            setMaxWidth(tintTypedArrayE.getDimensionPixelSize(2, -1));
        }
        this.M = new g93(g93.c(context2, attributeSet, i, 2132017936));
        this.N = context2.getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.Q = tintTypedArrayE.getDimensionPixelOffset(7, 0);
        this.S = tintTypedArrayE.getDimensionPixelSize(14, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_default));
        this.T = tintTypedArrayE.getDimensionPixelSize(15, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.R = this.S;
        float dimension = tintTypedArrayE.getDimension(11, -1.0f);
        float dimension2 = tintTypedArrayE.getDimension(10, -1.0f);
        float dimension3 = tintTypedArrayE.getDimension(8, -1.0f);
        float dimension4 = tintTypedArrayE.getDimension(9, -1.0f);
        g93 g93Var = this.M;
        g93Var.getClass();
        g93.a aVar2 = new g93.a(g93Var);
        if (dimension >= 0.0f) {
            aVar2.i(dimension);
        }
        if (dimension2 >= 0.0f) {
            aVar2.k(dimension2);
        }
        if (dimension3 >= 0.0f) {
            aVar2.g(dimension3);
        }
        if (dimension4 >= 0.0f) {
            aVar2.e(dimension4);
        }
        this.M = new g93(aVar2);
        ColorStateList colorStateListB = y02.b(context2, tintTypedArrayE, 5);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.H0 = defaultColor;
            this.V = defaultColor;
            if (colorStateListB.isStateful()) {
                this.I0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.J0 = colorStateListB.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
                this.K0 = colorStateListB.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            } else {
                this.J0 = this.H0;
                ColorStateList colorStateList = AppCompatResources.getColorStateList(context2, R.color.mtrl_filled_background_color);
                this.I0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
                this.K0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered}, -1);
            }
        } else {
            this.V = 0;
            this.H0 = 0;
            this.I0 = 0;
            this.J0 = 0;
            this.K0 = 0;
        }
        if (tintTypedArrayE.hasValue(1)) {
            ColorStateList colorStateList2 = tintTypedArrayE.getColorStateList(1);
            this.C0 = colorStateList2;
            this.B0 = colorStateList2;
        }
        ColorStateList colorStateListB2 = y02.b(context2, tintTypedArrayE, 12);
        this.F0 = tintTypedArrayE.getColor(12, 0);
        this.D0 = ContextCompat.getColor(context2, R.color.mtrl_textinput_default_box_stroke_color);
        this.L0 = ContextCompat.getColor(context2, R.color.mtrl_textinput_disabled_color);
        this.E0 = ContextCompat.getColor(context2, R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListB2 != null) {
            setBoxStrokeColorStateList(colorStateListB2);
        }
        if (tintTypedArrayE.hasValue(13)) {
            setBoxStrokeErrorColor(y02.b(context2, tintTypedArrayE, 13));
        }
        if (tintTypedArrayE.getResourceId(42, -1) != -1) {
            setHintTextAppearance(tintTypedArrayE.getResourceId(42, 0));
        }
        int resourceId2 = tintTypedArrayE.getResourceId(33, 0);
        CharSequence text = tintTypedArrayE.getText(28);
        boolean z2 = tintTypedArrayE.getBoolean(29, false);
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_end_icon, (ViewGroup) linearLayout2, false);
        this.z0 = checkableImageButton;
        checkableImageButton.setId(R.id.text_input_error_icon);
        checkableImageButton.setVisibility(8);
        if (y02.f(context2)) {
            MarginLayoutParamsCompat.setMarginStart((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        if (tintTypedArrayE.hasValue(30)) {
            setErrorIconDrawable(tintTypedArrayE.getDrawable(30));
        }
        if (tintTypedArrayE.hasValue(31)) {
            setErrorIconTintList(y02.b(context2, tintTypedArrayE, 31));
        }
        if (tintTypedArrayE.hasValue(32)) {
            setErrorIconTintMode(kv3.g(tintTypedArrayE.getInt(32, -1), null));
        }
        checkableImageButton.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        ViewCompat.setImportantForAccessibility(checkableImageButton, 2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int resourceId3 = tintTypedArrayE.getResourceId(38, 0);
        boolean z3 = tintTypedArrayE.getBoolean(37, false);
        CharSequence text2 = tintTypedArrayE.getText(36);
        int resourceId4 = tintTypedArrayE.getResourceId(50, 0);
        CharSequence text3 = tintTypedArrayE.getText(49);
        int resourceId5 = tintTypedArrayE.getResourceId(53, 0);
        CharSequence text4 = tintTypedArrayE.getText(52);
        int resourceId6 = tintTypedArrayE.getResourceId(63, 0);
        CharSequence text5 = tintTypedArrayE.getText(62);
        boolean z4 = tintTypedArrayE.getBoolean(16, false);
        setCounterMaxLength(tintTypedArrayE.getInt(17, -1));
        this.o = tintTypedArrayE.getResourceId(20, 0);
        this.n = tintTypedArrayE.getResourceId(18, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) linearLayout, false);
        this.d0 = checkableImageButton2;
        checkableImageButton2.setVisibility(8);
        if (y02.f(context2)) {
            MarginLayoutParamsCompat.setMarginEnd((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams(), 0);
        }
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        if (tintTypedArrayE.hasValue(59)) {
            setStartIconDrawable(tintTypedArrayE.getDrawable(59));
            if (tintTypedArrayE.hasValue(58)) {
                setStartIconContentDescription(tintTypedArrayE.getText(58));
            }
            setStartIconCheckable(tintTypedArrayE.getBoolean(57, true));
        }
        if (tintTypedArrayE.hasValue(60)) {
            setStartIconTintList(y02.b(context2, tintTypedArrayE, 60));
        }
        if (tintTypedArrayE.hasValue(61)) {
            setStartIconTintMode(kv3.g(tintTypedArrayE.getInt(61, -1), null));
        }
        setBoxBackgroundMode(tintTypedArrayE.getInt(6, 0));
        CheckableImageButton checkableImageButton3 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_end_icon, (ViewGroup) frameLayout2, false);
        this.o0 = checkableImageButton3;
        frameLayout2.addView(checkableImageButton3);
        checkableImageButton3.setVisibility(8);
        if (y02.f(context2)) {
            MarginLayoutParamsCompat.setMarginStart((ViewGroup.MarginLayoutParams) checkableImageButton3.getLayoutParams(), 0);
        }
        int resourceId7 = tintTypedArrayE.getResourceId(24, 0);
        sparseArray.append(-1, new kc0(this, resourceId7));
        sparseArray.append(0, new n92(this));
        if (resourceId7 == 0) {
            z = z2;
            resourceId = tintTypedArrayE.getResourceId(45, 0);
        } else {
            z = z2;
            resourceId = resourceId7;
        }
        sparseArray.append(1, new com.google.android.material.textfield.c(this, resourceId));
        sparseArray.append(2, new com.google.android.material.textfield.a(this, resourceId7));
        sparseArray.append(3, new com.google.android.material.textfield.b(this, resourceId7));
        if (tintTypedArrayE.hasValue(25)) {
            setEndIconMode(tintTypedArrayE.getInt(25, 0));
            if (tintTypedArrayE.hasValue(23)) {
                setEndIconContentDescription(tintTypedArrayE.getText(23));
            }
            setEndIconCheckable(tintTypedArrayE.getBoolean(22, true));
        } else if (tintTypedArrayE.hasValue(46)) {
            setEndIconMode(tintTypedArrayE.getBoolean(46, false) ? 1 : 0);
            setEndIconContentDescription(tintTypedArrayE.getText(44));
            if (tintTypedArrayE.hasValue(47)) {
                setEndIconTintList(y02.b(context2, tintTypedArrayE, 47));
            }
            if (tintTypedArrayE.hasValue(48)) {
                setEndIconTintMode(kv3.g(tintTypedArrayE.getInt(48, -1), null));
            }
        }
        if (!tintTypedArrayE.hasValue(46)) {
            if (tintTypedArrayE.hasValue(26)) {
                setEndIconTintList(y02.b(context2, tintTypedArrayE, 26));
            }
            if (tintTypedArrayE.hasValue(27)) {
                setEndIconTintMode(kv3.g(tintTypedArrayE.getInt(27, -1), null));
            }
        }
        AppCompatTextView appCompatTextView = new AppCompatTextView(context2);
        this.E = appCompatTextView;
        appCompatTextView.setId(R.id.textinput_prefix_text);
        appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        ViewCompat.setAccessibilityLiveRegion(appCompatTextView, 1);
        linearLayout.addView(checkableImageButton2);
        linearLayout.addView(appCompatTextView);
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context2);
        this.G = appCompatTextView2;
        appCompatTextView2.setId(R.id.textinput_suffix_text);
        appCompatTextView2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        ViewCompat.setAccessibilityLiveRegion(appCompatTextView2, 1);
        linearLayout2.addView(appCompatTextView2);
        linearLayout2.addView(checkableImageButton);
        linearLayout2.addView(frameLayout2);
        setHelperTextEnabled(z3);
        setHelperText(text2);
        setHelperTextTextAppearance(resourceId3);
        setErrorEnabled(z);
        setErrorTextAppearance(resourceId2);
        setErrorContentDescription(text);
        setCounterTextAppearance(this.o);
        setCounterOverflowTextAppearance(this.n);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId4);
        setPrefixText(text4);
        setPrefixTextAppearance(resourceId5);
        setSuffixText(text5);
        setSuffixTextAppearance(resourceId6);
        if (tintTypedArrayE.hasValue(34)) {
            setErrorTextColor(tintTypedArrayE.getColorStateList(34));
        }
        if (tintTypedArrayE.hasValue(39)) {
            setHelperTextColor(tintTypedArrayE.getColorStateList(39));
        }
        if (tintTypedArrayE.hasValue(43)) {
            setHintTextColor(tintTypedArrayE.getColorStateList(43));
        }
        if (tintTypedArrayE.hasValue(21)) {
            setCounterTextColor(tintTypedArrayE.getColorStateList(21));
        }
        if (tintTypedArrayE.hasValue(19)) {
            setCounterOverflowTextColor(tintTypedArrayE.getColorStateList(19));
        }
        if (tintTypedArrayE.hasValue(51)) {
            setPlaceholderTextColor(tintTypedArrayE.getColorStateList(51));
        }
        if (tintTypedArrayE.hasValue(54)) {
            setPrefixTextColor(tintTypedArrayE.getColorStateList(54));
        }
        if (tintTypedArrayE.hasValue(64)) {
            setSuffixTextColor(tintTypedArrayE.getColorStateList(64));
        }
        setCounterEnabled(z4);
        setEnabled(tintTypedArrayE.getBoolean(0, true));
        tintTypedArrayE.recycle();
        ViewCompat.setImportantForAccessibility(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            ViewCompat.setImportantForAutofill(this, 1);
        }
    }

    public void setEndIconContentDescription(@Nullable CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.o0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(@Nullable Drawable drawable) {
        this.o0.setImageDrawable(drawable);
        if (drawable != null) {
            e();
            r();
        }
    }

    public void setStartIconContentDescription(@Nullable CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.d0.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(@Nullable Drawable drawable) {
        this.d0.setImageDrawable(drawable);
        if (drawable != null) {
            g();
            setStartIconVisible(true);
            s(this.d0, this.e0);
        } else {
            setStartIconVisible(false);
            setStartIconOnClickListener(null);
            setStartIconOnLongClickListener(null);
            setStartIconContentDescription((CharSequence) null);
        }
    }

    public void setErrorIconDrawable(@Nullable Drawable drawable) {
        this.z0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.i.k);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@Nullable CharSequence charSequence) {
        this.o0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@Nullable Drawable drawable) {
        this.o0.setImageDrawable(drawable);
    }

    public void setHint(@StringRes int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }
}
