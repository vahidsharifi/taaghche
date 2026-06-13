package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import defpackage.p12;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Eb extends ECommerceEvent {
    public final int b;

    @NonNull
    public final Fb c;

    @NonNull
    private final InterfaceC0600ob<Eb> d;

    @VisibleForTesting
    public Eb(int i, @NonNull Fb fb, @NonNull InterfaceC0600ob<Eb> interfaceC0600ob) {
        this.b = i;
        this.c = fb;
        this.d = interfaceC0600ob;
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent
    @NonNull
    public String getPublicDescription() {
        return "order info";
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent, com.yandex.metrica.impl.ob.Ib
    public List<C0799wb<Uf, In>> toProto() {
        return this.d.b(this);
    }

    public String toString() {
        StringBuilder sbA = p12.a("OrderInfoEvent{eventType=");
        sbA.append(this.b);
        sbA.append(", order=");
        sbA.append(this.c);
        sbA.append(", converter=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }
}
