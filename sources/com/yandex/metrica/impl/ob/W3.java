package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.impl.ob.C0556mh;
import com.yandex.metrica.impl.ob.X3;

/* JADX INFO: loaded from: classes2.dex */
public class W3 extends C0369f4 {
    public W3(@NonNull Context context, @NonNull Ti ti, @NonNull C0293c4 c0293c4, @NonNull X3.a aVar, @NonNull C0556mh.e eVar, @NonNull Zi zi) {
        this(context, c0293c4, new V3(), new R2(), new C0394g4(context, c0293c4, aVar, zi, ti, eVar, P0.i().s().e(), U2.b(context, c0293c4.b()), P0.i().j()));
    }

    @Override // com.yandex.metrica.impl.ob.C0369f4
    @NonNull
    public CounterConfiguration.b s() {
        return CounterConfiguration.b.APPMETRICA;
    }

    @VisibleForTesting
    public W3(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull V3 v3, @NonNull R2 r2, @NonNull C0394g4 c0394g4) {
        super(context, c0293c4, v3, r2, c0394g4);
    }
}
