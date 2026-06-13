package com.yandex.metrica.impl.ob;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.in, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0462in implements InterfaceC0587nn {

    @NonNull
    private final C0438hn a;

    public C0462in() {
        this(new C0413gn(P0.i().f()));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    @Override // com.yandex.metrica.impl.ob.InterfaceC0587nn
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.yandex.metrica.impl.ob.C0562mn a(@androidx.annotation.NonNull com.yandex.metrica.impl.ob.C0489k0 r3) {
        /*
            r2 = this;
            java.lang.String r0 = r3.p()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L1e
            java.lang.String r1 = "UTF-8"
            byte[] r0 = r0.getBytes(r1)     // Catch: java.lang.Throwable -> L1e
            com.yandex.metrica.impl.ob.hn r1 = r2.a     // Catch: java.lang.Throwable -> L1e
            byte[] r0 = r1.a(r0)     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto L1e
            r1 = 0
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r1)     // Catch: java.lang.Throwable -> L1e
            goto L1f
        L1e:
            r0 = 0
        L1f:
            com.yandex.metrica.impl.ob.mn r1 = new com.yandex.metrica.impl.ob.mn
            com.yandex.metrica.impl.ob.k0 r3 = r3.f(r0)
            com.yandex.metrica.impl.ob.pn r0 = com.yandex.metrica.impl.ob.EnumC0637pn.AES_VALUE_ENCRYPTION
            r1.<init>(r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0462in.a(com.yandex.metrica.impl.ob.k0):com.yandex.metrica.impl.ob.mn");
    }

    public C0462in(@NonNull C0413gn c0413gn) {
        this(new C0438hn("AES/CBC/PKCS5Padding", c0413gn.b(), c0413gn.a()));
    }

    @VisibleForTesting
    public C0462in(@NonNull C0438hn c0438hn) {
        this.a = c0438hn;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0587nn
    @NonNull
    public byte[] a(@Nullable byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (bArr == null || bArr.length <= 0) {
            return bArr2;
        }
        try {
            byte[] bArrDecode = Base64.decode(bArr, 0);
            C0438hn c0438hn = this.a;
            c0438hn.getClass();
            return c0438hn.a(bArrDecode, 0, bArrDecode.length);
        } catch (Throwable unused) {
            return bArr2;
        }
    }
}
