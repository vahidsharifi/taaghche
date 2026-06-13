package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.v6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0769v6 {

    @NonNull
    private final C0369f4 a;

    @NonNull
    private final C0744u6 b;

    @NonNull
    private final a c;

    @NonNull
    private final K0 d;

    @NonNull
    private final InterfaceC0595o6<C0645q6> e;

    @NonNull
    private final InterfaceC0595o6<C0645q6> f;

    @Nullable
    private C0620p6 g;

    @Nullable
    private b h;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.v6$a */
    public interface a {
        void a(@NonNull C0489k0 c0489k0, @NonNull C0794w6 c0794w6);
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.v6$b */
    public enum b {
        EMPTY,
        BACKGROUND,
        FOREGROUND
    }

    public C0769v6(@NonNull C0369f4 c0369f4, @NonNull C0744u6 c0744u6, @NonNull a aVar) {
        this(c0369f4, c0744u6, aVar, new C0570n6(c0369f4, c0744u6), new C0545m6(c0369f4, c0744u6), new K0(c0369f4.g()));
    }

    private void e(@NonNull C0489k0 c0489k0) {
        if (this.h == null) {
            C0620p6 c0620p6B = ((AbstractC0520l6) this.e).b();
            if (a(c0620p6B, c0489k0)) {
                this.g = c0620p6B;
                this.h = b.FOREGROUND;
                return;
            }
            C0620p6 c0620p6B2 = ((AbstractC0520l6) this.f).b();
            if (a(c0620p6B2, c0489k0)) {
                this.g = c0620p6B2;
                this.h = b.BACKGROUND;
            } else {
                this.g = null;
                this.h = b.EMPTY;
            }
        }
    }

    public synchronized long a() {
        C0620p6 c0620p6;
        c0620p6 = this.g;
        return c0620p6 == null ? 10000000000L : c0620p6.c() - 1;
    }

    @NonNull
    public C0794w6 b(@NonNull C0489k0 c0489k0) {
        return a(c(c0489k0), c0489k0.e());
    }

    @NonNull
    public synchronized C0620p6 c(@NonNull C0489k0 c0489k0) {
        e(c0489k0);
        b bVar = this.h;
        b bVar2 = b.EMPTY;
        if (bVar != bVar2 && !a(this.g, c0489k0)) {
            this.h = bVar2;
            this.g = null;
        }
        int iOrdinal = this.h.ordinal();
        if (iOrdinal == 1) {
            this.g.c(c0489k0.e());
            return this.g;
        }
        if (iOrdinal == 2) {
            return this.g;
        }
        this.h = b.BACKGROUND;
        long jE = c0489k0.e();
        C0620p6 c0620p6A = ((AbstractC0520l6) this.f).a(new C0645q6(jE, c0489k0.f()));
        if (this.a.w().k()) {
            this.c.a(C0489k0.a(c0489k0, this.d), a(c0620p6A, c0489k0.e()));
        } else if (c0489k0.n() == EnumC0490k1.EVENT_TYPE_FIRST_ACTIVATION.b()) {
            this.c.a(c0489k0, a(c0620p6A, jE));
            this.c.a(C0489k0.a(c0489k0, this.d), a(c0620p6A, jE));
        }
        this.g = c0620p6A;
        return c0620p6A;
    }

    public synchronized void d(@NonNull C0489k0 c0489k0) {
        e(c0489k0);
        int iOrdinal = this.h.ordinal();
        if (iOrdinal == 0) {
            this.g = a(c0489k0);
        } else if (iOrdinal == 1) {
            b(this.g, c0489k0);
            this.g = a(c0489k0);
        } else if (iOrdinal == 2) {
            if (a(this.g, c0489k0)) {
                this.g.c(c0489k0.e());
            } else {
                this.g = a(c0489k0);
            }
        }
    }

    @NonNull
    public C0794w6 f(@NonNull C0489k0 c0489k0) {
        C0620p6 c0620p6B;
        if (this.h == null) {
            c0620p6B = ((AbstractC0520l6) this.e).b();
            if (c0620p6B == null ? false : c0620p6B.b(c0489k0.e())) {
                c0620p6B = ((AbstractC0520l6) this.f).b();
                if (c0620p6B != null ? c0620p6B.b(c0489k0.e()) : false) {
                    c0620p6B = null;
                }
            }
        } else {
            c0620p6B = this.g;
        }
        if (c0620p6B != null) {
            return new C0794w6().c(c0620p6B.c()).a(c0620p6B.e()).b(c0620p6B.d()).a(c0620p6B.f());
        }
        long jF = c0489k0.f();
        long jA = this.b.a();
        C0721t8 c0721t8I = this.a.i();
        EnumC0874z6 enumC0874z6 = EnumC0874z6.BACKGROUND;
        c0721t8I.a(jA, enumC0874z6, jF);
        return new C0794w6().c(jA).a(enumC0874z6).a(0L).b(0L);
    }

    public synchronized void g(@NonNull C0489k0 c0489k0) {
        c(c0489k0).a(false);
        b bVar = this.h;
        b bVar2 = b.EMPTY;
        if (bVar != bVar2) {
            b(this.g, c0489k0);
        }
        this.h = bVar2;
    }

    @NonNull
    private C0620p6 a(@NonNull C0489k0 c0489k0) {
        long jE = c0489k0.e();
        C0620p6 c0620p6A = ((AbstractC0520l6) this.e).a(new C0645q6(jE, c0489k0.f()));
        this.h = b.FOREGROUND;
        this.a.l().c();
        this.c.a(C0489k0.a(c0489k0, this.d), a(c0620p6A, jE));
        return c0620p6A;
    }

    private void b(@NonNull C0620p6 c0620p6, @Nullable C0489k0 c0489k0) {
        if (c0620p6.h()) {
            this.c.a(C0489k0.a(c0489k0), new C0794w6().c(c0620p6.c()).a(c0620p6.f()).a(c0620p6.e()).b(c0620p6.b()));
            c0620p6.a(false);
        }
        c0620p6.i();
    }

    @VisibleForTesting
    public C0769v6(@NonNull C0369f4 c0369f4, @NonNull C0744u6 c0744u6, @NonNull a aVar, @NonNull InterfaceC0595o6<C0645q6> interfaceC0595o6, @NonNull InterfaceC0595o6<C0645q6> interfaceC0595o62, @NonNull K0 k0) {
        this.h = null;
        this.a = c0369f4;
        this.c = aVar;
        this.e = interfaceC0595o6;
        this.f = interfaceC0595o62;
        this.b = c0744u6;
        this.d = k0;
    }

    private boolean a(@Nullable C0620p6 c0620p6, @NonNull C0489k0 c0489k0) {
        if (c0620p6 == null) {
            return false;
        }
        if (c0620p6.b(c0489k0.e())) {
            return true;
        }
        b(c0620p6, c0489k0);
        return false;
    }

    @NonNull
    private C0794w6 a(@NonNull C0620p6 c0620p6, long j) {
        return new C0794w6().c(c0620p6.c()).a(c0620p6.e()).b(c0620p6.a(j)).a(c0620p6.f());
    }
}
