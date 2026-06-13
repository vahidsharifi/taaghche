package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.zzcg;
import defpackage.r84;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbt {
    public static final zzbt b;
    public final Map<Object, zzcg.zzf<?, ?>> a;

    static {
        try {
            Class.forName("com.google.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
        }
        b = new zzbt(true);
    }

    public zzbt() {
        new HashMap();
    }

    public zzbt(boolean z) {
        this.a = Collections.emptyMap();
    }

    public static zzbt zzan() {
        Class<?> cls = r84.a;
        if (cls != null) {
            try {
                return (zzbt) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
            } catch (Exception unused) {
            }
        }
        return b;
    }
}
