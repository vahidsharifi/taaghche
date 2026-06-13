package com.yandex.metrica.impl.ob;

import androidx.annotation.Nullable;
import com.yandex.metrica.Revenue;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Bo implements xo<Revenue> {
    private final xo<List<vo>> a = new wo();

    @Override // com.yandex.metrica.impl.ob.xo
    public vo a(@Nullable Revenue revenue) {
        return this.a.a(Arrays.asList(new Ao().a(revenue.quantity)));
    }
}
