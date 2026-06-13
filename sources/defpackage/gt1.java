package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class gt1 extends ak<ht1> {
    public static final /* synthetic */ int m = 0;

    public gt1(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.linearProgressIndicatorStyle);
    }

    @Override // defpackage.ak
    public final bk a(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        return new ht1(context, attributeSet);
    }

    @Override // defpackage.ak
    public final void b(int i, boolean z) {
        S s = this.a;
        if (s != 0 && ((ht1) s).g == 0 && isIndeterminate()) {
            return;
        }
        super.b(i, z);
    }

    public int getIndeterminateAnimationType() {
        return ((ht1) this.a).g;
    }

    public int getIndicatorDirection() {
        return ((ht1) this.a).h;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        S s = this.a;
        ht1 ht1Var = (ht1) s;
        boolean z2 = true;
        if (((ht1) s).h != 1 && ((ViewCompat.getLayoutDirection(this) != 1 || ((ht1) this.a).h != 2) && (ViewCompat.getLayoutDirection(this) != 0 || ((ht1) this.a).h != 3))) {
            z2 = false;
        }
        ht1Var.i = z2;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int paddingRight = i - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = i2 - (getPaddingBottom() + getPaddingTop());
        uh1<ht1> indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
        qk0<ht1> progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
    }

    public void setIndeterminateAnimationType(int i) {
        if (((ht1) this.a).g == i) {
            return;
        }
        if (c() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        S s = this.a;
        ((ht1) s).g = i;
        ((ht1) s).a();
        if (i == 0) {
            uh1<ht1> indeterminateDrawable = getIndeterminateDrawable();
            ct1 ct1Var = new ct1((ht1) this.a);
            indeterminateDrawable.m = ct1Var;
            ct1Var.a = indeterminateDrawable;
        } else {
            uh1<ht1> indeterminateDrawable2 = getIndeterminateDrawable();
            et1 et1Var = new et1(getContext(), (ht1) this.a);
            indeterminateDrawable2.m = et1Var;
            et1Var.a = indeterminateDrawable2;
        }
        invalidate();
    }

    @Override // defpackage.ak
    public void setIndicatorColor(@NonNull int... iArr) {
        super.setIndicatorColor(iArr);
        ((ht1) this.a).a();
    }

    public void setIndicatorDirection(int i) {
        S s = this.a;
        ((ht1) s).h = i;
        ht1 ht1Var = (ht1) s;
        boolean z = true;
        if (i != 1 && ((ViewCompat.getLayoutDirection(this) != 1 || ((ht1) this.a).h != 2) && (ViewCompat.getLayoutDirection(this) != 0 || i != 3))) {
            z = false;
        }
        ht1Var.i = z;
        invalidate();
    }

    @Override // defpackage.ak
    public void setTrackCornerRadius(int i) {
        super.setTrackCornerRadius(i);
        ((ht1) this.a).a();
        invalidate();
    }

    public gt1(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        Context context2 = getContext();
        ht1 ht1Var = (ht1) this.a;
        setIndeterminateDrawable(new uh1(context2, ht1Var, new at1(ht1Var), ht1Var.g == 0 ? new ct1(ht1Var) : new et1(context2, ht1Var)));
        Context context3 = getContext();
        ht1 ht1Var2 = (ht1) this.a;
        setProgressDrawable(new qk0(context3, ht1Var2, new at1(ht1Var2)));
    }
}
