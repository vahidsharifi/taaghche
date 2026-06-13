package defpackage;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.parser.moshi.a;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class jx1 {
    public static final a.C0060a a = a.C0060a.a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static a.C0060a b = a.C0060a.a("id", "layers", "w", "h", TtmlNode.TAG_P, "u");
    public static final a.C0060a c = a.C0060a.a("list");
    public static final a.C0060a d = a.C0060a.a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0046. Please report as an issue. */
    public static cx1 a(a aVar) {
        float f;
        HashMap map;
        ArrayList arrayList;
        SparseArrayCompat<t11> sparseArrayCompat;
        int i;
        LongSparseArray<hp1> longSparseArray;
        float f2;
        float f3;
        int i2;
        float f4;
        LongSparseArray<hp1> longSparseArray2;
        float f5;
        float f6;
        float f7;
        HashMap map2;
        ArrayList arrayList2;
        SparseArrayCompat<t11> sparseArrayCompat2;
        float f8;
        float f9;
        LongSparseArray<hp1> longSparseArray3;
        float fC = ys3.c();
        LongSparseArray<hp1> longSparseArray4 = new LongSparseArray<>();
        ArrayList arrayList3 = new ArrayList();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        SparseArrayCompat<t11> sparseArrayCompat3 = new SparseArrayCompat<>();
        cx1 cx1Var = new cx1();
        aVar.b();
        int iN = 0;
        float fI = 0.0f;
        float fI2 = 0.0f;
        float fI3 = 0.0f;
        int iN2 = 0;
        while (aVar.y()) {
            float f10 = fI;
            switch (aVar.a0(a)) {
                case 0:
                    f7 = fC;
                    map2 = map5;
                    arrayList2 = arrayList4;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    f8 = fI2;
                    f9 = fI3;
                    longSparseArray3 = longSparseArray4;
                    iN2 = aVar.N();
                    longSparseArray4 = longSparseArray3;
                    fI = f10;
                    fC = f7;
                    fI2 = f8;
                    arrayList4 = arrayList2;
                    fI3 = f9;
                    map5 = map2;
                    sparseArrayCompat3 = sparseArrayCompat2;
                    break;
                case 1:
                    f7 = fC;
                    map2 = map5;
                    arrayList2 = arrayList4;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    f8 = fI2;
                    f9 = fI3;
                    longSparseArray3 = longSparseArray4;
                    iN = aVar.N();
                    longSparseArray4 = longSparseArray3;
                    fI = f10;
                    fC = f7;
                    fI2 = f8;
                    arrayList4 = arrayList2;
                    fI3 = f9;
                    map5 = map2;
                    sparseArrayCompat3 = sparseArrayCompat2;
                    break;
                case 2:
                    f = fC;
                    map = map5;
                    arrayList = arrayList4;
                    sparseArrayCompat = sparseArrayCompat3;
                    i = iN;
                    longSparseArray = longSparseArray4;
                    fI2 = (float) aVar.I();
                    fI = f10;
                    longSparseArray4 = longSparseArray;
                    fC = f;
                    arrayList4 = arrayList;
                    map5 = map;
                    sparseArrayCompat3 = sparseArrayCompat;
                    iN = i;
                    break;
                case 3:
                    f = fC;
                    map = map5;
                    arrayList = arrayList4;
                    sparseArrayCompat = sparseArrayCompat3;
                    i = iN;
                    longSparseArray = longSparseArray4;
                    fI3 = ((float) aVar.I()) - 0.01f;
                    fI = f10;
                    longSparseArray4 = longSparseArray;
                    fC = f;
                    arrayList4 = arrayList;
                    map5 = map;
                    sparseArrayCompat3 = sparseArrayCompat;
                    iN = i;
                    break;
                case 4:
                    f = fC;
                    map = map5;
                    arrayList = arrayList4;
                    sparseArrayCompat = sparseArrayCompat3;
                    i = iN;
                    longSparseArray = longSparseArray4;
                    fI = (float) aVar.I();
                    longSparseArray4 = longSparseArray;
                    fC = f;
                    arrayList4 = arrayList;
                    map5 = map;
                    sparseArrayCompat3 = sparseArrayCompat;
                    iN = i;
                    break;
                case 5:
                    f = fC;
                    map = map5;
                    arrayList = arrayList4;
                    sparseArrayCompat = sparseArrayCompat3;
                    i = iN;
                    f2 = fI2;
                    f3 = fI3;
                    longSparseArray = longSparseArray4;
                    String[] strArrSplit = aVar.V().split("\\.");
                    int i3 = Integer.parseInt(strArrSplit[0]);
                    int i4 = Integer.parseInt(strArrSplit[1]);
                    if (!(i3 >= 4 && (i3 > 4 || (i4 >= 4 && (i4 > 4 || Integer.parseInt(strArrSplit[2]) >= 0))))) {
                        cx1Var.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    fI = f10;
                    fI2 = f2;
                    fI3 = f3;
                    longSparseArray4 = longSparseArray;
                    fC = f;
                    arrayList4 = arrayList;
                    map5 = map;
                    sparseArrayCompat3 = sparseArrayCompat;
                    iN = i;
                    break;
                case 6:
                    f = fC;
                    LongSparseArray<hp1> longSparseArray5 = longSparseArray4;
                    map = map5;
                    arrayList = arrayList4;
                    sparseArrayCompat = sparseArrayCompat3;
                    i = iN;
                    f2 = fI2;
                    f3 = fI3;
                    aVar.a();
                    int i5 = 0;
                    while (aVar.y()) {
                        hp1 hp1VarA = jp1.a(aVar, cx1Var);
                        if (hp1VarA.e == 3) {
                            i5++;
                        }
                        arrayList3.add(hp1VarA);
                        LongSparseArray<hp1> longSparseArray6 = longSparseArray5;
                        longSparseArray6.put(hp1VarA.d, hp1VarA);
                        if (i5 > 4) {
                            tv1.b("You have " + i5 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                        longSparseArray5 = longSparseArray6;
                    }
                    longSparseArray = longSparseArray5;
                    aVar.g();
                    fI = f10;
                    fI2 = f2;
                    fI3 = f3;
                    longSparseArray4 = longSparseArray;
                    fC = f;
                    arrayList4 = arrayList;
                    map5 = map;
                    sparseArrayCompat3 = sparseArrayCompat;
                    iN = i;
                    break;
                case 7:
                    arrayList = arrayList4;
                    f2 = fI2;
                    f3 = fI3;
                    aVar.a();
                    while (aVar.y()) {
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray7 = new LongSparseArray();
                        aVar.b();
                        HashMap map6 = map5;
                        String strV = null;
                        String strV2 = null;
                        int iN3 = 0;
                        int iN4 = 0;
                        while (aVar.y()) {
                            SparseArrayCompat<t11> sparseArrayCompat4 = sparseArrayCompat3;
                            int iA0 = aVar.a0(b);
                            if (iA0 != 0) {
                                i2 = iN;
                                if (iA0 == 1) {
                                    aVar.a();
                                    while (aVar.y()) {
                                        hp1 hp1VarA2 = jp1.a(aVar, cx1Var);
                                        longSparseArray7.put(hp1VarA2.d, hp1VarA2);
                                        arrayList5.add(hp1VarA2);
                                        fC = fC;
                                        longSparseArray4 = longSparseArray4;
                                    }
                                    f4 = fC;
                                    longSparseArray2 = longSparseArray4;
                                    aVar.g();
                                } else if (iA0 == 2) {
                                    iN3 = aVar.N();
                                } else if (iA0 == 3) {
                                    iN4 = aVar.N();
                                } else if (iA0 == 4) {
                                    strV2 = aVar.V();
                                } else if (iA0 != 5) {
                                    aVar.b0();
                                    aVar.c0();
                                    f4 = fC;
                                    longSparseArray2 = longSparseArray4;
                                } else {
                                    aVar.V();
                                }
                                fC = f4;
                                sparseArrayCompat3 = sparseArrayCompat4;
                                iN = i2;
                                longSparseArray4 = longSparseArray2;
                            } else {
                                i2 = iN;
                                strV = aVar.V();
                            }
                            sparseArrayCompat3 = sparseArrayCompat4;
                            iN = i2;
                        }
                        float f11 = fC;
                        LongSparseArray<hp1> longSparseArray8 = longSparseArray4;
                        SparseArrayCompat<t11> sparseArrayCompat5 = sparseArrayCompat3;
                        int i6 = iN;
                        aVar.x();
                        if (strV2 != null) {
                            map4.put(strV, new mx1(iN3, iN4, strV, strV2));
                        } else {
                            map3.put(strV, arrayList5);
                        }
                        fC = f11;
                        map5 = map6;
                        sparseArrayCompat3 = sparseArrayCompat5;
                        iN = i6;
                        longSparseArray4 = longSparseArray8;
                    }
                    f = fC;
                    map = map5;
                    sparseArrayCompat = sparseArrayCompat3;
                    i = iN;
                    aVar.g();
                    longSparseArray = longSparseArray4;
                    fI = f10;
                    fI2 = f2;
                    fI3 = f3;
                    longSparseArray4 = longSparseArray;
                    fC = f;
                    arrayList4 = arrayList;
                    map5 = map;
                    sparseArrayCompat3 = sparseArrayCompat;
                    iN = i;
                    break;
                case 8:
                    f2 = fI2;
                    f3 = fI3;
                    aVar.b();
                    while (aVar.y()) {
                        if (aVar.a0(c) != 0) {
                            aVar.b0();
                            aVar.c0();
                        } else {
                            aVar.a();
                            while (aVar.y()) {
                                a.C0060a c0060a = w11.a;
                                aVar.b();
                                String strV3 = null;
                                String strV4 = null;
                                String strV5 = null;
                                while (aVar.y()) {
                                    int iA02 = aVar.a0(w11.a);
                                    if (iA02 != 0) {
                                        ArrayList arrayList6 = arrayList4;
                                        if (iA02 == 1) {
                                            strV4 = aVar.V();
                                        } else if (iA02 == 2) {
                                            strV5 = aVar.V();
                                        } else if (iA02 != 3) {
                                            aVar.b0();
                                            aVar.c0();
                                        } else {
                                            aVar.I();
                                        }
                                        arrayList4 = arrayList6;
                                    } else {
                                        strV3 = aVar.V();
                                    }
                                }
                                aVar.x();
                                map5.put(strV4, new q11(strV3, strV4, strV5));
                                arrayList4 = arrayList4;
                            }
                            aVar.g();
                        }
                    }
                    arrayList = arrayList4;
                    aVar.x();
                    f = fC;
                    map = map5;
                    sparseArrayCompat = sparseArrayCompat3;
                    i = iN;
                    longSparseArray = longSparseArray4;
                    fI = f10;
                    fI2 = f2;
                    fI3 = f3;
                    longSparseArray4 = longSparseArray;
                    fC = f;
                    arrayList4 = arrayList;
                    map5 = map;
                    sparseArrayCompat3 = sparseArrayCompat;
                    iN = i;
                    break;
                case 9:
                    f2 = fI2;
                    f3 = fI3;
                    aVar.a();
                    while (aVar.y()) {
                        a.C0060a c0060a2 = u11.a;
                        ArrayList arrayList7 = new ArrayList();
                        aVar.b();
                        double dI = 0.0d;
                        String strV6 = null;
                        String strV7 = null;
                        char cCharAt = 0;
                        while (aVar.y()) {
                            int iA03 = aVar.a0(u11.a);
                            if (iA03 == 0) {
                                cCharAt = aVar.V().charAt(0);
                            } else if (iA03 == 1) {
                                aVar.I();
                            } else if (iA03 == 2) {
                                dI = aVar.I();
                            } else if (iA03 == 3) {
                                strV6 = aVar.V();
                            } else if (iA03 == 4) {
                                strV7 = aVar.V();
                            } else if (iA03 != 5) {
                                aVar.b0();
                                aVar.c0();
                            } else {
                                aVar.b();
                                while (aVar.y()) {
                                    if (aVar.a0(u11.b) != 0) {
                                        aVar.b0();
                                        aVar.c0();
                                    } else {
                                        aVar.a();
                                        while (aVar.y()) {
                                            arrayList7.add((p93) s90.a(aVar, cx1Var));
                                        }
                                        aVar.g();
                                    }
                                }
                                aVar.x();
                            }
                        }
                        aVar.x();
                        t11 t11Var = new t11(arrayList7, cCharAt, dI, strV6, strV7);
                        sparseArrayCompat3.put(t11Var.hashCode(), t11Var);
                    }
                    aVar.g();
                    f = fC;
                    map = map5;
                    arrayList = arrayList4;
                    sparseArrayCompat = sparseArrayCompat3;
                    i = iN;
                    longSparseArray = longSparseArray4;
                    fI = f10;
                    fI2 = f2;
                    fI3 = f3;
                    longSparseArray4 = longSparseArray;
                    fC = f;
                    arrayList4 = arrayList;
                    map5 = map;
                    sparseArrayCompat3 = sparseArrayCompat;
                    iN = i;
                    break;
                case 10:
                    aVar.a();
                    while (aVar.y()) {
                        aVar.b();
                        String strV8 = null;
                        float fI4 = 0.0f;
                        float fI5 = 0.0f;
                        while (aVar.y()) {
                            int iA04 = aVar.a0(d);
                            if (iA04 != 0) {
                                f5 = fI3;
                                if (iA04 == 1) {
                                    f6 = fI2;
                                    fI4 = (float) aVar.I();
                                } else if (iA04 != 2) {
                                    aVar.b0();
                                    aVar.c0();
                                } else {
                                    f6 = fI2;
                                    fI5 = (float) aVar.I();
                                }
                                fI2 = f6;
                            } else {
                                f5 = fI3;
                                strV8 = aVar.V();
                            }
                            fI3 = f5;
                        }
                        aVar.x();
                        arrayList4.add(new d02(strV8, fI4, fI5));
                        fI2 = fI2;
                        fI3 = fI3;
                    }
                    f2 = fI2;
                    f3 = fI3;
                    aVar.g();
                    f = fC;
                    map = map5;
                    arrayList = arrayList4;
                    sparseArrayCompat = sparseArrayCompat3;
                    i = iN;
                    longSparseArray = longSparseArray4;
                    fI = f10;
                    fI2 = f2;
                    fI3 = f3;
                    longSparseArray4 = longSparseArray;
                    fC = f;
                    arrayList4 = arrayList;
                    map5 = map;
                    sparseArrayCompat3 = sparseArrayCompat;
                    iN = i;
                    break;
                default:
                    f = fC;
                    map = map5;
                    arrayList = arrayList4;
                    sparseArrayCompat = sparseArrayCompat3;
                    i = iN;
                    f2 = fI2;
                    f3 = fI3;
                    longSparseArray = longSparseArray4;
                    aVar.b0();
                    aVar.c0();
                    fI = f10;
                    fI2 = f2;
                    fI3 = f3;
                    longSparseArray4 = longSparseArray;
                    fC = f;
                    arrayList4 = arrayList;
                    map5 = map;
                    sparseArrayCompat3 = sparseArrayCompat;
                    iN = i;
                    break;
            }
        }
        float f12 = fC;
        cx1Var.j = new Rect(0, 0, (int) (iN2 * f12), (int) (iN * f12));
        cx1Var.k = fI2;
        cx1Var.l = fI3;
        cx1Var.m = fI;
        cx1Var.i = arrayList3;
        cx1Var.h = longSparseArray4;
        cx1Var.c = map3;
        cx1Var.d = map4;
        cx1Var.g = sparseArrayCompat3;
        cx1Var.e = map5;
        cx1Var.f = arrayList4;
        return cx1Var;
    }
}
