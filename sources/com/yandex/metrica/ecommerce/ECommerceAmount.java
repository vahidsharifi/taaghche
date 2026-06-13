package com.yandex.metrica.ecommerce;

import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.yandex.metrica.impl.ob.U2;
import defpackage.p12;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes2.dex */
public class ECommerceAmount {

    @NonNull
    public final BigDecimal a;

    @NonNull
    public final String b;

    public ECommerceAmount(long j, @NonNull String str) {
        this(U2.a(j), str);
    }

    @NonNull
    public BigDecimal getAmount() {
        return this.a;
    }

    @NonNull
    public String getUnit() {
        return this.b;
    }

    @NonNull
    public String toString() {
        StringBuilder sbA = p12.a("ECommerceAmount{amount=");
        sbA.append(this.a);
        sbA.append(", unit='");
        sbA.append(this.b);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }

    public ECommerceAmount(double d, @NonNull String str) {
        this(new BigDecimal(U2.a(d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)), str);
    }

    public ECommerceAmount(@NonNull BigDecimal bigDecimal, @NonNull String str) {
        this.a = bigDecimal;
        this.b = str;
    }
}
