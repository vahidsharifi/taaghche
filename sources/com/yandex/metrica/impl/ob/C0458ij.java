package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Bm;
import com.yandex.metrica.impl.ob.C0580ng;
import defpackage.w61;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ij, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0458ij {

    @NonNull
    private final C0474ja a;

    public C0458ij() {
        this(new C0474ja());
    }

    public void a(@NonNull C0862yj c0862yj, @NonNull Bm.a aVar) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("diagnostics");
        if (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("functionalities")) == null) {
            return;
        }
        Za za = null;
        Za za2 = null;
        Za za3 = null;
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
                String string = jSONObject.getString(w61.COL_TAG);
                C0474ja c0474ja = this.a;
                C0580ng.e eVar = new C0580ng.e();
                eVar.b = jSONObject.getLong("expiration_timestamp");
                eVar.c = jSONObject.optInt("interval", eVar.c);
                Za zaA = c0474ja.a(eVar);
                if ("activation".equals(string)) {
                    za = zaA;
                } else if ("clids_info".equals(string)) {
                    za2 = zaA;
                } else if ("preload_info".equals(string)) {
                    za3 = zaA;
                }
            } catch (Throwable unused) {
            }
        }
        c0862yj.a(new C0248ab(za, za2, za3));
    }

    @VisibleForTesting
    public C0458ij(@NonNull C0474ja c0474ja) {
        this.a = c0474ja;
    }
}
