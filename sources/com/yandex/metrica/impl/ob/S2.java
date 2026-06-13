package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.a;

/* JADX INFO: loaded from: classes2.dex */
public class S2 {

    @NonNull
    public final String a;

    @NonNull
    public final Y0 b;

    public S2(@NonNull Y0 y0, @NonNull String str) {
        this.b = y0;
        this.a = str;
    }

    @NonNull
    public InterfaceC0264b1 a() {
        return this.b.b().b(new com.yandex.metrica.a(new a.C0115a(this.a)));
    }
}
