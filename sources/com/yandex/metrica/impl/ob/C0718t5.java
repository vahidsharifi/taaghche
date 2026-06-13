package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.IReporter;
import java.util.HashMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.t5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0718t5 extends AbstractC0693s5 {

    @NonNull
    private final IReporter b;

    public C0718t5(@NonNull C0369f4 c0369f4, @NonNull IReporter iReporter) {
        super(c0369f4);
        this.b = iReporter;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0569n5
    public boolean a(@NonNull C0489k0 c0489k0) {
        Z6 z6A = Z6.a(c0489k0.n());
        HashMap map = new HashMap();
        map.put("type", z6A.a);
        map.put("delivery_method", z6A.b);
        this.b.reportEvent("crash_saved", map);
        return false;
    }
}
