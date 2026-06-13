package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import defpackage.p12;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Nb extends ECommerceEvent {

    @NonNull
    public final Kb b;

    @NonNull
    private final InterfaceC0600ob<Nb> c;

    @VisibleForTesting
    public Nb(@NonNull Kb kb, @NonNull InterfaceC0600ob<Nb> interfaceC0600ob) {
        this.b = kb;
        this.c = interfaceC0600ob;
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent
    @NonNull
    public String getPublicDescription() {
        return "shown screen info";
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent, com.yandex.metrica.impl.ob.Ib
    public List<C0799wb<Uf, In>> toProto() {
        return this.c.b(this);
    }

    public String toString() {
        StringBuilder sbA = p12.a("ShownScreenInfoEvent{screen=");
        sbA.append(this.b);
        sbA.append(", converter=");
        sbA.append(this.c);
        sbA.append('}');
        return sbA.toString();
    }
}
