package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes2.dex */
public interface S7 {
    @NonNull
    String a();

    void a(@Nullable String str);

    @WorkerThread
    void a(@NonNull String str, @NonNull String str2, @Nullable String str3);

    void a(boolean z);

    void b();

    @NonNull
    String c();
}
