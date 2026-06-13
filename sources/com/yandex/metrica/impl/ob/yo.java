package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class yo implements xo<String> {
    @Override // com.yandex.metrica.impl.ob.xo
    public vo a(@Nullable String str) {
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return vo.a(this, "ApiKey is empty. Please, read official documentation how to obtain one: https://yandex.com/dev/appmetrica/doc/mobile-sdk-dg/concepts/android-initialize.html");
        }
        try {
            UUID.fromString(str2);
            return vo.a(this);
        } catch (Throwable unused) {
            return vo.a(this, "Invalid ApiKey=" + str2 + ". Please, read official documentation how to obtain one: https://yandex.com/dev/appmetrica/doc/mobile-sdk-dg/concepts/android-initialize.html");
        }
    }
}
