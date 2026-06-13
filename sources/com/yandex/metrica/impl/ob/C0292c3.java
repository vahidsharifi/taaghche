package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.c3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0292c3 extends P2<List<Z2>> {
    /* JADX WARN: Illegal instructions before constructor call */
    public C0292c3() {
        long j = O.e.c;
        this(j, 2 * j);
    }

    @Override // com.yandex.metrica.impl.ob.Q0
    public /* bridge */ /* synthetic */ boolean a(@NonNull Object obj) {
        return true;
    }

    @Override // com.yandex.metrica.impl.ob.Q0
    public long b(@NonNull C0706si c0706si) {
        return c0706si.b;
    }

    @VisibleForTesting
    public C0292c3(long j, long j2) {
        super(j, j2);
    }

    @Override // com.yandex.metrica.impl.ob.Q0
    public long a(@NonNull C0706si c0706si) {
        return c0706si.b * 2;
    }
}
