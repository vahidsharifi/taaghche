package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0436hl implements El {

    @NonNull
    private final Rk a;

    public C0436hl() {
        this(new Rk());
    }

    @Override // com.yandex.metrica.impl.ob.El
    public boolean a(@Nullable String str, @NonNull C0362em c0362em) {
        if (!c0362em.g) {
            return !U2.a("allow-parsing", str);
        }
        this.a.getClass();
        return U2.a("do-not-parse", str);
    }

    @VisibleForTesting
    public C0436hl(@NonNull Rk rk) {
        this.a = rk;
    }
}
