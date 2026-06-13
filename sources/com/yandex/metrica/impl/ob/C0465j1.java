package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.core.os.EnvironmentCompat;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0465j1 {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j1$a */
    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    @NonNull
    public static String a(int i) {
        Map<String, Integer> map = A2.a;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue().intValue() == i) {
                arrayList.add(entry.getKey());
            }
        }
        return arrayList.size() == 1 ? (String) arrayList.get(0) : arrayList.size() != 0 ? String.format("One of %s", arrayList) : EnvironmentCompat.MEDIA_UNKNOWN;
    }

    public static boolean a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
