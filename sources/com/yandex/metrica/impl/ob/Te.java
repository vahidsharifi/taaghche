package com.yandex.metrica.impl.ob;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class Te implements InterfaceC0629pf {

    @NonNull
    private final C0612on a;

    public Te() {
        this(new C0612on());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0629pf
    @NonNull
    public byte[] a(@NonNull C0252af c0252af, @NonNull C0556mh c0556mh) {
        byte[] bArrDecode = new byte[0];
        String str = c0252af.b;
        if (str != null) {
            try {
                bArrDecode = Base64.decode(str, 0);
            } catch (Throwable unused) {
            }
        }
        return this.a.a(c0252af.r).a(bArrDecode);
    }

    @VisibleForTesting
    public Te(@NonNull C0612on c0612on) {
        this.a = c0612on;
    }
}
