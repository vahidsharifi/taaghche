package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.P3;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Ya implements InterfaceC0274bb<P3> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0274bb
    @NonNull
    public JSONObject a(@Nullable P3 p3) {
        P3 p32 = p3;
        JSONObject jSONObject = new JSONObject();
        if (p32 != null) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<P3.a> it = p32.a().iterator();
                while (it.hasNext()) {
                    jSONArray.put(a(it.next()));
                }
                jSONObject.putOpt("chosen", a(p32.c())).putOpt("candidates", jSONArray);
            } catch (Throwable unused) {
            }
        }
        return jSONObject;
    }

    @Nullable
    private JSONObject a(@Nullable P3.a aVar) {
        if (aVar == null) {
            return null;
        }
        return new JSONObject().putOpt("clids", Bm.e(aVar.b())).putOpt("source", aVar.a().a());
    }
}
