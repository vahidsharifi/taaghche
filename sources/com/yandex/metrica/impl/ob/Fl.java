package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Zl;

/* JADX INFO: loaded from: classes2.dex */
public class Fl implements InterfaceC0511km {
    private final int a;

    public Fl(int i) {
        this.a = i;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0511km
    public boolean a(@NonNull Object obj) {
        return ((String) obj).length() > this.a;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0511km
    @NonNull
    public Zl.b a() {
        return Zl.b.TEXT_TOO_LONG;
    }
}
