package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceProduct;
import defpackage.p12;
import defpackage.s31;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Hb {

    @NonNull
    public final String a;

    @Nullable
    public final String b;

    @Nullable
    public final List<String> c;

    @Nullable
    public final Map<String, String> d;

    @Nullable
    public final Gb e;

    @Nullable
    public final Gb f;

    @Nullable
    public final List<String> g;

    public Hb(@NonNull ECommerceProduct eCommerceProduct) {
        this(eCommerceProduct.getSku(), eCommerceProduct.getName(), U2.a((Collection) eCommerceProduct.getCategoriesPath()), U2.c(eCommerceProduct.getPayload()), eCommerceProduct.getActualPrice() == null ? null : new Gb(eCommerceProduct.getActualPrice()), eCommerceProduct.getOriginalPrice() == null ? null : new Gb(eCommerceProduct.getOriginalPrice()), U2.a((Collection) eCommerceProduct.getPromocodes()));
    }

    public String toString() {
        StringBuilder sbA = p12.a("ProductWrapper{sku='");
        s31.b(sbA, this.a, '\'', ", name='");
        s31.b(sbA, this.b, '\'', ", categoriesPath=");
        sbA.append(this.c);
        sbA.append(", payload=");
        sbA.append(this.d);
        sbA.append(", actualPrice=");
        sbA.append(this.e);
        sbA.append(", originalPrice=");
        sbA.append(this.f);
        sbA.append(", promocodes=");
        sbA.append(this.g);
        sbA.append('}');
        return sbA.toString();
    }

    @VisibleForTesting
    public Hb(@NonNull String str, @Nullable String str2, @Nullable List<String> list, @Nullable Map<String, String> map, @Nullable Gb gb, @Nullable Gb gb2, @Nullable List<String> list2) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = map;
        this.e = gb;
        this.f = gb2;
        this.g = list2;
    }
}
