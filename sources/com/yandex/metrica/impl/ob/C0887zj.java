package com.yandex.metrica.impl.ob;

import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0580ng;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0887zj {
    private final Ia a;

    @VisibleForTesting
    public C0887zj(Ia ia) {
        this.a = ia;
    }

    public final void a(C0862yj c0862yj, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("startup_update");
        C0580ng.q qVar = new C0580ng.q();
        Integer numA = Bm.a(jSONObjectOptJSONObject, "interval_seconds", (Integer) null);
        if (numA != null) {
            qVar.b = numA.intValue();
        }
        c0862yj.a(this.a.a(qVar));
    }

    public C0887zj() {
        this(new Ia());
    }
}
