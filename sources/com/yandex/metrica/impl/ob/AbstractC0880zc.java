package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0880zc {

    @NonNull
    public final L9 a;

    @NonNull
    public final C0577nd b;

    @NonNull
    public final C0239a2 c;

    @NonNull
    private final Rc d;

    @NonNull
    private final C0800wc e;

    @NonNull
    private final C0825xc f;

    public AbstractC0880zc(@NonNull C0577nd c0577nd, @NonNull L9 l9, @NonNull C0239a2 c0239a2) {
        this.b = c0577nd;
        this.a = l9;
        this.c = c0239a2;
        Rc rcA = a();
        this.d = rcA;
        this.e = new C0800wc(rcA, c());
        this.f = new C0825xc(c0577nd.a.b);
    }

    @NonNull
    public abstract Rc a();

    @NonNull
    public abstract InterfaceC0478je a(@NonNull C0454ie c0454ie);

    @NonNull
    public C0627pd<Hc> a(@NonNull Ad ad, @Nullable Hc hc) {
        Cc cc = this.b.a;
        Context context = cc.a;
        Looper looperB = cc.b.b();
        C0577nd c0577nd = this.b;
        return new C0627pd<>(new Ed(context, looperB, c0577nd.b, a(c0577nd.a.c), b(), new C0502kd(ad)), this.e, new C0850yc(this.d, new Qm()), this.f, hc);
    }

    @NonNull
    public abstract String b();

    @NonNull
    public abstract String c();
}
