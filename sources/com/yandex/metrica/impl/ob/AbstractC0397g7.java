package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.uy3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0397g7 implements InterfaceC0447i7 {

    @NonNull
    private final a a;

    @Nullable
    private final uy3 b;

    @NonNull
    private final K0 c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g7$a */
    public interface a {
        boolean a(Throwable th);
    }

    public AbstractC0397g7(@NonNull a aVar, @Nullable uy3 uy3Var, @NonNull K0 k0) {
        this.a = aVar;
        this.b = uy3Var;
        this.c = k0;
    }

    public abstract void a(@NonNull C0621p7 c0621p7);

    @Override // com.yandex.metrica.impl.ob.InterfaceC0447i7
    public void a(@Nullable Throwable th, @NonNull C0347e7 c0347e7) {
        if (this.a.a(th)) {
            uy3 uy3Var = this.b;
            if (uy3Var == null || th == null || (th = uy3Var.a()) != null) {
                a(C0646q7.a(th, c0347e7, null, this.c.a(), this.c.b()));
            }
        }
    }
}
