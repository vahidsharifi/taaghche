package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.Toast;
import defpackage.yl3;
import ir.mservices.mybook.R;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;
import ir.mservices.mybook.reader.epub.b;
import ir.taaghche.native_libs.StringPairVector;
import ir.taaghche.native_libs.UIntPair;
import ir.taaghche.native_libs.UIntVector;
import ir.taaghche.native_libs.epub_engine.Epub;
import ir.taaghche.native_libs.native_libsJNI;
import ir.taaghche.partial_reader.link.ClickableSpanEvent;
import ir.taaghche.taaghche_epub.highlight.HighlightClickedEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class fr0 implements or0 {
    public String b;
    public ae2 c;
    public re2 d;
    public gr0 e;
    public long[] h;
    public int[] i;
    public String j;
    public String m;
    public ea0 n;
    public int f = 300;
    public ce2 g = new ce2(10, 30);
    public boolean k = false;
    public Epub a = null;
    public List<a> l = new ArrayList();

    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.util.Map<java.lang.Class<?>, java.util.List<vg3>>, java.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.Map<java.lang.Class<?>, java.util.List<vg3>>, java.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList, java.util.List<vg3>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public fr0(defpackage.gr0 r8, java.lang.String r9, defpackage.ea0 r10, int r11, int r12) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fr0.<init>(gr0, java.lang.String, ea0, int, int):void");
    }

    public final int a() {
        int iB = (int) this.a.c().b();
        int iH = 0;
        for (int i = 0; i < iB; i++) {
            iH += h(i);
        }
        return iH;
    }

    public final void b(Context context, String str) {
        ea0 ea0Var = this.n;
        ea0Var.c = str;
        ea0Var.h = a21.a(context, str);
        ea0Var.i = a21.a(context, ea0Var.c + "B");
    }

    public final void c(Context context, ij3 ij3Var) {
        try {
            this.n.n = ij3Var.n();
            this.n.o = ij3Var.k(context);
            ea0 ea0Var = this.n;
            ij3Var.a();
            ea0Var.getClass();
            ea0 ea0Var2 = this.n;
            ij3Var.D();
            ea0Var2.getClass();
            this.n.p = ij3Var.I(context);
            ea0 ea0Var3 = this.n;
            ij3Var.v();
            ea0Var3.getClass();
            this.n.q = ij3Var.F();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.HashMap, java.util.Map<java.lang.Object, java.util.List<java.lang.Class<?>>>] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.HashMap, java.util.Map<java.lang.Object, java.util.List<java.lang.Class<?>>>] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.HashMap, java.util.Map<java.lang.Object, java.util.List<java.lang.Class<?>>>] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.HashMap, java.util.Map<java.lang.Class<?>, java.util.concurrent.CopyOnWriteArrayList<xg3>>] */
    public final void d() {
        boolean zContainsKey;
        try {
            if (!this.a.j()) {
                Epub epub = this.a;
                native_libsJNI.F22ef7d59ec819bbe1e46b272db9a1208(epub.a, epub);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (!this.a.j()) {
                Epub epub2 = this.a;
                synchronized (epub2) {
                    Epub.d = null;
                    epub2.a();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        lt0 lt0VarB = lt0.b();
        synchronized (lt0VarB) {
            zContainsKey = lt0VarB.b.containsKey(this);
        }
        if (zContainsKey) {
            lt0 lt0VarB2 = lt0.b();
            synchronized (lt0VarB2) {
                List list = (List) lt0VarB2.b.get(this);
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        List list2 = (List) lt0VarB2.a.get((Class) it.next());
                        if (list2 != null) {
                            int size = list2.size();
                            int i = 0;
                            while (i < size) {
                                xg3 xg3Var = (xg3) list2.get(i);
                                if (xg3Var.a == this) {
                                    xg3Var.c = false;
                                    list2.remove(i);
                                    i--;
                                    size--;
                                }
                                i++;
                            }
                        }
                    }
                    lt0VarB2.b.remove(this);
                } else {
                    fr0.class.toString();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    public final ak2 e(yd2 yd2Var) {
        ak2 ak2Var;
        ak2 ak2Var2 = yd2Var.c;
        int iD = yd2Var.d();
        if (iD != -1) {
            return new ak2(yd2Var.g, ak2Var2.b, iD);
        }
        for (int i = 0; i < this.l.size(); i++) {
            if (((a) this.l.get(i)).b == ak2Var2.a && ((a) this.l.get(i)).c > ak2Var2.b) {
                ak2Var = new ak2(((a) this.l.get(i)).b, ((a) this.l.get(i)).c, -1);
            } else if (((a) this.l.get(i)).b > ak2Var2.a) {
                ak2Var = new ak2(((a) this.l.get(i)).b, ((a) this.l.get(i)).c, -1);
            }
            return ak2Var;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    public final ak2 f(yd2 yd2Var) {
        ak2 ak2Var;
        ak2 ak2Var2 = yd2Var.b;
        int iG = yd2Var.g();
        if (iG != -1) {
            return new ak2(yd2Var.g, ak2Var2.b, iG);
        }
        for (int size = this.l.size() - 1; size >= 0; size--) {
            if (((a) this.l.get(size)).b == ak2Var2.a && ((a) this.l.get(size)).c < ak2Var2.b) {
                ak2Var = new ak2(((a) this.l.get(size)).b, ((a) this.l.get(size)).c, -1);
            } else if (((a) this.l.get(size)).b < ak2Var2.a) {
                ak2Var = new ak2(((a) this.l.get(size)).b, ((a) this.l.get(size)).c, -1);
            }
            return ak2Var;
        }
        return null;
    }

    public final long g(int i) {
        long[] jArr = this.h;
        if (jArr[i] != 0) {
            return jArr[i] + ((long) (this.g.a() * this.i[i]));
        }
        String strI = this.a.i(i);
        Epub epub = this.a;
        epub.getClass();
        UIntPair uIntPair = new UIntPair(native_libsJNI.Fe30127c2c1fdf98dfceebf1e731c0265(epub.a, epub, strI));
        long jA = uIntPair.a();
        int iFe08f088290ed9fa474c7d4b9c475d62b = (int) native_libsJNI.Fe08f088290ed9fa474c7d4b9c475d62b(uIntPair.a, uIntPair);
        this.h[i] = jA;
        this.i[i] = iFe08f088290ed9fa474c7d4b9c475d62b;
        return jA + ((long) (this.g.a() * iFe08f088290ed9fa474c7d4b9c475d62b));
    }

    public final int h(int i) {
        return (int) Math.ceil(g(i) / this.g.b());
    }

    public final int i(int i) {
        int iH = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iH += h(i2);
        }
        return iH;
    }

    public final yd2 j(float f) {
        ak2 ak2Var;
        int i = (int) (f * this.f);
        int iB = (int) this.a.c().b();
        int i2 = 0;
        int i3 = 0;
        int iH = 1;
        while (i2 < iB) {
            iH = h(i2);
            int i4 = i3 + iH;
            if (i4 >= i) {
                break;
            }
            i2++;
            i3 = i4;
        }
        if (iH == 1) {
            ak2Var = new ak2(i2, 0L, 0);
        } else {
            Epub epub = this.a;
            ak2Var = new ak2(i2, new UIntPair(native_libsJNI.F2cfb7478c4b4b9c73de8511c36e912bc(epub.a, epub, epub.i(i2), (i - i3) / iH, this.g.a())).a(), 0);
        }
        return new yd2(ak2Var.a, ak2Var.b, ak2Var.c);
    }

    public final yd2 k(qs0 qs0Var) {
        long jA;
        String[] strArrSplit = qs0Var.b.split("#");
        Epub epub = Epub.d;
        if (strArrSplit.length > 1) {
            jA = native_libsJNI.Fd53045898c82aca1fb0f007eba7cef3f(epub.a, epub, strArrSplit[0], strArrSplit[1]);
        } else {
            jA = epub.d(strArrSplit[0]).a();
        }
        yd2 yd2Var = new yd2(Epub.d.h(strArrSplit[0]));
        yd2Var.b.b = jA;
        return yd2Var;
    }

    public final int l(yd2 yd2Var) {
        if (p(yd2Var)) {
            return 1;
        }
        return o(yd2Var) ? this.f : this.c.e(yd2Var) ? i(yd2Var.g + 1) : m(yd2Var.b);
    }

    public final int m(ak2 ak2Var) {
        long jA = ak2Var.b;
        String strI = this.a.i(ak2Var.a);
        if (jA == 0) {
            jA = this.a.d(strI).a();
        }
        long j = jA;
        int i = ak2Var.a;
        long jG = 0;
        for (int i2 = 0; i2 < i; i2++) {
            jG += g(i2);
        }
        Epub epub = this.a;
        long jF7b11ea08e4512249c280f6ea74b9c363 = (native_libsJNI.F7b11ea08e4512249c280f6ea74b9c363(epub.a, epub, epub.i(ak2Var.a), j, this.g.a()) + ((long) ak2Var.c)) - jG;
        if (jF7b11ea08e4512249c280f6ea74b9c363 == 0) {
            jF7b11ea08e4512249c280f6ea74b9c363++;
        }
        double dI = i(ak2Var.a);
        double dCeil = Math.ceil(jF7b11ea08e4512249c280f6ea74b9c363 / this.g.b());
        Double.isNaN(dI);
        int i3 = (int) (dCeil + dI);
        if (i3 > 0) {
            return i3;
        }
        return 1;
    }

    public final CharSequence n(int i, long j, int i2, long j2, int i3) {
        int i4;
        ae2 ae2Var = this.c;
        if (ae2Var == null) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        cm cmVarC = ae2Var.a.c(i, j);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z = false;
        while (true) {
            if (cmVarC != null && cmVarC.a() && cmVarC.a <= j2) {
                cmVarC = ae2Var.a.e(cmVarC);
            } else {
                if (cmVarC == null || cmVarC.a > j2) {
                    break;
                }
                if (z) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                CharSequence charSequenceD = ae2Var.d(cmVarC, 0, cmVarC.d.length());
                int length = (charSequenceD.length() - cmVarC.d.length()) + i4;
                spannableStringBuilder.append(charSequenceD);
                arrayList.add(cmVarC);
                arrayList2.add(Integer.valueOf(length));
                cmVarC = ae2Var.a.e(cmVarC);
                if (cmVarC == null || cmVarC.a > j2) {
                    break;
                }
                z = true;
            }
        }
        long j3 = ((cm) arrayList.get(arrayList.size() - 1)).a;
        ((cm) arrayList.get(arrayList.size() - 1)).d.length();
        int length2 = spannableStringBuilder.length() - (((cm) arrayList.get(arrayList.size() - 1)).d.length() - i3);
        int iMin = Math.min(((Integer) arrayList2.get(0)).intValue() + i2, spannableStringBuilder.length() - 1);
        int iMin2 = Math.min(length2, spannableStringBuilder.length());
        return (iMin < 0 || iMin2 == 0) ? "" : spannableStringBuilder.subSequence(iMin, iMin2);
    }

    public final boolean o(yd2 yd2Var) {
        this.c.getClass();
        return !(yd2Var.c.c < yd2Var.c().d.length() ? true : !r0.a.g(yd2Var.c()));
    }

    @pg3
    public void onEvent(ClickableSpanEvent clickableSpanEvent) {
        long jF4ad2d33742b2f8554e1c6d0bf585bb50;
        long jH;
        Bitmap bitmap;
        if (this.e != null) {
            int iB = t6.b(clickableSpanEvent.a);
            if (iB == 0) {
                gr0 gr0Var = this.e;
                String str = clickableSpanEvent.h;
                int i = clickableSpanEvent.d;
                int i2 = clickableSpanEvent.e;
                Rect rect = new Rect(i, i2, clickableSpanEvent.f + i, clickableSpanEvent.g + i2);
                EpubReaderActivity.k kVar = (EpubReaderActivity.k) gr0Var;
                if (EpubReaderActivity.this.K) {
                    return;
                }
                if (yl3.a() && EpubReaderActivity.this.J.equals(str)) {
                    return;
                }
                if (EpubReaderActivity.this.panelTop.o()) {
                    EpubReaderActivity.this.o0(true);
                }
                EpubReaderActivity.this.f0();
                rect.top = EpubReaderActivity.this.H.d.getHeaderHeight() + rect.top;
                rect.bottom = EpubReaderActivity.this.H.d.getHeaderHeight() + rect.bottom;
                int iMax = Math.max(rect.top - EpubReaderActivity.this.F.getHeaderHeight(), (qk2.i(EpubReaderActivity.this) - EpubReaderActivity.this.F.getHeaderHeight()) - rect.bottom);
                EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
                epubReaderActivity.J = str;
                ae2 ae2Var = epubReaderActivity.D.c;
                ib3 ib3Var = ae2Var.d;
                xd xdVarG = ib3Var.g(str);
                if (((Epub) ib3Var.b).g(xdVarG.f, xdVarG.h()).equals("dl")) {
                    Epub epub = (Epub) ib3Var.b;
                    String str2 = xdVarG.f;
                    long jH2 = xdVarG.h();
                    epub.getClass();
                    UIntVector uIntVector = new UIntVector(native_libsJNI.Fb7f11433cc69b4ebfb74b35debdfbd80(epub.a, epub, str2, jH2));
                    jF4ad2d33742b2f8554e1c6d0bf585bb50 = native_libsJNI.F20c4fd0db3d8343bdb115ad8bf1acaad(uIntVector.a, uIntVector) > 1 ? native_libsJNI.F73d73b587f776c3281dcd28116a85ebf(uIntVector.a, uIntVector, 1) : -1L;
                } else {
                    Epub epub2 = (Epub) ib3Var.b;
                    jF4ad2d33742b2f8554e1c6d0bf585bb50 = native_libsJNI.F4ad2d33742b2f8554e1c6d0bf585bb50(epub2.a, epub2, xdVarG.f, xdVarG.h());
                }
                if (jF4ad2d33742b2f8554e1c6d0bf585bb50 == 4294967295L || jF4ad2d33742b2f8554e1c6d0bf585bb50 == -1) {
                    String strI = ((Epub) ib3Var.b).i(xdVarG.e + 1);
                    xdVarG = ib3Var.f(strI, xdVarG.e + 1, ((Epub) ib3Var.b).d(strI).a());
                    if (((Epub) ib3Var.b).g(xdVarG.f, xdVarG.h()).equals("dd")) {
                        jH = xdVarG.h();
                    } else {
                        Epub epub3 = (Epub) ib3Var.b;
                        long jF37c020395e3e62f9355611f46dd31e50 = native_libsJNI.F37c020395e3e62f9355611f46dd31e50(epub3.a, epub3, xdVarG.f, xdVarG.h());
                        String strG = ((Epub) ib3Var.b).g(xdVarG.f, jF37c020395e3e62f9355611f46dd31e50);
                        while (!strG.equals("dd")) {
                            Epub epub4 = (Epub) ib3Var.b;
                            long jF37c020395e3e62f9355611f46dd31e502 = native_libsJNI.F37c020395e3e62f9355611f46dd31e50(epub4.a, epub4, xdVarG.f, jF37c020395e3e62f9355611f46dd31e50);
                            strG = ((Epub) ib3Var.b).g(xdVarG.f, jF37c020395e3e62f9355611f46dd31e502);
                            if (jF37c020395e3e62f9355611f46dd31e502 == 4294967295L || jF37c020395e3e62f9355611f46dd31e502 == -1) {
                                break;
                            } else {
                                jF37c020395e3e62f9355611f46dd31e50 = jF37c020395e3e62f9355611f46dd31e502;
                            }
                        }
                        jH = jF37c020395e3e62f9355611f46dd31e50;
                    }
                } else {
                    jH = jF4ad2d33742b2f8554e1c6d0bf585bb50;
                }
                Epub epub5 = (Epub) ib3Var.b;
                String str3 = xdVarG.f;
                epub5.getClass();
                long j = jH;
                xd xdVar = new xd(new StringPairVector(native_libsJNI.F6a4924629fb80a65a2ceaa00485fa2f7(epub5.a, epub5, str3, j)), xdVarG.f, xdVarG.e, j);
                dm dmVar = ae2Var.a;
                ae aeVar = ae2Var.f;
                if (aeVar == null) {
                    aeVar = dmVar.c;
                }
                cm cmVarB = dmVar.b(xdVar, aeVar);
                if (!cmVarB.a()) {
                    while (true) {
                        if (cmVarB.d.charAt(0) != '\n' && cmVarB.d.charAt(0) != ' ') {
                            break;
                        }
                        Spannable spannable = cmVarB.d;
                        cmVarB.d = (Spannable) spannable.subSequence(1, spannable.length());
                    }
                }
                CharSequence charSequenceD = ae2Var.d(cmVarB, 0, cmVarB.d.length());
                yl3.a aVar = new yl3.a();
                aVar.a();
                aVar.d = 6;
                aVar.e = 0L;
                aVar.a();
                aVar.a = charSequenceD;
                int iJ = qk2.j(EpubReaderActivity.this);
                EpubReaderActivity epubReaderActivity2 = EpubReaderActivity.this;
                ea0 ea0Var = epubReaderActivity2.E;
                int i3 = iJ - (ea0Var.j + ea0Var.l);
                int i4 = qk2.i(epubReaderActivity2);
                ea0 ea0Var2 = EpubReaderActivity.this.E;
                int iMin = Math.min(i3, i4 - (ea0Var2.j + ea0Var2.l));
                aVar.a();
                aVar.h = iMin;
                aVar.a();
                aVar.i = iMax;
                aVar.a();
                aVar.p = false;
                int headerHeight = EpubReaderActivity.this.F.getHeaderHeight();
                aVar.a();
                aVar.n = headerHeight;
                aVar.a();
                aVar.g = false;
                int iC = qk2.c(20.0f, EpubReaderActivity.this);
                aVar.a();
                aVar.j = iC;
                aVar.a();
                aVar.m = 0L;
                int iL = EpubReaderActivity.this.l.l();
                aVar.a();
                boolean z = false;
                aVar.l = 0;
                aVar.k = iL;
                aVar.a();
                aVar.f = (EpubReaderActivity.this.E.d * 8.0f) / 10.0f;
                yl3.b bVar = yl3.b.BOTTOM;
                aVar.a();
                aVar.b = rect;
                aVar.c = bVar;
                EpubReaderActivity epubReaderActivity3 = EpubReaderActivity.this;
                Typeface typefaceA = epubReaderActivity3.f0 ? a21.a(epubReaderActivity3, epubReaderActivity3.r) : Typeface.DEFAULT;
                aVar.a();
                aVar.q = typefaceA;
                aVar.a();
                aVar.o = true;
                if (aVar.p && aVar.c != yl3.b.CENTER) {
                    z = true;
                }
                aVar.p = z;
                EpubReaderActivity epubReaderActivity4 = EpubReaderActivity.this;
                epubReaderActivity4.I = new yl3.d(epubReaderActivity4, aVar);
                yl3.d dVar = (yl3.d) EpubReaderActivity.this.I;
                if (dVar.getParent() == null) {
                    Activity activityB = vs3.b(dVar.getContext());
                    ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                    if (activityB != null) {
                        ((ViewGroup) activityB.getWindow().getDecorView()).addView(dVar, layoutParams);
                        return;
                    }
                    return;
                }
                return;
            }
            if (iB == 1) {
                gr0 gr0Var2 = this.e;
                String str4 = clickableSpanEvent.h;
                int i5 = clickableSpanEvent.d;
                int i6 = clickableSpanEvent.e;
                new Rect(i5, i6, clickableSpanEvent.f + i5, clickableSpanEvent.g + i6);
                EpubReaderActivity.k kVar2 = (EpubReaderActivity.k) gr0Var2;
                EpubReaderActivity epubReaderActivity5 = EpubReaderActivity.this;
                if (epubReaderActivity5.K) {
                    return;
                }
                if (epubReaderActivity5.panelTop.o()) {
                    EpubReaderActivity.this.o0(true);
                }
                EpubReaderActivity.this.g0();
                EpubReaderActivity epubReaderActivity6 = EpubReaderActivity.this;
                EpubReaderActivity.n nVar = epubReaderActivity6.H;
                xd xdVarG2 = epubReaderActivity6.D.c.d.g(str4);
                yd2 yd2Var = new yd2(xdVarG2.e);
                yd2Var.b.b = xdVarG2.h();
                yd2Var.b.c = 0;
                nVar.e(yd2Var);
                return;
            }
            if (iB == 2) {
                Toast.makeText(EpubReaderActivity.this, clickableSpanEvent.h, 0).show();
                return;
            }
            if (iB == 3 && (bitmap = clickableSpanEvent.i) != null) {
                gr0 gr0Var3 = this.e;
                int i7 = clickableSpanEvent.e;
                EpubReaderActivity.k kVar3 = (EpubReaderActivity.k) gr0Var3;
                EpubReaderActivity epubReaderActivity7 = EpubReaderActivity.this;
                if (epubReaderActivity7.K) {
                    return;
                }
                yl3.c cVar = epubReaderActivity7.I;
                if (cVar != null && cVar.isShown()) {
                    ((yl3.d) EpubReaderActivity.this.I).c();
                }
                if (EpubReaderActivity.this.panelTop.o()) {
                    EpubReaderActivity.this.o0(true);
                }
                EpubReaderActivity epubReaderActivity8 = EpubReaderActivity.this;
                epubReaderActivity8.T = true;
                epubReaderActivity8.N = bitmap;
                epubReaderActivity8.U = false;
                int headerHeight2 = epubReaderActivity8.F.getHeaderHeight();
                ea0 ea0Var3 = epubReaderActivity8.E;
                double d = headerHeight2 + ea0Var3.k + i7;
                double d2 = ea0Var3.e;
                double d3 = ea0Var3.d;
                Double.isNaN(d3);
                Double.isNaN(d3);
                Double.isNaN(d3);
                Double.isNaN(d3);
                Double.isNaN(d3);
                Double.isNaN(d2);
                Double.isNaN(d2);
                Double.isNaN(d2);
                Double.isNaN(d2);
                Double.isNaN(d2);
                Double.isNaN(d);
                Double.isNaN(d);
                Double.isNaN(d);
                Double.isNaN(d);
                Double.isNaN(d);
                int i8 = (int) ((d3 * 0.75d) + d2 + d);
                int iJ2 = qk2.j(epubReaderActivity8);
                ea0 ea0Var4 = epubReaderActivity8.E;
                int width = (((iJ2 - (ea0Var4.j + ea0Var4.l)) - bitmap.getWidth()) / 2) + epubReaderActivity8.E.j;
                Rect rect2 = new Rect(width, i8, bitmap.getWidth() + width, bitmap.getHeight() + i8);
                int iJ3 = qk2.j(epubReaderActivity8);
                int i9 = qk2.i(epubReaderActivity8);
                float f = i9;
                float f2 = iJ3;
                float width2 = f / f2 > ((float) bitmap.getHeight()) / ((float) bitmap.getWidth()) ? f2 / bitmap.getWidth() : f / bitmap.getHeight();
                int width3 = (int) (bitmap.getWidth() * width2);
                int height = (int) (bitmap.getHeight() * width2);
                Rect rect3 = new Rect(0, 0, iJ3, i9);
                if (width3 <= iJ3) {
                    int i10 = (iJ3 - width3) / 2;
                    rect3.left = i10;
                    rect3.right = i10 + width3;
                }
                if (height <= i9) {
                    int i11 = (i9 - height) / 2;
                    rect3.top = i11;
                    rect3.bottom = i11 + height;
                }
                int iJ4 = qk2.j(epubReaderActivity8);
                float fI = qk2.i(epubReaderActivity8);
                float f3 = iJ4;
                float width4 = fI / f3 > ((float) bitmap.getHeight()) / ((float) bitmap.getWidth()) ? bitmap.getWidth() / f3 : bitmap.getHeight() / fI;
                ScaleAnimation scaleAnimation = new ScaleAnimation(width4, 1.0f, width4, 1.0f, 1, rect3.left / qk2.j(epubReaderActivity8), 1, rect3.top / qk2.i(epubReaderActivity8));
                TranslateAnimation translateAnimation = new TranslateAnimation(rect2.left - rect3.left, 0.0f, rect2.top - rect3.top, 0.0f);
                AnimationSet animationSet = new AnimationSet(true);
                epubReaderActivity8.O = animationSet;
                animationSet.addAnimation(scaleAnimation);
                epubReaderActivity8.O.addAnimation(translateAnimation);
                epubReaderActivity8.O.setDuration(250L);
                epubReaderActivity8.O.setAnimationListener(new vr0(epubReaderActivity8));
                ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, width4, 1.0f, width4, 1, rect3.left / qk2.j(epubReaderActivity8), 1, rect3.top / qk2.i(epubReaderActivity8));
                TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, rect2.left - rect3.left, 0.0f, rect2.top - rect3.top);
                AnimationSet animationSet2 = new AnimationSet(true);
                epubReaderActivity8.P = animationSet2;
                animationSet2.addAnimation(scaleAnimation2);
                epubReaderActivity8.P.addAnimation(translateAnimation2);
                epubReaderActivity8.P.setDuration(250L);
                epubReaderActivity8.P.setAnimationListener(new wr0(epubReaderActivity8));
                if (epubReaderActivity8.R == null) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    epubReaderActivity8.R = alphaAnimation;
                    alphaAnimation.setDuration(250L);
                    epubReaderActivity8.R.setFillAfter(true);
                    AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
                    epubReaderActivity8.Q = alphaAnimation2;
                    alphaAnimation2.setDuration(250L);
                    epubReaderActivity8.Q.setFillAfter(true);
                    ScaleAnimation scaleAnimation3 = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.5f, 1, 0.5f);
                    scaleAnimation3.setDuration(250L);
                    AlphaAnimation alphaAnimation3 = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation3.setDuration(125L);
                    AnimationSet animationSet3 = new AnimationSet(true);
                    epubReaderActivity8.S = animationSet3;
                    animationSet3.addAnimation(scaleAnimation3);
                    epubReaderActivity8.S.addAnimation(alphaAnimation3);
                    epubReaderActivity8.S.setAnimationListener(new xr0(epubReaderActivity8));
                }
                epubReaderActivity8.imgBigImage.setBitmap(bitmap);
                EpubReaderActivity epubReaderActivity9 = EpubReaderActivity.this;
                epubReaderActivity9.imgBackground.setBackgroundColor(epubReaderActivity9.l.k(epubReaderActivity9));
                EpubReaderActivity epubReaderActivity10 = EpubReaderActivity.this;
                epubReaderActivity10.imgBackground.startAnimation(epubReaderActivity10.Q);
                EpubReaderActivity epubReaderActivity11 = EpubReaderActivity.this;
                epubReaderActivity11.imgBigImage.startAnimation(epubReaderActivity11.O);
                EpubReaderActivity.this.imgBigImage.setOnClickListener(new b(kVar3));
                EpubReaderActivity.this.bigImageContainer.setVisibility(0);
            }
        }
    }

    public final boolean p(yd2 yd2Var) {
        boolean z;
        ae2 ae2Var = this.c;
        ae2Var.getClass();
        if (yd2Var.b.c != 0) {
            z = true;
        } else {
            dm dmVar = ae2Var.a;
            cm cmVarF = yd2Var.f();
            boolean z2 = false;
            if (dmVar.i(cmVarF) && cmVarF.b.e == 0) {
                z2 = true;
            }
            z = !z2;
        }
        return !z;
    }

    public final yd2 q(yd2 yd2Var, de2 de2Var) {
        if (!this.k) {
            throw new IllegalStateException("EpubController is not in search state.");
        }
        ak2 ak2VarE = e(yd2Var);
        if (ak2VarE == null) {
            return yd2Var;
        }
        if (ak2VarE.c == -1) {
            yd2 yd2VarB = this.c.b(ak2VarE);
            int i = 0;
            int iA = -1;
            while (i < yd2VarB.e.size() && iA == -1) {
                if (i == 0) {
                    iA = yd2VarB.e.get(i).b.b(yd2VarB.b.c - 1);
                } else if (i == yd2VarB.e.size() - 1) {
                    iA = yd2VarB.e.get(i).b.c(yd2VarB.c.c);
                } else if (yd2VarB.e.get(i).b.h) {
                    iA = yd2VarB.e.get(i).b.a(0);
                }
                i++;
            }
            if (iA == -1) {
                ak2VarE = null;
            } else {
                ak2VarE = new ak2(yd2VarB.g, yd2VarB.e.get(i - 1).a, iA);
            }
        }
        return r(new yd2(ak2VarE.a, ak2VarE.b, ak2VarE.c), de2Var);
    }

    public final yd2 r(yd2 yd2Var, de2 de2Var) {
        if (this.c == null) {
            ae2 ae2Var = new ae2(this.a, de2Var.getPaint(), this.n);
            this.c = ae2Var;
            if (this.k) {
                String str = this.m;
                d91 d91Var = ae2Var.e;
                d91Var.c = str;
                ae2Var.a.a = d91Var;
            }
            this.j = this.n.b ? de2Var.getContext().getResources().getString(R.string.page_sample_text_persian) : de2Var.getContext().getResources().getString(R.string.page_sample_text_english);
        }
        if (this.d == null) {
            re2 re2Var = new re2(this.a, de2Var.getPaint(), this.n);
            this.d = re2Var;
            if (this.k) {
                String str2 = this.m;
                d91 d91Var2 = re2Var.c;
                d91Var2.c = str2;
                re2Var.e.a = d91Var2;
            }
        }
        ae2 ae2Var2 = this.c;
        String str3 = this.j;
        ae2Var2.getClass();
        StaticLayout staticLayout = new StaticLayout(str3, ae2Var2.b, ae2Var2.c.r, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        int lineEnd = staticLayout.getLineEnd(0);
        int lineBottom = staticLayout.getLineBottom(0);
        ea0 ea0Var = ae2Var2.c;
        this.g = new ce2(ea0Var.s / (lineBottom + ea0Var.e), lineEnd);
        this.f = a();
        this.g.getClass();
        System.currentTimeMillis();
        yd2 yd2VarB = this.c.b(yd2Var.b);
        ((EpubReaderActivity.k) this.e).b(de2Var);
        de2Var.setContent(yd2VarB.a);
        System.currentTimeMillis();
        ((EpubReaderActivity.k) this.e).a(de2Var, yd2VarB);
        return yd2VarB;
    }

    public final yd2 s(yd2 yd2Var, de2 de2Var) {
        if (!this.k) {
            throw new IllegalStateException("EpubController is not in search state.");
        }
        ak2 ak2VarF = f(yd2Var);
        if (ak2VarF == null) {
            return yd2Var;
        }
        if (ak2VarF.c == -1) {
            yd2 yd2VarB = this.c.b(ak2VarF);
            int i = 0;
            int iIntValue = -1;
            while (i < yd2VarB.e.size() && iIntValue == -1) {
                xd xdVar = yd2VarB.e.get(i).b;
                if (xdVar.h) {
                    iIntValue = xdVar.g.get(r2.size() - 1).intValue();
                } else {
                    iIntValue = -1;
                }
                i++;
            }
            if (iIntValue == -1) {
                ak2VarF = null;
            } else {
                ak2VarF = new ak2(yd2VarB.g, yd2VarB.e.get(i - 1).a, iIntValue);
            }
        }
        return r(new yd2(ak2VarF.a, ak2VarF.b, ak2VarF.c), de2Var);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    public final void t() {
        this.k = false;
        ae2 ae2Var = this.c;
        ae2Var.a.a = ae2Var.d;
        re2 re2Var = this.d;
        re2Var.e.a = re2Var.b;
        this.l.clear();
        this.m = "";
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class a {
        public String a;
        public int b;
        public long c;
        public List<yd2> d;
        public int e;
        public String f;

        public a(int i) {
            this.e = i;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<yd2>] */
        public final yd2 a() {
            return (yd2) this.d.get(0);
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.b == aVar.b && this.c == aVar.c) {
                    return true;
                }
            }
            return false;
        }

        public a(String str) {
            this.e = 0;
            this.f = str;
        }

        public a(Epub epub, String str, long j) {
            this.e = 1;
            this.a = str;
            this.b = epub.h(str);
            this.c = j;
            this.d = new ArrayList();
        }
    }

    @pg3
    public void onEvent(HighlightClickedEvent highlightClickedEvent) {
        gr0 gr0Var = this.e;
        q91 q91Var = highlightClickedEvent.b;
        int i = highlightClickedEvent.a;
        EpubReaderActivity.k kVar = (EpubReaderActivity.k) gr0Var;
        EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
        if (epubReaderActivity.K) {
            return;
        }
        Cdo cdo = epubReaderActivity.k0;
        if (cdo != null && i == cdo.getId()) {
            EpubReaderActivity.this.f0();
            return;
        }
        if (i < 0) {
            EpubReaderActivity.this.f0();
            return;
        }
        if (EpubReaderActivity.this.panelTop.o()) {
            EpubReaderActivity.this.o0(true);
            return;
        }
        EpubReaderActivity.this.f0();
        EpubReaderActivity epubReaderActivity2 = EpubReaderActivity.this;
        epubReaderActivity2.k0 = ((he0) epubReaderActivity2.d.c).t(i);
        EpubReaderActivity epubReaderActivity3 = EpubReaderActivity.this;
        if (epubReaderActivity3.k0 == null) {
            ((Spannable) epubReaderActivity3.H.d.getEpubReaderView().getText()).removeSpan(q91Var);
            EpubReaderActivity.this.H.d.l(i);
            return;
        }
        epubReaderActivity3.l0 = new e91(epubReaderActivity3.H.d.getEpubReaderView(), EpubReaderActivity.this.w0);
        EpubReaderActivity epubReaderActivity4 = EpubReaderActivity.this;
        epubReaderActivity4.l0.s(epubReaderActivity4.H.f, epubReaderActivity4.k0.getStartAtomId(), EpubReaderActivity.this.k0.getStartOffset(), EpubReaderActivity.this.k0.getEndAtomId(), EpubReaderActivity.this.k0.getEndOffset(), q91Var);
        EpubReaderActivity epubReaderActivity5 = EpubReaderActivity.this;
        Cdo cdo2 = epubReaderActivity5.k0;
        EpubReaderActivity.M(epubReaderActivity5, cdo2, cdo2.getColorIndex());
    }
}
