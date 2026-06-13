package com.yandex.metrica.impl.ob;

import defpackage.bg3;
import defpackage.by3;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0871z3 {
    public static final by3 a() {
        Field field;
        by3 by3Var = by3.LIBRARY_V4;
        by3 by3Var2 = by3.LIBRARY_V3;
        String str = null;
        try {
            Class clsB = B2.b("com.android.billingclient.BuildConfig");
            str = (String) ((clsB == null || (field = clsB.getField("VERSION_NAME")) == null) ? null : field.get(null));
        } catch (Throwable unused) {
        }
        if (str == null) {
            return by3.NONE;
        }
        if (str.startsWith("2.") || str.startsWith("3.")) {
            return by3Var2;
        }
        bg3.x(str, "4.");
        return by3Var;
    }
}
