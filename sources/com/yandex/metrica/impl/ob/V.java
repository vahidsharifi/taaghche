package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class V {

    @NonNull
    private final Vi a;

    @NonNull
    private final C0427hc b;

    @NonNull
    private final Context c;

    public V(@NonNull Vi vi, @NonNull C0427hc c0427hc, @NonNull Context context) {
        this.a = vi;
        this.b = c0427hc;
        this.c = context;
    }

    public U a(@Nullable Map<String, String> map) {
        return new U(this.a.c(), this.b.a(this.c, new C0626pc()), map);
    }
}
