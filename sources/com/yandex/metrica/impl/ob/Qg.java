package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class Qg implements Og {

    @NonNull
    private final Ng a;

    public Qg(@NonNull Ng ng) {
        this.a = ng;
    }

    @Override // com.yandex.metrica.impl.ob.Og
    public boolean a(@Nullable Ig ig) {
        return (ig == null || ((C0593o4) this.a).w().f()) ? false : true;
    }
}
