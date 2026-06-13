package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.mo;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class eo<T, R> implements io<T, R> {
    @Override // com.yandex.metrica.impl.ob.io
    @NonNull
    public mo<Map<T, R>> a(@NonNull Map<T, R> map) {
        return new mo<>(mo.a.NEW, map);
    }

    @Override // com.yandex.metrica.impl.ob.jo
    @NonNull
    public mo get(@NonNull Object obj) {
        return new mo(mo.a.NEW, (Map) obj);
    }
}
