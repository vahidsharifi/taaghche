package defpackage;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class rq extends fp0 implements Cloneable {
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g = -1.0f;

    public rq(float f, float f2, float f3) {
        this.c = f;
        this.b = f2;
        x(f3);
        this.f = 0.0f;
    }

    @Override // defpackage.fp0
    public final void t(float f, float f2, float f3, @NonNull u93 u93Var) {
        float f4;
        float f5;
        float f6 = this.d;
        if (f6 == 0.0f) {
            u93Var.e(f, 0.0f);
            return;
        }
        float f7 = ((this.c * 2.0f) + f6) / 2.0f;
        float f8 = f3 * this.b;
        float f9 = f2 + this.f;
        float fB = ad0.b(1.0f, f3, f7, this.e * f3);
        if (fB / f7 >= 1.0f) {
            u93Var.e(f, 0.0f);
            return;
        }
        float f10 = this.g;
        float f11 = f10 * f3;
        boolean z = f10 == -1.0f || Math.abs((f10 * 2.0f) - f6) < 0.1f;
        if (z) {
            f4 = 0.0f;
            f5 = fB;
        } else {
            f4 = 1.75f;
            f5 = 0.0f;
        }
        float f12 = f7 + f8;
        float f13 = f5 + f8;
        float fSqrt = (float) Math.sqrt((f12 * f12) - (f13 * f13));
        float f14 = f9 - fSqrt;
        float f15 = f9 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f13));
        float f16 = (90.0f - degrees) + f4;
        u93Var.e(f14, 0.0f);
        float f17 = f8 * 2.0f;
        u93Var.a(f14 - f8, 0.0f, f14 + f8, f17, 270.0f, degrees);
        if (z) {
            u93Var.a(f9 - f7, (-f7) - f5, f9 + f7, f7 - f5, 180.0f - f16, (f16 * 2.0f) - 180.0f);
        } else {
            float f18 = this.c;
            float f19 = f11 * 2.0f;
            float f20 = f9 - f7;
            u93Var.a(f20, -(f11 + f18), f20 + f18 + f19, f18 + f11, 180.0f - f16, ((f16 * 2.0f) - 180.0f) / 2.0f);
            float f21 = f9 + f7;
            float f22 = this.c;
            u93Var.e(f21 - ((f22 / 2.0f) + f11), f22 + f11);
            float f23 = this.c;
            u93Var.a(f21 - (f19 + f23), -(f11 + f23), f21, f23 + f11, 90.0f, f16 - 90.0f);
        }
        u93Var.a(f15 - f8, 0.0f, f15 + f8, f17, 270.0f - degrees, degrees);
        u93Var.e(f, 0.0f);
    }

    public final void x(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.e = f;
    }
}
