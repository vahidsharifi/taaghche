package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.R8;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0821x8 {

    @NonNull
    private final HashMap<String, List<String>> a;

    public C0821x8() {
        HashMap<String, List<String>> map = new HashMap<>();
        this.a = map;
        map.put("reports", R8.d.a);
        map.put("sessions", R8.e.a);
        map.put("preferences", R8.c.a);
        map.put("binary_data", R8.b.a);
    }

    @NonNull
    public HashMap<String, List<String>> a() {
        return this.a;
    }
}
