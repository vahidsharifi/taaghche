package defpackage;

import defpackage.ag;
import defpackage.bu;
import defpackage.wt0;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes3.dex */
public final class qb2 implements Cloneable, bu.a {
    public static final List<sl2> G = ps3.q(sl2.HTTP_2, sl2.HTTP_1_1);
    public static final List<c80> H = ps3.q(c80.e, c80.f);
    public final boolean A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final nl0 a;
    public final Proxy b;
    public final List<sl2> c;
    public final List<c80> d;
    public final List<nj1> e;
    public final List<nj1> f;
    public final wt0.b g;
    public final ProxySelector h;
    public final ga0 i;
    public final qj1 j;
    public final SocketFactory k;
    public final SSLSocketFactory l;
    public final tj1 m;
    public final HostnameVerifier n;
    public final py o;
    public final ag p;
    public final ag q;
    public final b80 r;
    public final em0 s;
    public final boolean y;
    public final boolean z;

    public class a extends oj1 {
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final Socket a(b80 b80Var, l4 l4Var, if3 if3Var) {
            for (vq2 vq2Var : b80Var.d) {
                if (vq2Var.g(l4Var, null) && vq2Var.h() && vq2Var != if3Var.b()) {
                    if (if3Var.n != null || if3Var.j.n.size() != 1) {
                        throw new IllegalStateException();
                    }
                    Reference<if3> reference = if3Var.j.n.get(0);
                    Socket socketC = if3Var.c(true, false, false);
                    if3Var.j = vq2Var;
                    vq2Var.n.add(reference);
                    return socketC;
                }
            }
            return null;
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayDeque, java.util.Deque<vq2>] */
        public final vq2 b(b80 b80Var, l4 l4Var, if3 if3Var, nz2 nz2Var) {
            for (vq2 vq2Var : b80Var.d) {
                if (vq2Var.g(l4Var, nz2Var)) {
                    if3Var.a(vq2Var, true);
                    return vq2Var;
                }
            }
            return null;
        }

        public final IOException c(bu buVar, IOException iOException) {
            return ((uq2) buVar).f(iOException);
        }
    }

    static {
        oj1.a = new a();
    }

    public qb2() {
        this(new b());
    }

    @Override // bu.a
    public final bu b(yv2 yv2Var) {
        uq2 uq2Var = new uq2(this, yv2Var, false);
        uq2Var.d = ((xt0) this.g).a;
        return uq2Var;
    }

