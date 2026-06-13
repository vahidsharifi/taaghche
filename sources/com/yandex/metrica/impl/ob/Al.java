package com.yandex.metrica.impl.ob;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
class Al {

    @NonNull
    private final InterfaceC0734tl a;

    @NonNull
    private final El b;

    public Al(@NonNull InterfaceC0734tl interfaceC0734tl, @NonNull El el) {
        this.a = interfaceC0734tl;
        this.b = el;
    }

    public boolean a(@NonNull Activity activity, @NonNull C0362em c0362em) {
        Bundle bundleA = this.a.a(activity);
        return this.b.a(bundleA == null ? null : bundleA.getString("yandex:ads:context"), c0362em);
    }
}
