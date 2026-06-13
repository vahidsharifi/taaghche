package defpackage;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes.dex */
public final class mu {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public mu(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
    }

    @NonNull
    public static mu a(@ColorInt int i) {
        sv3 sv3Var = sv3.k;
        float fD = nu.d(Color.red(i));
        float fD2 = nu.d(Color.green(i));
        float fD3 = nu.d(Color.blue(i));
        float[][] fArr = nu.d;
        float[] fArr2 = {(fArr[0][2] * fD3) + (fArr[0][1] * fD2) + (fArr[0][0] * fD), (fArr[1][2] * fD3) + (fArr[1][1] * fD2) + (fArr[1][0] * fD), (fD3 * fArr[2][2]) + (fD2 * fArr[2][1]) + (fD * fArr[2][0])};
        float[][] fArr3 = nu.a;
        float f = (fArr2[2] * fArr3[0][2]) + (fArr2[1] * fArr3[0][1]) + (fArr2[0] * fArr3[0][0]);
        float f2 = (fArr2[2] * fArr3[1][2]) + (fArr2[1] * fArr3[1][1]) + (fArr2[0] * fArr3[1][0]);
        float f3 = (fArr2[2] * fArr3[2][2]) + (fArr2[1] * fArr3[2][1]) + (fArr2[0] * fArr3[2][0]);
        float[] fArr4 = sv3Var.g;
        float f4 = fArr4[0] * f;
        float f5 = fArr4[1] * f2;
        float f6 = fArr4[2] * f3;
        double dAbs = Math.abs(f4) * sv3Var.h;
        Double.isNaN(dAbs);
        Double.isNaN(dAbs);
        Double.isNaN(dAbs);
        float fPow = (float) Math.pow(dAbs / 100.0d, 0.42d);
        double dAbs2 = Math.abs(f5) * sv3Var.h;
        Double.isNaN(dAbs2);
        Double.isNaN(dAbs2);
        Double.isNaN(dAbs2);
        float fPow2 = (float) Math.pow(dAbs2 / 100.0d, 0.42d);
        double dAbs3 = Math.abs(f6) * sv3Var.h;
        Double.isNaN(dAbs3);
        Double.isNaN(dAbs3);
        Double.isNaN(dAbs3);
        float fPow3 = (float) Math.pow(dAbs3 / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f4) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f5) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f6) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum;
        Double.isNaN(d);
        Double.isNaN(d);
        Double.isNaN(d);
        double d2 = fSignum2;
        Double.isNaN(d2);
        Double.isNaN(d2);
        Double.isNaN(d2);
        double d3 = (d2 * (-12.0d)) + (d * 11.0d);
        double d4 = fSignum3;
        Double.isNaN(d4);
        Double.isNaN(d4);
        Double.isNaN(d4);
        float f7 = ((float) (d3 + d4)) / 11.0f;
        double d5 = fSignum + fSignum2;
        Double.isNaN(d4);
        Double.isNaN(d4);
        Double.isNaN(d4);
        Double.isNaN(d5);
        Double.isNaN(d5);
        Double.isNaN(d5);
        float f8 = ((float) (d5 - (d4 * 2.0d))) / 9.0f;
        float f9 = fSignum2 * 20.0f;
        float f10 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f9)) / 20.0f;
        float f11 = (((fSignum * 40.0f) + f9) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f8, f7)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f12 = fAtan2;
        float f13 = (3.1415927f * f12) / 180.0f;
        float fPow4 = ((float) Math.pow((f11 * sv3Var.b) / sv3Var.a, sv3Var.d * sv3Var.j)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        double d6 = ((double) f12) < 20.14d ? 360.0f + f12 : f12;
        Double.isNaN(d6);
        Double.isNaN(d6);
        Double.isNaN(d6);
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, sv3Var.f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((d6 * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * sv3Var.e) * sv3Var.c) * ((float) Math.sqrt((f8 * f8) + (f7 * f7)))) / (f10 + 0.305f), 0.9d));
        double d7 = fPow4;
        Double.isNaN(d7);
        Double.isNaN(d7);
        Double.isNaN(d7);
        float fSqrt = fPow5 * ((float) Math.sqrt(d7 / 100.0d));
        float f14 = sv3Var.i * fSqrt;
        Math.sqrt((fPow5 * sv3Var.d) / (sv3Var.a + 4.0f));
        float f15 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f14 * 0.0228f) + 1.0f)) * 43.85965f;
        double d8 = f13;
        return new mu(f12, fSqrt, fPow4, f15, fLog * ((float) Math.cos(d8)), fLog * ((float) Math.sin(d8)));
    }

    @NonNull
    public static mu b(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 100.0d) float f, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = Double.POSITIVE_INFINITY, toInclusive = false) float f2, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 360.0d) float f3) {
        sv3 sv3Var = sv3.k;
        float f4 = sv3Var.d;
        double d = f;
        Double.isNaN(d);
        Double.isNaN(d);
        Double.isNaN(d);
        Math.sqrt(d / 100.0d);
        float f5 = sv3Var.i * f2;
        Math.sqrt(((f2 / ((float) Math.sqrt(r1))) * sv3Var.d) / (sv3Var.a + 4.0f));
        float f6 = (1.7f * f) / ((0.007f * f) + 1.0f);
        double d2 = f5;
        Double.isNaN(d2);
        Double.isNaN(d2);
        Double.isNaN(d2);
        float fLog = ((float) Math.log((d2 * 0.0228d) + 1.0d)) * 43.85965f;
        double d3 = (3.1415927f * f3) / 180.0f;
        return new mu(f3, f2, f, f6, fLog * ((float) Math.cos(d3)), fLog * ((float) Math.sin(d3)));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @androidx.annotation.ColorInt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int c(@androidx.annotation.NonNull defpackage.sv3 r18) {
        /*
            Method dump skipped, instruction units count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu.c(sv3):int");
    }
}
