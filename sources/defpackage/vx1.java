package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class vx1 implements kd {
    public final s71<a, Object> a = new s71<>();
    public final b b = new b();
    public final Map<Class<?>, NavigableMap<Integer, Integer>> c = new HashMap();
    public final Map<Class<?>, ed<?>> d = new HashMap();
    public final int e;
    public int f;

    public static final class a implements zj2 {
        public final b a;
        public int b;
        public Class<?> c;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // defpackage.zj2
        public final void a() {
            this.a.h(this);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.b == aVar.b && this.c == aVar.c;
        }

        public final int hashCode() {
            int i = this.b * 31;
            Class<?> cls = this.c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sbA = p12.a("Key{size=");
            sbA.append(this.b);
            sbA.append("array=");
            sbA.append(this.c);
            sbA.append('}');
            return sbA.toString();
        }
    }

    public static final class b extends qi {
        @Override // defpackage.qi
        public final zj2 d() {
            return new a(this);
        }

        public final a i(int i, Class<?> cls) {
            a aVar = (a) e();
            aVar.b = i;
            aVar.c = cls;
            return aVar;
        }
    }

    public vx1(int i) {
        this.e = i;
    }

    public final void a(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapJ = j(cls);
        Integer num = navigableMapJ.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapJ.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapJ.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    public final void b(int i) {
        while (this.f > i) {
            Object objD = this.a.d();
            jk2.f(objD);
            ed edVarH = h(objD.getClass());
            this.f -= edVarH.f() * edVarH.g(objD);
            a(edVarH.g(objD), objD.getClass());
            if (Log.isLoggable(edVarH.e(), 2)) {
                edVarH.e();
                edVarH.g(objD);
            }
        }
    }

    @Override // defpackage.kd
    public final synchronized void c(int i) {
        try {
            if (i >= 40) {
                synchronized (this) {
                    b(0);
                }
            } else if (i >= 20 || i == 15) {
                b(this.e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.kd
    public final synchronized void d() {
        b(0);
    }

    @Override // defpackage.kd
    public final synchronized <T> void e(T t) {
        Class<?> cls = t.getClass();
        ed<T> edVarH = h(cls);
        int iG = edVarH.g(t);
        int iF = edVarH.f() * iG;
        int iIntValue = 1;
        if (iF <= this.e / 2) {
            a aVarI = this.b.i(iG, cls);
            this.a.b(aVarI, t);
            NavigableMap<Integer, Integer> navigableMapJ = j(cls);
            Integer num = navigableMapJ.get(Integer.valueOf(aVarI.b));
            Integer numValueOf = Integer.valueOf(aVarI.b);
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapJ.put(numValueOf, Integer.valueOf(iIntValue));
            this.f += iF;
            b(this.e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f A[Catch: all -> 0x0046, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:7:0x0017, B:13:0x0023, B:18:0x002f, B:20:0x0040, B:19:0x003a), top: B:26:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a A[Catch: all -> 0x0046, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:7:0x0017, B:13:0x0023, B:18:0x002f, B:20:0x0040, B:19:0x003a), top: B:26:0x0001 }] */
    @Override // defpackage.kd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized <T> T f(int r6, java.lang.Class<T> r7) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.NavigableMap r0 = r5.j(r7)     // Catch: java.lang.Throwable -> L46
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L46
            java.lang.Object r0 = r0.ceilingKey(r1)     // Catch: java.lang.Throwable -> L46
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L46
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L2c
            int r3 = r5.f     // Catch: java.lang.Throwable -> L46
            if (r3 == 0) goto L20
            int r4 = r5.e     // Catch: java.lang.Throwable -> L46
            int r4 = r4 / r3
            r3 = 2
            if (r4 < r3) goto L1e
            goto L20
        L1e:
            r3 = 0
            goto L21
        L20:
            r3 = 1
        L21:
            if (r3 != 0) goto L2d
            int r3 = r0.intValue()     // Catch: java.lang.Throwable -> L46
            int r4 = r6 * 8
            if (r3 > r4) goto L2c
            goto L2d
        L2c:
            r1 = 0
        L2d:
            if (r1 == 0) goto L3a
            vx1$b r6 = r5.b     // Catch: java.lang.Throwable -> L46
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L46
            vx1$a r6 = r6.i(r0, r7)     // Catch: java.lang.Throwable -> L46
            goto L40
        L3a:
            vx1$b r0 = r5.b     // Catch: java.lang.Throwable -> L46
            vx1$a r6 = r0.i(r6, r7)     // Catch: java.lang.Throwable -> L46
        L40:
            java.lang.Object r6 = r5.i(r6, r7)     // Catch: java.lang.Throwable -> L46
            monitor-exit(r5)
            return r6
        L46:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vx1.f(int, java.lang.Class):java.lang.Object");
    }

    @Override // defpackage.kd
    public final synchronized Object g() {
        return i(this.b.i(8, byte[].class), byte[].class);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final <T> ed<T> h(Class<T> cls) {
        ed<T> btVar = (ed) this.d.get(cls);
        if (btVar == null) {
            if (cls.equals(int[].class)) {
                btVar = new kj1();
            } else {
                if (!cls.equals(byte[].class)) {
                    StringBuilder sbA = p12.a("No array pool found for: ");
                    sbA.append(cls.getSimpleName());
                    throw new IllegalArgumentException(sbA.toString());
                }
                btVar = new bt();
            }
            this.d.put((Class<?>) cls, (ed<?>) btVar);
        }
        return btVar;
    }

    public final <T> T i(a aVar, Class<T> cls) {
        ed<T> edVarH = h(cls);
        T t = (T) this.a.a(aVar);
        if (t != null) {
            this.f -= edVarH.f() * edVarH.g(t);
            a(edVarH.g(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(edVarH.e(), 2)) {
            edVarH.e();
        }
        return edVarH.newArray(aVar.b);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final NavigableMap<Integer, Integer> j(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.c.put(cls, treeMap);
        return treeMap;
    }
}
