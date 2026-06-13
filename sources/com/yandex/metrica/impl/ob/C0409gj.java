package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0580ng;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0409gj {

    @NonNull
    private final C0299ca a;

    public C0409gj() {
        this(new C0299ca());
    }

    public void a(@NonNull C0862yj c0862yj, @NonNull JSONObject jSONObject) {
        C0299ca c0299ca = this.a;
        C0580ng.b bVar = new C0580ng.b();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("auto_inapp_collecting");
        if (jSONObjectOptJSONObject != null) {
            bVar.b = jSONObjectOptJSONObject.optInt("send_frequency_seconds", bVar.b);
            bVar.c = jSONObjectOptJSONObject.optInt("first_collecting_inapp_max_age_seconds", bVar.c);
        }
        c0862yj.a(c0299ca.a(bVar));
    }

    @VisibleForTesting
    public C0409gj(@NonNull C0299ca c0299ca) {
        this.a = c0299ca;
    }
}
