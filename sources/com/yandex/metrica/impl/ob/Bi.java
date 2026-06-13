package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.IParamsCallback;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface Bi {
    void a(@NonNull IParamsCallback.Reason reason, Map<String, C0391g1> map);

    void onReceive(Map<String, C0391g1> map);
}
