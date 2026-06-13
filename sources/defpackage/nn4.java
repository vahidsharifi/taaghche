package defpackage;

import com.google.android.gms.internal.measurement.zzjp;
import com.google.android.gms.internal.measurement.zzkl;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class nn4<T extends zzjp<T>> {
    public static final /* synthetic */ int c = 0;
    public final jq4<T, Object> a;
    public boolean b;

    static {
        new nn4(true);
    }

    public nn4() {
        this.a = new up4(16);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(T r4, java.lang.Object r5) {
        /*
            com.google.android.gms.internal.measurement.zzmy r0 = r4.zzb()
            java.nio.charset.Charset r1 = com.google.android.gms.internal.measurement.zzkh.a
            r5.getClass()
            com.google.android.gms.internal.measurement.zzmy r1 = com.google.android.gms.internal.measurement.zzmy.zza
            com.google.android.gms.internal.measurement.zzmz r1 = com.google.android.gms.internal.measurement.zzmz.INT
            com.google.android.gms.internal.measurement.zzmz r0 = r0.zza()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L43;
                case 1: goto L40;
                case 2: goto L3d;
                case 3: goto L3a;
                case 4: goto L37;
                case 5: goto L34;
                case 6: goto L2b;
                case 7: goto L22;
                case 8: goto L19;
                default: goto L18;
            }
        L18:
            goto L48
        L19:
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.zzlg
            if (r0 != 0) goto L47
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.zzkl
            if (r0 == 0) goto L48
            goto L47
        L22:
            boolean r0 = r5 instanceof java.lang.Integer
            if (r0 != 0) goto L47
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.zzkb
            if (r0 == 0) goto L48
            goto L47
        L2b:
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.zziy
            if (r0 != 0) goto L47
            boolean r0 = r5 instanceof byte[]
            if (r0 == 0) goto L48
            goto L47
        L34:
            boolean r0 = r5 instanceof java.lang.String
            goto L45
        L37:
            boolean r0 = r5 instanceof java.lang.Boolean
            goto L45
        L3a:
            boolean r0 = r5 instanceof java.lang.Double
            goto L45
        L3d:
            boolean r0 = r5 instanceof java.lang.Float
            goto L45
        L40:
            boolean r0 = r5 instanceof java.lang.Long
            goto L45
        L43:
            boolean r0 = r5 instanceof java.lang.Integer
        L45:
            if (r0 == 0) goto L48
        L47:
            return
        L48:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1 = 3
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            int r3 = r4.zza()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1[r2] = r3
            r2 = 1
            com.google.android.gms.internal.measurement.zzmy r4 = r4.zzb()
            com.google.android.gms.internal.measurement.zzmz r4 = r4.zza()
            r1[r2] = r4
            r4 = 2
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getName()
            r1[r4] = r5
            java.lang.String r4 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r4 = java.lang.String.format(r4, r1)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nn4.b(com.google.android.gms.internal.measurement.zzjp, java.lang.Object):void");
    }

    public final void a(T t, Object obj) {
        if (!t.zzc()) {
            b(t, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                b(t, arrayList.get(i));
            }
            obj = arrayList;
        }
        boolean z = obj instanceof zzkl;
        this.a.put(t, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object clone() {
        nn4 nn4Var = new nn4();
        for (int i = 0; i < this.a.b(); i++) {
            Map.Entry<K, Object> entryD = this.a.d(i);
            nn4Var.a((zzjp) entryD.getKey(), entryD.getValue());
        }
        jq4<T, Object> jq4Var = this.a;
        for (Map.Entry entry : jq4Var.c.isEmpty() ? g61.g : jq4Var.c.entrySet()) {
            nn4Var.a((zzjp) entry.getKey(), entry.getValue());
        }
        return nn4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nn4) {
            return this.a.equals(((nn4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public nn4(boolean z) {
        up4 up4Var = new up4(0);
        this.a = up4Var;
        if (!this.b) {
            up4Var.a();
            this.b = true;
        }
        if (this.b) {
            return;
        }
        up4Var.a();
        this.b = true;
    }
}
