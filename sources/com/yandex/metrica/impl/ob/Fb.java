package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceCartItem;
import com.yandex.metrica.ecommerce.ECommerceOrder;
import defpackage.p12;
import defpackage.s31;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class Fb {

    @NonNull
    public final String a;

    @NonNull
    public final String b;

    @NonNull
    public final List<Db> c;

    @Nullable
    public final Map<String, String> d;

    public Fb(@NonNull ECommerceOrder eCommerceOrder) {
        this(UUID.randomUUID().toString(), eCommerceOrder.getIdentifier(), a(eCommerceOrder.getCartItems()), U2.c(eCommerceOrder.getPayload()));
    }

    @NonNull
    private static List<Db> a(@NonNull List<ECommerceCartItem> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<ECommerceCartItem> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new Db(it.next()));
        }
        return arrayList;
    }

    @NonNull
    public String toString() {
        StringBuilder sbA = p12.a("OrderWrapper{uuid='");
        s31.b(sbA, this.a, '\'', ", identifier='");
        s31.b(sbA, this.b, '\'', ", cartItems=");
        sbA.append(this.c);
        sbA.append(", payload=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }

    @VisibleForTesting
    public Fb(@NonNull String str, @NonNull String str2, @NonNull List<Db> list, @Nullable Map<String, String> map) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = map;
    }
}
