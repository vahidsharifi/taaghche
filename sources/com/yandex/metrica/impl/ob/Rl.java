package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public interface Rl {
    void onError(@NonNull String str);

    void onResult(@NonNull JSONObject jSONObject);
}
