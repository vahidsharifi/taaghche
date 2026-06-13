package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class mo<D> {

    @NonNull
    public final a a;

    @Nullable
    public final D b;

    public enum a {
        NEW,
        NOT_CHANGED,
        REFRESH
    }

    public mo(@NonNull a aVar, @Nullable D d) {
        this.a = aVar;
        this.b = d;
    }
}
