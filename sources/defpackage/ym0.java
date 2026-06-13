package defpackage;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import nene.downloadmanager.exceptions.NeneException;
import nene.downloadmanager.exceptions.NeneRuntimeException;

/* JADX INFO: loaded from: classes3.dex */
public final class ym0 {
    public static final String h = f72.b("DownloadItemsHolder");
    public static final int[] i = {100, 110, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 120, 150, 140};
    public final ka3 a;
    public List<xm0> b;
    public List<wm0> c;
    public Map<Integer, xm0> d;
    public Map<Integer, wm0> e;
    public Map<String, xm0> f;
    public Map<String, wm0> g;

    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.HashMap, java.util.Map<java.lang.Integer, xm0>] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.HashMap, java.util.Map<java.lang.String, xm0>] */
    public ym0(ka3 ka3Var, List list) {
        boolean z;
        this.a = ka3Var;
        if (list == null) {
            this.b = new ArrayList();
        } else {
            this.b = list;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = this.b.size() == 0 ? 99 : Integer.MIN_VALUE;
        String str = null;
        String strC = ka3Var.c();
        if (strC != null) {
            String[] strArrSplit = strC.equals("") ? new String[0] : strC.split(",");
            try {
                if (this.b.size() != strArrSplit.length) {
                    throw new NeneException("Download lists size don't match");
                }
                for (String str2 : strArrSplit) {
                    try {
                        int i3 = Integer.parseInt(str2);
                        Iterator<xm0> it = this.b.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                xm0 next = it.next();
                                if (next.a == i3) {
                                    arrayList.add(next);
                                    int i4 = next.a;
                                    if (i4 > i2) {
                                        i2 = i4;
                                    }
                                }
                            }
                        }
                    } catch (NumberFormatException unused) {
                        throw new NeneException("NumberFormatException, id string = " + str2);
                    }
                }
                if (this.b.size() != arrayList.size()) {
                    throw new NeneException("Didn't find id");
                }
                if (arrayList.size() > 1) {
                    ListIterator listIterator = arrayList.listIterator(0);
                    xm0 xm0Var = (xm0) listIterator.next();
                    while (listIterator.hasNext()) {
                        xm0 xm0Var2 = (xm0) listIterator.next();
                        if (b(xm0Var, xm0Var2) > 0) {
                            xm0Var.toString();
                            xm0Var2.toString();
                            z = false;
                            break;
                        }
                        xm0Var = xm0Var2;
                    }
                }
                z = true;
                if (!z) {
                    throw new NeneException("Saved download order in not correct");
                }
                this.b = arrayList;
                str = strC;
            } catch (NeneException e) {
                this.a.a(true);
                f72.h(h, e);
            }
        } else {
            str = strC;
        }
        if (str == null) {
            ListIterator<xm0> listIterator2 = this.b.listIterator(0);
            arrayList.clear();
            while (listIterator2.hasNext()) {
                xm0 next2 = listIterator2.next();
                listIterator2.remove();
                int i5 = next2.a;
                i2 = i5 > i2 ? i5 : i2;
                ListIterator listIterator3 = arrayList.listIterator(arrayList.size());
                listIterator3.hasNext();
                while (true) {
                    if (listIterator3.hasPrevious()) {
                        if (b(next2, (xm0) listIterator3.previous()) >= 0) {
                            listIterator3.next();
                            break;
                        }
                    } else {
                        break;
                    }
                }
                listIterator3.add(next2);
            }
            this.b = arrayList;
            g();
        }
        oq3.a = i2 + 1;
        this.c = Collections.unmodifiableList(this.b);
        this.d = new HashMap();
        this.f = new HashMap();
        for (xm0 xm0Var3 : this.b) {
            this.d.put(Integer.valueOf(xm0Var3.a), xm0Var3);
            String str3 = xm0Var3.d;
            if (str3 != null) {
                this.f.put(str3, xm0Var3);
            }
        }
        this.e = Collections.unmodifiableMap(this.d);
        this.g = Collections.unmodifiableMap(this.f);
    }

    public static int b(xm0 xm0Var, xm0 xm0Var2) {
        int i2 = 0;
        int i3 = -1;
        int i4 = -1;
        while (true) {
            if (i3 != -1 && i4 != -1) {
                break;
            }
            int[] iArr = i;
            if (i2 >= iArr.length) {
                break;
            }
            if (iArr[i2] == xm0Var.f) {
                i3 = i2;
            }
            if (iArr[i2] == xm0Var2.f) {
                i4 = i2;
            }
            i2++;
        }
        return i3 - i4;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.HashMap, java.util.Map<java.lang.String, xm0>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.HashMap, java.util.Map<java.lang.Integer, xm0>] */
    public final void a(xm0 xm0Var, int i2) {
        ListIterator<xm0> listIterator = this.b.listIterator(0);
        while (listIterator.hasNext()) {
            int iB = b(xm0Var, listIterator.next());
            if (iB < 0 || (iB == 0 && i2 == 300)) {
                listIterator.previous();
                break;
            }
        }
        listIterator.add(xm0Var);
        this.d.put(Integer.valueOf(xm0Var.a), xm0Var);
        String str = xm0Var.d;
        if (str != null) {
            this.f.put(str, xm0Var);
        }
        g();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.Integer, xm0>] */
    public final xm0 c(int i2) {
        return (xm0) this.d.get(Integer.valueOf(i2));
    }

    public final ListIterator<xm0> d(xm0 xm0Var) {
        ListIterator<xm0> listIterator = this.b.listIterator(0);
        while (listIterator.hasNext()) {
            if (listIterator.next() == xm0Var) {
                return listIterator;
            }
        }
        throw new NeneRuntimeException("Download item does not exits in downloadItems list");
    }

    public final List e() {
        if (this.b.isEmpty() || this.b.get(0).f != 100) {
            return Collections.emptyList();
        }
        Iterator<xm0> it = this.b.iterator();
        int i2 = 0;
        while (it.hasNext() && it.next().f == 100) {
            i2++;
        }
        return this.b.subList(0, i2);
    }

    public final void f(xm0 xm0Var, int i2) {
        ListIterator<xm0> listIteratorD = d(xm0Var);
        listIteratorD.previous();
        listIteratorD.remove();
        a(xm0Var, i2);
    }

    public final void g() {
        StringBuilder sb = new StringBuilder();
        Iterator<xm0> it = this.b.iterator();
        while (it.hasNext()) {
            sb.append(it.next().a);
            sb.append(",");
        }
        this.a.d(sb.toString());
    }

    public final String toString() {
        StringBuilder sbE = v1.e("Download Items ", " (");
        sbE.append(this.b.size());
        sbE.append(")\n");
        Iterator<xm0> it = this.b.iterator();
        while (it.hasNext()) {
            sbE.append(it.next().toString());
            sbE.append("\n");
        }
        return sbE.toString();
    }
}
