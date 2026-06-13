package androidx.constraintlayout.motion.widget;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.motion.utils.Oscillator;
import androidx.constraintlayout.widget.ConstraintAttribute;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.v1;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class KeyCycleOscillator {
    private static final String TAG = "KeyCycleOscillator";
    private CurveFit mCurveFit;
    public ConstraintAttribute mCustom;
    private d mCycleOscillator;
    private String mType;
    private int mWaveShape = 0;
    public int mVariesBy = 0;
    public ArrayList<p> mWavePoints = new ArrayList<>();

    public class a implements Comparator<p> {
        @Override // java.util.Comparator
        public final int compare(p pVar, p pVar2) {
            int i = pVar.a;
            int i2 = pVar2.a;
            if (i == i2) {
                return 0;
            }
            return i < i2 ? -1 : 1;
        }
    }

    public static class b extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void setProperty(View view, float f) {
            view.setAlpha(get(f));
        }
    }

    public static class c extends KeyCycleOscillator {
        public float[] a = new float[1];

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void setProperty(View view, float f) {
            this.a[0] = get(f);
            this.mCustom.setInterpolatedValue(view, this.a);
        }
    }

    public static class d {
        public Oscillator a = new Oscillator();
        public float[] b;
        public double[] c;
        public float[] d;
        public float[] e;
        public CurveFit f;
        public double[] g;
        public double[] h;

        public d(int i, int i2) {
            new HashMap();
            this.a.setType(i);
            this.b = new float[i2];
            this.c = new double[i2];
            this.d = new float[i2];
            this.e = new float[i2];
            float[] fArr = new float[i2];
        }
    }

    public static class e extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void setProperty(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setElevation(get(f));
            }
        }
    }

    public static class f extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void setProperty(View view, float f) {
        }
    }

    public static class g extends KeyCycleOscillator {
        public boolean a = false;

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void setProperty(View view, float f) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(get(f));
                return;
            }
            if (this.a) {
                return;
            }
            Method method = null;
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.a = true;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(get(f)));
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
        }
    }

    public static class h extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void setProperty(View view, float f) {
            view.setRotation(get(f));
        }
    }

    public static class i extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void setProperty(View view, float f) {
            view.setRotationX(get(f));
        }
    }

    public static class j extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void setProperty(View view, float f) {
            view.setRotationY(get(f));
        }
    }

    public static class k extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void setProperty(View view, float f) {
            view.setScaleX(get(f));
        }
    }

    public static class l extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void setProperty(View view, float f) {
            view.setScaleY(get(f));
        }
    }

    public static class m extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void setProperty(View view, float f) {
            view.setTranslationX(get(f));
        }
    }

    public static class n extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void setProperty(View view, float f) {
            view.setTranslationY(get(f));
        }
    }

    public static class o extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void setProperty(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setTranslationZ(get(f));
            }
        }
    }

    public static class p {
        public int a;
        public float b;
        public float c;
        public float d;

        public p(int i, float f, float f2, float f3) {
            this.a = i;
            this.b = f3;
            this.c = f2;
            this.d = f;
        }
    }

    public static KeyCycleOscillator makeSpline(String str) {
        if (str.startsWith(Key.CUSTOM)) {
            return new c();
        }
        switch (str) {
            case "rotationX":
                return new i();
            case "rotationY":
                return new j();
            case "translationX":
                return new m();
            case "translationY":
                return new n();
            case "translationZ":
                return new o();
            case "progress":
                return new g();
            case "scaleX":
                return new k();
            case "scaleY":
                return new l();
            case "waveVariesBy":
                return new b();
            case "rotation":
                return new h();
            case "elevation":
                return new e();
            case "transitionPathRotate":
                return new f();
            case "alpha":
                return new b();
            case "waveOffset":
                return new b();
            default:
                return null;
        }
    }

    public float get(float f2) {
        d dVar = this.mCycleOscillator;
        CurveFit curveFit = dVar.f;
        if (curveFit != null) {
            curveFit.getPos(f2, dVar.g);
        } else {
            double[] dArr = dVar.g;
            dArr[0] = dVar.e[0];
            dArr[1] = dVar.b[0];
        }
        return (float) ((dVar.a.getValue(f2) * dVar.g[1]) + dVar.g[0]);
    }

    public CurveFit getCurveFit() {
        return this.mCurveFit;
    }

    public float getSlope(float f2) {
        d dVar = this.mCycleOscillator;
        CurveFit curveFit = dVar.f;
        if (curveFit != null) {
            double d2 = f2;
            curveFit.getSlope(d2, dVar.h);
            dVar.f.getPos(d2, dVar.g);
        } else {
            double[] dArr = dVar.h;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
        }
        double d3 = f2;
        double value = dVar.a.getValue(d3);
        double slope = dVar.a.getSlope(d3);
        double[] dArr2 = dVar.h;
        return (float) ((slope * dVar.g[1]) + (value * dArr2[1]) + dArr2[0]);
    }

    public void setPoint(int i2, int i3, int i4, float f2, float f3, float f4, ConstraintAttribute constraintAttribute) {
        this.mWavePoints.add(new p(i2, f2, f3, f4));
        if (i4 != -1) {
            this.mVariesBy = i4;
        }
        this.mWaveShape = i3;
        this.mCustom = constraintAttribute;
    }

    public abstract void setProperty(View view, float f2);

    public void setType(String str) {
        this.mType = str;
    }

    @TargetApi(19)
    public void setup(float f2) {
        int size = this.mWavePoints.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.mWavePoints, new a());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) double.class, size, 2);
        this.mCycleOscillator = new d(this.mWaveShape, size);
        int i2 = 0;
        for (p pVar : this.mWavePoints) {
            float f3 = pVar.d;
            double d2 = f3;
            Double.isNaN(d2);
            Double.isNaN(d2);
            dArr[i2] = d2 * 0.01d;
            double[] dArr3 = dArr2[i2];
            float f4 = pVar.b;
            dArr3[0] = f4;
            double[] dArr4 = dArr2[i2];
            float f5 = pVar.c;
            dArr4[1] = f5;
            d dVar = this.mCycleOscillator;
            int i3 = pVar.a;
            double[] dArr5 = dVar.c;
            double d3 = i3;
            Double.isNaN(d3);
            Double.isNaN(d3);
            Double.isNaN(d3);
            dArr5[i2] = d3 / 100.0d;
            dVar.d[i2] = f3;
            dVar.e[i2] = f5;
            dVar.b[i2] = f4;
            i2++;
            dArr2 = dArr2;
        }
        double[][] dArr6 = dArr2;
        d dVar2 = this.mCycleOscillator;
        double[][] dArr7 = (double[][]) Array.newInstance((Class<?>) double.class, dVar2.c.length, 2);
        float[] fArr = dVar2.b;
        dVar2.g = new double[fArr.length + 1];
        dVar2.h = new double[fArr.length + 1];
        if (dVar2.c[0] > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            dVar2.a.addPoint(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, dVar2.d[0]);
        }
        double[] dArr8 = dVar2.c;
        int length = dArr8.length - 1;
        if (dArr8[length] < 1.0d) {
            dVar2.a.addPoint(1.0d, dVar2.d[length]);
        }
        for (int i4 = 0; i4 < dArr7.length; i4++) {
            dArr7[i4][0] = dVar2.e[i4];
            int i5 = 0;
            while (true) {
                if (i5 < dVar2.b.length) {
                    dArr7[i5][1] = r8[i5];
                    i5++;
                }
            }
            dVar2.a.addPoint(dVar2.c[i4], dVar2.d[i4]);
        }
        dVar2.a.normalize();
        double[] dArr9 = dVar2.c;
        if (dArr9.length > 1) {
            dVar2.f = CurveFit.get(0, dArr9, dArr7);
        } else {
            dVar2.f = null;
        }
        this.mCurveFit = CurveFit.get(0, dArr, dArr6);
    }

    public String toString() {
        String string = this.mType;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (p pVar : this.mWavePoints) {
            StringBuilder sbE = v1.e(string, "[");
            sbE.append(pVar.a);
            sbE.append(" , ");
            sbE.append(decimalFormat.format(pVar.b));
            sbE.append("] ");
            string = sbE.toString();
        }
        return string;
    }

    public boolean variesByPath() {
        return this.mVariesBy == 1;
    }

    public void setPoint(int i2, int i3, int i4, float f2, float f3, float f4) {
        this.mWavePoints.add(new p(i2, f2, f3, f4));
        if (i4 != -1) {
            this.mVariesBy = i4;
        }
        this.mWaveShape = i3;
    }
}
