package com.google.android.gms.analytics.ecommerce;

import androidx.annotation.NonNull;
import com.google.android.gms.analytics.zzj;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public class ProductAction {

    @NonNull
    public static final String ACTION_ADD = "add";

    @NonNull
    public static final String ACTION_CHECKOUT = "checkout";

    @NonNull
    public static final String ACTION_CHECKOUT_OPTION = "checkout_option";

    @NonNull
    @Deprecated
    public static final String ACTION_CHECKOUT_OPTIONS = "checkout_options";

    @NonNull
    public static final String ACTION_CLICK = "click";

    @NonNull
    public static final String ACTION_DETAIL = "detail";

    @NonNull
    public static final String ACTION_PURCHASE = "purchase";

    @NonNull
    public static final String ACTION_REFUND = "refund";

    @NonNull
    public static final String ACTION_REMOVE = "remove";
    public Map<String, String> a = new HashMap();

    public ProductAction(@NonNull String str) {
        a("&pa", str);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    public final void a(String str, String str2) {
        Preconditions.checkNotNull(str, "Name should be non-null");
        this.a.put(str, str2);
    }

    @NonNull
    public ProductAction setCheckoutOptions(@NonNull String str) {
        a("&col", str);
        return this;
    }

    @NonNull
    public ProductAction setCheckoutStep(int i) {
        a("&cos", Integer.toString(i));
        return this;
    }

    @NonNull
    public ProductAction setProductActionList(@NonNull String str) {
        a("&pal", str);
        return this;
    }

    @NonNull
    public ProductAction setProductListSource(@NonNull String str) {
        a("&pls", str);
        return this;
    }

    @NonNull
    public ProductAction setTransactionAffiliation(@NonNull String str) {
        a("&ta", str);
        return this;
    }

    @NonNull
    public ProductAction setTransactionCouponCode(@NonNull String str) {
        a("&tcc", str);
        return this;
    }

    @NonNull
    public ProductAction setTransactionId(@NonNull String str) {
        a("&ti", str);
        return this;
    }

    @NonNull
    public ProductAction setTransactionRevenue(double d) {
        a("&tr", Double.toString(d));
        return this;
    }

    @NonNull
    public ProductAction setTransactionShipping(double d) {
        a("&ts", Double.toString(d));
        return this;
    }

    @NonNull
    public ProductAction setTransactionTax(double d) {
        a("&tt", Double.toString(d));
        return this;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    @NonNull
    public String toString() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.a.entrySet()) {
            if (((String) entry.getKey()).startsWith("&")) {
                map.put(((String) entry.getKey()).substring(1), (String) entry.getValue());
            } else {
                map.put((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return zzj.zzb(map);
    }

    @NonNull
    @VisibleForTesting
    public final Map<String, String> zza() {
        return new HashMap(this.a);
    }
}
