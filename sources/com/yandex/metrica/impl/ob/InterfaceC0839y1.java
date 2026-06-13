package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.yandex.metrica.MetricaService;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0839y1 extends O1 {
    void a(int i, Bundle bundle);

    void a(@NonNull Bundle bundle);

    void a(@NonNull MetricaService.e eVar);

    @Deprecated
    void a(String str, int i, String str2, Bundle bundle);

    void b(@NonNull Bundle bundle);

    void reportData(Bundle bundle);
}
