package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceAmount;
import defpackage.p12;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes2.dex */
public class Bb {

    @NonNull
    public final BigDecimal a;

    @NonNull
    public final String b;

    public Bb(@NonNull ECommerceAmount eCommerceAmount) {
        this(eCommerceAmount.getAmount(), eCommerceAmount.getUnit());
    }

    @NonNull
    public String toString() {
        StringBuilder sbA = p12.a("AmountWrapper{amount=");
        sbA.append(this.a);
        sbA.append(", unit='");
        sbA.append(this.b);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }

    @VisibleForTesting
    public Bb(@NonNull BigDecimal bigDecimal, @NonNull String str) {
        this.a = bigDecimal;
        this.b = str;
    }
}
