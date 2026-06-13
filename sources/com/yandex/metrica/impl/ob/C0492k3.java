package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0492k3 {

    @NonNull
    private final Sm a;
    private Boolean b;

    @Nullable
    private InterfaceC0290c1 c;

    @Nullable
    private InterfaceC0316d1 d;

    public C0492k3() {
        this(new Sm());
    }

    public synchronized InterfaceC0290c1 a(@NonNull Context context, @NonNull C0736tn c0736tn) {
        if (this.c == null) {
            if (a(context)) {
                this.c = new Rj(c0736tn.b(), c0736tn.b().a(), c0736tn.a(), new Z());
            } else {
                this.c = new C0467j3(context, c0736tn);
            }
        }
        return this.c;
    }

    @VisibleForTesting
    public C0492k3(@NonNull Sm sm) {
        this.a = sm;
    }

    public synchronized InterfaceC0316d1 a(@NonNull Context context, @NonNull InterfaceC0290c1 interfaceC0290c1) {
        if (this.d == null) {
            if (a(context)) {
                this.d = new Sj();
            } else {
                this.d = new C0567n3(context, interfaceC0290c1);
            }
        }
        return this.d;
    }

    private synchronized boolean a(@NonNull Context context) {
        if (this.b == null) {
            this.b = Boolean.valueOf(!this.a.a(context));
        }
        return this.b.booleanValue();
    }
}
