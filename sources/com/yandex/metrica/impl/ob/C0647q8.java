package com.yandex.metrica.impl.ob;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.q8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0647q8 {

    @Nullable
    private String a;

    @Nullable
    private String b;

    public void a(@Nullable String str) {
        this.a = str;
    }

    public void b(@Nullable String str) {
        this.b = str;
    }

    @NonNull
    public String a() {
        try {
            JSONObject jSONObject = new JSONObject();
            String str = this.a;
            if (str == null) {
                str = "";
            }
            return Base64.encodeToString(jSONObject.put("arg_ee", str).put("arg_hv", this.b).toString().getBytes(), 0);
        } catch (Throwable unused) {
            return "";
        }
    }
}
