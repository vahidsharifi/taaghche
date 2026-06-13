package com.webengage.sdk.android;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class m {
    public Map<String, String> a;

    public m() {
        this.a = null;
        HashMap map = new HashMap();
        this.a = map;
        map.put("utm_campaign", n0.B.toString());
        this.a.put("utm_source", n0.C.toString());
        this.a.put("utm_medium", n0.D.toString());
        this.a.put("utm_term", n0.E.toString());
        this.a.put("utm_content", n0.F.toString());
        this.a.put("gclid", n0.G.toString());
    }

    public Map<String, Object> a(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split("&")) {
            String[] strArrSplit = str2.split("=");
            if (this.a.containsKey(strArrSplit[0]) && strArrSplit.length > 1) {
                map.put(this.a.get(strArrSplit[0]), strArrSplit[1]);
            }
        }
        return map;
    }
}
