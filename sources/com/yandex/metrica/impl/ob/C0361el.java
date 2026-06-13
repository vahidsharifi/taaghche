package com.yandex.metrica.impl.ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Zl;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.el, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0361el {

    @NonNull
    private final Mk a;

    @NonNull
    private final Zk b;
    private final int c;

    public C0361el(@NonNull AbstractC0310cl<?> abstractC0310cl, int i) {
        this(abstractC0310cl, i, new Mk(abstractC0310cl.b()));
    }

    @Nullable
    public Zl.b a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        Pair<Boolean, Zl.b> pairA = this.b.a(this.c, str);
        if (pairA != null) {
            return (Zl.b) pairA.second;
        }
        Zl.b bVarA = this.a.a(str);
        this.b.a(this.c, str, bVarA != null, bVarA);
        return bVarA;
    }

    @VisibleForTesting
    public C0361el(@NonNull AbstractC0310cl<?> abstractC0310cl, int i, @NonNull Mk mk) {
        this.c = i;
        this.a = mk;
        this.b = abstractC0310cl.a();
    }
}
