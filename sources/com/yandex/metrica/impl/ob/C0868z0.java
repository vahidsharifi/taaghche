package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.T4;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0868z0<C extends T4> extends Q2<C> {

    @NonNull
    private final Z4 e;

    @NonNull
    private final J8 f;

    public C0868z0(@NonNull C c, @NonNull InterfaceC0308cj interfaceC0308cj, @NonNull Z4 z4, @NonNull J8 j8) {
        super(c, interfaceC0308cj);
        this.e = z4;
        this.f = j8;
    }

    public void a(@NonNull C0489k0 c0489k0) {
        if (this.c) {
            return;
        }
        synchronized (this.b) {
            if (!this.c) {
                f();
            }
        }
        V4 v4 = new V4(e(), c0489k0, this.e, this.f);
        R1 r1L = P0.i().l();
        if (r1L != null) {
            r1L.b(v4);
        }
    }
}
