package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class pp0 {
    public static final int f = (int) Math.round(5.1000000000000005d);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public pp0(@NonNull Context context) {
        TypedValue typedValueA = j02.a(context, R.attr.elevationOverlayEnabled);
        boolean z = (typedValueA == null || typedValueA.type != 18 || typedValueA.data == 0) ? false : true;
        int iC = et.c(context, R.attr.elevationOverlayColor, 0);
        int iC2 = et.c(context, R.attr.elevationOverlayAccentColor, 0);
        int iC3 = et.c(context, R.attr.colorSurface, 0);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.a = z;
        this.b = iC;
        this.c = iC2;
        this.d = iC3;
        this.e = f2;
    }

    @ColorInt
    public final int a(@ColorInt int i, float f2) {
        int i2;
        if (!this.a) {
            return i;
        }
        if (!(ColorUtils.setAlphaComponent(i, 255) == this.d)) {
            return i;
        }
        float fMin = (this.e <= 0.0f || f2 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f2 / r1)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i);
        int iG = et.g(ColorUtils.setAlphaComponent(i, 255), this.b, fMin);
        if (fMin > 0.0f && (i2 = this.c) != 0) {
            iG = ColorUtils.compositeColors(ColorUtils.setAlphaComponent(i2, f), iG);
        }
        return ColorUtils.setAlphaComponent(iG, iAlpha);
    }
}
