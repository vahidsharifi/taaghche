package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.X3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0817x4 extends C0369f4 {
    private final M2 A;
    private final String z;

    public C0817x4(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull X3.a aVar, @NonNull M2 m2, @NonNull Ti ti, @NonNull Zi zi) {
        this(context, c0293c4, new V3(), new R2(), new C0394g4(context, c0293c4, aVar, zi, ti, new C0767v4(m2), P0.i().s().e(), U2.b(context, c0293c4.b()), P0.i().j()), m2);
    }

    @Override // com.yandex.metrica.impl.ob.C0369f4, com.yandex.metrica.impl.ob.InterfaceC0543m4
    public synchronized void a(@NonNull X3.a aVar) {
        super.a(aVar);
        this.A.a(this.z, aVar.l);
    }

    @VisibleForTesting
    public C0817x4(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull V3 v3, @NonNull R2 r2, @NonNull C0394g4 c0394g4, @NonNull M2 m2) {
        super(context, c0293c4, v3, r2, c0394g4);
        this.z = c0293c4.a();
        this.A = m2;
    }
}
