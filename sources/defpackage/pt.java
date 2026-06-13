package defpackage;

import androidx.webkit.ProxyConfig;
import defpackage.v03;
import defpackage.x03;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes.dex */
public final class pt {
    public boolean a = false;

    public static class a {
        public String a;
        public int b;
        public String c;

        public a(String str, int i, String str2) {
            this.a = str;
            this.b = i;
            this.c = str2;
        }
    }

    public static class b extends x03.c {
        public b(String str) {
            super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
        }

        public final String s() {
            int i;
            int i2;
            if (f()) {
                i2 = this.b;
            } else {
                int i3 = this.b;
                int iCharAt = this.a.charAt(i3);
                if (iCharAt == 45) {
                    iCharAt = a();
                }
                if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                    i = i3;
                } else {
                    int iA = a();
                    while (true) {
                        if ((iA < 65 || iA > 90) && ((iA < 97 || iA > 122) && !((iA >= 48 && iA <= 57) || iA == 45 || iA == 95))) {
                            break;
                        }
                        iA = a();
                    }
                    i = this.b;
                }
                this.b = i3;
                i2 = i;
            }
            int i4 = this.b;
            if (i2 == i4) {
                return null;
            }
            String strSubstring = this.a.substring(i4, i2);
            this.b = i2;
            return strSubstring;
        }
    }

    public enum c {
        all,
        /* JADX INFO: Fake field, exist only in values array */
        aural,
        /* JADX INFO: Fake field, exist only in values array */
        braille,
        /* JADX INFO: Fake field, exist only in values array */
        embossed,
        /* JADX INFO: Fake field, exist only in values array */
        handheld,
        /* JADX INFO: Fake field, exist only in values array */
        print,
        /* JADX INFO: Fake field, exist only in values array */
        projection,
        screen,
        /* JADX INFO: Fake field, exist only in values array */
        tty,
        /* JADX INFO: Fake field, exist only in values array */
        tv
    }

    public static class d {
        public f a;
        public v03.c0 b;

        public d(f fVar, v03.c0 c0Var) {
            this.a = fVar;
            this.b = c0Var;
        }

        public final String toString() {
            return this.a + " {}";
        }
    }

    public static class e {
        public List<d> a = null;

        /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<pt$d>] */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<pt$d>] */
        /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayList, java.util.List<pt$d>] */
        public final void a(e eVar) {
            if (eVar.a == null) {
                return;
            }
            if (this.a == null) {
                this.a = new ArrayList(eVar.a.size());
            }
            Iterator it = eVar.a.iterator();
            while (it.hasNext()) {
                this.a.add((d) it.next());
            }
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<pt$d>] */
        public final String toString() {
            if (this.a == null) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                sb.append(((d) it.next()).toString());
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    public static class f {
        public List<g> a = null;
        public int b = 0;

        public final void a() {
            this.b += 100;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<pt$g>] */
        public final g b(int i) {
            return (g) this.a.get(i);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<pt$g>] */
        public final String toString() {
            StringBuilder sb = new StringBuilder();
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                sb.append((g) it.next());
                sb.append(' ');
            }
            sb.append('(');
            return ui1.a(sb, this.b, ')');
        }
    }

    public static class g {
        public int a;
        public String b;
        public List<a> c = null;
        public List<String> d = null;

        public g(int i, String str) {
            this.a = 0;
            this.b = null;
            this.a = i == 0 ? 1 : i;
            this.b = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<pt$a>] */
        public final void a(String str, int i, String str2) {
            if (this.c == null) {
                this.c = new ArrayList();
            }
            this.c.add(new a(str, i, str2));
        }

        /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList, java.util.List<pt$a>] */
        /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
        public final String toString() {
            StringBuilder sb = new StringBuilder();
            int i = this.a;
            if (i == 2) {
                sb.append("> ");
            } else if (i == 3) {
                sb.append("+ ");
            }
            String str = this.b;
            if (str == null) {
                str = ProxyConfig.MATCH_ALL_SCHEMES;
            }
            sb.append(str);
            ?? r1 = this.c;
            if (r1 != 0) {
                for (a aVar : r1) {
                    sb.append('[');
                    sb.append(aVar.a);
                    int iB = t6.b(aVar.b);
                    if (iB == 1) {
                        sb.append('=');
                        sb.append(aVar.c);
                    } else if (iB == 2) {
                        sb.append("~=");
                        sb.append(aVar.c);
                    } else if (iB == 3) {
                        sb.append("|=");
                        sb.append(aVar.c);
                    }
                    sb.append(']');
                }
            }
            ?? r12 = this.d;
            if (r12 != 0) {
                for (String str2 : r12) {
                    sb.append(':');
                    sb.append(str2);
                }
            }
            return sb.toString();
        }
    }

    public static int a(List<v03.h0> list, int i, v03.j0 j0Var) {
        if (i < 0) {
            return -1;
        }
        v03.h0 h0Var = list.get(i);
        v03.h0 h0Var2 = j0Var.b;
        if (h0Var != h0Var2) {
            return -1;
        }
        int i2 = 0;
        Iterator<v03.l0> it = h0Var2.a().iterator();
        while (it.hasNext()) {
            if (it.next() == j0Var) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static boolean b(List<c> list, c cVar) {
        for (c cVar2 : list) {
            if (cVar2 == c.all || cVar2 == cVar) {
                return true;
            }
        }
        return false;
    }

    public static List<c> c(b bVar) {
        ArrayList arrayList = new ArrayList();
        while (!bVar.f()) {
            try {
                arrayList.add(c.valueOf(bVar.n(',')));
                if (!bVar.q()) {
                    break;
                }
            } catch (IllegalArgumentException unused) {
                throw new SAXException("Invalid @media type list");
            }
        }
        return arrayList;
    }

    public static boolean e(f fVar, int i, List<v03.h0> list, int i2, v03.j0 j0Var) {
        g gVarB = fVar.b(i);
        if (!g(gVarB, list, i2, j0Var)) {
            return false;
        }
        int i3 = gVarB.a;
        if (i3 == 1) {
            if (i == 0) {
                return true;
            }
            while (i2 >= 0) {
                if (f(fVar, i - 1, list, i2)) {
                    return true;
                }
                i2--;
            }
            return false;
        }
        if (i3 == 2) {
            return f(fVar, i - 1, list, i2);
        }
        int iA = a(list, i2, j0Var);
        if (iA <= 0) {
            return false;
        }
        return e(fVar, i - 1, list, i2, (v03.j0) j0Var.b.a().get(iA - 1));
    }

    public static boolean f(f fVar, int i, List<v03.h0> list, int i2) {
        g gVarB = fVar.b(i);
        v03.j0 j0Var = (v03.j0) list.get(i2);
        if (!g(gVarB, list, i2, j0Var)) {
            return false;
        }
        int i3 = gVarB.a;
        if (i3 == 1) {
            if (i == 0) {
                return true;
            }
            while (i2 > 0) {
                i2--;
                if (f(fVar, i - 1, list, i2)) {
                    return true;
                }
            }
            return false;
        }
        if (i3 == 2) {
            return f(fVar, i - 1, list, i2 - 1);
        }
        int iA = a(list, i2, j0Var);
        if (iA <= 0) {
            return false;
        }
        return e(fVar, i - 1, list, i2, (v03.j0) j0Var.b.a().get(iA - 1));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<pt$a>] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    public static boolean g(g gVar, List<v03.h0> list, int i, v03.j0 j0Var) {
        List<String> list2;
        String str = gVar.b;
        if (str != null) {
            if (str.equalsIgnoreCase("G")) {
                if (!(j0Var instanceof v03.k)) {
                    return false;
                }
            } else if (!gVar.b.equals(j0Var.getClass().getSimpleName().toLowerCase(Locale.US))) {
                return false;
            }
        }
        ?? r0 = gVar.c;
        if (r0 != 0) {
            for (a aVar : r0) {
                String str2 = aVar.a;
                if (str2 == "id") {
                    if (!aVar.c.equals(j0Var.c)) {
                        return false;
                    }
                } else if (str2 != "class" || (list2 = j0Var.g) == null || !list2.contains(aVar.c)) {
                    return false;
                }
            }
        }
        ?? r5 = gVar.d;
        if (r5 == 0) {
            return true;
        }
        Iterator it = r5.iterator();
        while (it.hasNext()) {
            if (!((String) it.next()).equals("first-child") || a(list, i, j0Var) != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x024b, code lost:
    
        if (r7 == 0) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x024f, code lost:
    
        if (r11.a != null) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0251, code lost:
    
        r11.a = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0258, code lost:
    
        r11.a.add((pt.g) r7);
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x025f, code lost:
    
        r18.b = r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0387 A[EDGE_INSN: B:256:0x0387->B:233:0x0387 BREAK  A[LOOP:1: B:175:0x02a0->B:266:?, LOOP_LABEL: LOOP:0: B:3:0x0009->B:260:0x0009], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x024b A[EDGE_INSN: B:285:0x024b->B:150:0x024b BREAK  A[LOOP:6: B:77:0x0126->B:289:0x0126], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012c  */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.ArrayList, java.util.List<pt$g>] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.ArrayList, java.util.List<pt$g>] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.ArrayList, java.util.List<pt$g>] */
    /* JADX WARN: Type inference failed for: r5v30, types: [java.util.ArrayList, java.util.List<pt$d>] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v16, types: [pt$g] */
    /* JADX WARN: Type inference failed for: r7v17, types: [pt$g] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19, types: [pt$g] */
    /* JADX WARN: Type inference failed for: r7v20, types: [pt$g] */
    /* JADX WARN: Type inference failed for: r7v32, types: [java.util.ArrayList, java.util.List<pt$d>] */
    /* JADX WARN: Type inference failed for: r7v34, types: [java.util.ArrayList, java.util.List<pt$d>] */
    /* JADX WARN: Type inference failed for: r7v39, types: [java.util.ArrayList, java.util.List<pt$d>] */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final pt.e d(pt.b r18) {
        /*
            Method dump skipped, instruction units count: 925
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pt.d(pt$b):pt$e");
    }
}
