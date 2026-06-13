package com.yandex.metrica.impl.ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0826xd {

    @NonNull
    private final C0552md a;

    @NonNull
    private final Sc b;

    @NonNull
    private final Dd c;

    @NonNull
    private final Bc d;

    public C0826xd(@NonNull C0851yd c0851yd) {
        C0881zd c0881zd = new C0881zd(c0851yd.a.a);
        Cc cc = c0851yd.a;
        this(c0851yd, c0881zd, new Dd(cc.a, c0851yd.b, c0851yd.c, c0851yd.d, c0851yd.e, cc.b), new Bc(c0851yd.c, c0851yd.d, c0851yd.e));
    }

    public void a() {
        this.c.a();
    }

    @Nullable
    public Location b() {
        return this.a.b();
    }

    public void c() {
        this.a.a();
        this.b.b();
    }

    public void d() {
        this.a.c();
        this.b.d();
    }

    public void e() {
        this.a.d();
        this.b.e();
    }

    private C0826xd(@NonNull C0851yd c0851yd, @NonNull C0881zd c0881zd, @NonNull Dd dd, @NonNull Bc bc) {
        this(c0851yd, c0881zd, C0577nd.a(c0851yd, dd, bc, c0881zd.a()), dd, bc);
    }

    public void a(@NonNull Ti ti) {
        this.c.a(ti);
        this.a.a(ti);
    }

    public void a(@Nullable Xc xc) {
        this.c.a(xc);
        this.d.a(xc);
        this.a.a(xc);
        this.b.a(xc);
    }

    private C0826xd(@NonNull C0851yd c0851yd, @NonNull C0881zd c0881zd, @NonNull C0577nd c0577nd, @NonNull Dd dd, @NonNull Bc bc) {
        this(c0851yd, c0881zd, c0577nd, new Ad(c0851yd.a.a, c0851yd.c, dd, bc, c0851yd.b.d()), dd, bc);
    }

    private C0826xd(@NonNull C0851yd c0851yd, @NonNull C0881zd c0881zd, @NonNull C0577nd c0577nd, @NonNull Ad ad, @NonNull Dd dd, @NonNull Bc bc) {
        this(c0851yd, new C0552md(c0577nd, ad), new Sc(Tc.a(c0851yd, dd, bc, c0881zd.c(), c0881zd.b())), dd, bc);
    }

    @VisibleForTesting
    public C0826xd(@NonNull C0851yd c0851yd, @NonNull C0552md c0552md, @NonNull Sc sc, @NonNull Dd dd, @NonNull Bc bc) {
        this.a = c0552md;
        this.b = sc;
        this.c = dd;
        this.d = bc;
    }
}
