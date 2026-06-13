package defpackage;

import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.google.firebase.perf.FirebasePerformance;
import defpackage.me1;
import defpackage.nj1;
import defpackage.nx2;
import defpackage.qb2;
import defpackage.qe1;
import defpackage.yv2;
import defpackage.z81;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class vq2 extends qe1.d {
    public final b80 b;
    public final nz2 c;
    public Socket d;
    public Socket e;
    public o81 f;
    public sl2 g;
    public qe1 h;
    public tq2 i;
    public sq2 j;
    public boolean k;
    public int l;
    public int m = 1;
    public final List<Reference<if3>> n = new ArrayList();
    public long o = Long.MAX_VALUE;

    public vq2(b80 b80Var, nz2 nz2Var) {
        this.b = b80Var;
        this.c = nz2Var;
    }

    @Override // qe1.d
    public final void a(qe1 qe1Var) {
        synchronized (this.b) {
            this.m = qe1Var.x();
        }
    }

    @Override // qe1.d
    public final void b(af1 af1Var) {
        af1Var.c(5);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d8 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(int r15, int r16, int r17, int r18, boolean r19, defpackage.bu r20, defpackage.wt0 r21) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vq2.c(int, int, int, int, boolean, bu, wt0):void");
    }

    public final void d(int i, int i2, wt0 wt0Var) throws IOException {
        nz2 nz2Var = this.c;
        Proxy proxy = nz2Var.b;
        this.d = (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.HTTP) ? nz2Var.a.c.createSocket() : new Socket(proxy);
        InetSocketAddress inetSocketAddress = this.c.c;
        wt0Var.getClass();
        this.d.setSoTimeout(i2);
        try {
            kg2.a.g(this.d, this.c.c, i);
            try {
                this.i = new tq2(sb2.i(this.d));
                this.j = new sq2(sb2.e(this.d));
            } catch (NullPointerException e) {
                if ("throw with null exception".equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            StringBuilder sbA = p12.a("Failed to connect to ");
            sbA.append(this.c.c);
            ConnectException connectException = new ConnectException(sbA.toString());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void e(int i, int i2, int i3, bu buVar, wt0 wt0Var) throws IOException {
        yv2.a aVar = new yv2.a();
        aVar.g(this.c.a.a);
        aVar.d(FirebasePerformance.HttpMethod.CONNECT, null);
        aVar.c("Host", ps3.o(this.c.a.a, true));
        aVar.c("Proxy-Connection", "Keep-Alive");
        aVar.c(AbstractSpiCall.HEADER_USER_AGENT, "okhttp/3.12.12");
        yv2 yv2VarB = aVar.b();
        nx2.a aVar2 = new nx2.a();
        aVar2.a = yv2VarB;
        aVar2.b = sl2.HTTP_1_1;
        aVar2.c = 407;
        aVar2.d = "Preemptive Authenticate";
        aVar2.g = ps3.c;
        aVar2.k = -1L;
        aVar2.l = -1L;
        z81.a aVar3 = aVar2.f;
        aVar3.getClass();
        z81.a("Proxy-Authenticate");
        z81.b("OkHttp-Preemptive", "Proxy-Authenticate");
        aVar3.c("Proxy-Authenticate");
        aVar3.b("Proxy-Authenticate", "OkHttp-Preemptive");
        aVar2.a();
        this.c.a.d.getClass();
        tf1 tf1Var = yv2VarB.a;
        d(i, i2, wt0Var);
        String str = "CONNECT " + ps3.o(tf1Var, true) + " HTTP/1.1";
        tq2 tq2Var = this.i;
        sq2 sq2Var = this.j;
        me1 me1Var = new me1(null, null, tq2Var, sq2Var);
        ll3 ll3VarTimeout = tq2Var.timeout();
        long j = i2;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ll3VarTimeout.g(j);
        this.j.timeout().g(i3);
        me1Var.i(yv2VarB.c, str);
        sq2Var.flush();
        nx2.a aVarC = me1Var.c(false);
        aVarC.a = yv2VarB;
        nx2 nx2VarA = aVarC.a();
        long jA = nf1.a(nx2VarA);
        if (jA == -1) {
            jA = 0;
        }
        hd3 hd3VarG = me1Var.g(jA);
        ps3.v(hd3VarG, Integer.MAX_VALUE);
        ((me1.e) hd3VarG).close();
        int i4 = nx2VarA.c;
        if (i4 == 200) {
            if (!this.i.a.q() || !this.j.a.q()) {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        } else {
            if (i4 == 407) {
                this.c.a.d.getClass();
                throw new IOException("Failed to authenticate with proxy");
            }
            StringBuilder sbA = p12.a("Unexpected response code for CONNECT: ");
            sbA.append(nx2VarA.c);
            throw new IOException(sbA.toString());
        }
    }

    public final void f(d80 d80Var, int i, wt0 wt0Var) throws Throwable {
        SSLSocket sSLSocket;
        sl2 sl2VarA = sl2.HTTP_1_1;
        l4 l4Var = this.c.a;
        if (l4Var.i == null) {
            List<sl2> list = l4Var.e;
            sl2 sl2Var = sl2.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(sl2Var)) {
                this.e = this.d;
                this.g = sl2VarA;
                return;
            } else {
                this.e = this.d;
                this.g = sl2Var;
                j(i);
                return;
            }
        }
        wt0Var.getClass();
        l4 l4Var2 = this.c.a;
        SSLSocketFactory sSLSocketFactory = l4Var2.i;
        try {
            try {
                Socket socket = this.d;
                tf1 tf1Var = l4Var2.a;
                sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, tf1Var.d, tf1Var.e, true);
            } catch (Throwable th) {
                th = th;
                sSLSocket = null;
            }
        } catch (AssertionError e) {
            e = e;
        }
        try {
            c80 c80VarA = d80Var.a(sSLSocket);
            if (c80VarA.b) {
                kg2.a.f(sSLSocket, l4Var2.a.d, l4Var2.e);
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            o81 o81VarA = o81.a(session);
            if (l4Var2.j.verify(l4Var2.a.d, session)) {
                l4Var2.k.a(l4Var2.a.d, o81VarA.c);
                String strI = c80VarA.b ? kg2.a.i(sSLSocket) : null;
                this.e = sSLSocket;
                this.i = new tq2(sb2.i(sSLSocket));
                this.j = new sq2(sb2.e(this.e));
                this.f = o81VarA;
                if (strI != null) {
                    sl2VarA = sl2.a(strI);
                }
                this.g = sl2VarA;
                kg2.a.a(sSLSocket);
                if (this.g == sl2.HTTP_2) {
                    j(i);
                    return;
                }
                return;
            }
            List<Certificate> list2 = o81VarA.c;
            if (list2.isEmpty()) {
                throw new SSLPeerUnverifiedException("Hostname " + l4Var2.a.d + " not verified (no certificates)");
            }
            X509Certificate x509Certificate = (X509Certificate) list2.get(0);
            throw new SSLPeerUnverifiedException("Hostname " + l4Var2.a.d + " not verified:\n    certificate: " + py.b(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + ob2.a(x509Certificate));
        } catch (AssertionError e2) {
            e = e2;
            if (!ps3.t(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (Throwable th2) {
            th = th2;
            if (sSLSocket != null) {
                kg2.a.a(sSLSocket);
            }
            ps3.g(sSLSocket);
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<java.lang.ref.Reference<if3>>] */
    public final boolean g(l4 l4Var, nz2 nz2Var) {
        if (this.n.size() < this.m && !this.k) {
            qb2.a aVar = oj1.a;
            l4 l4Var2 = this.c.a;
            aVar.getClass();
            if (!l4Var2.a(l4Var)) {
                return false;
            }
            if (l4Var.a.d.equals(this.c.a.a.d)) {
                return true;
            }
            if (this.h == null || nz2Var == null || nz2Var.b.type() != Proxy.Type.DIRECT || this.c.b.type() != Proxy.Type.DIRECT || !this.c.c.equals(nz2Var.c) || nz2Var.a.j != ob2.a || !k(l4Var.a)) {
                return false;
            }
            try {
                l4Var.k.a(l4Var.a.d, this.f.c);
                return true;
            } catch (SSLPeerUnverifiedException unused) {
            }
        }
        return false;
    }

    public final boolean h() {
        return this.h != null;
    }

    public final hf1 i(qb2 qb2Var, nj1.a aVar, if3 if3Var) throws SocketException {
        if (this.h != null) {
            return new oe1(qb2Var, aVar, if3Var, this.h);
        }
        wq2 wq2Var = (wq2) aVar;
        this.e.setSoTimeout(wq2Var.j);
        ll3 ll3VarTimeout = this.i.timeout();
        long j = wq2Var.j;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ll3VarTimeout.g(j);
        this.j.timeout().g(wq2Var.k);
        return new me1(qb2Var, if3Var, this.i, this.j);
    }

    public final void j(int i) throws SocketException {
        this.e.setSoTimeout(0);
        qe1.b bVar = new qe1.b();
        Socket socket = this.e;
        String str = this.c.a.a.d;
        tq2 tq2Var = this.i;
        sq2 sq2Var = this.j;
        bVar.a = socket;
        bVar.b = str;
        bVar.c = tq2Var;
        bVar.d = sq2Var;
        bVar.e = this;
        bVar.f = i;
        qe1 qe1Var = new qe1(bVar);
        this.h = qe1Var;
        bf1 bf1Var = qe1Var.z;
        synchronized (bf1Var) {
            if (bf1Var.e) {
                throw new IOException("closed");
            }
            if (bf1Var.b) {
                Logger logger = bf1.g;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(ps3.n(">> CONNECTION %s", ne1.a.l()));
                }
                bf1Var.a.write(ne1.a.n0());
                bf1Var.a.flush();
            }
        }
        bf1 bf1Var2 = qe1Var.z;
        se4 se4Var = qe1Var.r;
        synchronized (bf1Var2) {
            if (bf1Var2.e) {
                throw new IOException("closed");
            }
            bf1Var2.b(0, Integer.bitCount(se4Var.a) * 6, (byte) 4, (byte) 0);
            int i2 = 0;
            while (i2 < 10) {
                if (((1 << i2) & se4Var.a) != 0) {
                    bf1Var2.a.n(i2 == 4 ? 3 : i2 == 7 ? 4 : i2);
                    bf1Var2.a.o(((int[]) se4Var.b)[i2]);
                }
                i2++;
            }
            bf1Var2.a.flush();
        }
        if (qe1Var.r.a() != 65535) {
            qe1Var.z.windowUpdate(0, r0 - 65535);
        }
        new Thread(qe1Var.A).start();
    }

    public final boolean k(tf1 tf1Var) {
        int i = tf1Var.e;
        tf1 tf1Var2 = this.c.a.a;
        if (i != tf1Var2.e) {
            return false;
        }
        if (tf1Var.d.equals(tf1Var2.d)) {
            return true;
        }
        o81 o81Var = this.f;
        return o81Var != null && ob2.a.c(tf1Var.d, (X509Certificate) o81Var.c.get(0));
    }

    public final String toString() {
        StringBuilder sbA = p12.a("Connection{");
        sbA.append(this.c.a.a.d);
        sbA.append(":");
        sbA.append(this.c.a.a.e);
        sbA.append(", proxy=");
        sbA.append(this.c.b);
        sbA.append(" hostAddress=");
        sbA.append(this.c.c);
        sbA.append(" cipherSuite=");
        o81 o81Var = this.f;
        sbA.append(o81Var != null ? o81Var.b : "none");
        sbA.append(" protocol=");
        sbA.append(this.g);
        sbA.append('}');
        return sbA.toString();
    }
}
