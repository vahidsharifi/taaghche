package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public abstract class A4 implements E4 {

    @NonNull
    private final C0667r4 a;

    @NonNull
    private final Gd b;

    public A4(@NonNull Context context, @NonNull C0667r4 c0667r4) {
        this(context, c0667r4, new Gd(C0403gd.a(context), C0266b3.a(context), P0.i().u()));
    }

    @Override // com.yandex.metrica.impl.ob.E4
    public void a(@NonNull C0489k0 c0489k0, @NonNull X3 x3) {
        b(c0489k0, x3);
    }

    @NonNull
    public C0667r4 b() {
        return this.a;
    }

    public abstract void b(@NonNull C0489k0 c0489k0, @NonNull X3 x3);

    @NonNull
    public Gd c() {
        return this.b;
    }

    @Override // com.yandex.metrica.impl.ob.E4
    public void a() {
        this.a.b(this);
        this.b.b(this);
    }

    @VisibleForTesting
    public A4(@NonNull Context context, @NonNull C0667r4 c0667r4, @NonNull Gd gd) {
        context.getApplicationContext();
        this.a = c0667r4;
        this.b = gd;
        c0667r4.a(this);
        gd.a(this);
    }
}
