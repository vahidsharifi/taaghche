package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class Yl implements InterfaceC0635pl {

    @NonNull
    private final Rl a;
    private final Xl b;

    public static class a {
    }

    @VisibleForTesting
    public Yl(@NonNull Rl rl, @NonNull Xl xl) {
        this.a = rl;
        this.b = xl;
        xl.b();
    }

    public void a(boolean z) {
        this.b.a(z);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0635pl
    public void onError(@NonNull String str) {
        this.b.a();
        this.a.onError(str);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0635pl
    public void onResult(@NonNull JSONObject jSONObject) {
        this.b.a();
        this.a.onResult(jSONObject);
    }
}
