package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: loaded from: classes2.dex */
public class ci3 extends SwitchCompat {
    public static final int[][] e = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    @NonNull
    public final pp0 a;

    @Nullable
    public ColorStateList b;

    @Nullable
    public ColorStateList c;
    public boolean d;

    public ci3(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, ir.mservices.mybook.R.attr.switchStyle);
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.b == null) {
            int iF = et.f(this, ir.mservices.mybook.R.attr.colorSurface);
            int iF2 = et.f(this, ir.mservices.mybook.R.attr.colorControlActivated);
            float dimension = getResources().getDimension(ir.mservices.mybook.R.dimen.mtrl_switch_thumb_elevation);
            if (this.a.a) {
                dimension += kv3.e(this);
            }
            int iA = this.a.a(iF, dimension);
            this.b = new ColorStateList(e, new int[]{et.g(iF, iF2, 1.0f), iA, et.g(iF, iF2, 0.38f), iA});
        }
        return this.b;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.c == null) {
            int[][] iArr = e;
            int iF = et.f(this, ir.mservices.mybook.R.attr.colorSurface);
            int iF2 = et.f(this, ir.mservices.mybook.R.attr.colorControlActivated);
            int iF3 = et.f(this, ir.mservices.mybook.R.attr.colorOnSurface);
            this.c = new ColorStateList(iArr, new int[]{et.g(iF, iF2, 0.54f), et.g(iF, iF3, 0.32f), et.g(iF, iF2, 0.12f), et.g(iF, iF3, 0.12f)});
        }
        return this.c;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.d && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.d && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.d = z;
        if (z) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        } else {
            setThumbTintList(null);
            setTrackTintList(null);
        }
    }

    public ci3(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(e12.a(context, attributeSet, i, ir.mservices.mybook.R.style.Widget_MaterialComponents_CompoundButton_Switch), attributeSet, i);
        Context context2 = getContext();
        this.a = new pp0(context2);
        TypedArray typedArrayD = ok3.d(context2, attributeSet, b50.e0, i, ir.mservices.mybook.R.style.Widget_MaterialComponents_CompoundButton_Switch, new int[0]);
        this.d = typedArrayD.getBoolean(0, false);
        typedArrayD.recycle();
    }
}
