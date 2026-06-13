package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.R0;
import com.yandex.metrica.impl.ob.Zc;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public class Sc {

    @NonNull
    private final Tc a;

    @NonNull
    private final Uc b;

    @NonNull
    private final Qm c;

    @Nullable
    private Xc d;

    @NonNull
    private final M e;

    @NonNull
    private final C0266b3 f;

    @NonNull
    private final Jd g;

    @NonNull
    private final E h;
    private boolean i;
    private final Runnable j;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Sc.this.b();
            Sc.this.c();
        }
    }

    public class b implements Zj {
        public final /* synthetic */ Wc a;

        public b(Sc sc, Wc wc) {
            this.a = wc;
        }

        @Override // com.yandex.metrica.impl.ob.Zj
        public void a(Collection<Yj> collection) {
            this.a.a(Bm.a(collection));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Sc(@NonNull Tc tc) {
        Context context = tc.a.a;
        Xc xc = tc.e;
        this(tc, new Jd(context, xc == null ? null : xc.m));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        Xc xc = this.d;
        if (xc != null) {
            long j = xc.h;
            if (j > 0) {
                this.a.a.b.a(this.j, j);
            }
        }
    }

    public void b() {
        Wc wc = new Wc();
        this.c.getClass();
        wc.b(System.currentTimeMillis());
        this.c.getClass();
        wc.a(SystemClock.elapsedRealtime());
        this.g.b();
        wc.b(Z2.a(this.f.a().a()));
        this.a.b.a(new b(this, wc));
        wc.a(this.e.b());
        wc.a(Zc.a.a(this.h.c()));
        this.b.a(wc);
        this.a.c.a();
        this.a.d.a();
    }

    public void d() {
        a();
    }

    public void e() {
        this.a.a.b.a(this.j);
    }

    private void a() {
        Xc xc = this.d;
        boolean z = xc != null && xc.i;
        if (this.i != z) {
            this.i = z;
            if (z) {
                c();
            } else {
                this.a.a.b.a(this.j);
            }
        }
    }

    private Sc(@NonNull Tc tc, @NonNull Jd jd) {
        this(tc, new Uc(tc.a.a), new Qm(), P0.i().d(), P0.i().c(), C0266b3.a(tc.a.a), jd, new R0.c());
    }

    public void a(@Nullable Xc xc) {
        this.d = xc;
        this.g.a(xc == null ? null : xc.m);
        a();
    }

    public Sc(@NonNull Tc tc, @NonNull Uc uc, @NonNull Qm qm, @NonNull M m, @NonNull E e, @NonNull C0266b3 c0266b3, @NonNull Jd jd, @NonNull R0.c cVar) {
        this.j = new a();
        this.a = tc;
        this.b = uc;
        this.c = qm;
        this.d = tc.e;
        this.e = m;
        this.h = e;
        this.f = c0266b3;
        this.g = jd;
        c0266b3.a().a(cVar.a(tc.a.b, jd, c0266b3.a()));
    }
}
