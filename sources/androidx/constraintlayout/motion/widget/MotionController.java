package androidx.constraintlayout.motion.widget;

import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.motion.utils.VelocityMatrix;
import androidx.constraintlayout.motion.widget.KeyCycleOscillator;
import androidx.constraintlayout.motion.widget.SplineSet;
import androidx.constraintlayout.motion.widget.TimeCycleSplineSet;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.ad0;
import defpackage.d42;
import defpackage.h0;
import defpackage.ko1;
import defpackage.p12;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class MotionController {
    private static final boolean DEBUG = false;
    public static final int DRAW_PATH_AS_CONFIGURED = 4;
    public static final int DRAW_PATH_BASIC = 1;
    public static final int DRAW_PATH_CARTESIAN = 3;
    public static final int DRAW_PATH_NONE = 0;
    public static final int DRAW_PATH_RECTANGLE = 5;
    public static final int DRAW_PATH_RELATIVE = 2;
    public static final int DRAW_PATH_SCREEN = 6;
    private static final boolean FAVOR_FIXED_SIZE_VIEWS = false;
    public static final int HORIZONTAL_PATH_X = 2;
    public static final int HORIZONTAL_PATH_Y = 3;
    public static final int PATH_PERCENT = 0;
    public static final int PATH_PERPENDICULAR = 1;
    private static final String TAG = "MotionController";
    public static final int VERTICAL_PATH_X = 4;
    public static final int VERTICAL_PATH_Y = 5;
    public String[] attributeTable;
    private CurveFit mArcSpline;
    private int[] mAttributeInterpCount;
    private String[] mAttributeNames;
    private HashMap<String, SplineSet> mAttributesMap;
    public String mConstraintTag;
    private HashMap<String, KeyCycleOscillator> mCycleMap;
    public int mId;
    private double[] mInterpolateData;
    private int[] mInterpolateVariables;
    private double[] mInterpolateVelocity;
    private KeyTrigger[] mKeyTriggers;
    private CurveFit[] mSpline;
    private HashMap<String, TimeCycleSplineSet> mTimeCycleAttributesMap;
    public View mView;
    private int mCurveFitType = -1;
    private d42 mStartMotionPath = new d42();
    private d42 mEndMotionPath = new d42();
    private a mStartPoint = new a();
    private a mEndPoint = new a();
    public float mMotionStagger = Float.NaN;
    public float mStaggerOffset = 0.0f;
    public float mStaggerScale = 1.0f;
    private int MAX_DIMENSION = 4;
    private float[] mValuesBuff = new float[4];
    private ArrayList<d42> mMotionPaths = new ArrayList<>();
    private float[] mVelocity = new float[1];
    private ArrayList<Key> mKeyList = new ArrayList<>();
    private int mPathMotionArc = Key.UNSET;

    public MotionController(View view) {
        setView(view);
    }

    private float getAdjustedPosition(float f, float[] fArr) {
        float f2 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f3 = this.mStaggerScale;
            if (f3 != 1.0d) {
                float f4 = this.mStaggerOffset;
                if (f < f4) {
                    f = 0.0f;
                }
                if (f > f4 && f < 1.0d) {
                    f = (f - f4) * f3;
                }
            }
        }
        Easing easing = this.mStartMotionPath.a;
        float f5 = Float.NaN;
        for (d42 d42Var : this.mMotionPaths) {
            Easing easing2 = d42Var.a;
            if (easing2 != null) {
                float f6 = d42Var.c;
                if (f6 < f) {
                    easing = easing2;
                    f2 = f6;
                } else if (Float.isNaN(f5)) {
                    f5 = d42Var.c;
                }
            }
        }
        if (easing != null) {
            float f7 = (Float.isNaN(f5) ? 1.0f : f5) - f2;
            double d = (f - f2) / f7;
            f = (((float) easing.get(d)) * f7) + f2;
            if (fArr != null) {
                fArr[0] = (float) easing.getDiff(d);
            }
        }
        return f;
    }

    private float getPreCycleDistance() {
        float[] fArr = new float[2];
        float f = 1.0f / 99;
        double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double d2 = 0.0d;
        int i = 0;
        float f2 = 0.0f;
        while (i < 100) {
            float f3 = i * f;
            double d3 = f3;
            Easing easing = this.mStartMotionPath.a;
            float f4 = Float.NaN;
            float f5 = 0.0f;
            for (d42 d42Var : this.mMotionPaths) {
                Easing easing2 = d42Var.a;
                float f6 = f;
                if (easing2 != null) {
                    float f7 = d42Var.c;
                    if (f7 < f3) {
                        f5 = f7;
                        easing = easing2;
                    } else if (Float.isNaN(f4)) {
                        f4 = d42Var.c;
                    }
                }
                f = f6;
            }
            float f8 = f;
            if (easing != null) {
                if (Float.isNaN(f4)) {
                    f4 = 1.0f;
                }
                d3 = (((float) easing.get((f3 - f5) / r16)) * (f4 - f5)) + f5;
            }
            this.mSpline[0].getPos(d3, this.mInterpolateData);
            this.mStartMotionPath.d(this.mInterpolateVariables, this.mInterpolateData, fArr, 0);
            if (i > 0) {
                double d4 = f2;
                double d5 = fArr[1];
                Double.isNaN(d5);
                double d6 = d2 - d5;
                double d7 = fArr[0];
                Double.isNaN(d7);
                double dHypot = Math.hypot(d6, d - d7);
                Double.isNaN(d4);
                f2 = (float) (dHypot + d4);
            }
            d = fArr[0];
            d2 = fArr[1];
            i++;
            f = f8;
        }
        return f2;
    }

    private void insertKey(d42 d42Var) {
        if (Collections.binarySearch(this.mMotionPaths, d42Var) == 0) {
            float f = d42Var.d;
        }
        this.mMotionPaths.add((-r0) - 1, d42Var);
    }

    private void readView(d42 d42Var) {
        d42Var.f((int) this.mView.getX(), (int) this.mView.getY(), this.mView.getWidth(), this.mView.getHeight());
    }

    public void addKey(Key key) {
        this.mKeyList.add(key);
    }

    public void addKeys(ArrayList<Key> arrayList) {
        this.mKeyList.addAll(arrayList);
    }

    public void buildBounds(float[] fArr, int i) {
        float f = 1.0f / (i - 1);
        HashMap<String, SplineSet> map = this.mAttributesMap;
        if (map != null) {
            map.get(Key.TRANSLATION_X);
        }
        HashMap<String, SplineSet> map2 = this.mAttributesMap;
        if (map2 != null) {
            map2.get(Key.TRANSLATION_Y);
        }
        HashMap<String, KeyCycleOscillator> map3 = this.mCycleMap;
        if (map3 != null) {
            map3.get(Key.TRANSLATION_X);
        }
        HashMap<String, KeyCycleOscillator> map4 = this.mCycleMap;
        if (map4 != null) {
            map4.get(Key.TRANSLATION_Y);
        }
        for (int i2 = 0; i2 < i; i2++) {
            float f2 = i2 * f;
            float f3 = this.mStaggerScale;
            float f4 = 0.0f;
            if (f3 != 1.0f) {
                float f5 = this.mStaggerOffset;
                if (f2 < f5) {
                    f2 = 0.0f;
                }
                if (f2 > f5 && f2 < 1.0d) {
                    f2 = (f2 - f5) * f3;
                }
            }
            double d = f2;
            Easing easing = this.mStartMotionPath.a;
            float f6 = Float.NaN;
            for (d42 d42Var : this.mMotionPaths) {
                Easing easing2 = d42Var.a;
                if (easing2 != null) {
                    float f7 = d42Var.c;
                    if (f7 < f2) {
                        easing = easing2;
                        f4 = f7;
                    } else if (Float.isNaN(f6)) {
                        f6 = d42Var.c;
                    }
                }
            }
            if (easing != null) {
                if (Float.isNaN(f6)) {
                    f6 = 1.0f;
                }
                d = (((float) easing.get((f2 - f4) / r11)) * (f6 - f4)) + f4;
            }
            this.mSpline[0].getPos(d, this.mInterpolateData);
            CurveFit curveFit = this.mArcSpline;
            if (curveFit != null) {
                double[] dArr = this.mInterpolateData;
                if (dArr.length > 0) {
                    curveFit.getPos(d, dArr);
                }
            }
            this.mStartMotionPath.c(this.mInterpolateVariables, this.mInterpolateData, fArr, i2 * 2);
        }
    }

    public int buildKeyBounds(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] timePoints = this.mSpline[0].getTimePoints();
        if (iArr != null) {
            Iterator<d42> it = this.mMotionPaths.iterator();
            int i = 0;
            while (it.hasNext()) {
                iArr[i] = it.next().l;
                i++;
            }
        }
        int i2 = 0;
        for (double d : timePoints) {
            this.mSpline[0].getPos(d, this.mInterpolateData);
            this.mStartMotionPath.c(this.mInterpolateVariables, this.mInterpolateData, fArr, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    public int buildKeyFrames(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] timePoints = this.mSpline[0].getTimePoints();
        if (iArr != null) {
            Iterator<d42> it = this.mMotionPaths.iterator();
            int i = 0;
            while (it.hasNext()) {
                iArr[i] = it.next().l;
                i++;
            }
        }
        int i2 = 0;
        for (double d : timePoints) {
            this.mSpline[0].getPos(d, this.mInterpolateData);
            this.mStartMotionPath.d(this.mInterpolateVariables, this.mInterpolateData, fArr, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0065 A[PHI: r11
      0x0065: PHI (r11v2 float) = (r11v1 float), (r11v4 float) binds: [B:21:0x004b, B:26:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void buildPath(float[] r22, int r23) {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionController.buildPath(float[], int):void");
    }

    public void buildRect(float f, float[] fArr, int i) {
        this.mSpline[0].getPos(getAdjustedPosition(f, null), this.mInterpolateData);
        this.mStartMotionPath.e(this.mInterpolateVariables, this.mInterpolateData, fArr, i);
    }

    public void buildRectangles(float[] fArr, int i) {
        float f = 1.0f / (i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            this.mSpline[0].getPos(getAdjustedPosition(i2 * f, null), this.mInterpolateData);
            this.mStartMotionPath.e(this.mInterpolateVariables, this.mInterpolateData, fArr, i2 * 8);
        }
    }

    public int getAttributeValues(String str, float[] fArr, int i) {
        SplineSet splineSet = this.mAttributesMap.get(str);
        if (splineSet == null) {
            return -1;
        }
        for (int i2 = 0; i2 < fArr.length; i2++) {
            fArr[i2] = splineSet.get(i2 / (fArr.length - 1));
        }
        return fArr.length;
    }

    public void getDpDt(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float adjustedPosition = getAdjustedPosition(f, this.mVelocity);
        CurveFit[] curveFitArr = this.mSpline;
        int i = 0;
        if (curveFitArr == null) {
            d42 d42Var = this.mEndMotionPath;
            float f4 = d42Var.e;
            d42 d42Var2 = this.mStartMotionPath;
            float f5 = f4 - d42Var2.e;
            float f6 = d42Var.f - d42Var2.f;
            float f7 = d42Var.g - d42Var2.g;
            float f8 = (d42Var.h - d42Var2.h) + f6;
            fArr[0] = ((f7 + f5) * f2) + ((1.0f - f2) * f5);
            fArr[1] = (f8 * f3) + ((1.0f - f3) * f6);
            return;
        }
        double d = adjustedPosition;
        curveFitArr[0].getSlope(d, this.mInterpolateVelocity);
        this.mSpline[0].getPos(d, this.mInterpolateData);
        float f9 = this.mVelocity[0];
        while (true) {
            dArr = this.mInterpolateVelocity;
            if (i >= dArr.length) {
                break;
            }
            double d2 = dArr[i];
            double d3 = f9;
            Double.isNaN(d3);
            dArr[i] = d2 * d3;
            i++;
        }
        CurveFit curveFit = this.mArcSpline;
        if (curveFit == null) {
            this.mStartMotionPath.h(f2, f3, fArr, this.mInterpolateVariables, dArr, this.mInterpolateData);
            return;
        }
        double[] dArr2 = this.mInterpolateData;
        if (dArr2.length > 0) {
            curveFit.getPos(d, dArr2);
            this.mArcSpline.getSlope(d, this.mInterpolateVelocity);
            this.mStartMotionPath.h(f2, f3, fArr, this.mInterpolateVariables, this.mInterpolateVelocity, this.mInterpolateData);
        }
    }

    public int getDrawPath() {
        int iMax = this.mStartMotionPath.b;
        Iterator<d42> it = this.mMotionPaths.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().b);
        }
        return Math.max(iMax, this.mEndMotionPath.b);
    }

    public float getFinalX() {
        return this.mEndMotionPath.e;
    }

    public float getFinalY() {
        return this.mEndMotionPath.f;
    }

    public d42 getKeyFrame(int i) {
        return this.mMotionPaths.get(i);
    }

    public int getKeyFrameInfo(int i, int[] iArr) {
        float[] fArr = new float[2];
        int i2 = 0;
        int i3 = 0;
        for (Key key : this.mKeyList) {
            int i4 = key.mType;
            if (i4 == i || i != -1) {
                iArr[i3] = 0;
                int i5 = i3 + 1;
                iArr[i5] = i4;
                int i6 = i5 + 1;
                iArr[i6] = key.mFramePosition;
                this.mSpline[0].getPos(r8 / 100.0f, this.mInterpolateData);
                this.mStartMotionPath.d(this.mInterpolateVariables, this.mInterpolateData, fArr, 0);
                int i7 = i6 + 1;
                iArr[i7] = Float.floatToIntBits(fArr[0]);
                int i8 = i7 + 1;
                iArr[i8] = Float.floatToIntBits(fArr[1]);
                if (key instanceof KeyPosition) {
                    KeyPosition keyPosition = (KeyPosition) key;
                    int i9 = i8 + 1;
                    iArr[i9] = keyPosition.mPositionType;
                    int i10 = i9 + 1;
                    iArr[i10] = Float.floatToIntBits(keyPosition.mPercentX);
                    i8 = i10 + 1;
                    iArr[i8] = Float.floatToIntBits(keyPosition.mPercentY);
                }
                int i11 = i8 + 1;
                iArr[i3] = i11 - i3;
                i2++;
                i3 = i11;
            }
        }
        return i2;
    }

    public float getKeyFrameParameter(int i, float f, float f2) {
        d42 d42Var = this.mEndMotionPath;
        float f3 = d42Var.e;
        d42 d42Var2 = this.mStartMotionPath;
        float f4 = d42Var2.e;
        float f5 = f3 - f4;
        float f6 = d42Var.f;
        float f7 = d42Var2.f;
        float f8 = f6 - f7;
        float f9 = (d42Var2.g / 2.0f) + f4;
        float f10 = (d42Var2.h / 2.0f) + f7;
        float fHypot = (float) Math.hypot(f5, f8);
        if (fHypot < 1.0E-7d) {
            return Float.NaN;
        }
        float f11 = f - f9;
        float f12 = f2 - f10;
        if (((float) Math.hypot(f11, f12)) == 0.0f) {
            return 0.0f;
        }
        float f13 = (f12 * f8) + (f11 * f5);
        if (i == 0) {
            return f13 / fHypot;
        }
        if (i == 1) {
            return (float) Math.sqrt((fHypot * fHypot) - (f13 * f13));
        }
        if (i == 2) {
            return f11 / f5;
        }
        if (i == 3) {
            return f12 / f5;
        }
        if (i == 4) {
            return f11 / f8;
        }
        if (i != 5) {
            return 0.0f;
        }
        return f12 / f8;
    }

    public ko1 getPositionKeyframe(int i, int i2, float f, float f2) {
        RectF rectF = new RectF();
        d42 d42Var = this.mStartMotionPath;
        float f3 = d42Var.e;
        rectF.left = f3;
        float f4 = d42Var.f;
        rectF.top = f4;
        rectF.right = f3 + d42Var.g;
        rectF.bottom = f4 + d42Var.h;
        RectF rectF2 = new RectF();
        d42 d42Var2 = this.mEndMotionPath;
        float f5 = d42Var2.e;
        rectF2.left = f5;
        float f6 = d42Var2.f;
        rectF2.top = f6;
        rectF2.right = f5 + d42Var2.g;
        rectF2.bottom = f6 + d42Var2.h;
        for (Key key : this.mKeyList) {
            if (key instanceof ko1) {
                ko1 ko1Var = (ko1) key;
                if (ko1Var.intersects(i, i2, rectF, rectF2, f, f2)) {
                    return ko1Var;
                }
            }
        }
        return null;
    }

    public void getPostLayoutDvDp(float f, int i, int i2, float f2, float f3, float[] fArr) {
        float adjustedPosition = getAdjustedPosition(f, this.mVelocity);
        HashMap<String, SplineSet> map = this.mAttributesMap;
        SplineSet splineSet = map == null ? null : map.get(Key.TRANSLATION_X);
        HashMap<String, SplineSet> map2 = this.mAttributesMap;
        SplineSet splineSet2 = map2 == null ? null : map2.get(Key.TRANSLATION_Y);
        HashMap<String, SplineSet> map3 = this.mAttributesMap;
        SplineSet splineSet3 = map3 == null ? null : map3.get(Key.ROTATION);
        HashMap<String, SplineSet> map4 = this.mAttributesMap;
        SplineSet splineSet4 = map4 == null ? null : map4.get(Key.SCALE_X);
        HashMap<String, SplineSet> map5 = this.mAttributesMap;
        SplineSet splineSet5 = map5 == null ? null : map5.get(Key.SCALE_Y);
        HashMap<String, KeyCycleOscillator> map6 = this.mCycleMap;
        KeyCycleOscillator keyCycleOscillator = map6 == null ? null : map6.get(Key.TRANSLATION_X);
        HashMap<String, KeyCycleOscillator> map7 = this.mCycleMap;
        KeyCycleOscillator keyCycleOscillator2 = map7 == null ? null : map7.get(Key.TRANSLATION_Y);
        HashMap<String, KeyCycleOscillator> map8 = this.mCycleMap;
        KeyCycleOscillator keyCycleOscillator3 = map8 == null ? null : map8.get(Key.ROTATION);
        HashMap<String, KeyCycleOscillator> map9 = this.mCycleMap;
        KeyCycleOscillator keyCycleOscillator4 = map9 == null ? null : map9.get(Key.SCALE_X);
        HashMap<String, KeyCycleOscillator> map10 = this.mCycleMap;
        KeyCycleOscillator keyCycleOscillator5 = map10 != null ? map10.get(Key.SCALE_Y) : null;
        VelocityMatrix velocityMatrix = new VelocityMatrix();
        velocityMatrix.clear();
        velocityMatrix.setRotationVelocity(splineSet3, adjustedPosition);
        velocityMatrix.setTranslationVelocity(splineSet, splineSet2, adjustedPosition);
        velocityMatrix.setScaleVelocity(splineSet4, splineSet5, adjustedPosition);
        velocityMatrix.setRotationVelocity(keyCycleOscillator3, adjustedPosition);
        velocityMatrix.setTranslationVelocity(keyCycleOscillator, keyCycleOscillator2, adjustedPosition);
        velocityMatrix.setScaleVelocity(keyCycleOscillator4, keyCycleOscillator5, adjustedPosition);
        CurveFit curveFit = this.mArcSpline;
        if (curveFit != null) {
            double[] dArr = this.mInterpolateData;
            if (dArr.length > 0) {
                double d = adjustedPosition;
                curveFit.getPos(d, dArr);
                this.mArcSpline.getSlope(d, this.mInterpolateVelocity);
                this.mStartMotionPath.h(f2, f3, fArr, this.mInterpolateVariables, this.mInterpolateVelocity, this.mInterpolateData);
            }
            velocityMatrix.applyTransform(f2, f3, i, i2, fArr);
            return;
        }
        int i3 = 0;
        if (this.mSpline == null) {
            d42 d42Var = this.mEndMotionPath;
            float f4 = d42Var.e;
            d42 d42Var2 = this.mStartMotionPath;
            float f5 = f4 - d42Var2.e;
            KeyCycleOscillator keyCycleOscillator6 = keyCycleOscillator5;
            float f6 = d42Var.f - d42Var2.f;
            KeyCycleOscillator keyCycleOscillator7 = keyCycleOscillator4;
            float f7 = d42Var.g - d42Var2.g;
            float f8 = (d42Var.h - d42Var2.h) + f6;
            fArr[0] = ((f7 + f5) * f2) + ((1.0f - f2) * f5);
            fArr[1] = (f8 * f3) + ((1.0f - f3) * f6);
            velocityMatrix.clear();
            velocityMatrix.setRotationVelocity(splineSet3, adjustedPosition);
            velocityMatrix.setTranslationVelocity(splineSet, splineSet2, adjustedPosition);
            velocityMatrix.setScaleVelocity(splineSet4, splineSet5, adjustedPosition);
            velocityMatrix.setRotationVelocity(keyCycleOscillator3, adjustedPosition);
            velocityMatrix.setTranslationVelocity(keyCycleOscillator, keyCycleOscillator2, adjustedPosition);
            velocityMatrix.setScaleVelocity(keyCycleOscillator7, keyCycleOscillator6, adjustedPosition);
            velocityMatrix.applyTransform(f2, f3, i, i2, fArr);
            return;
        }
        double adjustedPosition2 = getAdjustedPosition(adjustedPosition, this.mVelocity);
        this.mSpline[0].getSlope(adjustedPosition2, this.mInterpolateVelocity);
        this.mSpline[0].getPos(adjustedPosition2, this.mInterpolateData);
        float f9 = this.mVelocity[0];
        while (true) {
            double[] dArr2 = this.mInterpolateVelocity;
            if (i3 >= dArr2.length) {
                this.mStartMotionPath.h(f2, f3, fArr, this.mInterpolateVariables, dArr2, this.mInterpolateData);
                velocityMatrix.applyTransform(f2, f3, i, i2, fArr);
                return;
            } else {
                double d2 = dArr2[i3];
                double d3 = f9;
                Double.isNaN(d3);
                dArr2[i3] = d2 * d3;
                i3++;
            }
        }
    }

    public float getStartX() {
        return this.mStartMotionPath.e;
    }

    public float getStartY() {
        return this.mStartMotionPath.f;
    }

    public int getkeyFramePositions(int[] iArr, float[] fArr) {
        int i = 0;
        int i2 = 0;
        for (Key key : this.mKeyList) {
            iArr[i] = (key.mType * 1000) + key.mFramePosition;
            this.mSpline[0].getPos(r6 / 100.0f, this.mInterpolateData);
            this.mStartMotionPath.d(this.mInterpolateVariables, this.mInterpolateData, fArr, i2);
            i2 += 2;
            i++;
        }
        return i;
    }

    public boolean interpolate(View view, float f, long j, KeyCache keyCache) {
        boolean property;
        TimeCycleSplineSet.d dVar;
        float f2;
        TimeCycleSplineSet.d dVar2;
        float adjustedPosition = getAdjustedPosition(f, null);
        HashMap<String, SplineSet> map = this.mAttributesMap;
        if (map != null) {
            Iterator<SplineSet> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().setProperty(view, adjustedPosition);
            }
        }
        HashMap<String, TimeCycleSplineSet> map2 = this.mTimeCycleAttributesMap;
        if (map2 != null) {
            dVar = null;
            property = false;
            for (TimeCycleSplineSet timeCycleSplineSet : map2.values()) {
                if (timeCycleSplineSet instanceof TimeCycleSplineSet.d) {
                    dVar = (TimeCycleSplineSet.d) timeCycleSplineSet;
                } else {
                    property |= timeCycleSplineSet.setProperty(view, adjustedPosition, j, keyCache);
                }
            }
        } else {
            property = false;
            dVar = null;
        }
        CurveFit[] curveFitArr = this.mSpline;
        if (curveFitArr != null) {
            double d = adjustedPosition;
            curveFitArr[0].getPos(d, this.mInterpolateData);
            this.mSpline[0].getSlope(d, this.mInterpolateVelocity);
            CurveFit curveFit = this.mArcSpline;
            if (curveFit != null) {
                double[] dArr = this.mInterpolateData;
                if (dArr.length > 0) {
                    curveFit.getPos(d, dArr);
                    this.mArcSpline.getSlope(d, this.mInterpolateVelocity);
                }
            }
            d42 d42Var = this.mStartMotionPath;
            int[] iArr = this.mInterpolateVariables;
            double[] dArr2 = this.mInterpolateData;
            double[] dArr3 = this.mInterpolateVelocity;
            float f3 = d42Var.e;
            float f4 = d42Var.f;
            float f5 = d42Var.g;
            float f6 = d42Var.h;
            if (iArr.length != 0) {
                f2 = f3;
                if (d42Var.m.length <= iArr[iArr.length - 1]) {
                    int i = iArr[iArr.length - 1] + 1;
                    d42Var.m = new double[i];
                    d42Var.n = new double[i];
                }
            } else {
                f2 = f3;
            }
            float f7 = f5;
            Arrays.fill(d42Var.m, Double.NaN);
            for (int i2 = 0; i2 < iArr.length; i2++) {
                d42Var.m[iArr[i2]] = dArr2[i2];
                d42Var.n[iArr[i2]] = dArr3[i2];
            }
            int i3 = 0;
            float f8 = Float.NaN;
            float f9 = 0.0f;
            float f10 = 0.0f;
            float f11 = f4;
            float f12 = f6;
            float f13 = 0.0f;
            float f14 = 0.0f;
            float f15 = f2;
            while (true) {
                double[] dArr4 = d42Var.m;
                if (i3 >= dArr4.length) {
                    break;
                }
                if (!Double.isNaN(dArr4[i3])) {
                    float f16 = (float) (Double.isNaN(d42Var.m[i3]) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d42Var.m[i3] + FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                    float f17 = (float) d42Var.n[i3];
                    if (i3 == 1) {
                        f9 = f17;
                        f15 = f16;
                    } else if (i3 == 2) {
                        f13 = f17;
                        f11 = f16;
                    } else if (i3 == 3) {
                        f10 = f17;
                        f7 = f16;
                    } else if (i3 == 4) {
                        f14 = f17;
                        f12 = f16;
                    } else if (i3 == 5) {
                        f8 = f16;
                    }
                }
                i3++;
            }
            if (Float.isNaN(f8)) {
                if (!Float.isNaN(Float.NaN)) {
                    view.setRotation(Float.NaN);
                }
                dVar2 = dVar;
            } else {
                double d2 = Float.isNaN(Float.NaN) ? 0.0f : Float.NaN;
                double d3 = f8;
                dVar2 = dVar;
                double degrees = Math.toDegrees(Math.atan2((f14 / 2.0f) + f13, (f10 / 2.0f) + f9));
                Double.isNaN(d3);
                Double.isNaN(d3);
                Double.isNaN(d2);
                Double.isNaN(d2);
                view.setRotation((float) (degrees + d3 + d2));
            }
            float f18 = f15 + 0.5f;
            int i4 = (int) f18;
            float f19 = f11 + 0.5f;
            int i5 = (int) f19;
            int i6 = (int) (f18 + f7);
            int i7 = (int) (f19 + f12);
            int i8 = i6 - i4;
            int i9 = i7 - i5;
            if ((i8 == view.getMeasuredWidth() && i9 == view.getMeasuredHeight()) ? false : true) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
            }
            view.layout(i4, i5, i6, i7);
            HashMap<String, SplineSet> map3 = this.mAttributesMap;
            if (map3 != null) {
                for (SplineSet splineSet : map3.values()) {
                    if (splineSet instanceof SplineSet.d) {
                        double[] dArr5 = this.mInterpolateVelocity;
                        view.setRotation(((SplineSet.d) splineSet).get(adjustedPosition) + ((float) Math.toDegrees(Math.atan2(dArr5[1], dArr5[0]))));
                    }
                }
            }
            if (dVar2 != null) {
                double[] dArr6 = this.mInterpolateVelocity;
                view.setRotation(dVar2.get(adjustedPosition, j, view, keyCache) + ((float) Math.toDegrees(Math.atan2(dArr6[1], dArr6[0]))));
                property = dVar2.mContinue | property;
            }
            int i10 = 1;
            while (true) {
                CurveFit[] curveFitArr2 = this.mSpline;
                if (i10 >= curveFitArr2.length) {
                    break;
                }
                curveFitArr2[i10].getPos(d, this.mValuesBuff);
                this.mStartMotionPath.k.get(this.mAttributeNames[i10 - 1]).setInterpolatedValue(view, this.mValuesBuff);
                i10++;
            }
            a aVar = this.mStartPoint;
            if (aVar.b == 0) {
                if (adjustedPosition <= 0.0f) {
                    view.setVisibility(aVar.c);
                } else if (adjustedPosition >= 1.0f) {
                    view.setVisibility(this.mEndPoint.c);
                } else if (this.mEndPoint.c != aVar.c) {
                    view.setVisibility(0);
                }
            }
            if (this.mKeyTriggers != null) {
                int i11 = 0;
                while (true) {
                    KeyTrigger[] keyTriggerArr = this.mKeyTriggers;
                    if (i11 >= keyTriggerArr.length) {
                        break;
                    }
                    keyTriggerArr[i11].conditionallyFire(adjustedPosition, view);
                    i11++;
                }
            }
        } else {
            d42 d42Var2 = this.mStartMotionPath;
            float f20 = d42Var2.e;
            d42 d42Var3 = this.mEndMotionPath;
            float fB = ad0.b(d42Var3.e, f20, adjustedPosition, f20);
            float f21 = d42Var2.f;
            float fB2 = ad0.b(d42Var3.f, f21, adjustedPosition, f21);
            float f22 = d42Var2.g;
            float f23 = d42Var3.g;
            float fB3 = ad0.b(f23, f22, adjustedPosition, f22);
            float f24 = d42Var2.h;
            float f25 = d42Var3.h;
            float f26 = fB + 0.5f;
            int i12 = (int) f26;
            float f27 = fB2 + 0.5f;
            int i13 = (int) f27;
            int i14 = (int) (f26 + fB3);
            int iB = (int) (f27 + ad0.b(f25, f24, adjustedPosition, f24));
            int i15 = i14 - i12;
            int i16 = iB - i13;
            if (f23 != f22 || f25 != f24) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i15, 1073741824), View.MeasureSpec.makeMeasureSpec(i16, 1073741824));
            }
            view.layout(i12, i13, i14, iB);
        }
        HashMap<String, KeyCycleOscillator> map4 = this.mCycleMap;
        if (map4 != null) {
            for (KeyCycleOscillator keyCycleOscillator : map4.values()) {
                if (keyCycleOscillator instanceof KeyCycleOscillator.f) {
                    double[] dArr7 = this.mInterpolateVelocity;
                    view.setRotation(((KeyCycleOscillator.f) keyCycleOscillator).get(adjustedPosition) + ((float) Math.toDegrees(Math.atan2(dArr7[1], dArr7[0]))));
                } else {
                    keyCycleOscillator.setProperty(view, adjustedPosition);
                }
            }
        }
        return property;
    }

    public String name() {
        return this.mView.getContext().getResources().getResourceEntryName(this.mView.getId());
    }

    public void positionKeyframe(View view, ko1 ko1Var, float f, float f2, String[] strArr, float[] fArr) {
        RectF rectF = new RectF();
        d42 d42Var = this.mStartMotionPath;
        float f3 = d42Var.e;
        rectF.left = f3;
        float f4 = d42Var.f;
        rectF.top = f4;
        rectF.right = f3 + d42Var.g;
        rectF.bottom = f4 + d42Var.h;
        RectF rectF2 = new RectF();
        d42 d42Var2 = this.mEndMotionPath;
        float f5 = d42Var2.e;
        rectF2.left = f5;
        float f6 = d42Var2.f;
        rectF2.top = f6;
        rectF2.right = f5 + d42Var2.g;
        rectF2.bottom = f6 + d42Var2.h;
        ko1Var.positionAttributes(view, rectF, rectF2, f, f2, strArr, fArr);
    }

    public void setDrawPath(int i) {
        this.mStartMotionPath.b = i;
    }

    public void setEndState(ConstraintWidget constraintWidget, ConstraintSet constraintSet) {
        d42 d42Var = this.mEndMotionPath;
        d42Var.c = 1.0f;
        d42Var.d = 1.0f;
        readView(d42Var);
        this.mEndMotionPath.f(constraintWidget.getX(), constraintWidget.getY(), constraintWidget.getWidth(), constraintWidget.getHeight());
        this.mEndMotionPath.a(constraintSet.getParameters(this.mId));
        this.mEndPoint.d(constraintWidget, constraintSet, this.mId);
    }

    public void setPathMotionArc(int i) {
        this.mPathMotionArc = i;
    }

    public void setStartCurrentState(View view) {
        d42 d42Var = this.mStartMotionPath;
        d42Var.c = 0.0f;
        d42Var.d = 0.0f;
        d42Var.f(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.mStartPoint.c(view);
    }

    public void setStartState(ConstraintWidget constraintWidget, ConstraintSet constraintSet) {
        d42 d42Var = this.mStartMotionPath;
        d42Var.c = 0.0f;
        d42Var.d = 0.0f;
        readView(d42Var);
        this.mStartMotionPath.f(constraintWidget.getX(), constraintWidget.getY(), constraintWidget.getWidth(), constraintWidget.getHeight());
        ConstraintSet.Constraint parameters = constraintSet.getParameters(this.mId);
        this.mStartMotionPath.a(parameters);
        this.mMotionStagger = parameters.motion.mMotionStagger;
        this.mStartPoint.d(constraintWidget, constraintSet, this.mId);
    }

    public void setView(View view) {
        this.mView = view;
        this.mId = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            this.mConstraintTag = ((ConstraintLayout.LayoutParams) layoutParams).getConstraintTag();
        }
    }

    public void setup(int i, int i2, float f, long j) {
        ArrayList arrayList;
        String[] strArr;
        Class<double> cls;
        int i3;
        String str;
        double[] dArr;
        double[][] dArr2;
        TimeCycleSplineSet timeCycleSplineSetMakeSpline;
        ConstraintAttribute constraintAttribute;
        SplineSet splineSetMakeSpline;
        ConstraintAttribute constraintAttribute2;
        Class<double> cls2 = double.class;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> map = new HashMap<>();
        int i4 = this.mPathMotionArc;
        if (i4 != Key.UNSET) {
            this.mStartMotionPath.j = i4;
        }
        a aVar = this.mStartPoint;
        a aVar2 = this.mEndPoint;
        if (aVar.b(aVar.a, aVar2.a)) {
            hashSet2.add(Key.ALPHA);
        }
        if (aVar.b(aVar.d, aVar2.d)) {
            hashSet2.add(Key.ELEVATION);
        }
        int i5 = aVar.c;
        int i6 = aVar2.c;
        if (i5 != i6 && aVar.b == 0 && (i5 == 0 || i6 == 0)) {
            hashSet2.add(Key.ALPHA);
        }
        if (aVar.b(aVar.e, aVar2.e)) {
            hashSet2.add(Key.ROTATION);
        }
        if (!Float.isNaN(aVar.o) || !Float.isNaN(aVar2.o)) {
            hashSet2.add(Key.TRANSITION_PATH_ROTATE);
        }
        if (!Float.isNaN(aVar.p) || !Float.isNaN(aVar2.p)) {
            hashSet2.add("progress");
        }
        if (aVar.b(aVar.f, aVar2.f)) {
            hashSet2.add(Key.ROTATION_X);
        }
        if (aVar.b(aVar.g, aVar2.g)) {
            hashSet2.add(Key.ROTATION_Y);
        }
        if (aVar.b(aVar.j, aVar2.j)) {
            hashSet2.add(Key.PIVOT_X);
        }
        if (aVar.b(aVar.k, aVar2.k)) {
            hashSet2.add(Key.PIVOT_Y);
        }
        if (aVar.b(aVar.h, aVar2.h)) {
            hashSet2.add(Key.SCALE_X);
        }
        if (aVar.b(aVar.i, aVar2.i)) {
            hashSet2.add(Key.SCALE_Y);
        }
        if (aVar.b(aVar.l, aVar2.l)) {
            hashSet2.add(Key.TRANSLATION_X);
        }
        if (aVar.b(aVar.m, aVar2.m)) {
            hashSet2.add(Key.TRANSLATION_Y);
        }
        if (aVar.b(aVar.n, aVar2.n)) {
            hashSet2.add(Key.TRANSLATION_Z);
        }
        ArrayList<Key> arrayList2 = this.mKeyList;
        if (arrayList2 != null) {
            arrayList = null;
            for (Key key : arrayList2) {
                if (key instanceof KeyPosition) {
                    KeyPosition keyPosition = (KeyPosition) key;
                    insertKey(new d42(i, i2, keyPosition, this.mStartMotionPath, this.mEndMotionPath));
                    int i7 = keyPosition.mCurveFit;
                    if (i7 != Key.UNSET) {
                        this.mCurveFitType = i7;
                    }
                } else if (key instanceof KeyCycle) {
                    key.getAttributeNames(hashSet3);
                } else if (key instanceof KeyTimeCycle) {
                    key.getAttributeNames(hashSet);
                } else if (key instanceof KeyTrigger) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((KeyTrigger) key);
                } else {
                    key.setInterpolation(map);
                    key.getAttributeNames(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        char c = 0;
        if (arrayList != null) {
            this.mKeyTriggers = (KeyTrigger[]) arrayList.toArray(new KeyTrigger[0]);
        }
        char c2 = 1;
        if (!hashSet2.isEmpty()) {
            this.mAttributesMap = new HashMap<>();
            for (String str2 : hashSet2) {
                if (str2.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str3 = str2.split(",")[c2];
                    for (Key key2 : this.mKeyList) {
                        HashMap<String, ConstraintAttribute> map2 = key2.mCustomConstraints;
                        if (map2 != null && (constraintAttribute2 = map2.get(str3)) != null) {
                            sparseArray.append(key2.mFramePosition, constraintAttribute2);
                        }
                    }
                    splineSetMakeSpline = SplineSet.makeCustomSpline(str2, sparseArray);
                } else {
                    splineSetMakeSpline = SplineSet.makeSpline(str2);
                }
                if (splineSetMakeSpline != null) {
                    splineSetMakeSpline.setType(str2);
                    this.mAttributesMap.put(str2, splineSetMakeSpline);
                }
                c2 = 1;
            }
            ArrayList<Key> arrayList3 = this.mKeyList;
            if (arrayList3 != null) {
                for (Key key3 : arrayList3) {
                    if (key3 instanceof KeyAttributes) {
                        key3.addValues(this.mAttributesMap);
                    }
                }
            }
            this.mStartPoint.a(this.mAttributesMap, 0);
            this.mEndPoint.a(this.mAttributesMap, 100);
            for (String str4 : this.mAttributesMap.keySet()) {
                this.mAttributesMap.get(str4).setup(map.containsKey(str4) ? map.get(str4).intValue() : 0);
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.mTimeCycleAttributesMap == null) {
                this.mTimeCycleAttributesMap = new HashMap<>();
            }
            for (String str5 : hashSet) {
                if (!this.mTimeCycleAttributesMap.containsKey(str5)) {
                    if (str5.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str6 = str5.split(",")[1];
                        for (Key key4 : this.mKeyList) {
                            HashMap<String, ConstraintAttribute> map3 = key4.mCustomConstraints;
                            if (map3 != null && (constraintAttribute = map3.get(str6)) != null) {
                                sparseArray2.append(key4.mFramePosition, constraintAttribute);
                            }
                        }
                        timeCycleSplineSetMakeSpline = TimeCycleSplineSet.makeCustomSpline(str5, sparseArray2);
                    } else {
                        timeCycleSplineSetMakeSpline = TimeCycleSplineSet.makeSpline(str5, j);
                    }
                    if (timeCycleSplineSetMakeSpline != null) {
                        timeCycleSplineSetMakeSpline.setType(str5);
                        this.mTimeCycleAttributesMap.put(str5, timeCycleSplineSetMakeSpline);
                    }
                }
            }
            ArrayList<Key> arrayList4 = this.mKeyList;
            if (arrayList4 != null) {
                for (Key key5 : arrayList4) {
                    if (key5 instanceof KeyTimeCycle) {
                        ((KeyTimeCycle) key5).addTimeValues(this.mTimeCycleAttributesMap);
                    }
                }
            }
            for (String str7 : this.mTimeCycleAttributesMap.keySet()) {
                this.mTimeCycleAttributesMap.get(str7).setup(map.containsKey(str7) ? map.get(str7).intValue() : 0);
            }
        }
        char c3 = 2;
        int size = this.mMotionPaths.size() + 2;
        d42[] d42VarArr = new d42[size];
        d42VarArr[0] = this.mStartMotionPath;
        d42VarArr[size - 1] = this.mEndMotionPath;
        if (this.mMotionPaths.size() > 0 && this.mCurveFitType == -1) {
            this.mCurveFitType = 0;
        }
        Iterator<d42> it = this.mMotionPaths.iterator();
        int i8 = 1;
        while (it.hasNext()) {
            d42VarArr[i8] = it.next();
            i8++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str8 : this.mEndMotionPath.k.keySet()) {
            if (this.mStartMotionPath.k.containsKey(str8)) {
                if (!hashSet2.contains("CUSTOM," + str8)) {
                    hashSet4.add(str8);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.mAttributeNames = strArr2;
        this.mAttributeInterpCount = new int[strArr2.length];
        int i9 = 0;
        while (true) {
            strArr = this.mAttributeNames;
            if (i9 >= strArr.length) {
                break;
            }
            String str9 = strArr[i9];
            this.mAttributeInterpCount[i9] = 0;
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    break;
                }
                if (d42VarArr[i10].k.containsKey(str9)) {
                    int[] iArr = this.mAttributeInterpCount;
                    iArr[i9] = d42VarArr[i10].k.get(str9).noOfInterpValues() + iArr[i9];
                    break;
                }
                i10++;
            }
            i9++;
        }
        boolean z = d42VarArr[0].j != Key.UNSET;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        int i11 = 1;
        while (i11 < size) {
            d42 d42Var = d42VarArr[i11];
            d42 d42Var2 = d42VarArr[i11 - 1];
            d42Var.getClass();
            zArr[c] = zArr[c] | d42Var.b(d42Var.d, d42Var2.d);
            zArr[1] = zArr[1] | d42Var.b(d42Var.e, d42Var2.e) | z;
            zArr[2] = zArr[2] | d42Var.b(d42Var.f, d42Var2.f) | z;
            zArr[3] = zArr[3] | d42Var.b(d42Var.g, d42Var2.g);
            zArr[4] = d42Var.b(d42Var.h, d42Var2.h) | zArr[4];
            i11++;
            c = 0;
        }
        int i12 = 0;
        for (int i13 = 1; i13 < length; i13++) {
            if (zArr[i13]) {
                i12++;
            }
        }
        int[] iArr2 = new int[i12];
        this.mInterpolateVariables = iArr2;
        this.mInterpolateData = new double[iArr2.length];
        this.mInterpolateVelocity = new double[iArr2.length];
        int i14 = 0;
        for (int i15 = 1; i15 < length; i15++) {
            if (zArr[i15]) {
                this.mInterpolateVariables[i14] = i15;
                i14++;
            }
        }
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) cls2, size, this.mInterpolateVariables.length);
        double[] dArr4 = new double[size];
        int i16 = 0;
        while (true) {
            int i17 = 6;
            if (i16 >= size) {
                break;
            }
            d42 d42Var3 = d42VarArr[i16];
            double[] dArr5 = dArr3[i16];
            int[] iArr3 = this.mInterpolateVariables;
            float[] fArr = new float[6];
            fArr[0] = d42Var3.d;
            fArr[1] = d42Var3.e;
            fArr[c3] = d42Var3.f;
            fArr[3] = d42Var3.g;
            fArr[4] = d42Var3.h;
            fArr[5] = d42Var3.i;
            int i18 = 0;
            int i19 = 0;
            while (i18 < iArr3.length) {
                if (iArr3[i18] < i17) {
                    dArr5[i19] = fArr[iArr3[i18]];
                    i19++;
                }
                i18++;
                i17 = 6;
            }
            dArr4[i16] = d42VarArr[i16].c;
            i16++;
            c3 = 2;
        }
        int i20 = 0;
        while (true) {
            int[] iArr4 = this.mInterpolateVariables;
            if (i20 >= iArr4.length) {
                break;
            }
            int i21 = iArr4[i20];
            String[] strArr3 = d42.o;
            if (i21 < 6) {
                String strA = h0.a(new StringBuilder(), strArr3[this.mInterpolateVariables[i20]], " [");
                for (int i22 = 0; i22 < size; i22++) {
                    StringBuilder sbA = p12.a(strA);
                    sbA.append(dArr3[i22][i20]);
                    strA = sbA.toString();
                }
            }
            i20++;
        }
        this.mSpline = new CurveFit[this.mAttributeNames.length + 1];
        int i23 = 0;
        while (true) {
            String[] strArr4 = this.mAttributeNames;
            if (i23 >= strArr4.length) {
                break;
            }
            String str10 = strArr4[i23];
            int i24 = 0;
            int i25 = 0;
            double[] dArr6 = null;
            double[][] dArr7 = null;
            while (i24 < size) {
                if (d42VarArr[i24].k.containsKey(str10)) {
                    if (dArr7 == null) {
                        dArr6 = new double[size];
                        dArr7 = (double[][]) Array.newInstance((Class<?>) cls2, size, d42VarArr[i24].k.get(str10).noOfInterpValues());
                    }
                    dArr6[i25] = d42VarArr[i24].c;
                    d42 d42Var4 = d42VarArr[i24];
                    double[] dArr8 = dArr7[i25];
                    ConstraintAttribute constraintAttribute3 = d42Var4.k.get(str10);
                    str = str10;
                    if (constraintAttribute3.noOfInterpValues() == 1) {
                        dArr = dArr6;
                        dArr2 = dArr7;
                        dArr8[0] = constraintAttribute3.getValueToInterpolate();
                    } else {
                        dArr = dArr6;
                        dArr2 = dArr7;
                        int iNoOfInterpValues = constraintAttribute3.noOfInterpValues();
                        constraintAttribute3.getValuesToInterpolate(new float[iNoOfInterpValues]);
                        int i26 = 0;
                        int i27 = 0;
                        while (i26 < iNoOfInterpValues) {
                            dArr8[i27] = r11[i26];
                            i26++;
                            iNoOfInterpValues = iNoOfInterpValues;
                            size = size;
                            i27++;
                            cls2 = cls2;
                        }
                    }
                    cls = cls2;
                    i3 = size;
                    i25++;
                    dArr6 = dArr;
                    dArr7 = dArr2;
                } else {
                    cls = cls2;
                    i3 = size;
                    str = str10;
                }
                i24++;
                str10 = str;
                size = i3;
                cls2 = cls;
            }
            i23++;
            this.mSpline[i23] = CurveFit.get(this.mCurveFitType, Arrays.copyOf(dArr6, i25), (double[][]) Arrays.copyOf(dArr7, i25));
            size = size;
            cls2 = cls2;
        }
        Class<double> cls3 = cls2;
        int i28 = size;
        this.mSpline[0] = CurveFit.get(this.mCurveFitType, dArr4, dArr3);
        if (d42VarArr[0].j != Key.UNSET) {
            int[] iArr5 = new int[i28];
            double[] dArr9 = new double[i28];
            double[][] dArr10 = (double[][]) Array.newInstance((Class<?>) cls3, i28, 2);
            for (int i29 = 0; i29 < i28; i29++) {
                iArr5[i29] = d42VarArr[i29].j;
                dArr9[i29] = d42VarArr[i29].c;
                dArr10[i29][0] = d42VarArr[i29].e;
                dArr10[i29][1] = d42VarArr[i29].f;
            }
            this.mArcSpline = CurveFit.getArc(iArr5, dArr9, dArr10);
        }
        float preCycleDistance = Float.NaN;
        this.mCycleMap = new HashMap<>();
        if (this.mKeyList != null) {
            for (String str11 : hashSet3) {
                KeyCycleOscillator keyCycleOscillatorMakeSpline = KeyCycleOscillator.makeSpline(str11);
                if (keyCycleOscillatorMakeSpline != null) {
                    if (keyCycleOscillatorMakeSpline.variesByPath() && Float.isNaN(preCycleDistance)) {
                        preCycleDistance = getPreCycleDistance();
                    }
                    keyCycleOscillatorMakeSpline.setType(str11);
                    this.mCycleMap.put(str11, keyCycleOscillatorMakeSpline);
                }
            }
            for (Key key6 : this.mKeyList) {
                if (key6 instanceof KeyCycle) {
                    ((KeyCycle) key6).addCycleValues(this.mCycleMap);
                }
            }
            Iterator<KeyCycleOscillator> it2 = this.mCycleMap.values().iterator();
            while (it2.hasNext()) {
                it2.next().setup(preCycleDistance);
            }
        }
    }

    public String toString() {
        StringBuilder sbA = p12.a(" start: x: ");
        sbA.append(this.mStartMotionPath.e);
        sbA.append(" y: ");
        sbA.append(this.mStartMotionPath.f);
        sbA.append(" end: x: ");
        sbA.append(this.mEndMotionPath.e);
        sbA.append(" y: ");
        sbA.append(this.mEndMotionPath.f);
        return sbA.toString();
    }
}
