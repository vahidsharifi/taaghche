package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class B7 implements InterfaceC0425ha {

    @NonNull
    private C7 a = new C7();

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Object a(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Rf[] b(@NonNull List<C0521l7> list) {
        Rf[] rfArr = new Rf[list.size()];
        Iterator<C0521l7> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            rfArr[i] = this.a.b(it.next());
            i++;
        }
        return rfArr;
    }
}
