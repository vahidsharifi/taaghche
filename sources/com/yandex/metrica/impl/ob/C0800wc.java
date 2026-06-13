package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0800wc extends Fd<Hc> {

    @NonNull
    private final String c;

    public C0800wc(@NonNull Rc rc, @NonNull String str) {
        this(rc, str, new R2());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0775vc
    public boolean a(@NonNull Object obj) {
        Gc gc = ((Hc) obj).b;
        return gc != null && a(gc.b);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0775vc
    public boolean b(@NonNull Object obj) {
        return ((Hc) obj).a.a;
    }

    @VisibleForTesting
    public C0800wc(@NonNull Rc rc, @NonNull String str, @NonNull R2 r2) {
        super(rc, r2);
        this.c = str;
    }

    @Override // com.yandex.metrica.impl.ob.Fd
    @NonNull
    public String a() {
        return this.c;
    }
}
