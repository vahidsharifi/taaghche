package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import defpackage.ui1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzag {
    public static final zzag zza = new zzag(null, null);
    public final Boolean a;
    public final Boolean b;

    public zzag(Boolean bool, Boolean bool2) {
        this.a = bool;
        this.b = bool2;
    }

    public static Boolean a(Boolean bool, Boolean bool2) {
        if (bool == null) {
            return bool2;
        }
        if (bool2 == null) {
            return bool;
        }
        boolean z = false;
        if (bool.booleanValue() && bool2.booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static final int b(Boolean bool) {
        if (bool == null) {
            return 0;
        }
        return bool.booleanValue() ? 1 : 2;
    }

    public static Boolean c(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("granted")) {
            return Boolean.TRUE;
        }
        if (str.equals("denied")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static zzag zza(Bundle bundle) {
        return bundle == null ? zza : new zzag(c(bundle.getString("ad_storage")), c(bundle.getString("analytics_storage")));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.measurement.internal.zzag zzb(java.lang.String r7) {
        /*
            r0 = 0
            if (r7 == 0) goto L38
            int r1 = r7.length()
            r2 = 49
            r3 = 48
            r4 = 3
            if (r1 < r4) goto L1e
            r1 = 2
            char r1 = r7.charAt(r1)
            if (r1 == r3) goto L1b
            if (r1 == r2) goto L18
            goto L1e
        L18:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            goto L1f
        L1b:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L1f
        L1e:
            r1 = r0
        L1f:
            int r5 = r7.length()
            r6 = 4
            if (r5 < r6) goto L35
            char r7 = r7.charAt(r4)
            if (r7 == r3) goto L32
            if (r7 == r2) goto L2f
            goto L35
        L2f:
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            goto L34
        L32:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
        L34:
            r0 = r7
        L35:
            r7 = r0
            r0 = r1
            goto L39
        L38:
            r7 = r0
        L39:
            com.google.android.gms.measurement.internal.zzag r1 = new com.google.android.gms.measurement.internal.zzag
            r1.<init>(r0, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzag.zzb(java.lang.String):com.google.android.gms.measurement.internal.zzag");
    }

    public static String zzh(Bundle bundle) {
        String string = bundle.getString("ad_storage");
        if (string != null && c(string) == null) {
            return string;
        }
        String string2 = bundle.getString("analytics_storage");
        if (string2 == null || c(string2) != null) {
            return null;
        }
        return string2;
    }

    public static boolean zzl(int i, int i2) {
        return i <= i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzag)) {
            return false;
        }
        zzag zzagVar = (zzag) obj;
        return b(this.a) == b(zzagVar.a) && b(this.b) == b(zzagVar.b);
    }

    public final int hashCode() {
        return b(this.b) + ((b(this.a) + 527) * 31);
    }

    public final String toString() {
        StringBuilder sbB = ui1.b("ConsentSettings: ", "adStorage=");
        Boolean bool = this.a;
        if (bool == null) {
            sbB.append("uninitialized");
        } else {
            sbB.append(true != bool.booleanValue() ? "denied" : "granted");
        }
        sbB.append(", analyticsStorage=");
        Boolean bool2 = this.b;
        if (bool2 == null) {
            sbB.append("uninitialized");
        } else {
            sbB.append(true == bool2.booleanValue() ? "granted" : "denied");
        }
        return sbB.toString();
    }

    public final zzag zzc(zzag zzagVar) {
        return new zzag(a(this.a, zzagVar.a), a(this.b, zzagVar.b));
    }

    public final zzag zzd(zzag zzagVar) {
        Boolean bool = this.a;
        if (bool == null) {
            bool = zzagVar.a;
        }
        Boolean bool2 = this.b;
        if (bool2 == null) {
            bool2 = zzagVar.b;
        }
        return new zzag(bool, bool2);
    }

    public final Boolean zze() {
        return this.a;
    }

    public final Boolean zzf() {
        return this.b;
    }

    public final String zzi() {
        StringBuilder sb = new StringBuilder("G1");
        Boolean bool = this.a;
        char c = '1';
        sb.append(bool == null ? '-' : bool.booleanValue() ? '1' : '0');
        Boolean bool2 = this.b;
        if (bool2 == null) {
            c = '-';
        } else if (!bool2.booleanValue()) {
            c = '0';
        }
        sb.append(c);
        return sb.toString();
    }

    public final boolean zzj() {
        Boolean bool = this.a;
        return bool == null || bool.booleanValue();
    }

    public final boolean zzk() {
        Boolean bool = this.b;
        return bool == null || bool.booleanValue();
    }

    public final boolean zzm(zzag zzagVar) {
        Boolean bool = this.a;
        Boolean bool2 = Boolean.FALSE;
        if (bool != bool2 || zzagVar.a == bool2) {
            return this.b == bool2 && zzagVar.b != bool2;
        }
        return true;
    }
}
