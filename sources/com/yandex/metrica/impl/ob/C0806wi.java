package com.yandex.metrica.impl.ob;

import defpackage.bq0;
import defpackage.cq0;
import defpackage.ug1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0806wi {
    private Map<String, ? extends List<String>> a;
    private Map<String, ? extends C0391g1> b;
    private C0391g1 c;

    public C0806wi() {
        cq0 cq0Var = cq0.a;
        this.a = cq0Var;
        this.b = cq0Var;
    }

    public final C0391g1 a() {
        return this.c;
    }

    public final Map<String, C0391g1> b() {
        return this.b;
    }

    public final synchronized void a(C0391g1 c0391g1) {
        HashMap map;
        Map linkedHashMap;
        List<String> listB;
        C0391g1 c0391g12 = this.c;
        String str = c0391g12 != null ? c0391g12.a : null;
        if (!(str == null || str.length() == 0)) {
            String str2 = c0391g1.a;
            if (!(str2 == null || str2.length() == 0)) {
            }
        }
        this.c = c0391g1;
        String str3 = c0391g1.a;
        if (str3 == null) {
            map = null;
        } else {
            map = new HashMap();
            try {
                JSONObject jSONObject = new JSONObject(str3);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        List<String> listB2 = Bm.b(new JSONArray(jSONObject.optString(next)));
                        if (listB2 != null) {
                            map.put(next, listB2);
                        }
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        if (map != null) {
            linkedHashMap = new LinkedHashMap(ug1.b(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), new C0391g1(String.valueOf(Bm.b((List<?>) entry.getValue())), c0391g1.b, c0391g1.c));
            }
        } else {
            linkedHashMap = cq0.a;
        }
        this.b = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ug1.b(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            String str4 = ((C0391g1) entry2.getValue()).a;
            if (str4 == null) {
                listB = null;
            } else {
                try {
                    listB = Bm.b(new JSONArray(str4));
                } catch (Throwable unused3) {
                    listB = null;
                }
            }
            if (listB == null) {
                listB = bq0.a;
            }
            linkedHashMap2.put(key, listB);
        }
        this.a = linkedHashMap2;
    }

    public final synchronized void a(List<String> list, Map<String, C0391g1> map) {
        EnumC0341e1 enumC0341e1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : list) {
            List<String> list2 = this.a.get(str);
            if (!(list2 == null || list2.isEmpty())) {
                linkedHashMap.put(str, list2);
            }
        }
        String strB = Bm.b(linkedHashMap);
        C0391g1 c0391g1 = this.c;
        if (c0391g1 == null || (enumC0341e1 = c0391g1.b) == null) {
            enumC0341e1 = EnumC0341e1.UNKNOWN;
        }
        map.put("yandex_mobile_metrica_custom_sdk_hosts", new C0391g1(strB, enumC0341e1, c0391g1 != null ? c0391g1.c : null));
    }
}
