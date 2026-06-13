package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0546m7 {

    @NonNull
    public final String a;
    public final int b;
    public final long c;

    @NonNull
    public final String d;

    @Nullable
    public final Integer e;

    @NonNull
    public final List<StackTraceElement> f;

    public C0546m7(@NonNull String str, int i, long j, @NonNull String str2, @Nullable Integer num, @Nullable List<StackTraceElement> list) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = str2;
        this.e = num;
        this.f = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
    }
}
