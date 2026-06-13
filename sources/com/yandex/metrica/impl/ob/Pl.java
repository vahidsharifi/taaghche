package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Pl implements InterfaceC0585nl {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0585nl
    public void a(@NonNull JSONObject jSONObject, @NonNull Object obj, @NonNull String str) {
        try {
            jSONObject.put(str, obj);
        } catch (Throwable unused) {
        }
    }
}
