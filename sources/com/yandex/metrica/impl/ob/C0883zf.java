package com.yandex.metrica.impl.ob;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0883zf implements xo<String> {
    @Override // com.yandex.metrica.impl.ob.xo
    public vo a(@Nullable String str) {
        String str2 = str;
        return str2 == null ? vo.a(this, "key is null") : str2.startsWith("appmetrica") ? vo.a(this, "key starts with appmetrica") : str2.length() > 200 ? vo.a(this, "key length more then 200 characters") : vo.a(this);
    }
}