    public qb2(b bVar) {
        boolean z;
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        List<c80> list = bVar.d;
        this.d = list;
        this.e = ps3.p(bVar.e);
        this.f = ps3.p(bVar.f);
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        Iterator<c80> it = list.iterator();
        loop0: while (true) {
            while (it.hasNext()) {
                z = z || it.next().a;
            }
        }
        SSLSocketFactory sSLSocketFactory = bVar.l;
        if (sSLSocketFactory == null && z) {
            try {
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
                    throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
                }
                X509TrustManager x509TrustManager = (X509TrustManager) trustManagers[0];
                try {
                    kg2 kg2Var = kg2.a;
                    SSLContext sSLContextH = kg2Var.h();
                    sSLContextH.init(null, new TrustManager[]{x509TrustManager}, null);
                    this.l = sSLContextH.getSocketFactory();
                    this.m = kg2Var.c(x509TrustManager);
                } catch (GeneralSecurityException e) {
                    throw ps3.a("No System TLS", e);
                }
            } catch (GeneralSecurityException e2) {
                throw ps3.a("No System TLS", e2);
            }
        } else {
            this.l = sSLSocketFactory;
            this.m = bVar.m;
        }
        SSLSocketFactory sSLSocketFactory2 = this.l;
        if (sSLSocketFactory2 != null) {
            kg2.a.e(sSLSocketFactory2);
        }
        this.n = bVar.n;
        py pyVar = bVar.o;
        tj1 tj1Var = this.m;
        this.o = ps3.m(pyVar.b, tj1Var) ? pyVar : new py(pyVar.a, tj1Var);
        this.p = bVar.p;
        this.q = bVar.q;
        this.r = bVar.r;
        this.s = bVar.s;
        this.y = bVar.t;
        this.z = bVar.u;
        this.A = bVar.v;
        this.B = bVar.w;
        this.C = bVar.x;
        this.D = bVar.y;
        this.E = bVar.z;
        this.F = bVar.A;
        if (this.e.contains(null)) {
            StringBuilder sbA = p12.a("Null interceptor: ");
            sbA.append(this.e);
            throw new IllegalStateException(sbA.toString());
        }
        if (this.f.contains(null)) {
            StringBuilder sbA2 = p12.a("Null network interceptor: ");
            sbA2.append(this.f);
            throw new IllegalStateException(sbA2.toString());
        }
    }

    public static final class b {
        public int A;
        public nl0 a;
        public Proxy b;
        public List<sl2> c;
        public List<c80> d;
        public final List<nj1> e;
        public final List<nj1> f;
        public wt0.b g;
        public ProxySelector h;
        public ga0 i;
        public qj1 j;
        public SocketFactory k;
        public SSLSocketFactory l;
        public tj1 m;
        public HostnameVerifier n;
        public py o;
        public ag p;
        public ag q;
        public b80 r;
        public em0 s;
        public boolean t;
        public boolean u;
        public boolean v;
        public int w;
        public int x;
        public int y;
        public int z;

        public b() {
            this.e = new ArrayList();
            this.f = new ArrayList();
            this.a = new nl0();
            this.c = qb2.G;
            this.d = qb2.H;
            this.g = new xt0();
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.h = proxySelector;
            if (proxySelector == null) {
                this.h = new ha2();
            }
            this.i = ga0.a;
            this.k = SocketFactory.getDefault();
            this.n = ob2.a;
            this.o = py.c;
            ag.a aVar = ag.a;
            this.p = aVar;
            this.q = aVar;
            this.r = new b80();
            this.s = em0.a;
            this.t = true;
            this.u = true;
            this.v = true;
            this.w = 0;
            this.x = 10000;
            this.y = 10000;
            this.z = 10000;
            this.A = 0;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<nj1>] */
        public final b a(nj1 nj1Var) {
            this.e.add(nj1Var);
            return this;
        }

        public final b b(long j) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.w = ps3.d(j);
            return this;
        }

        public final b c(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            if (sSLSocketFactory == null) {
                throw new NullPointerException("sslSocketFactory == null");
            }
            this.l = sSLSocketFactory;
            this.m = kg2.a.c(x509TrustManager);
            return this;
        }

        public b(qb2 qb2Var) {
            ArrayList arrayList = new ArrayList();
            this.e = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f = arrayList2;
            this.a = qb2Var.a;
            this.b = qb2Var.b;
            this.c = qb2Var.c;
            this.d = qb2Var.d;
            arrayList.addAll(qb2Var.e);
            arrayList2.addAll(qb2Var.f);
            this.g = qb2Var.g;
            this.h = qb2Var.h;
            this.i = qb2Var.i;
            this.j = qb2Var.j;
            this.k = qb2Var.k;
            this.l = qb2Var.l;
            this.m = qb2Var.m;
            this.n = qb2Var.n;
            this.o = qb2Var.o;
            this.p = qb2Var.p;
            this.q = qb2Var.q;
            this.r = qb2Var.r;
            this.s = qb2Var.s;
            this.t = qb2Var.y;
            this.u = qb2Var.z;
            this.v = qb2Var.A;
            this.w = qb2Var.B;
            this.x = qb2Var.C;
            this.y = qb2Var.D;
            this.z = qb2Var.E;
            this.A = qb2Var.F;
        }
    }
}
