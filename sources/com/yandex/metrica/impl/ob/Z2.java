package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Z2 {

    @Nullable
    public final String a;

    @Nullable
    public final String b;
    public final boolean c;
    public final int d;

    @Nullable
    public final Long e;

    public Z2(@Nullable String str, @Nullable String str2, boolean z, int i, @Nullable Long l) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = l;
    }

    @NonNull
    public static JSONArray a(@Nullable Collection<Z2> collection) {
        JSONArray jSONArray = new JSONArray();
        if (collection != null) {
            for (Z2 z2 : collection) {
                z2.getClass();
                JSONObject jSONObjectPut = null;
                try {
                    jSONObjectPut = new JSONObject().put("mac", z2.a).put("ssid", z2.b).put("signal_strength", z2.d).put("is_connected", z2.c).put("last_visible_offset_seconds", z2.e);
                } catch (Throwable unused) {
                }
                if (jSONObjectPut != null) {
                    jSONArray.put(jSONObjectPut);
                }
            }
        }
        return jSONArray;
    }
}
