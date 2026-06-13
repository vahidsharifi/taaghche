package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0327dc;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0700sc {
    public static final Map<String, C0327dc.a> a;

    static {
        HashMap map = new HashMap();
        map.put("google", C0327dc.a.GOOGLE);
        map.put("huawei", C0327dc.a.HMS);
        map.put("yandex", C0327dc.a.YANDEX);
        a = Collections.unmodifiableMap(map);
    }
}
