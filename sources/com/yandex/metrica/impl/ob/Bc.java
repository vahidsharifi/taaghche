package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
class Bc {

    @Nullable
    private Xc a;

    @NonNull
    private final C8 b;

    @NonNull
    private final B8 c;

    public Bc(@Nullable Xc xc, @NonNull C8 c8, @NonNull B8 b8) {
        this.a = xc;
        this.b = c8;
        this.c = b8;
    }

    public void a() {
        Xc xc = this.a;
        if (xc != null) {
            long jC = this.b.c();
            int i = xc.f;
            if (jC > ((long) i)) {
                this.b.b((int) (i * 0.1f));
            }
            Xc xc2 = this.a;
            long jC2 = this.c.c();
            int i2 = xc2.f;
            if (jC2 > ((long) i2)) {
                this.c.b((int) (i2 * 0.1f));
            }
        }
    }

    public void a(@Nullable Xc xc) {
        this.a = xc;
    }
}
