package com.google.android.gms.internal.auth;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeg {
    public static volatile zzeg b;
    public static final zzeg c = new zzeg(true);
    public final Map a;

    public zzeg() {
        new HashMap();
    }

    public static zzeg zza() {
        zzeg zzegVar = b;
        if (zzegVar == null) {
            synchronized (zzeg.class) {
                zzegVar = b;
                if (zzegVar == null) {
                    zzegVar = c;
                    b = zzegVar;
                }
            }
        }
        return zzegVar;
    }

    public zzeg(boolean z) {
        this.a = Collections.emptyMap();
    }
}
