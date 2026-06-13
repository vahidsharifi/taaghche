package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0412gm {

    @NonNull
    private final W0 a;

    @NonNull
    private final C0362em b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gm$a */
    public static class a {
    }

    @VisibleForTesting
    public C0412gm(@NonNull C0362em c0362em, @NonNull W0 w0) {
        this.b = c0362em;
        this.a = w0;
    }

    public void a(@NonNull String str, @Nullable Throwable th) {
        if (this.b.f) {
            this.a.reportError(str, th);
        }
    }
}
