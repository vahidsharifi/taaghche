package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import defpackage.p12;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Mb extends ECommerceEvent {

    @NonNull
    public final Hb b;

    @Nullable
    public final Jb c;

    @NonNull
    private final InterfaceC0600ob<Mb> d;

    @VisibleForTesting
    public Mb(@NonNull Hb hb, @Nullable Jb jb, @NonNull InterfaceC0600ob<Mb> interfaceC0600ob) {
        this.b = hb;
        this.c = jb;
        this.d = interfaceC0600ob;
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent
    @NonNull
    public String getPublicDescription() {
        return "shown product details info";
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent, com.yandex.metrica.impl.ob.Ib
    public List<C0799wb<Uf, In>> toProto() {
        return this.d.b(this);
    }

    public String toString() {
        StringBuilder sbA = p12.a("ShownProductDetailInfoEvent{product=");
        sbA.append(this.b);
        sbA.append(", referrer=");
        sbA.append(this.c);
        sbA.append(", converter=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }
}
