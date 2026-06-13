package com.yandex.metrica.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.p12;
import defpackage.s31;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ECommerceOrder {

    @NonNull
    public final String a;

    @NonNull
    public final List<ECommerceCartItem> b;

    @Nullable
    public Map<String, String> c;

    public ECommerceOrder(@NonNull String str, @NonNull List<ECommerceCartItem> list) {
        this.a = str;
        this.b = list;
    }

    @NonNull
    public List<ECommerceCartItem> getCartItems() {
        return this.b;
    }

    @NonNull
    public String getIdentifier() {
        return this.a;
    }

    @Nullable
    public Map<String, String> getPayload() {
        return this.c;
    }

    public ECommerceOrder setPayload(@Nullable Map<String, String> map) {
        this.c = map;
        return this;
    }

    public String toString() {
        StringBuilder sbA = p12.a("ECommerceOrder{identifier='");
        s31.b(sbA, this.a, '\'', ", cartItems=");
        sbA.append(this.b);
        sbA.append(", payload=");
        sbA.append(this.c);
        sbA.append('}');
        return sbA.toString();
    }
}
