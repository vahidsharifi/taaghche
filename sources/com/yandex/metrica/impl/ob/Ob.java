package com.yandex.metrica.impl.ob;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class Ob extends Vn<Bb> {
    public Ob(int i) {
        super(i);
    }

    @Override // com.yandex.metrica.impl.ob.Vn
    public int b(@Nullable Bb bb) {
        Bb bb2 = bb;
        if (bb2 == null) {
            return 0;
        }
        return O2.c(bb2.b).length + 12;
    }
}
