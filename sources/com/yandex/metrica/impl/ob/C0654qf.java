package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0654qf implements InterfaceC0629pf {

    @NonNull
    private final Ze a;

    public C0654qf() {
        this(new Ze());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0629pf
    @NonNull
    public byte[] a(@NonNull C0252af c0252af, @NonNull C0556mh c0556mh) {
        if (!c0556mh.U() && !TextUtils.isEmpty(c0252af.b)) {
            try {
                JSONObject jSONObject = new JSONObject(c0252af.b);
                jSONObject.remove("preloadInfo");
                c0252af.b = jSONObject.toString();
            } catch (Throwable unused) {
            }
        }
        return this.a.a(c0252af, c0556mh);
    }

    @VisibleForTesting
    public C0654qf(@NonNull Ze ze) {
        this.a = ze;
    }
}
