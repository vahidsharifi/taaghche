package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class Hj {

    @NonNull
    private final Fj a;

    @NonNull
    private final C0338dn b;

    @NonNull
    private final Jj c;

    @NonNull
    private final Gj d;

    @VisibleForTesting
    public Hj(@NonNull Fj fj, @NonNull Gj gj, @NonNull C0338dn c0338dn, @NonNull Jj jj) {
        this.a = fj;
        this.d = gj;
        this.b = c0338dn;
        this.c = jj;
    }

    @NonNull
    public C0391g1 a() {
        String strA;
        try {
            this.b.a();
            strA = this.c.a();
            try {
                if (TextUtils.isEmpty(strA)) {
                    strA = this.a.a();
                    if (!TextUtils.isEmpty(strA) || this.d.a()) {
                        strA = this.c.a(strA);
                    }
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            strA = null;
        }
        this.b.b();
        return strA == null ? new C0391g1(null, EnumC0341e1.UNKNOWN, "Uuid must be obtained via async API YandexMetricaInternal#requestStartupIdentifiers(@NonNull Context context, @NonNull IIdentifierCallback callback,@NonNull String... identifiers)") : new C0391g1(strA, EnumC0341e1.OK, null);
    }
}
