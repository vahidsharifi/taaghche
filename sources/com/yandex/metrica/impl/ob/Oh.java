package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.messaging.Constants;
import com.yandex.metrica.impl.ob.C0265b2;
import com.yandex.metrica.impl.ob.C0605og;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Oh {
    private static final Map<C0605og.e.b.a, String> a = Collections.unmodifiableMap(new a());
    private static final Map<C0265b2.d, String> b = Collections.unmodifiableMap(new b());

    public class a extends HashMap<C0605og.e.b.a, String> {
        public a() {
            put(C0605og.e.b.a.COMPLETE, "complete");
            put(C0605og.e.b.a.ERROR, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
            put(C0605og.e.b.a.OFFLINE, "offline");
            put(C0605og.e.b.a.INCOMPATIBLE_NETWORK_TYPE, "incompatible_network_type");
        }
    }

    public class b extends HashMap<C0265b2.d, String> {
        public b() {
            put(C0265b2.d.WIFI, "wifi");
            put(C0265b2.d.CELL, "cell");
            put(C0265b2.d.OFFLINE, "offline");
            put(C0265b2.d.UNDEFINED, "undefined");
        }
    }

    public String a(@NonNull C0605og.e.b bVar) {
        String str;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("id", bVar.d().a);
            jSONObject.putOpt("url", bVar.d().b);
            jSONObject.putOpt("status", a.get(bVar.h()));
            jSONObject.putOpt("code", bVar.f());
            if (!U2.a(bVar.e())) {
                jSONObject.putOpt(TtmlNode.TAG_BODY, Base64.encodeToString(bVar.e(), 0));
            } else if (!U2.a(bVar.b())) {
                jSONObject.putOpt(TtmlNode.TAG_BODY, Base64.encodeToString(bVar.b(), 0));
            }
            jSONObject.putOpt("headers", a(bVar.g()));
            Throwable thC = bVar.c();
            if (thC != null) {
                str = thC.toString() + "\n" + Log.getStackTraceString(thC);
            } else {
                str = null;
            }
            jSONObject.putOpt(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str);
            jSONObject.putOpt("network_type", b.get(bVar.a()));
            return jSONObject.toString();
        } catch (Throwable th) {
            return th.toString();
        }
    }

    @Nullable
    private JSONObject a(@Nullable Map<String, List<String>> map) throws JSONException {
        if (U2.b(map)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!U2.b(entry.getValue())) {
                List<String> value = entry.getValue();
                if (value.size() > 10) {
                    ArrayList arrayList = new ArrayList(10);
                    for (int i = 0; i < 10; i++) {
                        arrayList.add(value.get(i));
                    }
                    value = arrayList;
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str : value) {
                    if (!TextUtils.isEmpty(str)) {
                        arrayList2.add(U2.a(str, 100));
                    }
                }
                jSONObject.putOpt(key, TextUtils.join(",", arrayList2));
            }
        }
        return jSONObject;
    }
}
