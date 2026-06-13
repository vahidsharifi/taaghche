package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.ej;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wj2 implements nf2, ej.a, jo1 {
    public final String b;
    public final kx1 c;
    public final int d;
    public final boolean e;
    public final ej<?, Float> f;
    public final ej<?, PointF> g;
    public final ej<?, Float> h;

    @Nullable
    public final ej<?, Float> i;
    public final ej<?, Float> j;

    @Nullable
    public final ej<?, Float> k;
    public final ej<?, Float> l;
    public boolean n;
    public final Path a = new Path();
    public r70 m = new r70();

    public wj2(kx1 kx1Var, gj gjVar, xj2 xj2Var) {
        this.c = kx1Var;
        this.b = xj2Var.a;
        int i = xj2Var.b;
        this.d = i;
        this.e = xj2Var.j;
        ej<?, ?> ejVarA = xj2Var.c.a();
        this.f = (gz0) ejVarA;
        ej<PointF, PointF> ejVarA2 = xj2Var.d.a();
        this.g = ejVarA2;
        ej<?, ?> ejVarA3 = xj2Var.e.a();
        this.h = (gz0) ejVarA3;
        ej<?, ?> ejVarA4 = xj2Var.g.a();
        this.j = (gz0) ejVarA4;
        ej<?, ?> ejVarA5 = xj2Var.i.a();
        this.l = (gz0) ejVarA5;
        if (i == 1) {
            this.i = (gz0) xj2Var.f.a();
            this.k = (gz0) xj2Var.h.a();
        } else {
            this.i = null;
            this.k = null;
        }
        gjVar.d(ejVarA);
        gjVar.d(ejVarA2);
        gjVar.d(ejVarA3);
        gjVar.d(ejVarA4);
        gjVar.d(ejVarA5);
        if (i == 1) {
            gjVar.d(this.i);
            gjVar.d(this.k);
        }
        ejVarA.a(this);
        ejVarA2.a(this);
        ejVarA3.a(this);
        ejVarA4.a(this);
        ejVarA5.a(this);
        if (i == 1) {
            this.i.a(this);
            this.k.a(this);
        }
    }

    @Override // ej.a
    public final void a() {
        this.n = false;
        this.c.invalidateSelf();
    }

    @Override // defpackage.b90
    public final void b(List<b90> list, List<b90> list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return;
            }
            b90 b90Var = (b90) arrayList.get(i);
            if (b90Var instanceof xo3) {
                xo3 xo3Var = (xo3) b90Var;
                if (xo3Var.c == 1) {
                    this.m.a(xo3Var);
                    xo3Var.d(this);
                }
            }
            i++;
        }
    }

    @Override // defpackage.io1
    public final <T> void e(T t, @Nullable ux1<T> ux1Var) {
        ej<?, Float> ejVar;
        ej<?, Float> ejVar2;
        if (t == px1.s) {
            this.f.j(ux1Var);
            return;
        }
        if (t == px1.t) {
            this.h.j(ux1Var);
            return;
        }
        if (t == px1.j) {
            this.g.j(ux1Var);
            return;
        }
        if (t == px1.u && (ejVar2 = this.i) != null) {
            ejVar2.j(ux1Var);
            return;
        }
        if (t == px1.v) {
            this.j.j(ux1Var);
            return;
        }
        if (t == px1.w && (ejVar = this.k) != null) {
            ejVar.j(ux1Var);
        } else if (t == px1.x) {
            this.l.j(ux1Var);
        }
    }

    @Override // defpackage.io1
    public final void f(ho1 ho1Var, int i, List<ho1> list, ho1 ho1Var2) {
        n32.e(ho1Var, i, list, ho1Var2, this);
    }

    @Override // defpackage.b90
    public final String getName() {
        return this.b;
    }

    @Override // defpackage.nf2
    public final Path getPath() {
        float f;
        float f2;
        float f3;
        double d;
        float f4;
        float fB;
        float f5;
        float f6;
        float f7;
        float f8;
        double d2;
        float f9;
        float f10;
        float f11;
        double d3;
        double d4;
        double d5;
        if (this.n) {
            return this.a;
        }
        this.a.reset();
        if (this.e) {
            this.n = true;
            return this.a;
        }
        int iB = t6.b(this.d);
        double dFloatValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (iB == 0) {
            float fFloatValue = this.f.f().floatValue();
            ej<?, Float> ejVar = this.h;
            if (ejVar != null) {
                dFloatValue = ejVar.f().floatValue();
            }
            double radians = Math.toRadians(dFloatValue - 90.0d);
            double d6 = fFloatValue;
            Double.isNaN(d6);
            Double.isNaN(d6);
            Double.isNaN(d6);
            float f12 = (float) (6.283185307179586d / d6);
            float f13 = f12 / 2.0f;
            float f14 = fFloatValue - ((int) fFloatValue);
            if (f14 != 0.0f) {
                double d7 = (1.0f - f14) * f13;
                Double.isNaN(d7);
                Double.isNaN(d7);
                Double.isNaN(d7);
                radians += d7;
            }
            float fFloatValue2 = this.j.f().floatValue();
            float fFloatValue3 = this.i.f().floatValue();
            ej<?, Float> ejVar2 = this.k;
            float fFloatValue4 = ejVar2 != null ? ejVar2.f().floatValue() / 100.0f : 0.0f;
            ej<?, Float> ejVar3 = this.l;
            float fFloatValue5 = ejVar3 != null ? ejVar3.f().floatValue() / 100.0f : 0.0f;
            if (f14 != 0.0f) {
                fB = ad0.b(fFloatValue2, fFloatValue3, f14, fFloatValue3);
                double d8 = fB;
                double dCos = Math.cos(radians);
                Double.isNaN(d8);
                Double.isNaN(d8);
                Double.isNaN(d8);
                f = fFloatValue3;
                f2 = fFloatValue4;
                f4 = (float) (dCos * d8);
                double dSin = Math.sin(radians);
                Double.isNaN(d8);
                Double.isNaN(d8);
                Double.isNaN(d8);
                f3 = (float) (d8 * dSin);
                this.a.moveTo(f4, f3);
                double d9 = (f12 * f14) / 2.0f;
                Double.isNaN(d9);
                Double.isNaN(d9);
                Double.isNaN(d9);
                d = radians + d9;
            } else {
                f = fFloatValue3;
                f2 = fFloatValue4;
                double d10 = fFloatValue2;
                double dCos2 = Math.cos(radians);
                Double.isNaN(d10);
                Double.isNaN(d10);
                Double.isNaN(d10);
                float f15 = (float) (dCos2 * d10);
                double dSin2 = Math.sin(radians);
                Double.isNaN(d10);
                Double.isNaN(d10);
                Double.isNaN(d10);
                f3 = (float) (dSin2 * d10);
                this.a.moveTo(f15, f3);
                double d11 = f13;
                Double.isNaN(d11);
                Double.isNaN(d11);
                Double.isNaN(d11);
                d = radians + d11;
                f4 = f15;
                fB = 0.0f;
            }
            double dCeil = Math.ceil(d6) * 2.0d;
            int i = 0;
            boolean z = false;
            while (true) {
                double d12 = i;
                if (d12 >= dCeil) {
                    break;
                }
                float f16 = z ? fFloatValue2 : f;
                if (fB == 0.0f || d12 != dCeil - 2.0d) {
                    f5 = f12;
                    f6 = f13;
                } else {
                    f5 = f12;
                    f6 = (f12 * f14) / 2.0f;
                }
                if (fB == 0.0f || d12 != dCeil - 1.0d) {
                    f7 = fB;
                    fB = f16;
                } else {
                    f7 = fB;
                }
                float f17 = f13;
                double d13 = fB;
                double dCos3 = Math.cos(d);
                Double.isNaN(d13);
                Double.isNaN(d13);
                Double.isNaN(d13);
                float f18 = (float) (dCos3 * d13);
                double dSin3 = Math.sin(d);
                Double.isNaN(d13);
                Double.isNaN(d13);
                Double.isNaN(d13);
                float f19 = (float) (d13 * dSin3);
                if (f2 == 0.0f && fFloatValue5 == 0.0f) {
                    this.a.lineTo(f18, f19);
                    f11 = f6;
                    f10 = f19;
                    f8 = fFloatValue2;
                    d2 = d;
                    f9 = fFloatValue5;
                } else {
                    f8 = fFloatValue2;
                    d2 = d;
                    double dAtan2 = (float) (Math.atan2(f3, f4) - 1.5707963267948966d);
                    float fCos = (float) Math.cos(dAtan2);
                    float fSin = (float) Math.sin(dAtan2);
                    float f20 = f3;
                    f9 = fFloatValue5;
                    float f21 = f6;
                    f10 = f19;
                    double dAtan22 = (float) (Math.atan2(f19, f18) - 1.5707963267948966d);
                    float fCos2 = (float) Math.cos(dAtan22);
                    float fSin2 = (float) Math.sin(dAtan22);
                    float f22 = z ? f2 : f9;
                    float f23 = z ? f9 : f2;
                    float f24 = (z ? f : f8) * f22 * 0.47829f;
                    float f25 = fCos * f24;
                    float f26 = f24 * fSin;
                    float f27 = (z ? f8 : f) * f23 * 0.47829f;
                    float f28 = fCos2 * f27;
                    float f29 = f27 * fSin2;
                    if (f14 != 0.0f) {
                        if (i == 0) {
                            f25 *= f14;
                            f26 *= f14;
                        } else if (d12 == dCeil - 1.0d) {
                            f28 *= f14;
                            f29 *= f14;
                        }
                    }
                    this.a.cubicTo(f4 - f25, f20 - f26, f18 + f28, f10 + f29, f18, f10);
                    f11 = f21;
                }
                double d14 = f11;
                Double.isNaN(d14);
                Double.isNaN(d14);
                Double.isNaN(d14);
                d = d2 + d14;
                z = !z;
                i++;
                fFloatValue5 = f9;
                f4 = f18;
                fFloatValue2 = f8;
                f13 = f17;
                f12 = f5;
                fB = f7;
                f3 = f10;
            }
            PointF pointFF = this.g.f();
            this.a.offset(pointFF.x, pointFF.y);
            this.a.close();
        } else if (iB == 1) {
            int iFloor = (int) Math.floor(this.f.f().floatValue());
            ej<?, Float> ejVar4 = this.h;
            if (ejVar4 != null) {
                dFloatValue = ejVar4.f().floatValue();
            }
            double radians2 = Math.toRadians(dFloatValue - 90.0d);
            double d15 = iFloor;
            Double.isNaN(d15);
            Double.isNaN(d15);
            Double.isNaN(d15);
            float fFloatValue6 = this.l.f().floatValue() / 100.0f;
            float fFloatValue7 = this.j.f().floatValue();
            double d16 = fFloatValue7;
            double dCos4 = Math.cos(radians2);
            Double.isNaN(d16);
            Double.isNaN(d16);
            Double.isNaN(d16);
            float f30 = (float) (dCos4 * d16);
            double dSin4 = Math.sin(radians2);
            Double.isNaN(d16);
            Double.isNaN(d16);
            Double.isNaN(d16);
            float f31 = (float) (dSin4 * d16);
            this.a.moveTo(f30, f31);
            double d17 = (float) (6.283185307179586d / d15);
            Double.isNaN(d17);
            Double.isNaN(d17);
            Double.isNaN(d17);
            double d18 = radians2 + d17;
            double dCeil2 = Math.ceil(d15);
            int i2 = 0;
            while (i2 < dCeil2) {
                double dCos5 = Math.cos(d18);
                Double.isNaN(d16);
                Double.isNaN(d16);
                Double.isNaN(d16);
                float f32 = (float) (dCos5 * d16);
                double dSin5 = Math.sin(d18);
                Double.isNaN(d16);
                Double.isNaN(d16);
                Double.isNaN(d16);
                double d19 = dCeil2;
                float f33 = (float) (dSin5 * d16);
                if (fFloatValue6 != 0.0f) {
                    d4 = d16;
                    d3 = d18;
                    double dAtan23 = (float) (Math.atan2(f31, f30) - 1.5707963267948966d);
                    float fCos3 = (float) Math.cos(dAtan23);
                    float fSin3 = (float) Math.sin(dAtan23);
                    d5 = d17;
                    double dAtan24 = (float) (Math.atan2(f33, f32) - 1.5707963267948966d);
                    float f34 = fFloatValue7 * fFloatValue6 * 0.25f;
                    this.a.cubicTo(f30 - (fCos3 * f34), f31 - (fSin3 * f34), f32 + (((float) Math.cos(dAtan24)) * f34), f33 + (f34 * ((float) Math.sin(dAtan24))), f32, f33);
                } else {
                    d3 = d18;
                    d4 = d16;
                    d5 = d17;
                    this.a.lineTo(f32, f33);
                }
                Double.isNaN(d5);
                Double.isNaN(d5);
                Double.isNaN(d5);
                d18 = d3 + d5;
                i2++;
                f31 = f33;
                f30 = f32;
                dCeil2 = d19;
                d16 = d4;
                d17 = d5;
            }
            PointF pointFF2 = this.g.f();
            this.a.offset(pointFF2.x, pointFF2.y);
            this.a.close();
        }
        this.a.close();
        this.m.b(this.a);
        this.n = true;
        return this.a;
    }
}
