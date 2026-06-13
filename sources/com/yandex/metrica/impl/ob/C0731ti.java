package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.IParamsCallback;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ti, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0731ti implements Bi {
    private static final IIdentifierCallback b = new a();

    @NonNull
    private final AtomicReference<IIdentifierCallback> a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ti$a */
    public class a implements IIdentifierCallback {
        @Override // com.yandex.metrica.IIdentifierCallback
        public void onReceive(Map<String, String> map) {
        }

        @Override // com.yandex.metrica.IIdentifierCallback
        public void onRequestError(IIdentifierCallback.Reason reason) {
        }
    }

    public C0731ti(@NonNull IIdentifierCallback iIdentifierCallback) {
        this.a = new AtomicReference<>(iIdentifierCallback);
    }

    @Override // com.yandex.metrica.impl.ob.Bi
    public void a(@NonNull IParamsCallback.Reason reason, Map<String, C0391g1> map) {
        IIdentifierCallback andSet = this.a.getAndSet(b);
        int iOrdinal = reason.ordinal();
        andSet.onRequestError(iOrdinal != 1 ? iOrdinal != 2 ? IIdentifierCallback.Reason.UNKNOWN : IIdentifierCallback.Reason.INVALID_RESPONSE : IIdentifierCallback.Reason.NETWORK);
    }

    @Override // com.yandex.metrica.impl.ob.Bi
    public void onReceive(Map<String, C0391g1> map) {
        IIdentifierCallback andSet = this.a.getAndSet(b);
        HashMap map2 = new HashMap();
        for (Map.Entry<String, C0391g1> entry : map.entrySet()) {
            map2.put(entry.getKey(), entry.getValue().a);
        }
        andSet.onReceive(map2);
    }
}
