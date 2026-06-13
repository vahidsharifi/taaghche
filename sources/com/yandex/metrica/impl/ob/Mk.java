package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.Zl;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class Mk {

    @NonNull
    private final List<Object> a;

    public Mk(@NonNull List<Object> list) {
        this.a = list;
    }

    @Nullable
    public Zl.b a(@NonNull String str) {
        Iterator<Object> it = this.a.iterator();
        while (it.hasNext()) {
            InterfaceC0511km interfaceC0511km = (InterfaceC0511km) it.next();
            if (interfaceC0511km.a(str)) {
                return interfaceC0511km.a();
            }
        }
        return null;
    }
}
