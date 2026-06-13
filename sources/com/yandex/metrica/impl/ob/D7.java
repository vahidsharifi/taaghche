package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class D7 implements InterfaceC0425ha<C0546m7, Sf> {

    @NonNull
    private final B7 a;

    public D7() {
        this(new B7());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0546m7 a(@NonNull Sf sf) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public D7(@NonNull B7 b7) {
        this.a = b7;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Sf b(@NonNull C0546m7 c0546m7) {
        Sf sf = new Sf();
        Integer num = c0546m7.e;
        sf.f = num == null ? -1 : num.intValue();
        sf.e = c0546m7.d;
        sf.c = c0546m7.b;
        sf.b = c0546m7.a;
        sf.d = c0546m7.c;
        B7 b7 = this.a;
        List<StackTraceElement> list = c0546m7.f;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C0521l7((StackTraceElement) it.next()));
        }
        sf.g = b7.b((List<C0521l7>) arrayList);
        return sf;
    }
}
