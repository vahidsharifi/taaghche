package com.yandex.metrica.impl.ob;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0315d0 {

    @Nullable
    private AbstractC0315d0 a;

    public AbstractC0315d0(@Nullable AbstractC0315d0 abstractC0315d0) {
        this.a = abstractC0315d0;
    }

    public void a(@Nullable Object obj) {
        b(obj);
        AbstractC0315d0 abstractC0315d0 = this.a;
        if (abstractC0315d0 != null) {
            abstractC0315d0.a(obj);
        }
    }

    public abstract void b(@Nullable Object obj);
}
