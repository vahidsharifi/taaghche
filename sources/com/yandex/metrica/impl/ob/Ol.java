package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class Ol extends AbstractC0310cl<Nl> {
    public Ol(@Nullable Nl nl) {
        this(nl, new Zk(102400, 200));
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0310cl
    public List a(@NonNull Nl nl) {
        return nl.p;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0310cl
    public int b(@NonNull Nl nl) {
        return nl.k;
    }

    @VisibleForTesting
    public Ol(@Nullable Nl nl, @NonNull Zk zk) {
        super(nl, zk);
    }
}
