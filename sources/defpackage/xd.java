package defpackage;

import ir.taaghche.native_libs.StringPair;
import ir.taaghche.native_libs.StringPairVector;
import ir.taaghche.native_libs.native_libsJNI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class xd implements Serializable {
    public long a;
    public long b;
    public long c;
    public int e;
    public String f;
    public boolean h;
    public ArrayList<Integer> g = new ArrayList<>();
    public List<bj3> d = new ArrayList();

    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayList, java.util.List<bj3>] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.ArrayList, java.util.List<bj3>] */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.util.ArrayList, java.util.List<bj3>] */
    /* JADX WARN: Type inference failed for: r8v42, types: [java.util.ArrayList, java.util.List<bj3>] */
    public xd(StringPairVector stringPairVector, String str, int i, long j) {
        bj3 bj3Var;
        bj3 bj3Var2;
        this.a = j;
        this.e = i;
        this.f = str;
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        boolean zEquals = false;
        int length = 0;
        for (int i2 = 0; i2 < native_libsJNI.F382db7930a98d3b271d55a0960bd6129(stringPairVector.a, stringPairVector); i2++) {
            StringPair stringPair = new StringPair(native_libsJNI.F190020014741693e2e2a29cc260c41f0(stringPairVector.a, stringPairVector, i2));
            if (stringPair.a().startsWith("+")) {
                zEquals = stringPair.a().equals("+highlight");
                linkedHashMap.put(stringPair.a(), stringPair.b());
            } else if (stringPair.a().startsWith("-")) {
                zEquals = stringPair.a().equals("-highlight") ? false : zEquals;
                ?? r8 = this.d;
                ((bj3) r8.get(r8.size() - 1)).d.put(stringPair.a(), stringPair.b());
            } else if ("*line_break".equals(stringPair.a())) {
                this.d.add(new bj3(this.f));
            } else if ("*offset".equals(stringPair.a())) {
                if (stringPair.b().contains("|")) {
                    String[] strArrSplit = stringPair.b().split("\\|");
                    bj3Var2 = new bj3(this.f, Long.parseLong(strArrSplit[0].trim()), Integer.parseInt(strArrSplit[1].trim()), Integer.parseInt(strArrSplit[2].trim()));
                    if (zEquals) {
                        this.g.add(Integer.valueOf(length));
                        this.h = true;
                        zEquals = false;
                    }
                } else {
                    bj3Var2 = new bj3(this.f, Long.valueOf(stringPair.b()).longValue());
                }
                int length2 = bj3Var2.b.length() + length;
                bj3Var2.d = linkedHashMap;
                this.d.add(bj3Var2);
                linkedHashMap = new LinkedHashMap<>();
                length = length2;
            } else if ("*start_offset".equals(stringPair.a())) {
                if (stringPair.b().contains("|")) {
                    String[] strArrSplit2 = stringPair.b().split("\\|");
                    bj3Var = new bj3(this.f, Long.parseLong(strArrSplit2[0]), Integer.parseInt(strArrSplit2[1]), Integer.parseInt(strArrSplit2[2]));
                    if (zEquals) {
                        this.g.add(Integer.valueOf(length));
                        this.h = true;
                        zEquals = false;
                    }
                } else {
                    this.a = Long.valueOf(stringPair.b().trim()).longValue();
                    bj3Var = new bj3(this.f, Long.valueOf(stringPair.b().trim()).longValue());
                }
                String str2 = bj3Var.b;
                length = str2 != null ? length + str2.length() : length;
                bj3Var.d = linkedHashMap;
                this.d.add(bj3Var);
                linkedHashMap = new LinkedHashMap<>();
            } else if ("*prev_offset".equals(stringPair.a())) {
                this.c = Long.valueOf(stringPair.b()).longValue();
            } else if ("*next_offset".equals(stringPair.a())) {
                this.b = Long.valueOf(stringPair.b()).longValue();
            }
        }
    }

    public final int a(int i) {
        return this.g.get(i).intValue();
    }

    public final int b(int i) {
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            if (this.g.get(i2).intValue() > i) {
                return this.g.get(i2).intValue();
            }
        }
        return -1;
    }

    public final int c(int i) {
        for (int size = this.g.size() - 1; size >= 0; size--) {
            if (this.g.get(size).intValue() < i) {
                return this.g.get(size).intValue();
            }
        }
        return -1;
    }

    public final long d() {
        long j = this.b;
        if (j == -1 || j == 4294967295L) {
            return -1L;
        }
        return j;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<bj3>] */
    public final bj3 g(int i) {
        return (bj3) this.d.get(i);
    }

    public final long h() {
        long j = this.a;
        if (j == -1 || j == 4294967295L) {
            return -1L;
        }
        return j;
    }

    public final long i() {
        long j = this.c;
        if (j == -1 || j == 4294967295L) {
            return -1L;
        }
        return j;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<bj3>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<bj3>] */
    public final boolean j() {
        ?? r0 = this.d;
        return r0 != 0 && r0.size() == 1 && ((bj3) this.d.get(0)).d();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<bj3>] */
    public final String toString() {
        StringBuilder sb = new StringBuilder("");
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            sb.append(((bj3) it.next()).b);
        }
        return sb.toString();
    }
}
