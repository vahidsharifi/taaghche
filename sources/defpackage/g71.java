package defpackage;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g71 implements ct3<d71> {
    public int a;

    public g71(int i) {
        this.a = i;
    }

    @Override // defpackage.ct3
    public final d71 c(a aVar, float f) {
        int i;
        double d;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        boolean z = aVar.X() == 1;
        if (z) {
            aVar.a();
        }
        while (aVar.y()) {
            arrayList.add(Float.valueOf((float) aVar.I()));
        }
        if (z) {
            aVar.g();
        }
        if (this.a == -1) {
            this.a = arrayList.size() / 4;
        }
        int i3 = this.a;
        float[] fArr = new float[i3];
        int[] iArr = new int[i3];
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = this.a * 4;
            if (i4 >= i) {
                break;
            }
            int i7 = i4 / 4;
            double dFloatValue = ((Float) arrayList.get(i4)).floatValue();
            int i8 = i4 % 4;
            if (i8 == 0) {
                fArr[i7] = (float) dFloatValue;
            } else if (i8 == 1) {
                Double.isNaN(dFloatValue);
                Double.isNaN(dFloatValue);
                Double.isNaN(dFloatValue);
                i5 = (int) (dFloatValue * 255.0d);
            } else if (i8 == 2) {
                Double.isNaN(dFloatValue);
                Double.isNaN(dFloatValue);
                Double.isNaN(dFloatValue);
                i6 = (int) (dFloatValue * 255.0d);
            } else if (i8 == 3) {
                Double.isNaN(dFloatValue);
                Double.isNaN(dFloatValue);
                Double.isNaN(dFloatValue);
                iArr[i7] = Color.argb(255, i5, i6, (int) (dFloatValue * 255.0d));
            }
            i4++;
        }
        d71 d71Var = new d71(fArr, iArr);
        if (arrayList.size() > i) {
            int size = (arrayList.size() - i) / 2;
            double[] dArr = new double[size];
            double[] dArr2 = new double[size];
            int i9 = 0;
            while (i < arrayList.size()) {
                if (i % 2 == 0) {
                    dArr[i9] = ((Float) arrayList.get(i)).floatValue();
                } else {
                    dArr2[i9] = ((Float) arrayList.get(i)).floatValue();
                    i9++;
                }
                i++;
            }
            while (true) {
                int[] iArr2 = d71Var.b;
                if (i2 >= iArr2.length) {
                    break;
                }
                int i10 = iArr2[i2];
                double d2 = d71Var.a[i2];
                int i11 = 1;
                while (true) {
                    if (i11 >= size) {
                        d = dArr2[size - 1];
                        break;
                    }
                    int i12 = i11 - 1;
                    double d3 = dArr[i12];
                    double d4 = dArr[i11];
                    if (dArr[i11] >= d2) {
                        Double.isNaN(d2);
                        Double.isNaN(d2);
                        Double.isNaN(d2);
                        Double.isNaN(d2);
                        double d5 = dArr2[i12];
                        double d6 = dArr2[i11];
                        PointF pointF = n32.a;
                        d = ((d6 - d5) * ((d2 - d3) / (d4 - d3))) + d5;
                        break;
                    }
                    i11++;
                }
                d71Var.b[i2] = Color.argb((int) (d * 255.0d), Color.red(i10), Color.green(i10), Color.blue(i10));
                i2++;
            }
        }
        return d71Var;
    }
}
