package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yandex.metrica.CounterConfiguration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class D2 {

    @NonNull
    private final E2 a;

    @NonNull
    private final Context b;

    @NonNull
    private final Map<String, C2> c = new HashMap();

    public D2(@NonNull Context context, @NonNull E2 e2) {
        this.b = context;
        this.a = e2;
    }

    @NonNull
    public synchronized C2 a(@NonNull String str, @NonNull CounterConfiguration.b bVar) {
        C2 c2;
        c2 = this.c.get(str);
        if (c2 == null) {
            c2 = new C2(str, this.b, bVar, this.a);
            this.c.put(str, c2);
        }
        return c2;
    }
}
