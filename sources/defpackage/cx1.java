package defpackage;

import android.graphics.Rect;
import androidx.annotation.RestrictTo;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class cx1 {
    public Map<String, List<hp1>> c;
    public Map<String, mx1> d;
    public Map<String, q11> e;
    public List<d02> f;
    public SparseArrayCompat<t11> g;
    public LongSparseArray<hp1> h;
    public List<hp1> i;
    public Rect j;
    public float k;
    public float l;
    public float m;
    public boolean n;
    public final bg2 a = new bg2();
    public final HashSet<String> b = new HashSet<>();
    public int o = 0;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void a(String str) {
        tv1.b(str);
        this.b.add(str);
    }

    public final float b() {
        return (long) (((this.l - this.k) / this.m) * 1000.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.d02 c(java.lang.String r7) {
        /*
            r6 = this;
            java.util.List<d02> r0 = r6.f
            r0.size()
            r0 = 0
            r1 = 0
        L7:
            java.util.List<d02> r2 = r6.f
            int r2 = r2.size()
            if (r1 >= r2) goto L44
            java.util.List<d02> r2 = r6.f
            java.lang.Object r2 = r2.get(r1)
            d02 r2 = (defpackage.d02) r2
            java.lang.String r3 = r2.a
            boolean r3 = r3.equalsIgnoreCase(r7)
            r4 = 1
            if (r3 == 0) goto L21
            goto L3e
        L21:
            java.lang.String r3 = r2.a
            java.lang.String r5 = "\r"
            boolean r3 = r3.endsWith(r5)
            if (r3 == 0) goto L3d
            java.lang.String r3 = r2.a
            int r5 = r3.length()
            int r5 = r5 - r4
            java.lang.String r3 = r3.substring(r0, r5)
            boolean r3 = r3.equalsIgnoreCase(r7)
            if (r3 == 0) goto L3d
            goto L3e
        L3d:
            r4 = 0
        L3e:
            if (r4 == 0) goto L41
            return r2
        L41:
            int r1 = r1 + 1
            goto L7
        L44:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx1.c(java.lang.String):d02");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final hp1 d(long j) {
        return this.h.get(j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<hp1> it = this.i.iterator();
        while (it.hasNext()) {
            sb.append(it.next().a("\t"));
        }
        return sb.toString();
    }
}
