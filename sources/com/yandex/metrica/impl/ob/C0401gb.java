package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.Ee;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0401gb implements InterfaceC0274bb<Ee> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0274bb
    @NonNull
    public JSONObject a(@Nullable Ee ee) {
        Ee ee2 = ee;
        JSONObject jSONObject = new JSONObject();
        if (ee2 != null) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<Ee.a> it = ee2.b.iterator();
                while (it.hasNext()) {
                    Ee.a next = it.next();
                    jSONArray.put(next == null ? null : new JSONObject().putOpt("tracking_id", next.a).put("additional_parameters", next.b).put("source", next.c.a()));
                }
                JSONObject jSONObjectPut = jSONObject.put("candidates", jSONArray);
                Oe oe = ee2.a;
                jSONObjectPut.put("chosen", new JSONObject().putOpt("tracking_id", oe.a).put("additional_parameters", oe.b).put("source", oe.e.a()).put("auto_tracking_enabled", oe.d));
            } catch (Throwable unused) {
            }
        }
        return jSONObject;
    }
}
