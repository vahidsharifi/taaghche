package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class J5 extends AbstractC0693s5 {

    @NonNull
    private final C0291c2 b;

    public J5(@NonNull C0369f4 c0369f4) {
        this(c0369f4, P0.i().m());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0569n5
    public boolean a(@NonNull C0489k0 c0489k0) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject;
        E0 e0 = null;
        try {
            jSONObjectOptJSONObject = new JSONObject(c0489k0.p()).optJSONObject("preloadInfo");
        } catch (Throwable unused) {
            jSONObjectOptJSONObject = null;
        }
        C0291c2 c0291c2 = this.b;
        String strB = Bm.b(jSONObjectOptJSONObject, "trackingId");
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("additionalParams")) {
            jSONObject = null;
        } else {
            try {
                jSONObject = jSONObjectOptJSONObject.getJSONObject("additionalParams");
            } catch (Throwable unused2) {
                jSONObject = null;
            }
        }
        if (jSONObject != null) {
            jSONObject2 = jSONObject;
        }
        boolean zA = Bm.a(jSONObjectOptJSONObject, "wasSet", false);
        boolean zA2 = Bm.a(jSONObjectOptJSONObject, "autoTracking", false);
        String strB2 = Bm.b(jSONObjectOptJSONObject, "source");
        E0[] e0ArrValues = E0.values();
        int i = 0;
        while (true) {
            if (i >= 4) {
                break;
            }
            E0 e02 = e0ArrValues[i];
            if (defpackage.kb.a(e02.a(), strB2)) {
                e0 = e02;
                break;
            }
            i++;
        }
        c0291c2.b(new Oe(strB, jSONObject2, zA, zA2, e0 != null ? e0 : E0.UNDEFINED));
        return false;
    }

    @VisibleForTesting
    public J5(@NonNull C0369f4 c0369f4, @NonNull C0291c2 c0291c2) {
        super(c0369f4);
        this.b = c0291c2;
    }
}
