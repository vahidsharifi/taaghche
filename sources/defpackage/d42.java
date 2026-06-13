package defpackage;

import androidx.annotation.NonNull;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.motion.widget.Key;
import androidx.constraintlayout.motion.widget.KeyPosition;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d42 implements Comparable<d42> {
    public static String[] o = {"position", "x", "y", "width", "height", "pathRotate"};
    public Easing a;
    public int b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public int j;
    public LinkedHashMap<String, ConstraintAttribute> k;
    public int l;
    public double[] m;
    public double[] n;

    public d42() {
        this.b = 0;
        this.i = Float.NaN;
        this.j = Key.UNSET;
        this.k = new LinkedHashMap<>();
        this.l = 0;
        this.m = new double[18];
        this.n = new double[18];
    }

    public final void a(ConstraintSet.Constraint constraint) {
        this.a = Easing.getInterpolator(constraint.motion.mTransitionEasing);
        ConstraintSet.Motion motion = constraint.motion;
        this.j = motion.mPathMotionArc;
        this.i = motion.mPathRotate;
        this.b = motion.mDrawPath;
        float f = constraint.propertySet.mProgress;
        for (String str : constraint.mCustomConstraints.keySet()) {
            ConstraintAttribute constraintAttribute = constraint.mCustomConstraints.get(str);
            if (constraintAttribute.getType() != ConstraintAttribute.AttributeType.STRING_TYPE) {
                this.k.put(str, constraintAttribute);
            }
        }
    }

    public final boolean b(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    public final void c(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.g;
        float f2 = this.h;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f3 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 3) {
                f = f3;
            } else if (i3 == 4) {
                f2 = f3;
            }
        }
        fArr[i] = f;
        fArr[i + 1] = f2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(@NonNull d42 d42Var) {
        return Float.compare(this.d, d42Var.d);
    }

    public final void d(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.e;
        float f2 = this.f;
        float f3 = this.g;
        float f4 = this.h;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f5;
            } else if (i3 == 2) {
                f2 = f5;
            } else if (i3 == 3) {
                f3 = f5;
            } else if (i3 == 4) {
                f4 = f5;
            }
        }
        fArr[i] = (f3 / 2.0f) + f + 0.0f;
        fArr[i + 1] = (f4 / 2.0f) + f2 + 0.0f;
    }

    public final void e(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.e;
        float f2 = this.f;
        float f3 = this.g;
        float f4 = this.h;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f5;
            } else if (i3 == 2) {
                f2 = f5;
            } else if (i3 == 3) {
                f3 = f5;
            } else if (i3 == 4) {
                f4 = f5;
            }
        }
        float f6 = f3 + f;
        float f7 = f4 + f2;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        int i4 = i + 1;
        fArr[i] = f + 0.0f;
        int i5 = i4 + 1;
        fArr[i4] = f2 + 0.0f;
        int i6 = i5 + 1;
        fArr[i5] = f6 + 0.0f;
        int i7 = i6 + 1;
        fArr[i6] = f2 + 0.0f;
        int i8 = i7 + 1;
        fArr[i7] = f6 + 0.0f;
        int i9 = i8 + 1;
        fArr[i8] = f7 + 0.0f;
        fArr[i9] = f + 0.0f;
        fArr[i9 + 1] = f7 + 0.0f;
    }

    public final void f(float f, float f2, float f3, float f4) {
        this.e = f;
        this.f = f2;
        this.g = f3;
        this.h = f4;
    }

    public final void h(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f7 = (float) dArr[i];
            double d = dArr2[i];
            int i2 = iArr[i];
            if (i2 == 1) {
                f3 = f7;
            } else if (i2 == 2) {
                f5 = f7;
            } else if (i2 == 3) {
                f4 = f7;
            } else if (i2 == 4) {
                f6 = f7;
            }
        }
        float f8 = f3 - ((0.0f * f4) / 2.0f);
        float f9 = f5 - ((0.0f * f6) / 2.0f);
        fArr[0] = (((f4 * 1.0f) + f8) * f) + ((1.0f - f) * f8) + 0.0f;
        fArr[1] = (((f6 * 1.0f) + f9) * f2) + ((1.0f - f2) * f9) + 0.0f;
    }

    public d42(int i, int i2, KeyPosition keyPosition, d42 d42Var, d42 d42Var2) {
        float f;
        int i3;
        this.b = 0;
        this.i = Float.NaN;
        this.j = Key.UNSET;
        this.k = new LinkedHashMap<>();
        this.l = 0;
        this.m = new double[18];
        this.n = new double[18];
        int i4 = keyPosition.mPositionType;
        if (i4 == 1) {
            float f2 = keyPosition.mFramePosition / 100.0f;
            this.c = f2;
            this.b = keyPosition.mDrawPath;
            float f3 = Float.isNaN(keyPosition.mPercentWidth) ? f2 : keyPosition.mPercentWidth;
            float f4 = Float.isNaN(keyPosition.mPercentHeight) ? f2 : keyPosition.mPercentHeight;
            float f5 = d42Var2.g - d42Var.g;
            float f6 = d42Var2.h - d42Var.h;
            this.d = this.c;
            f2 = Float.isNaN(keyPosition.mPercentX) ? f2 : keyPosition.mPercentX;
            float f7 = d42Var.e;
            float f8 = d42Var.g;
            float f9 = d42Var.f;
            float f10 = d42Var.h;
            float f11 = ((d42Var2.g / 2.0f) + d42Var2.e) - ((f8 / 2.0f) + f7);
            float f12 = ((d42Var2.h / 2.0f) + d42Var2.f) - ((f10 / 2.0f) + f9);
            float f13 = f11 * f2;
            float f14 = (f5 * f3) / 2.0f;
            this.e = (int) ((f7 + f13) - f14);
            float f15 = f2 * f12;
            float f16 = (f6 * f4) / 2.0f;
            this.f = (int) ((f9 + f15) - f16);
            this.g = (int) (f8 + r8);
            this.h = (int) (f10 + r10);
            float f17 = Float.isNaN(keyPosition.mPercentY) ? 0.0f : keyPosition.mPercentY;
            this.l = 1;
            float f18 = (int) ((d42Var.e + f13) - f14);
            float f19 = (int) ((d42Var.f + f15) - f16);
            this.e = f18 + ((-f12) * f17);
            this.f = f19 + (f11 * f17);
            this.a = Easing.getInterpolator(keyPosition.mTransitionEasing);
            this.j = keyPosition.mPathMotionArc;
            return;
        }
        if (i4 != 2) {
            float f20 = keyPosition.mFramePosition / 100.0f;
            this.c = f20;
            this.b = keyPosition.mDrawPath;
            float f21 = Float.isNaN(keyPosition.mPercentWidth) ? f20 : keyPosition.mPercentWidth;
            float f22 = Float.isNaN(keyPosition.mPercentHeight) ? f20 : keyPosition.mPercentHeight;
            float f23 = d42Var2.g;
            float f24 = d42Var.g;
            float f25 = f23 - f24;
            float f26 = d42Var2.h;
            float f27 = d42Var.h;
            float f28 = f26 - f27;
            this.d = this.c;
            float f29 = d42Var.e;
            float f30 = d42Var.f;
            float f31 = ((f23 / 2.0f) + d42Var2.e) - ((f24 / 2.0f) + f29);
            float f32 = ((f26 / 2.0f) + d42Var2.f) - ((f27 / 2.0f) + f30);
            float f33 = (f25 * f21) / 2.0f;
            this.e = (int) (((f31 * f20) + f29) - f33);
            float f34 = (f32 * f20) + f30;
            float f35 = (f28 * f22) / 2.0f;
            this.f = (int) (f34 - f35);
            this.g = (int) (f24 + r12);
            this.h = (int) (f27 + r15);
            float f36 = Float.isNaN(keyPosition.mPercentX) ? f20 : keyPosition.mPercentX;
            float f37 = Float.isNaN(keyPosition.mAltPercentY) ? 0.0f : keyPosition.mAltPercentY;
            f20 = Float.isNaN(keyPosition.mPercentY) ? f20 : keyPosition.mPercentY;
            if (Float.isNaN(keyPosition.mAltPercentX)) {
                i3 = 2;
                f = 0.0f;
            } else {
                f = keyPosition.mAltPercentX;
                i3 = 2;
            }
            this.l = i3;
            this.e = (int) (((f * f32) + ((f36 * f31) + d42Var.e)) - f33);
            this.f = (int) (((f32 * f20) + ((f31 * f37) + d42Var.f)) - f35);
            this.a = Easing.getInterpolator(keyPosition.mTransitionEasing);
            this.j = keyPosition.mPathMotionArc;
            return;
        }
        float f38 = keyPosition.mFramePosition / 100.0f;
        this.c = f38;
        this.b = keyPosition.mDrawPath;
        float f39 = Float.isNaN(keyPosition.mPercentWidth) ? f38 : keyPosition.mPercentWidth;
        float f40 = Float.isNaN(keyPosition.mPercentHeight) ? f38 : keyPosition.mPercentHeight;
        float f41 = d42Var2.g;
        float f42 = f41 - d42Var.g;
        float f43 = d42Var2.h;
        float f44 = f43 - d42Var.h;
        this.d = this.c;
        float f45 = d42Var.e;
        float f46 = d42Var.f;
        float f47 = (f41 / 2.0f) + d42Var2.e;
        float f48 = (f43 / 2.0f) + d42Var2.f;
        float f49 = f42 * f39;
        this.e = (int) ((((f47 - ((r8 / 2.0f) + f45)) * f38) + f45) - (f49 / 2.0f));
        float f50 = f44 * f40;
        this.f = (int) ((((f48 - ((r12 / 2.0f) + f46)) * f38) + f46) - (f50 / 2.0f));
        this.g = (int) (r8 + f49);
        this.h = (int) (r12 + f50);
        this.l = 3;
        if (!Float.isNaN(keyPosition.mPercentX)) {
            this.e = (int) (keyPosition.mPercentX * ((int) (i - this.g)));
        }
        if (!Float.isNaN(keyPosition.mPercentY)) {
            this.f = (int) (keyPosition.mPercentY * ((int) (i2 - this.h)));
        }
        this.a = Easing.getInterpolator(keyPosition.mTransitionEasing);
        this.j = keyPosition.mPathMotionArc;
    }
}
