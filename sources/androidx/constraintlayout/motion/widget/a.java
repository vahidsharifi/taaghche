package androidx.constraintlayout.motion.widget;

import android.os.Build;
import android.view.View;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.motion.widget.SplineSet;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import defpackage.l2;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Comparable<a> {
    public int c;
    public float a = 1.0f;
    public int b = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public float h = 1.0f;
    public float i = 1.0f;
    public float j = Float.NaN;
    public float k = Float.NaN;
    public float l = 0.0f;
    public float m = 0.0f;
    public float n = 0.0f;
    public float o = Float.NaN;
    public float p = Float.NaN;
    public LinkedHashMap<String, ConstraintAttribute> q = new LinkedHashMap<>();

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(HashMap<String, SplineSet> map, int i) {
        for (String str : map.keySet()) {
            SplineSet splineSet = map.get(str);
            str.getClass();
            byte b = -1;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals(Key.ROTATION_X)) {
                        b = 0;
                    }
                    break;
                case -1249320805:
                    if (str.equals(Key.ROTATION_Y)) {
                        b = 1;
                    }
                    break;
                case -1225497657:
                    if (str.equals(Key.TRANSLATION_X)) {
                        b = 2;
                    }
                    break;
                case -1225497656:
                    if (str.equals(Key.TRANSLATION_Y)) {
                        b = 3;
                    }
                    break;
                case -1225497655:
                    if (str.equals(Key.TRANSLATION_Z)) {
                        b = 4;
                    }
                    break;
                case -1001078227:
                    if (str.equals("progress")) {
                        b = 5;
                    }
                    break;
                case -908189618:
                    if (str.equals(Key.SCALE_X)) {
                        b = 6;
                    }
                    break;
                case -908189617:
                    if (str.equals(Key.SCALE_Y)) {
                        b = 7;
                    }
                    break;
                case -760884510:
                    if (str.equals(Key.PIVOT_X)) {
                        b = 8;
                    }
                    break;
                case -760884509:
                    if (str.equals(Key.PIVOT_Y)) {
                        b = 9;
                    }
                    break;
                case -40300674:
                    if (str.equals(Key.ROTATION)) {
                        b = 10;
                    }
                    break;
                case -4379043:
                    if (str.equals(Key.ELEVATION)) {
                        b = 11;
                    }
                    break;
                case 37232917:
                    if (str.equals(Key.TRANSITION_PATH_ROTATE)) {
                        b = 12;
                    }
                    break;
                case 92909918:
                    if (str.equals(Key.ALPHA)) {
                        b = 13;
                    }
                    break;
            }
            switch (b) {
                case 0:
                    splineSet.setPoint(i, Float.isNaN(this.f) ? 0.0f : this.f);
                    break;
                case 1:
                    splineSet.setPoint(i, Float.isNaN(this.g) ? 0.0f : this.g);
                    break;
                case 2:
                    splineSet.setPoint(i, Float.isNaN(this.l) ? 0.0f : this.l);
                    break;
                case 3:
                    splineSet.setPoint(i, Float.isNaN(this.m) ? 0.0f : this.m);
                    break;
                case 4:
                    splineSet.setPoint(i, Float.isNaN(this.n) ? 0.0f : this.n);
                    break;
                case 5:
                    splineSet.setPoint(i, Float.isNaN(this.p) ? 0.0f : this.p);
                    break;
                case 6:
                    splineSet.setPoint(i, Float.isNaN(this.h) ? 1.0f : this.h);
                    break;
                case 7:
                    splineSet.setPoint(i, Float.isNaN(this.i) ? 1.0f : this.i);
                    break;
                case 8:
                    splineSet.setPoint(i, Float.isNaN(this.j) ? 0.0f : this.j);
                    break;
                case 9:
                    splineSet.setPoint(i, Float.isNaN(this.k) ? 0.0f : this.k);
                    break;
                case 10:
                    splineSet.setPoint(i, Float.isNaN(this.e) ? 0.0f : this.e);
                    break;
                case 11:
                    splineSet.setPoint(i, Float.isNaN(this.d) ? 0.0f : this.d);
                    break;
                case 12:
                    splineSet.setPoint(i, Float.isNaN(this.o) ? 0.0f : this.o);
                    break;
                case 13:
                    splineSet.setPoint(i, Float.isNaN(this.a) ? 1.0f : this.a);
                    break;
                default:
                    if (str.startsWith(Key.CUSTOM)) {
                        String str2 = str.split(",")[1];
                        if (this.q.containsKey(str2)) {
                            ConstraintAttribute constraintAttribute = this.q.get(str2);
                            if (splineSet instanceof SplineSet.b) {
                                ((SplineSet.b) splineSet).a.append(i, constraintAttribute);
                            } else {
                                constraintAttribute.getValueToInterpolate();
                                l2.c(splineSet);
                            }
                        }
                    }
                    break;
            }
        }
    }

    public final boolean b(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    public final void c(View view) {
        view.getX();
        view.getY();
        view.getWidth();
        view.getHeight();
        this.c = view.getVisibility();
        this.a = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            this.d = view.getElevation();
        }
        this.e = view.getRotation();
        this.f = view.getRotationX();
        this.g = view.getRotationY();
        this.h = view.getScaleX();
        this.i = view.getScaleY();
        this.j = view.getPivotX();
        this.k = view.getPivotY();
        this.l = view.getTranslationX();
        this.m = view.getTranslationY();
        if (i >= 21) {
            this.n = view.getTranslationZ();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(a aVar) {
        aVar.getClass();
        return Float.compare(0.0f, 0.0f);
    }

    public final void d(ConstraintWidget constraintWidget, ConstraintSet constraintSet, int i) {
        constraintWidget.getX();
        constraintWidget.getY();
        constraintWidget.getWidth();
        constraintWidget.getHeight();
        ConstraintSet.Constraint parameters = constraintSet.getParameters(i);
        ConstraintSet.PropertySet propertySet = parameters.propertySet;
        int i2 = propertySet.mVisibilityMode;
        this.b = i2;
        int i3 = propertySet.visibility;
        this.c = i3;
        this.a = (i3 == 0 || i2 != 0) ? propertySet.alpha : 0.0f;
        ConstraintSet.Transform transform = parameters.transform;
        boolean z = transform.applyElevation;
        this.d = transform.elevation;
        this.e = transform.rotation;
        this.f = transform.rotationX;
        this.g = transform.rotationY;
        this.h = transform.scaleX;
        this.i = transform.scaleY;
        this.j = transform.transformPivotX;
        this.k = transform.transformPivotY;
        this.l = transform.translationX;
        this.m = transform.translationY;
        this.n = transform.translationZ;
        Easing.getInterpolator(parameters.motion.mTransitionEasing);
        this.o = parameters.motion.mPathRotate;
        this.p = parameters.propertySet.mProgress;
        for (String str : parameters.mCustomConstraints.keySet()) {
            ConstraintAttribute constraintAttribute = parameters.mCustomConstraints.get(str);
            if (constraintAttribute.getType() != ConstraintAttribute.AttributeType.STRING_TYPE) {
                this.q.put(str, constraintAttribute);
            }
        }
    }
}
