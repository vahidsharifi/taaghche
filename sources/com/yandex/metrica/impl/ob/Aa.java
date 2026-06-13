package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: loaded from: classes2.dex */
public class Aa implements InterfaceC0425ha {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Object a(@NonNull Object obj) {
        C0580ng.m mVar = (C0580ng.m) obj;
        return new Di(mVar.b, mVar.c);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Object b(@NonNull Object obj) {
        Di di = (Di) obj;
        C0580ng.m mVar = new C0580ng.m();
        mVar.b = di.a;
        mVar.c = di.b;
        return mVar;
    }
}
