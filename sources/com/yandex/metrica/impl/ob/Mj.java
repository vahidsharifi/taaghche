package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.Ti;

/* JADX INFO: loaded from: classes2.dex */
public class Mj implements Fj {

    @NonNull
    private final Ti.b a;

    public Mj(@NonNull Ti.b bVar) {
        this.a = bVar;
    }

    @Override // com.yandex.metrica.impl.ob.Fj
    @Nullable
    public String a() {
        return this.a.a().V();
    }
}
