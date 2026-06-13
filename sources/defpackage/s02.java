package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.widget.CompoundButtonCompat;

/* JADX INFO: loaded from: classes2.dex */
public class s02 extends AppCompatCheckBox {
    public static final int[][] c = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    @Nullable
    public ColorStateList a;
    public boolean b;

    public s02(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, ir.mservices.mybook.R.attr.checkboxStyle);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.a == null) {
            int[][] iArr = c;
            int iF = et.f(this, ir.mservices.mybook.R.attr.colorControlActivated);
            int iF2 = et.f(this, ir.mservices.mybook.R.attr.colorSurface);
            int iF3 = et.f(this, ir.mservices.mybook.R.attr.colorOnSurface);
            this.a = new ColorStateList(iArr, new int[]{et.g(iF2, iF, 1.0f), et.g(iF2, iF3, 0.54f), et.g(iF2, iF3, 0.38f), et.g(iF2, iF3, 0.38f)});
        }
        return this.a;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b && CompoundButtonCompat.getButtonTintList(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.b = z;
        if (z) {
            CompoundButtonCompat.setButtonTintList(this, getMaterialThemeColorsTintList());
        } else {
            CompoundButtonCompat.setButtonTintList(this, null);
        }
    }

    public s02(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(e12.a(context, attributeSet, i, ir.mservices.mybook.R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayD = ok3.d(context2, attributeSet, b50.L, i, ir.mservices.mybook.R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        if (typedArrayD.hasValue(0)) {
            CompoundButtonCompat.setButtonTintList(this, y02.a(context2, typedArrayD, 0));
        }
        this.b = typedArrayD.getBoolean(1, false);
        typedArrayD.recycle();
    }
}
