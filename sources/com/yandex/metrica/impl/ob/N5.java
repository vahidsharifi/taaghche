package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class N5 {
    private final Y5 a;

    public N5(@NonNull Y5 y5) {
        this.a = y5;
    }

    public void a(@NonNull EnumC0490k1 enumC0490k1, @NonNull List<AbstractC0693s5> list) {
        if (J0.b(enumC0490k1)) {
            list.add(this.a.v());
        }
        if (J0.a(enumC0490k1)) {
            list.add(this.a.p());
        }
    }
}
