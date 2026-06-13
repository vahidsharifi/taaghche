package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.CounterConfiguration;
import defpackage.ny3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0514l0 extends J {

    @NonNull
    private final V6 p;

    @NonNull
    private final C0322d7 q;

    public C0514l0(@NonNull Context context, @NonNull U3 u3, @NonNull com.yandex.metrica.b bVar, @NonNull C0566n2 c0566n2) {
        this(context, u3, bVar, c0566n2, new K0(context));
    }

    @Override // com.yandex.metrica.impl.ob.J, com.yandex.metrica.impl.ob.InterfaceC0264b1
    public void a(@NonNull C0621p7 c0621p7) {
        this.p.a(this.q.a(c0621p7, this.b));
        b(c0621p7);
    }

    private C0514l0(@NonNull Context context, @NonNull U3 u3, @NonNull com.yandex.metrica.b bVar, @NonNull C0566n2 c0566n2, @NonNull K0 k0) {
        this(context, c0566n2, new C0491k2(u3, new CounterConfiguration(bVar, CounterConfiguration.b.CRASH), bVar.userProfileID), k0, new V6(context), new C0322d7(), Y.g().j(), new C0780vh(), new C0885zh(null, null), new F7(), new A7(), new C0745u7(), new C0695s7(), new C0244a7(k0));
    }

    @VisibleForTesting
    public C0514l0(@NonNull Context context, @NonNull C0566n2 c0566n2, @NonNull C0491k2 c0491k2, @NonNull K0 k0, @NonNull V6 v6, @NonNull C0322d7 c0322d7, @NonNull Km km, @NonNull ny3 ny3Var, @NonNull C0885zh c0885zh, @NonNull F7 f7, @NonNull A7 a7, @NonNull C0745u7 c0745u7, @NonNull C0695s7 c0695s7, @NonNull C0244a7 c0244a7) {
        super(context, c0566n2, c0491k2, k0, km, ny3Var, c0885zh, f7, a7, c0745u7, c0695s7, c0244a7);
        this.p = v6;
        this.q = c0322d7;
    }
}
