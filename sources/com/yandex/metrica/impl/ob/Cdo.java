package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.mo;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.do, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public class Cdo<T, R> implements io<T, R> {

    @NonNull
    private final Map<T, jo<R>> a;

    public Cdo(@NonNull Map<T, jo<R>> map) {
        this.a = Collections.unmodifiableMap(map);
    }

    @Override // com.yandex.metrica.impl.ob.jo
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public mo<Map<T, R>> get(@NonNull Map<T, R> map) {
        mo.a.values();
        int[] iArr = new int[3];
        HashMap map2 = new HashMap();
        for (Map.Entry<T, R> entry : map.entrySet()) {
            jo<R> joVar = this.a.get(entry.getKey());
            if (joVar != null) {
                mo<R> moVar = joVar.get(entry.getValue());
                int iOrdinal = moVar.a.ordinal();
                iArr[iOrdinal] = iArr[iOrdinal] + 1;
                map2.put(entry.getKey(), moVar.b);
            }
        }
        mo.a aVar = mo.a.NEW;
        if (iArr[0] > 0) {
            return new mo<>(aVar, map2);
        }
        return iArr[2] > 0 ? new mo<>(mo.a.REFRESH, map2) : new mo<>(mo.a.NOT_CHANGED, map2);
    }
}
