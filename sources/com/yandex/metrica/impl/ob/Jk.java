package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Jk implements InterfaceC0510kl {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0510kl
    @NonNull
    public JSONObject a(@NonNull Object obj) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cxts", obj);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
