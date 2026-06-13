package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Pf;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0745u7 implements InterfaceC0425ha<C0422h7, Pf> {

    @NonNull
    private final A7 a;

    public C0745u7() {
        this(new A7());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0422h7 a(@NonNull Pf pf) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public C0745u7(@NonNull A7 a7) {
        this.a = a7;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Pf b(@NonNull C0422h7 c0422h7) {
        Pf pfB = this.a.b(c0422h7.a);
        pfB.h = 1;
        Pf.a aVar = new Pf.a();
        pfB.i = aVar;
        aVar.b = c0422h7.b;
        return pfB;
    }
}
