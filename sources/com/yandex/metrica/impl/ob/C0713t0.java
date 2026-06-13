package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0763v0;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0713t0 implements S1<C0763v0.a> {

    @NonNull
    private final C0763v0 a;

    public C0713t0() {
        this(new C0763v0());
    }

    @Override // com.yandex.metrica.impl.ob.S1
    @Nullable
    public C0763v0.a a(int i, @Nullable byte[] bArr, @Nullable Map map) {
        if (200 == i) {
            this.a.getClass();
            try {
                if (!U2.a(bArr)) {
                    return new C0763v0.a(new JSONObject(new String(bArr, "UTF-8")).optString("status"));
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @VisibleForTesting
    public C0713t0(@NonNull C0763v0 c0763v0) {
        this.a = c0763v0;
    }
}
