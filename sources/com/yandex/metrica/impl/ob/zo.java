package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class zo implements xo<String> {
    private final Map<String, ?> a;

    public zo(@NonNull Map<String, ?> map) {
        this.a = map;
    }

    @Override // com.yandex.metrica.impl.ob.xo
    public vo a(@Nullable String str) {
        String str2 = str;
        return this.a.containsKey(str2) ? vo.a(this, String.format("Failed to activate AppMetrica with provided apiKey ApiKey %s has already been used by another reporter.", str2)) : vo.a(this);
    }
}
