package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Pa;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0873z5 extends AbstractC0693s5 {
    private final C0553me b;

    @NonNull
    private final T9 c;

    @NonNull
    private final I d;

    @NonNull
    private final D e;

    @NonNull
    private final F f;

    public C0873z5(C0369f4 c0369f4, C0553me c0553me) {
        this(c0369f4, c0553me, Pa.b.a(C0329de.class).a(c0369f4.g()), new I(c0369f4.g()), new D(), new F(c0369f4.g()));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0569n5
    public boolean a(@NonNull C0489k0 c0489k0) {
        C0329de c0329de;
        C0369f4 c0369f4A = a();
        c0369f4A.e().toString();
        if (!c0369f4A.w().k() || !c0369f4A.z()) {
            return false;
        }
        C0329de c0329de2 = (C0329de) this.c.b();
        List<C0528le> list = c0329de2.a;
        H h = c0329de2.b;
        H hA = this.d.a();
        List<String> list2 = c0329de2.c;
        List<String> listA = this.f.a();
        List<C0528le> listA2 = this.b.a(a().g(), list);
        if (listA2 == null && U2.a(h, hA) && C0439i.a(list2, listA)) {
            c0329de = null;
        } else {
            if (listA2 != null) {
                list = listA2;
            }
            c0329de = new C0329de(list, hA, listA);
        }
        if (c0329de != null) {
            c0369f4A.r().e(C0489k0.a(c0489k0, c0329de.a, c0329de.b, this.e, c0329de.c));
            this.c.a(c0329de);
            return false;
        }
        if (!c0369f4A.D()) {
            return false;
        }
        c0369f4A.r().e(C0489k0.a(c0489k0, c0329de2.a, c0329de2.b, this.e, c0329de2.c));
        return false;
    }

    @VisibleForTesting
    public C0873z5(C0369f4 c0369f4, C0553me c0553me, @NonNull T9 t9, @NonNull I i, @NonNull D d, @NonNull F f) {
        super(c0369f4);
        this.b = c0553me;
        this.c = t9;
        this.d = i;
        this.e = d;
        this.f = f;
    }
}
