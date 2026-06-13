package com.yandex.metrica.impl.ob;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class H0 {
    private Jm a = new Jm();
    private On b;

    public H0(On on) {
        this.b = on;
    }

    public void a(String str, String str2) {
        this.b.b(this.a, str, str2);
    }

    @Nullable
    public String a() {
        if (this.a.isEmpty()) {
            return null;
        }
        return new JSONObject(this.a).toString();
    }
}
