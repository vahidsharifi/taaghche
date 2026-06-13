package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceAmount;
import com.yandex.metrica.ecommerce.ECommercePrice;
import defpackage.p12;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Gb {

    @NonNull
    public final Bb a;

    @Nullable
    public final List<Bb> b;

    public Gb(@NonNull ECommercePrice eCommercePrice) {
        this(new Bb(eCommercePrice.getFiat()), a(eCommercePrice.getInternalComponents()));
    }

    @Nullable
    public static List<Bb> a(@Nullable List<ECommerceAmount> list) {
        if (list == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (ECommerceAmount eCommerceAmount : list) {
            linkedList.add(new Bb(eCommerceAmount.getAmount(), eCommerceAmount.getUnit()));
        }
        return linkedList;
    }

    public String toString() {
        StringBuilder sbA = p12.a("PriceWrapper{fiat=");
        sbA.append(this.a);
        sbA.append(", internalComponents=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }

    @VisibleForTesting
    public Gb(@NonNull Bb bb, @Nullable List<Bb> list) {
        this.a = bb;
        this.b = list;
    }
}
