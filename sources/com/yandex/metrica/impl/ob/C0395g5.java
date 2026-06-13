package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0242a5;
import com.yandex.metrica.impl.ob.C0369f4;
import com.yandex.metrica.impl.ob.InterfaceC0569n5;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0395g5<T extends InterfaceC0569n5, C extends C0369f4> extends C0242a5<T, C> {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g5$a */
    public class a implements C0242a5.a<T> {
        public a(C0395g5 c0395g5) {
        }

        @Override // com.yandex.metrica.impl.ob.C0242a5.a
        public boolean a(Object obj, C0489k0 c0489k0) {
            return ((InterfaceC0569n5) obj).a(c0489k0);
        }
    }

    public C0395g5(AbstractC0370f5<T> abstractC0370f5, C c) {
        super(abstractC0370f5, c);
    }

    public boolean a(C0489k0 c0489k0) {
        return a(c0489k0, new a(this));
    }
}
