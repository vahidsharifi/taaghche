package defpackage;

import android.graphics.Color;
import android.graphics.PointF;
import androidx.annotation.ColorInt;
import com.airbnb.lottie.parser.moshi.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class qn1 {
    public static final a.C0060a a = a.C0060a.a("x", "y");

    @ColorInt
    public static int a(a aVar) {
        aVar.a();
        int I = (int) (aVar.I() * 255.0d);
        int I2 = (int) (aVar.I() * 255.0d);
        int I3 = (int) (aVar.I() * 255.0d);
        while (aVar.y()) {
            aVar.c0();
        }
        aVar.g();
        return Color.argb(255, I, I2, I3);
    }

    public static PointF b(a aVar, float f) {
        int iB = t6.b(aVar.X());
        if (iB == 0) {
            aVar.a();
            float fI = (float) aVar.I();
            float fI2 = (float) aVar.I();
            while (aVar.X() != 2) {
                aVar.c0();
            }
            aVar.g();
            return new PointF(fI * f, fI2 * f);
        }
        if (iB != 2) {
            if (iB != 6) {
                StringBuilder sbA = p12.a("Unknown point starts with ");
                sbA.append(z6.c(aVar.X()));
                throw new IllegalArgumentException(sbA.toString());
            }
            float fI3 = (float) aVar.I();
            float fI4 = (float) aVar.I();
            while (aVar.y()) {
                aVar.c0();
            }
            return new PointF(fI3 * f, fI4 * f);
        }
        aVar.b();
        float fD = 0.0f;
        float fD2 = 0.0f;
        while (aVar.y()) {
            int iA0 = aVar.a0(a);
            if (iA0 == 0) {
                fD = d(aVar);
            } else if (iA0 != 1) {
                aVar.b0();
                aVar.c0();
            } else {
                fD2 = d(aVar);
            }
        }
        aVar.x();
        return new PointF(fD * f, fD2 * f);
    }

    public static List<PointF> c(a aVar, float f) {
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.X() == 1) {
            aVar.a();
            arrayList.add(b(aVar, f));
            aVar.g();
        }
        aVar.g();
        return arrayList;
    }

    public static float d(a aVar) {
        int iX = aVar.X();
        int iB = t6.b(iX);
        if (iB != 0) {
            if (iB == 6) {
                return (float) aVar.I();
            }
            StringBuilder sbA = p12.a("Unknown value for token of type ");
            sbA.append(z6.c(iX));
            throw new IllegalArgumentException(sbA.toString());
        }
        aVar.a();
        float fI = (float) aVar.I();
        while (aVar.y()) {
            aVar.c0();
        }
        aVar.g();
        return fI;
    }
}
