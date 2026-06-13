package com.google.android.gms.internal.places;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes2.dex */
public enum zzbm {
    VOID(Void.class, null),
    INT(Integer.class, 0),
    LONG(Long.class, 0L),
    FLOAT(Float.class, Float.valueOf(0.0f)),
    DOUBLE(Double.class, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)),
    BOOLEAN(Boolean.class, Boolean.FALSE),
    STRING(String.class, ""),
    BYTE_STRING(zzw.class, zzw.zzeg),
    ENUM(Integer.class, null),
    MESSAGE(Object.class, null);

    public final Class<?> a;
    public final Object b;

    zzbm(Class cls, Object obj) {
        this.a = cls;
        this.b = obj;
    }

    public final Class<?> zzbw() {
        return this.a;
    }
}
