package com.yandex.metrica.impl.ob;

import androidx.annotation.Nullable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Mm<T> implements Callable<T> {
    public abstract T a();

    @Override // java.util.concurrent.Callable
    @Nullable
    public T call() {
        try {
            return a();
        } catch (Throwable unused) {
            return null;
        }
    }
}
