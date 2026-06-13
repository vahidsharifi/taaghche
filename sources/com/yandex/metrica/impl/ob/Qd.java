package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Xf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Qd {

    @NonNull
    private final C8 a;

    @NonNull
    private final B8 b;

    @NonNull
    private final Nd c;

    @NonNull
    private final Ld d;

    public Qd(@NonNull Context context) {
        this(Ta.a(context).f(), Ta.a(context).e(), new Fc(context), new Md(), new Kd());
    }

    public Pd a(int i) {
        Map<Long, String> mapA = this.a.a(i);
        Map<Long, String> mapA2 = this.b.a(i);
        Xf xf = new Xf();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = (LinkedHashMap) mapA;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Xf.b bVarA = this.c.a(((Long) entry.getKey()).longValue(), (String) entry.getValue());
            if (bVarA != null) {
                arrayList.add(bVarA);
            }
        }
        xf.b = (Xf.b[]) arrayList.toArray(new Xf.b[arrayList.size()]);
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) mapA2;
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            Xf.a aVarA = this.d.a(((Long) entry2.getKey()).longValue(), (String) entry2.getValue());
            if (aVarA != null) {
                arrayList2.add(aVarA);
            }
        }
        xf.c = (Xf.a[]) arrayList2.toArray(new Xf.a[arrayList2.size()]);
        return new Pd(mapA.isEmpty() ? -1L : ((Long) Collections.max(linkedHashMap.keySet())).longValue(), mapA2.isEmpty() ? -1L : ((Long) Collections.max(linkedHashMap2.keySet())).longValue(), xf);
    }

    @VisibleForTesting
    public Qd(@NonNull C8 c8, @NonNull B8 b8, @NonNull Fc fc, @NonNull Md md, @NonNull Kd kd) {
        this(c8, b8, new Nd(fc, md), new Ld(fc, kd));
    }

    @VisibleForTesting
    public Qd(@NonNull C8 c8, @NonNull B8 b8, @NonNull Nd nd, @NonNull Ld ld) {
        this.a = c8;
        this.b = b8;
        this.c = nd;
        this.d = ld;
    }

    public void a(Pd pd) {
        long j = pd.a;
        if (j >= 0) {
            this.a.c(j);
        }
        long j2 = pd.b;
        if (j2 >= 0) {
            this.b.c(j2);
        }
    }
}
