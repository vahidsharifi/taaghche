package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import defpackage.p12;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Cb extends ECommerceEvent {
    public final int b;

    @NonNull
    public final Db c;

    @NonNull
    private final InterfaceC0600ob<Cb> d;

    @VisibleForTesting
    public Cb(int i, @NonNull Db db, @NonNull InterfaceC0600ob<Cb> interfaceC0600ob) {
        this.b = i;
        this.c = db;
        this.d = interfaceC0600ob;
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent
    @NonNull
    public String getPublicDescription() {
        int i = this.b;
        return i != 4 ? i != 5 ? "unknown cart action info" : "remove cart item info" : "add cart item info";
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent, com.yandex.metrica.impl.ob.Ib
    public List<C0799wb<Uf, In>> toProto() {
        return this.d.b(this);
    }

    @NonNull
    public String toString() {
        StringBuilder sbA = p12.a("CartActionInfoEvent{eventType=");
        sbA.append(this.b);
        sbA.append(", cartItem=");
        sbA.append(this.c);
        sbA.append(", converter=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }
}
