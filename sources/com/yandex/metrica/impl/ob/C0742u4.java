package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0394g4;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0742u4 {

    @NonNull
    private final J9 a;

    @NonNull
    private final J8 b;

    @NonNull
    private C0769v6 c;

    @NonNull
    private C0721t8 d;

    @NonNull
    private final C0612on e;

    @NonNull
    private final A f;

    @NonNull
    private final C0444i4 g;

    @NonNull
    private a h;

    @NonNull
    private final Rm i;
    private final int j;
    private long k;
    private long l;
    private int m;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u4$a */
    public interface a {
    }

    @VisibleForTesting
    public C0742u4(@NonNull J9 j9, @NonNull J8 j8, @NonNull C0769v6 c0769v6, @NonNull C0721t8 c0721t8, @NonNull A a2, @NonNull C0612on c0612on, int i, @NonNull a aVar, @NonNull C0444i4 c0444i4, @NonNull Rm rm) {
        this.a = j9;
        this.b = j8;
        this.c = c0769v6;
        this.d = c0721t8;
        this.f = a2;
        this.e = c0612on;
        this.j = i;
        this.g = c0444i4;
        this.i = rm;
        this.h = aVar;
        this.k = j9.b(0L);
        this.l = j9.l();
        this.m = j9.i();
    }

    public void a(C0489k0 c0489k0) {
        this.c.c(c0489k0);
    }

    public void b(C0489k0 c0489k0) {
        a(c0489k0, this.c.b(c0489k0));
    }

    public void c(C0489k0 c0489k0) {
        a(c0489k0, this.c.b(c0489k0));
        int i = this.j;
        this.m = i;
        this.a.a(i).d();
    }

    public void d(C0489k0 c0489k0) {
        a(c0489k0, this.c.b(c0489k0));
        long jB = this.i.b();
        this.k = jB;
        this.a.c(jB).d();
    }

    public void e(C0489k0 c0489k0) {
        a(c0489k0, this.c.b(c0489k0));
        long jB = this.i.b();
        this.l = jB;
        this.a.e(jB).d();
    }

    public void f(@NonNull C0489k0 c0489k0) {
        a(c0489k0, this.c.f(c0489k0));
    }

    @VisibleForTesting
    public void a(@NonNull C0489k0 c0489k0, @NonNull C0794w6 c0794w6) {
        if (TextUtils.isEmpty(c0489k0.o())) {
            c0489k0.e(this.a.n());
        }
        c0489k0.d(this.a.m());
        c0489k0.a(Integer.valueOf(this.b.e()));
        this.d.a(this.e.a(c0489k0).a(c0489k0), c0489k0.n(), c0794w6, this.f.a(), this.g);
        ((C0394g4.a) this.h).a.g();
    }

    public void b() {
        int i = this.j;
        this.m = i;
        this.a.a(i).d();
    }

    public boolean c() {
        return this.m < this.j;
    }

    public boolean d() {
        return this.i.b() - this.k > C0694s6.a;
    }

    public long a() {
        return this.l;
    }
}
