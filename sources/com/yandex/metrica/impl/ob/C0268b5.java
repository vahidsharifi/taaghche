package com.yandex.metrica.impl.ob;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0268b5 extends AbstractC0370f5<AbstractC0420h5> {
    private final O5 a;

    public C0268b5(Z3 z3) {
        this.a = new O5(z3);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0370f5
    public C0294c5 a(int i) {
        ArrayList arrayList = new ArrayList();
        int iOrdinal = EnumC0490k1.a(i).ordinal();
        if (iOrdinal == 16) {
            arrayList.add(this.a.a());
        } else if (iOrdinal == 24) {
            arrayList.add(this.a.b());
        } else if (iOrdinal == 46) {
            arrayList.add(this.a.c());
        }
        return new C0294c5(arrayList);
    }
}
