package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0669r6;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0520l6 implements InterfaceC0595o6<C0645q6> {
    private final C0369f4 a;

    @NonNull
    private final C0744u6 b;
    private final C0844y6 c;
    private final C0719t6 d;

    @NonNull
    private final W0 e;

    @NonNull
    private final Qm f;

    public AbstractC0520l6(@NonNull C0369f4 c0369f4, @NonNull C0744u6 c0744u6, @NonNull C0844y6 c0844y6, @NonNull C0719t6 c0719t6, @NonNull W0 w0, @NonNull Qm qm) {
        this.a = c0369f4;
        this.b = c0744u6;
        this.c = c0844y6;
        this.d = c0719t6;
        this.e = w0;
        this.f = qm;
    }

    @NonNull
    public C0620p6 a(@NonNull Object obj) {
        C0645q6 c0645q6 = (C0645q6) obj;
        if (this.c.h()) {
            this.e.reportEvent("create session with non-empty storage");
        }
        C0369f4 c0369f4 = this.a;
        C0844y6 c0844y6 = this.c;
        long jA = this.b.a();
        C0844y6 c0844y6D = this.c.d(jA);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c0844y6D.e(timeUnit.toSeconds(c0645q6.a)).a(c0645q6.a).c(0L).a(true).b();
        this.a.i().a(jA, this.d.b(), timeUnit.toSeconds(c0645q6.b));
        return new C0620p6(c0369f4, c0844y6, a(), new Qm());
    }

    @Nullable
    public final C0620p6 b() {
        if (this.c.h()) {
            return new C0620p6(this.a, this.c, a(), this.f);
        }
        return null;
    }

    @NonNull
    @VisibleForTesting
    public C0669r6 a() {
        C0669r6.b bVarD = new C0669r6.b(this.d).a(this.c.i()).b(this.c.e()).a(this.c.c()).c(this.c.f()).d(this.c.g());
        bVarD.a = this.c.d();
        return new C0669r6(bVarD);
    }
}
