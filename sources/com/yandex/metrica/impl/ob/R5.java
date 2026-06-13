package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class R5<BaseHandler> {
    private final Y5 a;

    public R5(Y5 y5) {
        this.a = y5;
    }

    public Y5 a() {
        return this.a;
    }

    public abstract void a(@NonNull List<BaseHandler> list);
}
