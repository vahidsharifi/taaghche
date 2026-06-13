package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.oa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0599oa implements InterfaceC0425ha {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Object a(@NonNull Object obj) {
        C0580ng.k.a.C0126a.C0127a c0127a = (C0580ng.k.a.C0126a.C0127a) obj;
        return new Gc(c0127a.b, c0127a.c);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Object b(@NonNull Object obj) {
        Gc gc = (Gc) obj;
        C0580ng.k.a.C0126a.C0127a c0127a = new C0580ng.k.a.C0126a.C0127a();
        c0127a.b = gc.a;
        c0127a.c = gc.b;
        return c0127a;
    }
}
