package com.yandex.metrica.impl.ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.R0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.md, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0552md implements T0 {

    @NonNull
    private Ad a;

    @NonNull
    private C0577nd b;

    @NonNull
    private final List<C0627pd<?>> c;

    @NonNull
    private final InterfaceC0250ad<Hc> d;

    @NonNull
    private final InterfaceC0250ad<Hc> e;

    @NonNull
    private final InterfaceC0250ad<Hc> f;

    @NonNull
    private final InterfaceC0250ad<Mc> g;

    @NonNull
    private final R0 h;
    private boolean i;

    public C0552md(@NonNull C0577nd c0577nd, @NonNull Ad ad) {
        this(c0577nd, ad, P0.i().u());
    }

    @Override // com.yandex.metrica.impl.ob.T0
    public void a() {
        if (this.i) {
            Iterator<C0627pd<?>> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
        }
    }

    @Nullable
    public Location b() {
        if (this.i) {
            return this.a.a();
        }
        return null;
    }

    public void c() {
        if (this.i) {
            this.h.a();
            Iterator<C0627pd<?>> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public void d() {
        this.h.c();
        Iterator<C0627pd<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    private C0552md(@NonNull C0577nd c0577nd, @NonNull Ad ad, @NonNull L9 l9) {
        this(c0577nd, ad, new Pc(c0577nd, l9), new Vc(c0577nd, l9), new C0801wd(c0577nd), new Oc(c0577nd, l9, ad), new R0.c());
    }

    @VisibleForTesting
    public C0552md(@NonNull C0577nd c0577nd, @NonNull Ad ad, @NonNull AbstractC0880zc abstractC0880zc, @NonNull AbstractC0880zc abstractC0880zc2, @NonNull C0801wd c0801wd, @NonNull Oc oc, @NonNull R0.c cVar) {
        Hc hc;
        Hc hc2;
        Hc hc3;
        this.b = c0577nd;
        Xc xc = c0577nd.c;
        Mc mc = null;
        if (xc != null) {
            this.i = xc.g;
            Hc hc4 = xc.n;
            hc2 = xc.o;
            hc3 = xc.p;
            mc = xc.q;
            hc = hc4;
        } else {
            hc = null;
            hc2 = null;
            hc3 = null;
        }
        this.a = ad;
        C0627pd<Hc> c0627pdA = abstractC0880zc.a(ad, hc2);
        C0627pd<Hc> c0627pdA2 = abstractC0880zc2.a(ad, hc);
        C0627pd<Hc> c0627pdA3 = c0801wd.a(ad, hc3);
        C0627pd<Mc> c0627pdA4 = oc.a(mc);
        this.c = Arrays.asList(c0627pdA, c0627pdA2, c0627pdA3, c0627pdA4);
        this.d = c0627pdA2;
        this.e = c0627pdA;
        this.f = c0627pdA3;
        this.g = c0627pdA4;
        R0 r0A = cVar.a(this.b.a.b, this, this.a.b());
        this.h = r0A;
        this.a.b().a(r0A);
    }

    public void a(@NonNull Ti ti) {
        this.a.a(ti);
    }

    public void a(@Nullable Xc xc) {
        this.i = xc != null && xc.g;
        this.a.a(xc);
        ((C0627pd) this.d).a(xc == null ? null : xc.n);
        ((C0627pd) this.e).a(xc == null ? null : xc.o);
        ((C0627pd) this.f).a(xc == null ? null : xc.p);
        ((C0627pd) this.g).a(xc != null ? xc.q : null);
        a();
    }
}
