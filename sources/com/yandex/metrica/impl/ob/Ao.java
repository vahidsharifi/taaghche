package com.yandex.metrica.impl.ob;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
class Ao implements xo<Integer> {
    @Override // com.yandex.metrica.impl.ob.xo
    public vo a(@Nullable Integer num) {
        if (num == null || num.intValue() > 0) {
            return vo.a(this);
        }
        return vo.a(this, "Invalid quantity value " + num);
    }
}
