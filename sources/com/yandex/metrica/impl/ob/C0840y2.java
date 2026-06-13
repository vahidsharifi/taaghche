package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0840y2 {

    @NonNull
    private C0790w2 a = new C0790w2(0, 0, 0, 0.0f, null);

    public synchronized void a(@Nullable C0790w2 c0790w2) {
        if (c0790w2 != null) {
            this.a = c0790w2;
        }
    }

    @NonNull
    public synchronized C0790w2 a() {
        return this.a;
    }
}
