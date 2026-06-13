package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.Xg;

/* JADX INFO: loaded from: classes2.dex */
public class Yg {

    @NonNull
    private final Og a;

    @NonNull
    private final Xg.a b;

    @NonNull
    private final Mg c;

    public Yg(@NonNull Og og, @NonNull Xg.a aVar, @NonNull Mg mg) {
        this.a = og;
        this.b = aVar;
        this.c = mg;
    }

    public void a(@Nullable Ig ig) {
        if (this.a.a(ig)) {
            this.b.a(ig);
            this.c.a();
        }
    }
}
