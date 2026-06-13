package defpackage;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class pz2 {
    public final l4 a;
    public final oz2 b;
    public final wt0 c;
    public List<Proxy> d;
    public int e;
    public List<InetSocketAddress> f = Collections.emptyList();
    public final List<nz2> g = new ArrayList();

    public static final class a {
        public final List<nz2> a;
        public int b = 0;

        public a(List<nz2> list) {
            this.a = list;
        }

        public final boolean a() {
            return this.b < this.a.size();
        }
    }

    public pz2(l4 l4Var, oz2 oz2Var, bu buVar, wt0 wt0Var) {
        this.d = Collections.emptyList();
        this.a = l4Var;
        this.b = oz2Var;
        this.c = wt0Var;
        tf1 tf1Var = l4Var.a;
        Proxy proxy = l4Var.h;
        if (proxy != null) {
            this.d = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = l4Var.g.select(tf1Var.t());
            this.d = (listSelect == null || listSelect.isEmpty()) ? ps3.q(Proxy.NO_PROXY) : ps3.p(listSelect);
        }
        this.e = 0;
    }

    public final void a(nz2 nz2Var, IOException iOException) {
        l4 l4Var;
        ProxySelector proxySelector;
        if (nz2Var.b.type() != Proxy.Type.DIRECT && (proxySelector = (l4Var = this.a).g) != null) {
            proxySelector.connectFailed(l4Var.a.t(), nz2Var.b.address(), iOException);
        }
        oz2 oz2Var = this.b;
        synchronized (oz2Var) {
            oz2Var.a.add(nz2Var);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<nz2>] */
    public final boolean b() {
        return c() || !this.g.isEmpty();
    }

    public final boolean c() {
        return this.e < this.d.size();
    }
}
