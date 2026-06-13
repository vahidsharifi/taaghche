package com.yandex.metrica.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.p12;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ECommercePrice {

    @NonNull
    public final ECommerceAmount a;

    @Nullable
    public List<ECommerceAmount> b;

    public ECommercePrice(@NonNull ECommerceAmount eCommerceAmount) {
        this.a = eCommerceAmount;
    }

    @NonNull
    public ECommerceAmount getFiat() {
        return this.a;
    }

    @Nullable
    public List<ECommerceAmount> getInternalComponents() {
        return this.b;
    }

    public ECommercePrice setInternalComponents(@Nullable List<ECommerceAmount> list) {
        this.b = list;
        return this;
    }

    public String toString() {
        StringBuilder sbA = p12.a("ECommercePrice{fiat=");
        sbA.append(this.a);
        sbA.append(", internalComponents=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }
}
