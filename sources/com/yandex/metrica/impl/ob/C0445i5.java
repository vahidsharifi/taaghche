package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.AbstractC0420h5;
import com.yandex.metrica.impl.ob.C0242a5;
import com.yandex.metrica.impl.ob.Z3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0445i5<T extends AbstractC0420h5, C extends Z3> extends C0242a5<T, C> {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i5$a */
    public class a implements C0242a5.a<T> {
        public final /* synthetic */ H4 a;

        public a(C0445i5 c0445i5, H4 h4) {
            this.a = h4;
        }

        @Override // com.yandex.metrica.impl.ob.C0242a5.a
        public boolean a(Object obj, C0489k0 c0489k0) {
            return ((AbstractC0420h5) obj).a(c0489k0, this.a);
        }
    }

    public C0445i5(@NonNull AbstractC0370f5<T> abstractC0370f5, @NonNull C c) {
        super(abstractC0370f5, c);
    }

    public boolean a(@NonNull C0489k0 c0489k0, @NonNull H4 h4) {
        return a(c0489k0, new a(this, h4));
    }
}
