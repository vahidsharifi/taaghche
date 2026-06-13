package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Sl implements InterfaceC0585nl {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0585nl
    public void a(@NonNull JSONObject jSONObject, @NonNull Object obj, @NonNull String str) {
        try {
            jSONObject.getJSONArray("ssh").getJSONObject(0).put(str, obj);
        } catch (Throwable unused) {
        }
    }
}
