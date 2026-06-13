package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Bm;
import com.yandex.metrica.impl.ob.C0580ng;
import com.yandex.metrica.impl.ob.Yi;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Aj {
    private static final C0580ng.t a = new C0580ng.t();

    public Yi a(@NonNull Bm.a aVar, @NonNull String str) {
        Yi.a aVar2;
        JSONObject jSONObjectOptJSONObject = aVar.optJSONObject(str);
        Yi.a aVar3 = null;
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("cell");
        if (jSONObjectOptJSONObject2 != null) {
            C0580ng.t tVar = a;
            aVar2 = new Yi.a(jSONObjectOptJSONObject2.optInt("refresh_event_count", tVar.b), jSONObjectOptJSONObject2.optLong("refresh_period_seconds", tVar.c));
        } else {
            aVar2 = null;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("wifi");
        if (jSONObjectOptJSONObject3 != null) {
            C0580ng.t tVar2 = a;
            aVar3 = new Yi.a(jSONObjectOptJSONObject3.optInt("refresh_event_count", tVar2.b), jSONObjectOptJSONObject3.optLong("refresh_period_seconds", tVar2.c));
        }
        return new Yi(aVar2, aVar3);
    }
}
