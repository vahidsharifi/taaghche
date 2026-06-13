package com.yandex.metrica.impl.ob;

import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0580ng;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0483jj {
    private final C0524la a;

    @VisibleForTesting
    public C0483jj(C0524la c0524la) {
        this.a = c0524la;
    }

    public final void a(C0862yj c0862yj, JSONObject jSONObject) {
        C0580ng.g gVar = new C0580ng.g();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("easy_collecting");
        if (jSONObjectOptJSONObject != null) {
            gVar.b = jSONObjectOptJSONObject.optLong("first_delay_seconds", gVar.b);
        }
        c0862yj.a(this.a.a(gVar));
    }

    public C0483jj() {
        this(new C0524la());
    }
}
