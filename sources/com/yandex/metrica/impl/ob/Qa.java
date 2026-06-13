package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Qa<T> implements Pa<T> {
    @Override // com.yandex.metrica.impl.ob.Pa
    public T9 a(@NonNull Context context) {
        return a(context, c(context));
    }

    @NonNull
    public abstract T9 a(@NonNull Context context, @NonNull InterfaceC0876z8 interfaceC0876z8);

    @Override // com.yandex.metrica.impl.ob.Pa
    public T9 b(@NonNull Context context) {
        return a(context, d(context));
    }

    @NonNull
    public abstract InterfaceC0876z8 c(@NonNull Context context);

    @NonNull
    public abstract InterfaceC0876z8 d(@NonNull Context context);
}
