package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import defpackage.p12;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Lb extends ECommerceEvent {

    @NonNull
    public final Hb b;

    @NonNull
    public final Kb c;

    @NonNull
    private final InterfaceC0600ob<Lb> d;

    @VisibleForTesting
    public Lb(@NonNull Hb hb, @NonNull Kb kb, @NonNull InterfaceC0600ob<Lb> interfaceC0600ob) {
        this.b = hb;
        this.c = kb;
        this.d = interfaceC0600ob;
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent
    @NonNull
    public String getPublicDescription() {
        return "shown product card info";
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent, com.yandex.metrica.impl.ob.Ib
    public List<C0799wb<Uf, In>> toProto() {
        return this.d.b(this);
    }

    public String toString() {
        StringBuilder sbA = p12.a("ShownProductCardInfoEvent{product=");
        sbA.append(this.b);
        sbA.append(", screen=");
        sbA.append(this.c);
        sbA.append(", converter=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }
}
