package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public class ro<T> implements xo<Collection<T>> {
    public ro(@NonNull String str) {
    }

    @Override // com.yandex.metrica.impl.ob.xo
    public vo a(@Nullable Object obj) {
        return U2.b((Collection) obj) ? vo.a(this, "Stacktrace is null or empty.") : vo.a(this);
    }
}
