package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class so implements xo<String> {
    private final String a;

    public so(@NonNull String str) {
        this.a = str;
    }

    @Override // com.yandex.metrica.impl.ob.xo
    public vo a(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            return vo.a(this);
        }
        return vo.a(this, this.a + " is empty.");
    }
}
