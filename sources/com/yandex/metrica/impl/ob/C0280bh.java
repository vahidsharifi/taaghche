package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.android.installreferrer.api.InstallReferrerClient;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0280bh {

    @NonNull
    private final Pg a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bh$a */
    public class a implements Pg {
        @Override // com.yandex.metrica.impl.ob.Pg
        public void a(@NonNull InterfaceC0254ah interfaceC0254ah) {
            throw new IllegalStateException("No class: com.android.installreferrer.api.InstallReferrerClient");
        }
    }

    public C0280bh(@NonNull Context context, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this(a(context, interfaceExecutorC0786vn));
    }

    public void a(@NonNull InterfaceC0254ah interfaceC0254ah) {
        try {
            this.a.a(interfaceC0254ah);
        } catch (Throwable th) {
            interfaceC0254ah.a(th);
        }
    }

    @VisibleForTesting
    public C0280bh(@NonNull Pg pg) {
        this.a = pg;
    }

    @NonNull
    private static Pg a(@NonNull Context context, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        Vg vg;
        if (B2.a("com.android.installreferrer.api.InstallReferrerClient")) {
            try {
                vg = new Vg(InstallReferrerClient.newBuilder(context).build(), interfaceExecutorC0786vn);
            } catch (Throwable unused) {
                vg = null;
            }
        } else {
            vg = null;
        }
        return vg == null ? new a() : vg;
    }
}
