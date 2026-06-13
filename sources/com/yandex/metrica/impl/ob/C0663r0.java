package com.yandex.metrica.impl.ob;

import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0663r0 {

    @NonNull
    private final U0 a;

    @NonNull
    private final Map<Boolean, String> b = new HashMap();

    public C0663r0(@NonNull U0 u0) {
        this.a = u0;
    }

    public void a(@Nullable Intent intent) {
        if (intent != null) {
            a(intent.getDataString(), false);
        }
    }

    public void b(@Nullable String str) {
        a(str, true);
    }

    public void a(@Nullable String str) {
        a(str, false);
    }

    private void a(@Nullable String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!U2.a(str, this.b.get(Boolean.valueOf(!z)))) {
            this.a.a(str, z);
        }
        this.b.put(Boolean.valueOf(z), str);
    }
}
