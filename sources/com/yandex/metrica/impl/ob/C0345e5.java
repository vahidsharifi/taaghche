package com.yandex.metrica.impl.ob;

import java.util.LinkedList;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0345e5 extends AbstractC0370f5<AbstractC0693s5> {
    private final C5 a;
    private final C0346e6 b;
    private final C0843y5 c;

    public C0345e5(C0369f4 c0369f4) {
        this.a = new C5(c0369f4);
        this.b = new C0346e6(c0369f4);
        this.c = new C0843y5(c0369f4);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0370f5
    public C0294c5 a(int i) {
        LinkedList linkedList = new LinkedList();
        int iOrdinal = EnumC0490k1.a(i).ordinal();
        if (iOrdinal == 1) {
            linkedList.add(this.a);
        } else if (iOrdinal == 3) {
            linkedList.add(this.c);
        } else if (iOrdinal == 40) {
            linkedList.add(this.b);
            linkedList.add(this.a);
        }
        return new C0294c5(linkedList);
    }
}
