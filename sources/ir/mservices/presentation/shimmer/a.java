package ir.mservices.presentation.shimmer;

import android.content.res.TypedArray;
import android.graphics.RectF;
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;
import defpackage.ad0;
import defpackage.v1;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public final float[] a = new float[4];
    public final int[] b = new int[4];
    public int c;

    @ColorInt
    public int d;

    @ColorInt
    public int e;
    public int f;
    public int g;
    public int h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public boolean n;
    public boolean o;
    public boolean p;
    public int q;
    public int r;
    public long s;
    public long t;
    public long u;

    /* JADX INFO: renamed from: ir.mservices.presentation.shimmer.a$a, reason: collision with other inner class name */
    public static class C0151a extends b<C0151a> {
        public C0151a() {
            this.a.p = true;
        }

        @Override // ir.mservices.presentation.shimmer.a.b
        public final b c() {
            return this;
        }
    }

    public static abstract class b<T extends b<T>> {
        public final a a = new a();

        public final a a() {
            a aVar = this.a;
            int i = aVar.f;
            if (i != 1) {
                int[] iArr = aVar.b;
                int i2 = aVar.e;
                iArr[0] = i2;
                int i3 = aVar.d;
                iArr[1] = i3;
                iArr[2] = i3;
                iArr[3] = i2;
            } else {
                int[] iArr2 = aVar.b;
                int i4 = aVar.d;
                iArr2[0] = i4;
                iArr2[1] = i4;
                int i5 = aVar.e;
                iArr2[2] = i5;
                iArr2[3] = i5;
            }
            if (i != 1) {
                aVar.a[0] = Math.max(((1.0f - aVar.k) - aVar.l) / 2.0f, 0.0f);
                aVar.a[1] = Math.max(((1.0f - aVar.k) - 0.001f) / 2.0f, 0.0f);
                aVar.a[2] = Math.min(((aVar.k + 1.0f) + 0.001f) / 2.0f, 1.0f);
                aVar.a[3] = Math.min(((aVar.k + 1.0f) + aVar.l) / 2.0f, 1.0f);
            } else {
                float[] fArr = aVar.a;
                fArr[0] = 0.0f;
                fArr[1] = Math.min(aVar.k, 1.0f);
                aVar.a[2] = Math.min(aVar.k + aVar.l, 1.0f);
                aVar.a[3] = 1.0f;
            }
            return this.a;
        }

        public T b(TypedArray typedArray) {
            if (typedArray.hasValue(3)) {
                this.a.n = typedArray.getBoolean(3, this.a.n);
                c();
            }
            if (typedArray.hasValue(0)) {
                this.a.o = typedArray.getBoolean(0, this.a.o);
                c();
            }
            if (typedArray.hasValue(1)) {
                int iMin = (int) (Math.min(1.0f, Math.max(0.0f, typedArray.getFloat(1, 0.3f))) * 255.0f);
                a aVar = this.a;
                aVar.e = (iMin << 24) | (aVar.e & ViewCompat.MEASURED_SIZE_MASK);
                c();
            }
            if (typedArray.hasValue(11)) {
                int iMin2 = (int) (Math.min(1.0f, Math.max(0.0f, typedArray.getFloat(11, 1.0f))) * 255.0f);
                a aVar2 = this.a;
                aVar2.d = (iMin2 << 24) | (16777215 & aVar2.d);
                c();
            }
            if (typedArray.hasValue(7)) {
                long j = typedArray.getInt(7, (int) this.a.s);
                if (j < 0) {
                    throw new IllegalArgumentException(v1.c("Given a negative duration: ", j));
                }
                this.a.s = j;
                c();
            }
            if (typedArray.hasValue(14)) {
                this.a.q = typedArray.getInt(14, this.a.q);
                c();
            }
            if (typedArray.hasValue(15)) {
                long j2 = typedArray.getInt(15, (int) this.a.t);
                if (j2 < 0) {
                    throw new IllegalArgumentException(v1.c("Given a negative repeat delay: ", j2));
                }
                this.a.t = j2;
                c();
            }
            if (typedArray.hasValue(16)) {
                this.a.r = typedArray.getInt(16, this.a.r);
                c();
            }
            if (typedArray.hasValue(18)) {
                long j3 = typedArray.getInt(18, (int) this.a.u);
                if (j3 < 0) {
                    throw new IllegalArgumentException(v1.c("Given a negative start delay: ", j3));
                }
                this.a.u = j3;
                c();
            }
            if (typedArray.hasValue(5)) {
                int i = typedArray.getInt(5, this.a.c);
                if (i == 1) {
                    d(1);
                } else if (i == 2) {
                    d(2);
                } else if (i != 3) {
                    d(0);
                } else {
                    d(3);
                }
            }
            if (typedArray.hasValue(17)) {
                if (typedArray.getInt(17, this.a.f) != 1) {
                    this.a.f = 0;
                    c();
                } else {
                    this.a.f = 1;
                    c();
                }
            }
            if (typedArray.hasValue(6)) {
                float f = typedArray.getFloat(6, this.a.l);
                if (f < 0.0f) {
                    throw new IllegalArgumentException("Given invalid dropoff value: " + f);
                }
                this.a.l = f;
                c();
            }
            if (typedArray.hasValue(9)) {
                int dimensionPixelSize = typedArray.getDimensionPixelSize(9, this.a.g);
                if (dimensionPixelSize < 0) {
                    throw new IllegalArgumentException(ad0.d("Given invalid width: ", dimensionPixelSize));
                }
                this.a.g = dimensionPixelSize;
                c();
            }
            if (typedArray.hasValue(8)) {
                int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, this.a.h);
                if (dimensionPixelSize2 < 0) {
                    throw new IllegalArgumentException(ad0.d("Given invalid height: ", dimensionPixelSize2));
                }
                this.a.h = dimensionPixelSize2;
                c();
            }
            if (typedArray.hasValue(13)) {
                float f2 = typedArray.getFloat(13, this.a.k);
                if (f2 < 0.0f) {
                    throw new IllegalArgumentException("Given invalid intensity value: " + f2);
                }
                this.a.k = f2;
                c();
            }
            if (typedArray.hasValue(20)) {
                float f3 = typedArray.getFloat(20, this.a.i);
                if (f3 < 0.0f) {
                    throw new IllegalArgumentException("Given invalid width ratio: " + f3);
                }
                this.a.i = f3;
                c();
            }
            if (typedArray.hasValue(10)) {
                float f4 = typedArray.getFloat(10, this.a.j);
                if (f4 < 0.0f) {
                    throw new IllegalArgumentException("Given invalid height ratio: " + f4);
                }
                this.a.j = f4;
                c();
            }
            if (typedArray.hasValue(19)) {
                this.a.m = typedArray.getFloat(19, this.a.m);
                c();
            }
            return (T) c();
        }

        public abstract T c();

        public final T d(int i) {
            this.a.c = i;
            return (T) c();
        }
    }

    public static class c extends b<c> {
        public c() {
            this.a.p = false;
        }

        @Override // ir.mservices.presentation.shimmer.a.b
        public final b b(TypedArray typedArray) {
            super.b(typedArray);
            if (typedArray.hasValue(2)) {
                int color = typedArray.getColor(2, this.a.e);
                a aVar = this.a;
                aVar.e = (color & ViewCompat.MEASURED_SIZE_MASK) | (aVar.e & ViewCompat.MEASURED_STATE_MASK);
            }
            if (typedArray.hasValue(12)) {
                this.a.d = typedArray.getColor(12, this.a.d);
            }
            return this;
        }

        @Override // ir.mservices.presentation.shimmer.a.b
        public final b c() {
            return this;
        }
    }

    public a() {
        new RectF();
        this.c = 0;
        this.d = -1;
        this.e = 1291845631;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 1.0f;
        this.j = 1.0f;
        this.k = 0.0f;
        this.l = 0.5f;
        this.m = 20.0f;
        this.n = true;
        this.o = true;
        this.p = true;
        this.q = -1;
        this.r = 1;
        this.s = 1000L;
    }
}
