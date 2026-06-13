package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.impl.ob.X3;

/* JADX INFO: loaded from: classes2.dex */
class K4 implements F4, I4<C0593o4> {
    @Override // com.yandex.metrica.impl.ob.F4
    @NonNull
    public E4 a(@NonNull Context context, @NonNull J4 j4, @NonNull C4 c4, @NonNull X3 x3) {
        return new L4(context, j4.b(new C0643q4(c4.b(), c4.a()), x3, new C0692s4(this)));
    }

    @Override // com.yandex.metrica.impl.ob.I4
    @NonNull
    public InterfaceC0493k4 b(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull X3.a aVar, @NonNull Vi vi) {
        return new T4(context, c0293c4, aVar, vi.c(), new C0256aj(vi), CounterConfiguration.b.MAIN);
    }

    @Override // com.yandex.metrica.impl.ob.I4
    @NonNull
    public InterfaceC0543m4 a(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull X3.a aVar, @NonNull Vi vi) {
        return new C0593o4(context, vi.c(), c0293c4, aVar, P0.i().o(), P0.i().v(), new C0256aj(vi));
    }
}
