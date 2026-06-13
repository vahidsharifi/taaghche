package androidx.constraintlayout.motion.widget;

import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.widget.ConstraintAttribute;
import defpackage.v1;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class SplineSet {
    private static final String TAG = "SplineSet";
    private int count;
    public CurveFit mCurveFit;
    private String mType;
    public int[] mTimePoints = new int[10];
    public float[] mValues = new float[10];

    public static class a extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void setProperty(View view, float f) {
            view.setAlpha(get(f));
        }
    }

    public static class b extends SplineSet {
        public SparseArray<ConstraintAttribute> a;
        public float[] b;

        public b(String str, SparseArray<ConstraintAttribute> sparseArray) {
            String str2 = str.split(",")[1];
            this.a = sparseArray;
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void setPoint(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void setProperty(View view, float f) {
            this.mCurveFit.getPos(f, this.b);
            this.a.valueAt(0).setInterpolatedValue(view, this.b);
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void setup(int i) {
            int size = this.a.size();
            int iNoOfInterpValues = this.a.valueAt(0).noOfInterpValues();
            double[] dArr = new double[size];
            this.b = new float[iNoOfInterpValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) double.class, size, iNoOfInterpValues);
            for (int i2 = 0; i2 < size; i2++) {
                int iKeyAt = this.a.keyAt(i2);
                ConstraintAttribute constraintAttributeValueAt = this.a.valueAt(i2);
                double d = iKeyAt;
                Double.isNaN(d);
                dArr[i2] = d * 0.01d;
                constraintAttributeValueAt.getValuesToInterpolate(this.b);
                int i3 = 0;
                while (true) {
                    if (i3 < this.b.length) {
                        dArr2[i2][i3] = r6[i3];
                        i3++;
                    }
                }
            }
            this.mCurveFit = CurveFit.get(i, dArr, dArr2);
        }
    }

    public static class c extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void setProperty(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setElevation(get(f));
            }
        }
    }

    public static class d extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void setProperty(View view, float f) {
        }
    }

    public static class e extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void setProperty(View view, float f) {
            view.setPivotX(get(f));
        }
    }

    public static class f extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void setProperty(View view, float f) {
            view.setPivotY(get(f));
        }
    }

    public static class g extends SplineSet {
        public boolean a = false;

        @Override // androidx.constraintlayout.motion.widget.SplineSet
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

    public static class h extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void setProperty(View view, float f) {
            view.setRotation(get(f));
        }
    }

    public static class i extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void setProperty(View view, float f) {
            view.setRotationX(get(f));
        }
    }

    public static class j extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void setProperty(View view, float f) {
            view.setRotationY(get(f));
        }
    }

    public static class k extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void setProperty(View view, float f) {
            view.setScaleX(get(f));
        }
    }

    public static class l extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void setProperty(View view, float f) {
            view.setScaleY(get(f));
        }
    }

    public static class m extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void setProperty(View view, float f) {
            view.setTranslationX(get(f));
        }
    }

    public static class n extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void setProperty(View view, float f) {
            view.setTranslationY(get(f));
        }
    }

    public static class o extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void setProperty(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setTranslationZ(get(f));
            }
        }
    }

    public static SplineSet makeCustomSpline(String str, SparseArray<ConstraintAttribute> sparseArray) {
        return new b(str, sparseArray);
    }

    public static SplineSet makeSpline(String str) {
        str.getClass();
        switch (str) {
        }
        return new a();
    }

    public float get(float f2) {
        return (float) this.mCurveFit.getPos(f2, 0);
    }

    public CurveFit getCurveFit() {
        return this.mCurveFit;
    }

    public float getSlope(float f2) {
        return (float) this.mCurveFit.getSlope(f2, 0);
    }

    public void setPoint(int i2, float f2) {
        int[] iArr = this.mTimePoints;
        if (iArr.length < this.count + 1) {
            this.mTimePoints = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.mValues;
            this.mValues = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.mTimePoints;
        int i3 = this.count;
        iArr2[i3] = i2;
        this.mValues[i3] = f2;
        this.count = i3 + 1;
    }

    public abstract void setProperty(View view, float f2);

    public void setType(String str) {
        this.mType = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setup(int r15) {
        /*
            r14 = this;
            int r0 = r14.count
            if (r0 != 0) goto L5
            return
        L5:
            int[] r1 = r14.mTimePoints
            float[] r2 = r14.mValues
            r3 = 1
            int r0 = r0 - r3
            int r4 = r1.length
            int r4 = r4 + 10
            int[] r4 = new int[r4]
            r5 = 0
            r4[r5] = r0
            r4[r3] = r5
            r0 = 2
            r6 = 2
        L17:
            if (r6 <= 0) goto L67
            int r6 = r6 + (-1)
            r7 = r4[r6]
            int r6 = r6 + (-1)
            r8 = r4[r6]
            if (r7 >= r8) goto L17
            r9 = r1[r8]
            r10 = r7
            r11 = r10
        L27:
            if (r10 >= r8) goto L42
            r12 = r1[r10]
            if (r12 > r9) goto L3f
            r12 = r1[r11]
            r13 = r1[r10]
            r1[r11] = r13
            r1[r10] = r12
            r12 = r2[r11]
            r13 = r2[r10]
            r2[r11] = r13
            r2[r10] = r12
            int r11 = r11 + 1
        L3f:
            int r10 = r10 + 1
            goto L27
        L42:
            r9 = r1[r11]
            r10 = r1[r8]
            r1[r11] = r10
            r1[r8] = r9
            r9 = r2[r11]
            r10 = r2[r8]
            r2[r11] = r10
            r2[r8] = r9
            int r9 = r6 + 1
            int r10 = r11 + (-1)
            r4[r6] = r10
            int r6 = r9 + 1
            r4[r9] = r7
            int r7 = r6 + 1
            r4[r6] = r8
            int r6 = r7 + 1
            int r11 = r11 + 1
            r4[r7] = r11
            goto L17
        L67:
            r1 = 1
            r2 = 1
        L69:
            int r4 = r14.count
            if (r1 >= r4) goto L7c
            int[] r4 = r14.mTimePoints
            int r6 = r1 + (-1)
            r6 = r4[r6]
            r4 = r4[r1]
            if (r6 == r4) goto L79
            int r2 = r2 + 1
        L79:
            int r1 = r1 + 1
            goto L69
        L7c:
            double[] r1 = new double[r2]
            int[] r0 = new int[r0]
            r0[r3] = r3
            r0[r5] = r2
            java.lang.Class<double> r2 = double.class
            java.lang.Object r0 = java.lang.reflect.Array.newInstance(r2, r0)
            double[][] r0 = (double[][]) r0
            r2 = 0
            r3 = 0
        L8e:
            int r4 = r14.count
            if (r2 >= r4) goto Lbe
            if (r2 <= 0) goto L9f
            int[] r4 = r14.mTimePoints
            r6 = r4[r2]
            int r7 = r2 + (-1)
            r4 = r4[r7]
            if (r6 != r4) goto L9f
            goto Lbb
        L9f:
            int[] r4 = r14.mTimePoints
            r4 = r4[r2]
            double r6 = (double) r4
            r8 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            java.lang.Double.isNaN(r6)
            double r6 = r6 * r8
            r1[r3] = r6
            r4 = r0[r3]
            float[] r6 = r14.mValues
            r6 = r6[r2]
            double r6 = (double) r6
            r4[r5] = r6
            int r3 = r3 + 1
        Lbb:
            int r2 = r2 + 1
            goto L8e
        Lbe:
            androidx.constraintlayout.motion.utils.CurveFit r15 = androidx.constraintlayout.motion.utils.CurveFit.get(r15, r1, r0)
            r14.mCurveFit = r15
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.SplineSet.setup(int):void");
    }

    public String toString() {
        String string = this.mType;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i2 = 0; i2 < this.count; i2++) {
            StringBuilder sbE = v1.e(string, "[");
            sbE.append(this.mTimePoints[i2]);
            sbE.append(" , ");
            sbE.append(decimalFormat.format(this.mValues[i2]));
            sbE.append("] ");
            string = sbE.toString();
        }
        return string;
    }
}
