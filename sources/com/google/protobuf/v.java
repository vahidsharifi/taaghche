package com.google.protobuf;

import com.google.protobuf.r;
import defpackage.jq1;
import defpackage.sq3;
import defpackage.tk2;
import defpackage.zq3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class v {
    public static final a a = new a();
    public static final b b = new b();

    public static final class a extends v {
        public static final Class<?> c = Collections.unmodifiableList(Collections.emptyList()).getClass();

        public static <L> List<L> d(Object obj, long j, int i) {
            Object obj2;
            List<L> list = (List) zq3.p(obj, j);
            if (list.isEmpty()) {
                List<L> uVar = list instanceof jq1 ? new u(i) : ((list instanceof tk2) && (list instanceof r.j)) ? ((r.j) list).I(i) : new ArrayList<>(i);
                zq3.z(obj, j, uVar);
                return uVar;
            }
            if (c.isAssignableFrom(list.getClass())) {
                ArrayList arrayList = new ArrayList(list.size() + i);
                arrayList.addAll(list);
                zq3.z(obj, j, arrayList);
                obj2 = arrayList;
            } else {
                if (!(list instanceof sq3)) {
                    if (!(list instanceof tk2) || !(list instanceof r.j)) {
                        return list;
                    }
                    r.j jVar = (r.j) list;
                    if (jVar.G0()) {
                        return list;
                    }
                    r.j jVarI = jVar.I(list.size() + i);
                    zq3.z(obj, j, jVarI);
                    return jVarI;
                }
                u uVar2 = new u(list.size() + i);
                uVar2.addAll((sq3) list);
                zq3.z(obj, j, uVar2);
                obj2 = uVar2;
            }
            return (List<L>) obj2;
        }

        @Override // com.google.protobuf.v
        public final void a(Object obj, long j) {
            Object objUnmodifiableList;
            List list = (List) zq3.p(obj, j);
            if (list instanceof jq1) {
                objUnmodifiableList = ((jq1) list).q0();
            } else {
                if (c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof tk2) && (list instanceof r.j)) {
                    r.j jVar = (r.j) list;
                    if (jVar.G0()) {
                        jVar.x();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            zq3.z(obj, j, objUnmodifiableList);
        }

        @Override // com.google.protobuf.v
        public final <E> void b(Object obj, Object obj2, long j) {
            List list = (List) zq3.p(obj2, j);
            List listD = d(obj, j, list.size());
            int size = listD.size();
            int size2 = list.size();
            if (size > 0 && size2 > 0) {
                listD.addAll(list);
            }
            if (size > 0) {
                list = listD;
            }
            zq3.z(obj, j, list);
        }

        @Override // com.google.protobuf.v
        public final <L> List<L> c(Object obj, long j) {
            return d(obj, j, 10);
        }
    }

    public static final class b extends v {
        public static <E> r.j<E> d(Object obj, long j) {
            return (r.j) zq3.p(obj, j);
        }

        @Override // com.google.protobuf.v
        public final void a(Object obj, long j) {
            d(obj, j).x();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r6v1, types: [com.google.protobuf.r$j, java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v3 */
        @Override // com.google.protobuf.v
        public final <E> void b(Object obj, Object obj2, long j) {
            r.j jVarD = d(obj, j);
            ?? D = d(obj2, j);
            int size = jVarD.size();
            int size2 = D.size();
            ?? r0 = jVarD;
            r0 = jVarD;
            if (size > 0 && size2 > 0) {
                boolean zG0 = jVarD.G0();
                ?? I = jVarD;
                if (!zG0) {
                    I = jVarD.I(size2 + size);
                }
                I.addAll(D);
                r0 = I;
            }
            if (size > 0) {
                D = r0;
            }
            zq3.z(obj, j, D);
        }

        @Override // com.google.protobuf.v
        public final <L> List<L> c(Object obj, long j) {
            r.j jVarD = d(obj, j);
            if (jVarD.G0()) {
                return jVarD;
            }
            int size = jVarD.size();
            r.j jVarI = jVarD.I(size == 0 ? 10 : size * 2);
            zq3.z(obj, j, jVarI);
            return jVarI;
        }
    }

    public abstract void a(Object obj, long j);

    public abstract <L> void b(Object obj, Object obj2, long j);

    public abstract <L> List<L> c(Object obj, long j);
}
