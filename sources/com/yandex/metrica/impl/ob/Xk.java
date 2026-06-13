package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Zl;

/* JADX INFO: loaded from: classes2.dex */
public class Xk implements InterfaceC0511km {

    @NonNull
    private final String a;

    public Xk(@NonNull String str) {
        this.a = str;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0511km
    public boolean a(@NonNull Object obj) {
        return ((String) obj).equals(this.a);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0511km
    @NonNull
    public Zl.b a() {
        return Zl.b.EQUALS;
    }
}
