package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class Vd implements Xd {
    private long a;
    private int b;

    @NonNull
    private final Wd c;

    @Nullable
    private final Fi d;

    @NonNull
    private final R2 e;

    @NonNull
    private final Rm f;

    public Vd(@NonNull Wd wd, @Nullable Fi fi2) {
        this(wd, fi2, new R2(), new Qm());
    }

    private void b() {
        this.b = this.c.b();
        this.a = this.c.a();
    }

    @Override // com.yandex.metrica.impl.ob.Xd
    public boolean a() {
        Fi fi2 = this.d;
        if (fi2 != null) {
            long j = this.a;
            if (j != 0) {
                R2 r2 = this.e;
                int i = ((1 << (this.b - 1)) - 1) * fi2.b;
                int i2 = fi2.a;
                if (i > i2) {
                    i = i2;
                }
                return r2.b(j, i, "last send attempt");
            }
        }
        return true;
    }

    public void c() {
        this.b = 1;
        this.a = 0L;
        this.c.a(1);
        this.c.a(this.a);
    }

    public void d() {
        long jB = this.f.b();
        this.a = jB;
        this.b++;
        this.c.a(jB);
        this.c.a(this.b);
    }

    @VisibleForTesting
    public Vd(@NonNull Wd wd, @Nullable Fi fi2, @NonNull R2 r2, @NonNull Rm rm) {
        this.d = fi2;
        this.c = wd;
        this.e = r2;
        this.f = rm;
        b();
    }
}
