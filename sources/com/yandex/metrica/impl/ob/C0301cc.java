package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0301cc {
    private final String a;
    private final int b;
    private final boolean c;

    public C0301cc(@NonNull JSONObject jSONObject) {
        this.a = jSONObject.getString("name");
        this.c = jSONObject.getBoolean("required");
        this.b = jSONObject.optInt("version", -1);
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("name", this.a).put("required", this.c);
        int i = this.b;
        if (i != -1) {
            jSONObjectPut.put("version", i);
        }
        return jSONObjectPut;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0301cc.class != obj.getClass()) {
            return false;
        }
        C0301cc c0301cc = (C0301cc) obj;
        if (this.b != c0301cc.b || this.c != c0301cc.c) {
            return false;
        }
        String str = this.a;
        String str2 = c0301cc.a;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        String str = this.a;
        return ((((str != null ? str.hashCode() : 0) * 31) + this.b) * 31) + (this.c ? 1 : 0);
    }

    public C0301cc(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }
}
