package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0698sa implements InterfaceC0425ha {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Object b(@NonNull Object obj) {
        C0580ng.j jVar = new C0580ng.j();
        jVar.b = ((Ci) obj).a;
        return jVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Ci a(@NonNull C0580ng.j jVar) {
        return new Ci(jVar.b);
    }
}
