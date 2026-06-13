package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.C0580ng;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0633pj {
    private static final Map<String, Integer> a = Collections.unmodifiableMap(new a());

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pj$a */
    public class a extends HashMap<String, Integer> {
        public a() {
            put("BACKGROUND", 0);
            put("FOREGROUND", 2);
            put("VISIBLE", 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(@androidx.annotation.NonNull com.yandex.metrica.impl.ob.C0862yj r17, @androidx.annotation.NonNull org.json.JSONObject r18) {
        /*
            Method dump skipped, instruction units count: 884
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0633pj.a(com.yandex.metrica.impl.ob.yj, org.json.JSONObject):void");
    }

    @NonNull
    private static C0580ng.k.a.C0126a a(@Nullable JSONObject jSONObject, boolean z) {
        C0580ng.k.a.C0126a c0126a = new C0580ng.k.a.C0126a();
        Boolean boolA = Bm.a(jSONObject, "last_known_enabled", (Boolean) null);
        Boolean boolValueOf = Boolean.valueOf(c0126a.b);
        if (boolA == null) {
            boolA = boolValueOf;
        }
        c0126a.b = boolA.booleanValue();
        Boolean boolA2 = Bm.a(jSONObject, "scanning_enabled", (Boolean) null);
        Boolean boolValueOf2 = Boolean.valueOf(z);
        if (boolA2 == null) {
            boolA2 = boolValueOf2;
        }
        boolean zBooleanValue = boolA2.booleanValue();
        c0126a.c = zBooleanValue;
        if (jSONObject != null && zBooleanValue) {
            C0580ng.k.a.C0126a.C0127a c0127a = new C0580ng.k.a.C0126a.C0127a();
            Long lA = Bm.a(jSONObject, "duration_seconds", (Long) null);
            Long lValueOf = Long.valueOf(c0127a.b);
            if (lA == null) {
                lA = lValueOf;
            }
            c0127a.b = lA.longValue();
            Long lA2 = Bm.a(jSONObject, "interval_seconds", (Long) null);
            Long lValueOf2 = Long.valueOf(c0127a.c);
            if (lA2 == null) {
                lA2 = lValueOf2;
            }
            c0127a.c = lA2.longValue();
            c0126a.d = c0127a;
        }
        return c0126a;
    }
}
