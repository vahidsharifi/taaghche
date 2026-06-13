package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0864yl extends AbstractC0310cl<C0362em> {
    public C0864yl(@Nullable C0362em c0362em) {
        this(c0362em, new Zk(102400, 200));
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0310cl
    public List a(@NonNull C0362em c0362em) {
        return c0362em.h;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0310cl
    public int b(@NonNull C0362em c0362em) {
        return c0362em.a;
    }

    @VisibleForTesting
    public C0864yl(@Nullable C0362em c0362em, @NonNull Zk zk) {
        super(c0362em, zk);
    }
}
