package com.google.android.gms.analytics.ecommerce;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.analytics.zzd;
import com.google.android.gms.analytics.zzj;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public class Product {
    public Map<String, String> a = new HashMap();

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    public final void a(String str, String str2) {
        Preconditions.checkNotNull(str, "Name should be non-null");
        this.a.put(str, str2);
    }

    @NonNull
    public Product setBrand(@NonNull String str) {
        a(TtmlNode.TAG_BR, str);
        return this;
    }

    @NonNull
    public Product setCategory(@NonNull String str) {
        a("ca", str);
        return this;
    }

    @NonNull
    public Product setCouponCode(@NonNull String str) {
        a("cc", str);
        return this;
    }

    @NonNull
    public Product setCustomDimension(int i, @NonNull String str) {
        a(zzd.zzc(i), str);
        return this;
    }

    @NonNull
    public Product setCustomMetric(int i, int i2) {
        a(zzd.zzf(i), Integer.toString(i2));
        return this;
    }

    @NonNull
    public Product setId(@NonNull String str) {
        a("id", str);
        return this;
    }

    @NonNull
    public Product setName(@NonNull String str) {
        a("nm", str);
        return this;
    }

    @NonNull
    public Product setPosition(int i) {
        a("ps", Integer.toString(i));
        return this;
    }

    @NonNull
    public Product setPrice(double d) {
        a("pr", Double.toString(d));
        return this;
    }

    @NonNull
    public Product setQuantity(int i) {
        a("qt", Integer.toString(i));
        return this;
    }

    @NonNull
    public Product setVariant(@NonNull String str) {
        a("va", str);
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
