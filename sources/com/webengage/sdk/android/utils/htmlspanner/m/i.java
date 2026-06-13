package com.webengage.sdk.android.utils.htmlspanner.m;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: loaded from: classes2.dex */
public class i implements LineHeightSpan {
    private final Float a;
    private final Integer b;

    public i(Float f) {
        this.a = f;
        this.b = null;
    }

    public i(Integer num) {
        this.b = num;
        this.a = null;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int iAbs = Math.abs(fontMetricsInt.descent - fontMetricsInt.ascent);
        Float f = this.a;
        if (f != null) {
            iAbs = (int) (f.floatValue() * iAbs);
        } else {
            Integer num = this.b;
            if (num != null) {
                iAbs = num.intValue();
            }
        }
        fontMetricsInt.descent = fontMetricsInt.ascent + iAbs;
    }
}
