package defpackage;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class os3 {
    public static Drawable a(Drawable drawable, @ColorInt int i, float f) {
        if (f >= 0.0f && f <= 1.0f) {
            i = Color.argb(Color.alpha(i), Math.max((int) (Color.red(i) * f), 0), Math.max((int) (Color.green(i) * f), 0), Math.max((int) (Color.blue(i) * f), 0));
        }
        Drawable drawableMutate = drawable.getConstantState().newDrawable().mutate();
        drawableMutate.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        return drawableMutate;
    }

    public static String b(int i) {
        String strA;
        if (i < 1000) {
            return "00:00";
        }
        int i2 = i / 1000;
        int i3 = i2 / SettingsJsonConstants.SETTINGS_CACHE_DURATION_DEFAULT;
        int i4 = (i2 / 60) % 60;
        int i5 = i2 % 60;
        String strA2 = i3 > 0 ? it1.a("", i3, ":") : "";
        if (i4 >= 10) {
            strA = it1.a(strA2, i4, ":");
        } else {
            strA = strA2 + "0" + i4 + ":";
        }
        if (i5 >= 10) {
            return ad0.d(strA, i5);
        }
        return strA + "0" + i5;
    }
}
