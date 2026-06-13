package carbon.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import defpackage.h61;
import defpackage.hv;
import defpackage.ll2;
import defpackage.m30;
import defpackage.ml2;
import defpackage.t6;
import defpackage.ut3;

/* JADX INFO: loaded from: classes.dex */
public class ProgressBar extends ut3 {
    public ml2 P;

    public ProgressBar(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.J, R.attr.progressBarStyle, 7), attributeSet, R.attr.progressBarStyle);
        k(attributeSet, R.attr.progressBarStyle);
    }

    @Override // defpackage.ut3, android.view.View
    public final void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        ml2 ml2Var = this.P;
        if (ml2Var != null) {
            ml2Var.draw(canvas);
        }
    }

    public float getBarPadding() {
        return this.P.g;
    }

    public float getBarWidth() {
        return this.P.e;
    }

    public ml2 getDrawable() {
        return this.P;
    }

    public float getProgress() {
        return this.P.f;
    }

    @Override // defpackage.ut3
    public final void j() {
        ColorStateList colorStateList = this.p;
        if (colorStateList == null || this.q == null) {
            ml2 ml2Var = this.P;
            if (ml2Var != null) {
                ml2Var.setTintList(null);
                return;
            }
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), this.p.getDefaultColor());
        ml2 ml2Var2 = this.P;
        if (ml2Var2 != null) {
            ml2Var2.setTint(colorForState);
            this.P.setTintMode(this.q);
        }
    }

    public final void k(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.J, i, ir.mservices.mybook.R.style.carbon_ProgressBar);
        int i2 = t6.c(5)[typedArrayObtainStyledAttributes.getInt(6, 0)];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            setDrawable(new ll2());
        } else {
            setDrawable(new m30());
        }
        j();
        ml2 ml2Var = this.P;
        ml2Var.h = i2;
        ml2Var.e = typedArrayObtainStyledAttributes.getDimension(3, 5.0f);
        typedArrayObtainStyledAttributes.recycle();
        if (getVisibility() == 0) {
            setBarWidth(getBarPadding() + getBarWidth());
            setBarPadding(0.0f);
        } else {
            setBarPadding(getBarPadding() + getBarWidth());
            setBarWidth(0.0f);
        }
    }

    @Override // defpackage.ut3, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ml2 ml2Var;
        super.onLayout(z, i, i2, i3, i4);
        if (!z || getWidth() == 0 || getHeight() == 0 || (ml2Var = this.P) == null) {
            return;
        }
        ml2Var.setBounds(0, 0, getWidth(), getHeight());
    }

    public void setBarPadding(float f) {
        this.P.g = f;
    }

    public void setBarWidth(float f) {
        this.P.e = f;
    }

    public void setDrawable(ml2 ml2Var) {
        this.P = ml2Var;
        if (ml2Var != null) {
            ml2Var.setCallback(null);
        }
        if (ml2Var != null) {
            ml2Var.setCallback(this);
        }
    }

    public void setProgress(float f) {
        ml2 ml2Var = this.P;
        ml2Var.getClass();
        ml2Var.f = Math.max(0.0f, Math.min(f, 1.0f));
    }

    @Override // defpackage.ut3, android.view.View
    public final boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.P;
    }

    public ProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.J, i, 7), attributeSet, i);
        k(attributeSet, i);
    }
}
