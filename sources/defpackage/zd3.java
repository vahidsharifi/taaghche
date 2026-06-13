package defpackage;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.os.Build;
import android.util.Property;
import android.view.animation.Interpolator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zd3 {
    public yd3 a;
    public Interpolator b;
    public long c = 500;
    public int d = 0;
    public Map<String, b> e = new HashMap();

    public class a extends b<Float> {
        public a(zd3 zd3Var, float[] fArr, Property property, Float[] fArr2) {
            super(fArr, property, fArr2);
        }
    }

    public class b<T> {
        public float[] a;
        public Property b;
        public T[] c;

        public b(float[] fArr, Property property, T[] tArr) {
            this.a = fArr;
            this.b = property;
            this.c = tArr;
        }
    }

    public class c extends b<Integer> {
        public c(zd3 zd3Var, float[] fArr, Property property, Integer[] numArr) {
            super(fArr, property, numArr);
        }
    }

    public zd3(yd3 yd3Var) {
        this.a = yd3Var;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, zd3$b>] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<java.lang.String, zd3$b>] */
    public final ObjectAnimator a() {
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[this.e.size()];
        Iterator it = this.e.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            b bVar = (b) ((Map.Entry) it.next()).getValue();
            float[] fArr = bVar.a;
            Keyframe[] keyframeArr = new Keyframe[fArr.length];
            int i2 = this.d;
            float f = fArr[i2];
            while (true) {
                int i3 = this.d;
                Object[] objArr = bVar.c;
                if (i2 < objArr.length + i3) {
                    int i4 = i2 - i3;
                    int length = i2 % objArr.length;
                    float f2 = fArr[length] - f;
                    if (f2 < 0.0f) {
                        f2 += fArr[fArr.length - 1];
                    }
                    if (bVar instanceof c) {
                        keyframeArr[i4] = Keyframe.ofInt(f2, ((Integer) objArr[length]).intValue());
                    } else if (bVar instanceof a) {
                        keyframeArr[i4] = Keyframe.ofFloat(f2, ((Float) objArr[length]).floatValue());
                    } else {
                        keyframeArr[i4] = Keyframe.ofObject(f2, objArr[length]);
                    }
                    i2++;
                }
            }
            propertyValuesHolderArr[i] = PropertyValuesHolder.ofKeyframe(bVar.b, keyframeArr);
            i++;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.a, propertyValuesHolderArr);
        objectAnimatorOfPropertyValuesHolder.setDuration(this.c);
        objectAnimatorOfPropertyValuesHolder.setRepeatCount(-1);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(this.b);
        return objectAnimatorOfPropertyValuesHolder;
    }

    public final zd3 b(float... fArr) {
        go1 go1Var = new go1(Build.VERSION.SDK_INT >= 21 ? pf2.a(0.42f, 0.0f, 0.58f, 1.0f) : new qf2(0.42f, 0.0f, 0.58f, 1.0f), new float[0]);
        go1Var.b = fArr;
        this.b = go1Var;
        return this;
    }

    public final void c(int i, int i2) {
        if (i != i2) {
            throw new IllegalStateException(String.format(Locale.getDefault(), "The fractions.length must equal values.length, fraction.length[%d], values.length[%d]", Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void d(float[] fArr, Property property, Float[] fArr2) {
        c(fArr.length, fArr2.length);
        this.e.put(property.getName(), new a(this, fArr, property, fArr2));
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void e(float[] fArr, Property property, Integer[] numArr) {
        c(fArr.length, numArr.length);
        this.e.put(property.getName(), new c(this, fArr, property, numArr));
    }
}
