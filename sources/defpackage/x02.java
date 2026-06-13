package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.CompoundButtonCompat;

/* JADX INFO: loaded from: classes2.dex */
public class x02 extends AppCompatRadioButton {
    public static final int[][] c = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    @Nullable
    public ColorStateList a;
    public boolean b;

    public x02(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, ir.mservices.mybook.R.attr.radioButtonStyle);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.a == null) {
            int iF = et.f(this, ir.mservices.mybook.R.attr.colorControlActivated);
            int iF2 = et.f(this, ir.mservices.mybook.R.attr.colorOnSurface);
            int iF3 = et.f(this, ir.mservices.mybook.R.attr.colorSurface);
            this.a = new ColorStateList(c, new int[]{et.g(iF3, iF, 1.0f), et.g(iF3, iF2, 0.54f), et.g(iF3, iF2, 0.38f), et.g(iF3, iF2, 0.38f)});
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

    public x02(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(e12.a(context, attributeSet, i, ir.mservices.mybook.R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayD = ok3.d(context2, attributeSet, b50.N, i, ir.mservices.mybook.R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayD.hasValue(0)) {
            CompoundButtonCompat.setButtonTintList(this, y02.a(context2, typedArrayD, 0));
        }
        this.b = typedArrayD.getBoolean(1, false);
        typedArrayD.recycle();
    }
}
