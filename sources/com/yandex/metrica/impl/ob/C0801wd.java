package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0801wd {

    @NonNull
    public final C0577nd a;

    @NonNull
    private final C0239a2 b;

    @NonNull
    private final C0726td c;

    public C0801wd(@NonNull C0577nd c0577nd) {
        this(c0577nd, new C0239a2());
    }

    @NonNull
    private C0726td a() {
        return new C0726td();
    }

    @VisibleForTesting
    public C0801wd(@NonNull C0577nd c0577nd, @NonNull C0239a2 c0239a2) {
        this.a = c0577nd;
        this.b = c0239a2;
        this.c = a();
    }

    @NonNull
    public C0627pd<Hc> a(@NonNull Ad ad, @Nullable Hc hc) {
        Cc cc = this.a.a;
        Context context = cc.a;
        Looper looperB = cc.b.b();
        C0577nd c0577nd = this.a;
        return new C0627pd<>(new Ed(context, looperB, c0577nd.b, this.b.c(c0577nd.a.c), "passive", new C0502kd(ad)), this.c, new C0776vd(), new C0751ud(), hc);
    }
}
