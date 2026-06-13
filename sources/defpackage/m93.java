package defpackage;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.a;
import com.google.android.exoplayer2.text.CueDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m93 implements ct3<l93> {
    public static final m93 a = new m93();
    public static final a.C0060a b = a.C0060a.a(CueDecoder.BUNDLED_CUES, "v", "i", "o");

    @Override // defpackage.ct3
    public final l93 c(a aVar, float f) {
        if (aVar.X() == 1) {
            aVar.a();
        }
        aVar.b();
        List<PointF> listC = null;
        List<PointF> listC2 = null;
        List<PointF> listC3 = null;
        boolean zE = false;
        while (aVar.y()) {
            int iA0 = aVar.a0(b);
            if (iA0 == 0) {
                zE = aVar.E();
            } else if (iA0 == 1) {
                listC = qn1.c(aVar, f);
            } else if (iA0 == 2) {
                listC2 = qn1.c(aVar, f);
            } else if (iA0 != 3) {
                aVar.b0();
                aVar.c0();
            } else {
                listC3 = qn1.c(aVar, f);
            }
        }
        aVar.x();
        if (aVar.X() == 2) {
            aVar.g();
        }
        if (listC == null || listC2 == null || listC3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listC.isEmpty()) {
            return new l93(new PointF(), false, Collections.emptyList());
        }
        int size = listC.size();
        PointF pointF = listC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = listC.get(i);
            int i2 = i - 1;
            arrayList.add(new gc0(n32.a(listC.get(i2), listC3.get(i2)), n32.a(pointF2, listC2.get(i)), pointF2));
        }
        if (zE) {
            PointF pointF3 = listC.get(0);
            int i3 = size - 1;
            arrayList.add(new gc0(n32.a(listC.get(i3), listC3.get(i3)), n32.a(pointF3, listC2.get(0)), pointF3));
        }
        return new l93(pointF, zE, arrayList);
    }
}
