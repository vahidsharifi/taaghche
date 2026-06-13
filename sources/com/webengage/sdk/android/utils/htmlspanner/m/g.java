package com.webengage.sdk.android.utils.htmlspanner.m;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import com.webengage.sdk.android.utils.htmlspanner.n.c;

/* JADX INFO: loaded from: classes2.dex */
public class g implements LineHeightSpan {
    private int a;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.a.values().length];
            a = iArr;
            try {
                iArr[c.a.PT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c.a.PX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[c.a.PERCENTAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[c.a.EM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public g(float f, c.a aVar, Float f2) {
        int iFloatValue;
        int i = a.a[aVar.ordinal()];
        if (i == 1 || i == 2) {
            iFloatValue = (int) f;
        } else if ((i != 3 && i != 4) || f2 == null || f2.floatValue() <= 0.0f) {
            return;
        } else {
            iFloatValue = (int) (f2.floatValue() * f);
        }
        this.a = iFloatValue;
    }

    public g(int i) {
        this.a = i;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5;
        int i6 = fontMetricsInt.descent;
        int i7 = this.a;
        if (i6 > i7) {
            int iMin = Math.min(i7, i6);
            fontMetricsInt.descent = iMin;
            fontMetricsInt.bottom = iMin;
            i5 = 0;
            fontMetricsInt.ascent = 0;
        } else {
            int i8 = fontMetricsInt.ascent;
            int i9 = -i8;
            if (i9 + i6 > i7) {
                fontMetricsInt.bottom = i6;
                int i10 = (-i7) + i6;
                fontMetricsInt.ascent = i10;
                fontMetricsInt.top = i10;
                return;
            }
            int i11 = fontMetricsInt.bottom;
            if (i9 + i11 > i7) {
                fontMetricsInt.top = i8;
                fontMetricsInt.bottom = i8 + i7;
                return;
            }
            int i12 = fontMetricsInt.top;
            if ((-i12) + i11 <= i7) {
                double d = i12;
                double d2 = (i7 - r6) / 2.0f;
                double dCeil = Math.ceil(d2);
                Double.isNaN(d);
                fontMetricsInt.top = (int) (d - dCeil);
                double d3 = fontMetricsInt.bottom;
                double dFloor = Math.floor(d2);
                Double.isNaN(d3);
                int i13 = (int) (dFloor + d3);
                fontMetricsInt.bottom = i13;
                fontMetricsInt.ascent = fontMetricsInt.top;
                fontMetricsInt.descent = i13;
                return;
            }
            i5 = i11 - i7;
        }
        fontMetricsInt.top = i5;
    }
}
