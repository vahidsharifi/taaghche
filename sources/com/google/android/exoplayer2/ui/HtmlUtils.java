package com.google.android.exoplayer2.ui;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import com.google.android.exoplayer2.util.Util;
import defpackage.p0;
import defpackage.ze;

/* JADX INFO: loaded from: classes.dex */
final class HtmlUtils {
    private HtmlUtils() {
    }

    public static String cssAllClassDescendantsSelector(String str) {
        StringBuilder sbC = p0.c(ze.b(str, ze.b(str, 5)), ".", str, ",.", str);
        sbC.append(" *");
        return sbC.toString();
    }

    public static String toCssRgba(@ColorInt int i) {
        double dAlpha = Color.alpha(i);
        Double.isNaN(dAlpha);
        return Util.formatInvariant("rgba(%d,%d,%d,%.3f)", Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i)), Double.valueOf(dAlpha / 255.0d));
    }
}
