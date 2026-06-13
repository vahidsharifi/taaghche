package defpackage;

import com.airbnb.lottie.parser.moshi.a;

/* JADX INFO: loaded from: classes.dex */
public final class hm0 implements ct3<gm0> {
    public static final hm0 a = new hm0();
    public static final a.C0060a b = a.C0060a.a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

    @Override // defpackage.ct3
    public final gm0 c(a aVar, float f) {
        aVar.b();
        String strV = null;
        String strV2 = null;
        float fI = 0.0f;
        int i = 3;
        int iN = 0;
        float fI2 = 0.0f;
        float fI3 = 0.0f;
        int iA = 0;
        int iA2 = 0;
        float fI4 = 0.0f;
        boolean zE = true;
        while (aVar.y()) {
            switch (aVar.a0(b)) {
                case 0:
                    strV = aVar.V();
                    break;
                case 1:
                    strV2 = aVar.V();
                    break;
                case 2:
                    fI = (float) aVar.I();
                    break;
                case 3:
                    int iN2 = aVar.N();
                    i = (iN2 <= 2 && iN2 >= 0) ? t6.c(3)[iN2] : 3;
                    break;
                case 4:
                    iN = aVar.N();
                    break;
                case 5:
                    fI2 = (float) aVar.I();
                    break;
                case 6:
                    fI3 = (float) aVar.I();
                    break;
                case 7:
                    iA = qn1.a(aVar);
                    break;
                case 8:
                    iA2 = qn1.a(aVar);
                    break;
                case 9:
                    fI4 = (float) aVar.I();
                    break;
                case 10:
                    zE = aVar.E();
                    break;
                default:
                    aVar.b0();
                    aVar.c0();
                    break;
            }
        }
        aVar.x();
        return new gm0(strV, strV2, fI, i, iN, fI2, fI3, iA, iA2, fI4, zE);
    }
}
