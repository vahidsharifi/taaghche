package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0580ng;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0434hj {

    @NonNull
    private final C0375fa a;

    public C0434hj() {
        this(new C0375fa());
    }

    @NonNull
    public C0706si a(@NonNull JSONObject jSONObject) {
        C0580ng.c cVar = new C0580ng.c();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("cache_control");
        if (jSONObjectOptJSONObject != null) {
            Long lA = Bm.a(jSONObjectOptJSONObject, "cells_around_ttl", (Long) null);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            cVar.b = Bm.a(lA, timeUnit, cVar.b);
            cVar.c = Bm.a(Bm.a(jSONObjectOptJSONObject, "wifi_networks_ttl", (Long) null), timeUnit, cVar.c);
            cVar.d = Bm.a(Bm.a(jSONObjectOptJSONObject, "last_known_location_ttl", (Long) null), timeUnit, cVar.d);
            cVar.e = Bm.a(Bm.a(jSONObjectOptJSONObject, "net_interfaces_ttl", (Long) null), timeUnit, cVar.e);
        }
        return this.a.a(cVar);
    }

    @VisibleForTesting
    public C0434hj(@NonNull C0375fa c0375fa) {
        this.a = c0375fa;
    }
}
