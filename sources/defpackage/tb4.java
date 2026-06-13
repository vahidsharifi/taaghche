package defpackage;

import com.google.android.gms.internal.clearcut.zzcx;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class tb4 extends eb4 {
    public static final Class<?> c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    @Override // defpackage.eb4
    public final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) sg4.x(obj, j);
        if (list instanceof zzcx) {
            objUnmodifiableList = ((zzcx) list).zzbu();
        } else if (c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        sg4.i(obj, j, objUnmodifiableList);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    @Override // defpackage.eb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <E> void b(java.lang.Object r5, java.lang.Object r6, long r7) {
        /*
            r4 = this;
            java.lang.Object r6 = defpackage.sg4.x(r6, r7)
            java.util.List r6 = (java.util.List) r6
            int r0 = r6.size()
            java.lang.Object r1 = defpackage.sg4.x(r5, r7)
            java.util.List r1 = (java.util.List) r1
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L26
            boolean r1 = r1 instanceof com.google.android.gms.internal.clearcut.zzcx
            if (r1 == 0) goto L20
            com.google.android.gms.internal.clearcut.zzcw r1 = new com.google.android.gms.internal.clearcut.zzcw
            r1.<init>(r0)
            goto L55
        L20:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            goto L55
        L26:
            java.lang.Class<?> r2 = defpackage.tb4.c
            java.lang.Class r3 = r1.getClass()
            boolean r2 = r2.isAssignableFrom(r3)
            if (r2 == 0) goto L41
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r1.size()
            int r3 = r3 + r0
            r2.<init>(r3)
            r2.addAll(r1)
        L3f:
            r1 = r2
            goto L55
        L41:
            boolean r2 = r1 instanceof com.google.android.gms.internal.clearcut.zzfa
            if (r2 == 0) goto L58
            com.google.android.gms.internal.clearcut.zzcw r2 = new com.google.android.gms.internal.clearcut.zzcw
            int r3 = r1.size()
            int r3 = r3 + r0
            r2.<init>(r3)
            com.google.android.gms.internal.clearcut.zzfa r1 = (com.google.android.gms.internal.clearcut.zzfa) r1
            r2.addAll(r1)
            goto L3f
        L55:
            defpackage.sg4.i(r5, r7, r1)
        L58:
            int r0 = r1.size()
            int r2 = r6.size()
            if (r0 <= 0) goto L67
            if (r2 <= 0) goto L67
            r1.addAll(r6)
        L67:
            if (r0 <= 0) goto L6a
            r6 = r1
        L6a:
            defpackage.sg4.i(r5, r7, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tb4.b(java.lang.Object, java.lang.Object, long):void");
    }
}
