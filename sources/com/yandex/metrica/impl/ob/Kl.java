package com.yandex.metrica.impl.ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0412gm;

/* JADX INFO: loaded from: classes2.dex */
class Kl {

    @NonNull
    private final C0259am a;

    @NonNull
    private final C0412gm.a b;

    @NonNull
    private final C0285bm c;

    public Kl() {
        this(new C0259am(), new C0412gm.a(), new C0285bm());
    }

    @NonNull
    public Jl a(@NonNull Activity activity, @NonNull C0362em c0362em, @NonNull C0361el c0361el, @NonNull InterfaceC0535ll interfaceC0535ll, boolean z) {
        if (z) {
            return new Jl();
        }
        C0285bm c0285bm = this.c;
        this.b.getClass();
        return c0285bm.a(activity, interfaceC0535ll, c0362em, c0361el, new C0412gm(c0362em, Rh.a()), this.a);
    }

    @VisibleForTesting
    public Kl(@NonNull C0259am c0259am, @NonNull C0412gm.a aVar, @NonNull C0285bm c0285bm) {
        this.a = c0259am;
        this.b = aVar;
        this.c = c0285bm;
    }
}
