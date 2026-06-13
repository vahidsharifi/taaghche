package com.yandex.metrica.impl.ob;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class F9 {
    private final J8 a;

    public F9(J8 j8) {
        this.a = j8;
    }

    public final int a(int i) {
        JSONObject jSONObjectD = this.a.d();
        if (jSONObjectD != null) {
            return jSONObjectD.optInt(String.valueOf(i));
        }
        return 0;
    }

    public final void a(int i, int i2) throws JSONException {
        JSONObject jSONObjectD = this.a.d();
        if (jSONObjectD == null) {
            jSONObjectD = new JSONObject();
        }
        jSONObjectD.put(String.valueOf(i), i2);
        this.a.a(jSONObjectD);
    }
}
