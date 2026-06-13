package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0347e7 {

    @Nullable
    public final C0546m7 a;

    @NonNull
    public final List<C0546m7> b;

    @Nullable
    public final String c;

    public C0347e7(@Nullable C0546m7 c0546m7, @Nullable List<C0546m7> list, @Nullable String str) {
        this.a = c0546m7;
        this.b = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        this.c = str;
    }
}
