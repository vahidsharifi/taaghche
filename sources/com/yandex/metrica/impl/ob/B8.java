package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class B8 extends AbstractC0671r8 {
    public B8(@NonNull C0796w8 c0796w8) {
        this(c0796w8, P0.i().y().a());
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0671r8
    public long a() {
        return f().d();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0671r8
    public void b(long j) {
        f().a(j);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0671r8
    @NonNull
    public String e() {
        return "lbs_dat";
    }

    @VisibleForTesting
    public B8(@NonNull C0796w8 c0796w8, @NonNull I8 i8) {
        super(c0796w8, i8);
    }
}
