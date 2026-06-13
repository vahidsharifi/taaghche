package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.impl.ob.X3;

/* JADX INFO: loaded from: classes2.dex */
public class O4 implements F4, I4<C0369f4> {
    @Override // com.yandex.metrica.impl.ob.I4
    @NonNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C0369f4 a(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull X3.a aVar, @NonNull Vi vi) {
        return new C0817x4(context, c0293c4, aVar, P0.i().v(), vi.c(), new C0256aj(vi));
    }

    @Override // com.yandex.metrica.impl.ob.I4
    @NonNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public T4 b(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull X3.a aVar, @NonNull Vi vi) {
        return new T4(context, c0293c4, aVar, vi.c(), new C0256aj(vi), CounterConfiguration.b.MANUAL);
    }

    @Override // com.yandex.metrica.impl.ob.F4
    @NonNull
    public E4 a(@NonNull Context context, @NonNull J4 j4, @NonNull C4 c4, @NonNull X3 x3) {
        return new N4(context, j4.b(new C0293c4(c4.b(), c4.a()), x3, new C0692s4(this)));
    }
}
