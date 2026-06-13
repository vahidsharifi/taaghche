package defpackage;

import com.google.common.collect.f;
import com.google.common.collect.g;
import com.google.common.collect.h;
import com.google.common.collect.i;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class au2<K, V> extends h<K, V> {
    public static final h<Object, Object> g = new au2(null, new Object[0], 0);
    public final transient Object d;
    public final transient Object[] e;
    public final transient int f;

    public static class a<K, V> extends i<Map.Entry<K, V>> {
        public final transient h<K, V> d;
        public final transient Object[] e;
        public final transient int f = 0;
        public final transient int g;

        /* JADX INFO: renamed from: au2$a$a, reason: collision with other inner class name */
        public class C0052a extends g<Map.Entry<K, V>> {
            public C0052a() {
            }

            @Override // java.util.List
            public final Object get(int i) {
                fp0.i(i, a.this.g);
                a aVar = a.this;
                int i2 = i * 2;
                Object obj = aVar.e[aVar.f + i2];
                obj.getClass();
                a aVar2 = a.this;
                Object obj2 = aVar2.e[i2 + (aVar2.f ^ 1)];
                obj2.getClass();
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // com.google.common.collect.f
            public final boolean h() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public final int size() {
                return a.this.g;
            }
        }

        public a(h hVar, Object[] objArr, int i) {
            this.d = hVar;
            this.e = objArr;
            this.g = i;
        }

        @Override // com.google.common.collect.i
        public final g<Map.Entry<K, V>> N() {
            return new C0052a();
        }

        @Override // com.google.common.collect.f
        public final int b(Object[] objArr, int i) {
            return a().b(objArr, i);
        }

        @Override // com.google.common.collect.f, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.d.get(key));
        }

        @Override // com.google.common.collect.f
        public final boolean h() {
            return true;
        }

        @Override // com.google.common.collect.i, com.google.common.collect.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: i */
        public final rq3<Map.Entry<K, V>> iterator() {
            return a().listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.g;
        }
    }

    public static final class b<K> extends i<K> {
        public final transient h<K, ?> d;
        public final transient g<K> e;

        public b(h<K, ?> hVar, g<K> gVar) {
            this.d = hVar;
            this.e = gVar;
        }

        @Override // com.google.common.collect.i, com.google.common.collect.f
        public final g<K> a() {
            return this.e;
        }

        @Override // com.google.common.collect.f
        public final int b(Object[] objArr, int i) {
            return this.e.b(objArr, i);
        }

        @Override // com.google.common.collect.f, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return this.d.get(obj) != null;
        }

        @Override // com.google.common.collect.f
        public final boolean h() {
            return true;
        }

        @Override // com.google.common.collect.i, com.google.common.collect.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: i */
        public final rq3<K> iterator() {
            return this.e.listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.d.size();
        }
    }

    public static final class c extends g<Object> {
        public final transient Object[] c;
        public final transient int d;
        public final transient int e;

        public c(Object[] objArr, int i, int i2) {
            this.c = objArr;
            this.d = i;
            this.e = i2;
        }

        @Override // java.util.List
        public final Object get(int i) {
            fp0.i(i, this.e);
            Object obj = this.c[(i * 2) + this.d];
            obj.getClass();
            return obj;
        }

        @Override // com.google.common.collect.f
        public final boolean h() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.e;
        }
    }

    public au2(Object obj, Object[] objArr, int i) {
        this.d = obj;
        this.e = objArr;
        this.f = i;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [short[], byte[]], vars: [r2v3 ??, r2v5 ??, r2v4 ??, r2v6 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.rerun(InitCodeVariables.java:36)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertCasts(FixTypesVisitor.java:475)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        */
    public static <K, V> defpackage.au2<K, V> j(int r11, java.lang.Object[] r12) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au2.j(int, java.lang.Object[]):au2");
    }

    public static IllegalArgumentException l(Object obj, Object obj2, Object[] objArr, int i) {
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(obj2);
        String strValueOf3 = String.valueOf(objArr[i]);
        String strValueOf4 = String.valueOf(objArr[i ^ 1]);
        StringBuilder sbC = p0.c(strValueOf4.length() + strValueOf3.length() + strValueOf2.length() + strValueOf.length() + 39, "Multiple entries with same key: ", strValueOf, "=", strValueOf2);
        sbC.append(" and ");
        sbC.append(strValueOf3);
        sbC.append("=");
        sbC.append(strValueOf4);
        return new IllegalArgumentException(sbC.toString());
    }

    @Override // com.google.common.collect.h
    public final i<Map.Entry<K, V>> b() {
        return new a(this, this.e, this.f);
    }

    @Override // com.google.common.collect.h
    public final i<K> c() {
        return new b(this, new c(this.e, 0, this.f));
    }

    @Override // com.google.common.collect.h
    public final f<V> d() {
        return new c(this.e, 1, this.f);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020 A[EDGE_INSN: B:44:0x0020->B:10:0x0020 BREAK  A[LOOP:0: B:16:0x0039->B:22:0x004f], EDGE_INSN: B:46:0x0020->B:10:0x0020 BREAK  A[LOOP:1: B:26:0x0064->B:32:0x007b], EDGE_INSN: B:48:0x0020->B:10:0x0020 BREAK  A[LOOP:2: B:34:0x008a->B:43:0x00a0]] */
    @Override // com.google.common.collect.h, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final V get(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.d
            java.lang.Object[] r1 = r9.e
            int r2 = r9.f
            r3 = 0
            if (r10 != 0) goto La
            goto L20
        La:
            r4 = 1
            if (r2 != r4) goto L23
            r0 = 0
            r0 = r1[r0]
            r0.getClass()
            boolean r10 = r0.equals(r10)
            if (r10 == 0) goto L20
            r10 = r1[r4]
            r10.getClass()
            goto L9c
        L20:
            r10 = r3
            goto L9c
        L23:
            if (r0 != 0) goto L26
            goto L20
        L26:
            boolean r2 = r0 instanceof byte[]
            r5 = -1
            if (r2 == 0) goto L52
            r2 = r0
            byte[] r2 = (byte[]) r2
            int r0 = r2.length
            int r6 = r0 + (-1)
            int r0 = r10.hashCode()
            int r0 = defpackage.jk2.p(r0)
        L39:
            r0 = r0 & r6
            r5 = r2[r0]
            r7 = 255(0xff, float:3.57E-43)
            r5 = r5 & r7
            if (r5 != r7) goto L42
            goto L20
        L42:
            r7 = r1[r5]
            boolean r7 = r10.equals(r7)
            if (r7 == 0) goto L4f
            r10 = r5 ^ 1
            r10 = r1[r10]
            goto L9c
        L4f:
            int r0 = r0 + 1
            goto L39
        L52:
            boolean r2 = r0 instanceof short[]
            if (r2 == 0) goto L7e
            r2 = r0
            short[] r2 = (short[]) r2
            int r0 = r2.length
            int r6 = r0 + (-1)
            int r0 = r10.hashCode()
            int r0 = defpackage.jk2.p(r0)
        L64:
            r0 = r0 & r6
            short r5 = r2[r0]
            r7 = 65535(0xffff, float:9.1834E-41)
            r5 = r5 & r7
            if (r5 != r7) goto L6e
            goto L20
        L6e:
            r7 = r1[r5]
            boolean r7 = r10.equals(r7)
            if (r7 == 0) goto L7b
            r10 = r5 ^ 1
            r10 = r1[r10]
            goto L9c
        L7b:
            int r0 = r0 + 1
            goto L64
        L7e:
            int[] r0 = (int[]) r0
            int r2 = r0.length
            int r2 = r2 - r4
            int r6 = r10.hashCode()
            int r6 = defpackage.jk2.p(r6)
        L8a:
            r6 = r6 & r2
            r7 = r0[r6]
            if (r7 != r5) goto L90
            goto L20
        L90:
            r8 = r1[r7]
            boolean r8 = r10.equals(r8)
            if (r8 == 0) goto La0
            r10 = r7 ^ 1
            r10 = r1[r10]
        L9c:
            if (r10 != 0) goto L9f
            return r3
        L9f:
            return r10
        La0:
            int r6 = r6 + 1
            goto L8a
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au2.get(java.lang.Object):java.lang.Object");
    }

    @Override // com.google.common.collect.h
    public final void h() {
    }

    @Override // java.util.Map
    public final int size() {
        return this.f;
    }
}
