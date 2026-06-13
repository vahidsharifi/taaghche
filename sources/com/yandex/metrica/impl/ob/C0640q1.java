package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0640q1 {

    @NonNull
    private final W0 a;

    public C0640q1() {
        this(Rh.a());
    }

    public void a(@Nullable Map<String, Object> map) {
        this.a.reportEvent("login_sdk", map);
    }

    @VisibleForTesting
    public C0640q1(@NonNull W0 w0) {
        this.a = w0;
    }
}
