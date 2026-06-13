package com.yandex.metrica.impl.ob;

import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0580ng;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0508kj {
    private final C0549ma a;

    @VisibleForTesting
    public C0508kj(C0549ma c0549ma) {
        this.a = c0549ma;
    }

    public final void a(C0862yj c0862yj, JSONObject jSONObject) {
        C0580ng.h hVar = new C0580ng.h();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("egress");
        if (jSONObjectOptJSONObject != null) {
            hVar.b = jSONObjectOptJSONObject.optString("url", hVar.b);
            hVar.c = jSONObjectOptJSONObject.optInt("repeated_delay", hVar.c);
            hVar.d = jSONObjectOptJSONObject.optInt("random_delay_window", hVar.d);
            hVar.e = jSONObjectOptJSONObject.optBoolean("background_allowed", hVar.e);
            hVar.f = jSONObjectOptJSONObject.optBoolean("diagnostic_enabled", hVar.f);
        }
        c0862yj.a(this.a.a(hVar));
    }

    public C0508kj() {
        this(new C0549ma());
    }
}
