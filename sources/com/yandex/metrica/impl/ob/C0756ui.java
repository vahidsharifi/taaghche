package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.P3;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ui, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0756ui {
    public boolean a(@Nullable Map<String, String> map, @NonNull Ti ti, @NonNull Q q) {
        Map<String, String> mapB = q.a(new P3.a(map, E0.APP)).b();
        if (U2.b(mapB)) {
            return true;
        }
        return mapB.equals(Bm.a(ti.v()));
    }
}
