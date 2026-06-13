package com.yandex.metrica.impl.ob;

import com.yandex.metrica.IParamsCallback;
import defpackage.qp3;
import defpackage.ug1;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class Ri {
    private static final Set<String> a;
    private static Rm b;
    private static C0756ui c;

    static {
        String[] strArr = {IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS, "appmetrica_device_id_hash", "yandex_mobile_metrica_device_id", "yandex_mobile_metrica_get_ad_url", "yandex_mobile_metrica_report_ad_url", "yandex_mobile_metrica_uuid"};
        LinkedHashSet linkedHashSet = new LinkedHashSet(ug1.b(6));
        for (int i = 0; i < 6; i++) {
            linkedHashSet.add(strArr[i]);
        }
        a = linkedHashSet;
        b = new Qm();
        c = new C0756ui();
    }

    public static final boolean a(long j) {
        return b.b() > j;
    }

    public static final boolean b(Ti ti) {
        if (!ti.D()) {
            if (!(b.b() > ti.C() + ((long) ti.O().a()))) {
                return false;
            }
        }
        return true;
    }

    public static final boolean a(Ti ti) {
        return a(ti.V()) && a(ti.i()) && a(ti.k());
    }

    public static final boolean a(String str) {
        return !(str == null || str.length() == 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean a(com.yandex.metrica.impl.ob.Ti r4, java.util.Collection<java.lang.String> r5, java.util.Map<java.lang.String, java.lang.String> r6, defpackage.w31<com.yandex.metrica.impl.ob.Q> r7) {
        /*
            r0 = 0
            r1 = 1
            if (r5 == 0) goto Ld
            boolean r2 = r5.isEmpty()
            if (r2 == 0) goto Lb
            goto Ld
        Lb:
            r2 = 0
            goto Le
        Ld:
            r2 = 1
        Le:
            if (r2 == 0) goto L11
            return r1
        L11:
            boolean r2 = r5 instanceof java.util.Collection
            if (r2 == 0) goto L1d
            boolean r2 = r5.isEmpty()
            if (r2 == 0) goto L1d
            goto La7
        L1d:
            java.util.Iterator r5 = r5.iterator()
        L21:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto La7
            java.lang.Object r2 = r5.next()
            java.lang.String r2 = (java.lang.String) r2
            int r3 = r2.hashCode()
            switch(r3) {
                case -220514361: goto L8e;
                case 299713912: goto L7d;
                case 530390881: goto L6c;
                case 538565458: goto L57;
                case 1541938616: goto L46;
                case 1630523545: goto L35;
                default: goto L34;
            }
        L34:
            goto L9f
        L35:
            java.lang.String r3 = "yandex_mobile_metrica_get_ad_url"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L9f
            java.lang.String r2 = r4.q()
            boolean r2 = a(r2)
            goto La4
        L46:
            java.lang.String r3 = "yandex_mobile_metrica_uuid"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L9f
            java.lang.String r2 = r4.V()
            boolean r2 = a(r2)
            goto La4
        L57:
            java.lang.String r3 = "yandex_mobile_metrica_clids"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L9f
            com.yandex.metrica.impl.ob.ui r2 = com.yandex.metrica.impl.ob.Ri.c
            java.lang.Object r3 = r7.invoke()
            com.yandex.metrica.impl.ob.Q r3 = (com.yandex.metrica.impl.ob.Q) r3
            boolean r2 = r2.a(r6, r4, r3)
            goto La4
        L6c:
            java.lang.String r3 = "yandex_mobile_metrica_report_ad_url"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L9f
            java.lang.String r2 = r4.G()
            boolean r2 = a(r2)
            goto La4
        L7d:
            java.lang.String r3 = "appmetrica_device_id_hash"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L9f
            java.lang.String r2 = r4.k()
            boolean r2 = a(r2)
            goto La4
        L8e:
            java.lang.String r3 = "yandex_mobile_metrica_device_id"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L9f
            java.lang.String r2 = r4.i()
            boolean r2 = a(r2)
            goto La4
        L9f:
            boolean r2 = b(r4)
            r2 = r2 ^ r1
        La4:
            if (r2 != 0) goto L21
            goto La8
        La7:
            r0 = 1
        La8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.Ri.a(com.yandex.metrica.impl.ob.Ti, java.util.Collection, java.util.Map, w31):boolean");
    }

    public static final Collection<String> a(Collection<String> collection) {
        Set<String> set = a;
        defpackage.kb.f(collection, "<this>");
        defpackage.kb.f(set, "other");
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        qp3.a(linkedHashSet).retainAll(set);
        return linkedHashSet;
    }
}
