package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.impl.ob.X3;

/* JADX INFO: loaded from: classes2.dex */
class B4 extends O4 {
    @Override // com.yandex.metrica.impl.ob.O4, com.yandex.metrica.impl.ob.I4
    @NonNull
    public InterfaceC0543m4 a(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull X3.a aVar, @NonNull Vi vi) {
        return new W3(context, vi.c(), c0293c4, aVar, new C0842y4(P0.i().v()), new C0334dj());
    }

    @Override // com.yandex.metrica.impl.ob.O4, com.yandex.metrica.impl.ob.I4
    @NonNull
    public InterfaceC0493k4 b(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull X3.a aVar, @NonNull Vi vi) {
        return new T4(context, c0293c4, aVar, vi.c(), new C0334dj(), CounterConfiguration.b.APPMETRICA);
    }

    @Override // com.yandex.metrica.impl.ob.O4
    @NonNull
    /* JADX INFO: renamed from: c */
    public C0369f4 a(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull X3.a aVar, @NonNull Vi vi) {
        return new W3(context, vi.c(), c0293c4, aVar, new C0842y4(P0.i().v()), new C0334dj());
    }

    @Override // com.yandex.metrica.impl.ob.O4
    @NonNull
    /* JADX INFO: renamed from: d */
    public T4 b(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull X3.a aVar, @NonNull Vi vi) {
        return new T4(context, c0293c4, aVar, vi.c(), new C0334dj(), CounterConfiguration.b.APPMETRICA);
    }
}
