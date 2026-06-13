package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class Dk {

    @NonNull
    private final List<C0833xk> a;

    @Nullable
    private final Yj b;
    private final int c;

    public Dk(@NonNull Ck<Yj> ck, @NonNull Ck<List<C0833xk>> ck2, @NonNull Ck<Integer> ck3) {
        this.b = (Yj) ((C0257ak) ck).b();
        this.a = (List) ((C0863yk) ck2).b();
        this.c = ((Integer) ((Vj) ck3).a()).intValue();
    }

    @NonNull
    public int a() {
        return this.c;
    }

    @Nullable
    public Yj b() {
        return this.b;
    }

    @NonNull
    public List<C0833xk> c() {
        return this.a;
    }
}
