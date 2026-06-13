package com.google.android.gms.analytics.ecommerce;

import androidx.annotation.NonNull;
import com.google.android.gms.analytics.zzj;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public class Promotion {

    @NonNull
    public static final String ACTION_CLICK = "click";

    @NonNull
    public static final String ACTION_VIEW = "view";
    public Map<String, String> a = new HashMap();

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    public final void a(String str, String str2) {
        Preconditions.checkNotNull(str, "Name should be non-null");
        this.a.put(str, str2);
    }

    @NonNull
    public Promotion setCreative(@NonNull String str) {
        a("cr", str);
        return this;
    }

    @NonNull
    public Promotion setId(@NonNull String str) {
        a("id", str);
        return this;
    }

    @NonNull
    public Promotion setName(@NonNull String str) {
        a("nm", str);
        return this;
    }

    @NonNull
    public Promotion setPosition(@NonNull String str) {
        a("ps", str);
        return this;
    }

    @NonNull
    public String toString() {
        return zzj.zzb(this.a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    @NonNull
    public final Map<String, String> zza(@NonNull String str) {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.a.entrySet()) {
            String strValueOf = String.valueOf(str);
            String strValueOf2 = String.valueOf((String) entry.getKey());
            map.put(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf), (String) entry.getValue());
        }
        return map;
    }
}
