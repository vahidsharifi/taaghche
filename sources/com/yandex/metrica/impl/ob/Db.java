package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceCartItem;
import defpackage.p12;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes2.dex */
public class Db {

    @NonNull
    public final Hb a;

    @NonNull
    public final BigDecimal b;

    @NonNull
    public final Gb c;

    @Nullable
    public final Jb d;

    public Db(@NonNull ECommerceCartItem eCommerceCartItem) {
        this(new Hb(eCommerceCartItem.getProduct()), eCommerceCartItem.getQuantity(), new Gb(eCommerceCartItem.getRevenue()), eCommerceCartItem.getReferrer() == null ? null : new Jb(eCommerceCartItem.getReferrer()));
    }

    @NonNull
    public String toString() {
        StringBuilder sbA = p12.a("CartItemWrapper{product=");
        sbA.append(this.a);
        sbA.append(", quantity=");
        sbA.append(this.b);
        sbA.append(", revenue=");
        sbA.append(this.c);
        sbA.append(", referrer=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }

    @VisibleForTesting
    public Db(@NonNull Hb hb, @NonNull BigDecimal bigDecimal, @NonNull Gb gb, @Nullable Jb jb) {
        this.a = hb;
        this.b = bigDecimal;
        this.c = gb;
        this.d = jb;
    }
}
