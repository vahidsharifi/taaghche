package com.yandex.metrica.impl.ob;

import androidx.annotation.Nullable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class Om implements InterfaceC0238a1 {
    private volatile long a;
    private L9 b;
    private Rm c;

    public static class b {
        public static Om a = new Om();
    }

    public static Om c() {
        return b.a;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0238a1
    public synchronized long a() {
        return this.a;
    }

    public synchronized void b() {
        this.b.c(false);
        this.b.d();
    }

    public synchronized void d() {
        L9 l9U = P0.i().u();
        Qm qm = new Qm();
        this.b = l9U;
        this.a = l9U.b(0);
        this.c = qm;
    }

    public synchronized boolean e() {
        return this.b.a(true);
    }

    private Om() {
    }

    public synchronized void a(long j, @Nullable Long l) {
        this.a = (j - this.c.a()) / 1000;
        boolean z = true;
        if (this.b.a(true)) {
            if (l != null) {
                long jAbs = Math.abs(j - this.c.a());
                L9 l9 = this.b;
                if (jAbs <= TimeUnit.SECONDS.toMillis(l.longValue())) {
                    z = false;
                }
                l9.c(z);
            } else {
                this.b.c(false);
            }
        }
        this.b.l(this.a);
        this.b.d();
    }
}
