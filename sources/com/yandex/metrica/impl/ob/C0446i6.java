package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0446i6 implements InterfaceC0425ha<C0421h6, C0431hg> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0431hg b(@NonNull C0421h6 c0421h6) {
        C0431hg c0431hg = new C0431hg();
        c0431hg.e = new int[c0421h6.b().size()];
        Iterator<Integer> it = c0421h6.b().iterator();
        int i = 0;
        while (it.hasNext()) {
            c0431hg.e[i] = it.next().intValue();
            i++;
        }
        c0431hg.d = c0421h6.c();
        c0431hg.c = c0421h6.d();
        c0431hg.b = c0421h6.e();
        return c0431hg;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0421h6 a(@NonNull C0431hg c0431hg) {
        return new C0421h6(c0431hg.b, c0431hg.c, c0431hg.d, U2.a(c0431hg.e));
    }
}
