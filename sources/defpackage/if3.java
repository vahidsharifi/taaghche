package defpackage;

import defpackage.em0;
import defpackage.pz2;
import defpackage.qb2;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: loaded from: classes3.dex */
public final class if3 {
    public final l4 a;
    public pz2.a b;
    public nz2 c;
    public final b80 d;
    public final bu e;
    public final wt0 f;
    public final Object g;
    public final pz2 h;
    public int i;
    public vq2 j;
    public boolean k;
    public boolean l;
    public boolean m;
    public hf1 n;

    public static final class a extends WeakReference<if3> {
        public final Object a;

        public a(if3 if3Var, Object obj) {
            super(if3Var);
            this.a = obj;
        }
    }

    public if3(b80 b80Var, l4 l4Var, bu buVar, wt0 wt0Var, Object obj) {
        this.d = b80Var;
        this.a = l4Var;
        this.e = buVar;
        this.f = wt0Var;
        oj1.a.getClass();
        this.h = new pz2(l4Var, b80Var.e, buVar, wt0Var);
        this.g = obj;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void a(vq2 vq2Var, boolean z) {
        if (this.j != null) {
            throw new IllegalStateException();
        }
        this.j = vq2Var;
        this.k = z;
        vq2Var.n.add(new a(this, this.g));
    }

    public final synchronized vq2 b() {
        return this.j;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList, java.util.List<java.lang.ref.Reference<if3>>] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.util.ArrayDeque, java.util.Deque<vq2>] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList, java.util.List<java.lang.ref.Reference<if3>>] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList, java.util.List<java.lang.ref.Reference<if3>>] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.ArrayList, java.util.List<java.lang.ref.Reference<if3>>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.net.Socket c(boolean r5, boolean r6, boolean r7) {
        /*
            r4 = this;
            r0 = 0
            if (r7 == 0) goto L5
            r4.n = r0
        L5:
            r7 = 1
            if (r6 == 0) goto La
            r4.l = r7
        La:
            vq2 r6 = r4.j
            if (r6 == 0) goto L81
            if (r5 == 0) goto L12
            r6.k = r7
        L12:
            hf1 r5 = r4.n
            if (r5 != 0) goto L81
            boolean r5 = r4.l
            if (r5 != 0) goto L1e
            boolean r5 = r6.k
            if (r5 == 0) goto L81
        L1e:
            java.util.List<java.lang.ref.Reference<if3>> r5 = r6.n
            int r5 = r5.size()
            r1 = 0
            r2 = 0
        L26:
            if (r2 >= r5) goto L7b
            java.util.List<java.lang.ref.Reference<if3>> r3 = r6.n
            java.lang.Object r3 = r3.get(r2)
            java.lang.ref.Reference r3 = (java.lang.ref.Reference) r3
            java.lang.Object r3 = r3.get()
            if (r3 != r4) goto L78
            java.util.List<java.lang.ref.Reference<if3>> r5 = r6.n
            r5.remove(r2)
            vq2 r5 = r4.j
            java.util.List<java.lang.ref.Reference<if3>> r5 = r5.n
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L73
            vq2 r5 = r4.j
            long r2 = java.lang.System.nanoTime()
            r5.o = r2
            qb2$a r5 = defpackage.oj1.a
            b80 r6 = r4.d
            vq2 r2 = r4.j
            r5.getClass()
            r6.getClass()
            boolean r5 = r2.k
            if (r5 != 0) goto L67
            int r5 = r6.a
            if (r5 != 0) goto L62
            goto L67
        L62:
            r6.notifyAll()
            r7 = 0
            goto L6c
        L67:
            java.util.Deque<vq2> r5 = r6.d
            r5.remove(r2)
        L6c:
            if (r7 == 0) goto L73
            vq2 r5 = r4.j
            java.net.Socket r5 = r5.e
            goto L74
        L73:
            r5 = r0
        L74:
            r4.j = r0
            r0 = r5
            goto L81
        L78:
            int r2 = r2 + 1
            goto L26
        L7b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            r5.<init>()
            throw r5
        L81:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if3.c(boolean, boolean, boolean):java.net.Socket");
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [java.util.ArrayDeque, java.util.Deque<vq2>] */
    /* JADX WARN: Type inference failed for: r0v41, types: [java.util.ArrayList, java.util.List<nz2>] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.util.ArrayList, java.util.List<nz2>] */
    public final vq2 d(int i, int i2, int i3, int i4, boolean z) throws SocketException, UnknownHostException {
        vq2 vq2Var;
        nz2 nz2Var;
        Socket socketC;
        vq2 vq2Var2;
        boolean z2;
        boolean z3;
        Socket socketA;
        pz2.a aVar;
        String hostName;
        int port;
        boolean zContains;
        synchronized (this.d) {
            if (this.l) {
                throw new IllegalStateException("released");
            }
            if (this.n != null) {
                throw new IllegalStateException("codec != null");
            }
            if (this.m) {
                throw new IOException("Canceled");
            }
            vq2Var = this.j;
            nz2Var = null;
            socketC = (vq2Var == null || !vq2Var.k) ? null : c(false, false, true);
            vq2 vq2Var3 = this.j;
            if (vq2Var3 != null) {
                vq2Var = null;
            } else {
                vq2Var3 = null;
            }
            if (!this.k) {
                vq2Var = null;
            }
            if (vq2Var3 == null) {
                oj1.a.b(this.d, this.a, this, null);
                vq2Var2 = this.j;
                if (vq2Var2 != null) {
                    z2 = true;
                } else {
                    nz2Var = this.c;
                    vq2Var2 = vq2Var3;
                    z2 = false;
                }
            } else {
                vq2Var2 = vq2Var3;
                z2 = false;
            }
        }
        ps3.g(socketC);
        if (vq2Var != null) {
            this.f.getClass();
        }
        if (z2) {
            this.f.getClass();
        }
        if (vq2Var2 != null) {
            this.c = this.j.c;
            return vq2Var2;
        }
        if (nz2Var != null || ((aVar = this.b) != null && aVar.a())) {
            z3 = false;
        } else {
            pz2 pz2Var = this.h;
            if (!pz2Var.b()) {
                throw new NoSuchElementException();
            }
            ArrayList arrayList = new ArrayList();
            while (pz2Var.c()) {
                if (!pz2Var.c()) {
                    StringBuilder sbA = p12.a("No route to ");
                    sbA.append(pz2Var.a.a.d);
                    sbA.append("; exhausted proxy configurations: ");
                    sbA.append(pz2Var.d);
                    throw new SocketException(sbA.toString());
                }
                List<Proxy> list = pz2Var.d;
                int i5 = pz2Var.e;
                pz2Var.e = i5 + 1;
                Proxy proxy = list.get(i5);
                pz2Var.f = new ArrayList();
                if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                    tf1 tf1Var = pz2Var.a.a;
                    hostName = tf1Var.d;
                    port = tf1Var.e;
                } else {
                    SocketAddress socketAddressAddress = proxy.address();
                    if (!(socketAddressAddress instanceof InetSocketAddress)) {
                        StringBuilder sbA2 = p12.a("Proxy.address() is not an InetSocketAddress: ");
                        sbA2.append(socketAddressAddress.getClass());
                        throw new IllegalArgumentException(sbA2.toString());
                    }
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    InetAddress address = inetSocketAddress.getAddress();
                    hostName = address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
                    port = inetSocketAddress.getPort();
                }
                if (port < 1 || port > 65535) {
                    throw new SocketException("No route to " + hostName + ":" + port + "; port is out of range");
                }
                if (proxy.type() == Proxy.Type.SOCKS) {
                    pz2Var.f.add(InetSocketAddress.createUnresolved(hostName, port));
                } else {
                    pz2Var.c.getClass();
                    ((em0.a) pz2Var.a.b).getClass();
                    if (hostName == null) {
                        throw new UnknownHostException("hostname == null");
                    }
                    try {
                        List listAsList = Arrays.asList(InetAddress.getAllByName(hostName));
                        if (listAsList.isEmpty()) {
                            throw new UnknownHostException(pz2Var.a.b + " returned no addresses for " + hostName);
                        }
                        pz2Var.c.getClass();
                        int size = listAsList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            pz2Var.f.add(new InetSocketAddress((InetAddress) listAsList.get(i6), port));
                        }
                    } catch (NullPointerException e) {
                        UnknownHostException unknownHostException = new UnknownHostException(th3.a("Broken system behaviour for dns lookup of ", hostName));
                        unknownHostException.initCause(e);
                        throw unknownHostException;
                    }
                }
                int size2 = pz2Var.f.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    nz2 nz2Var2 = new nz2(pz2Var.a, proxy, pz2Var.f.get(i7));
                    oz2 oz2Var = pz2Var.b;
                    synchronized (oz2Var) {
                        zContains = oz2Var.a.contains(nz2Var2);
                    }
                    if (zContains) {
                        pz2Var.g.add(nz2Var2);
                    } else {
                        arrayList.add(nz2Var2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(pz2Var.g);
                pz2Var.g.clear();
            }
            this.b = new pz2.a(arrayList);
            z3 = true;
        }
        synchronized (this.d) {
            if (this.m) {
                throw new IOException("Canceled");
            }
            if (z3) {
                pz2.a aVar2 = this.b;
                aVar2.getClass();
                ArrayList arrayList2 = new ArrayList(aVar2.a);
                int size3 = arrayList2.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size3) {
                        break;
                    }
                    nz2 nz2Var3 = (nz2) arrayList2.get(i8);
                    oj1.a.b(this.d, this.a, this, nz2Var3);
                    vq2 vq2Var4 = this.j;
                    if (vq2Var4 != null) {
                        this.c = nz2Var3;
                        z2 = true;
                        vq2Var2 = vq2Var4;
                        break;
                    }
                    i8++;
                }
            }
            if (!z2) {
                if (nz2Var == null) {
                    pz2.a aVar3 = this.b;
                    if (!aVar3.a()) {
                        throw new NoSuchElementException();
                    }
                    List<nz2> list2 = aVar3.a;
                    int i9 = aVar3.b;
                    aVar3.b = i9 + 1;
                    nz2Var = list2.get(i9);
                }
                this.c = nz2Var;
                this.i = 0;
                vq2Var2 = new vq2(this.d, nz2Var);
                a(vq2Var2, false);
            }
        }
        if (z2) {
            this.f.getClass();
            return vq2Var2;
        }
        vq2Var2.c(i, i2, i3, i4, z, this.e, this.f);
        qb2.a aVar4 = oj1.a;
        b80 b80Var = this.d;
        aVar4.getClass();
        b80Var.e.a(vq2Var2.c);
        synchronized (this.d) {
            this.k = true;
            qb2.a aVar5 = oj1.a;
            b80 b80Var2 = this.d;
            aVar5.getClass();
            if (!b80Var2.f) {
                b80Var2.f = true;
                b80.g.execute(b80Var2.c);
            }
            b80Var2.d.add(vq2Var2);
            if (vq2Var2.h()) {
                socketA = oj1.a.a(this.d, this.a, this);
                vq2Var2 = this.j;
            } else {
                socketA = null;
            }
        }
        ps3.g(socketA);
        this.f.getClass();
        return vq2Var2;
    }

    public final vq2 e(int i, int i2, int i3, int i4, boolean z, boolean z2) throws SocketException, UnknownHostException {
        int soTimeout;
        while (true) {
            vq2 vq2VarD = d(i, i2, i3, i4, z);
            synchronized (this.d) {
                if (vq2VarD.l == 0 && !vq2VarD.h()) {
                    return vq2VarD;
                }
                boolean z3 = false;
                if (!vq2VarD.e.isClosed() && !vq2VarD.e.isInputShutdown() && !vq2VarD.e.isOutputShutdown()) {
                    qe1 qe1Var = vq2VarD.h;
                    if (qe1Var != null) {
                        long jNanoTime = System.nanoTime();
                        synchronized (qe1Var) {
                            if (!qe1Var.g) {
                                if (qe1Var.n >= qe1Var.m || jNanoTime < qe1Var.o) {
                                    z3 = true;
                                }
                            }
                        }
                    } else if (z2) {
                        try {
                            soTimeout = vq2VarD.e.getSoTimeout();
                            try {
                                vq2VarD.e.setSoTimeout(1);
                            } catch (Throwable th) {
                                vq2VarD.e.setSoTimeout(soTimeout);
                                throw th;
                            }
                        } catch (SocketTimeoutException unused) {
                        } catch (IOException unused2) {
                        }
                        if (vq2VarD.i.q()) {
                            vq2VarD.e.setSoTimeout(soTimeout);
                        } else {
                            vq2VarD.e.setSoTimeout(soTimeout);
                            z3 = true;
                        }
                    } else {
                        z3 = true;
                    }
                }
                if (z3) {
                    return vq2VarD;
                }
                f();
            }
        }
    }

    public final void f() {
        vq2 vq2Var;
        Socket socketC;
        synchronized (this.d) {
            vq2Var = this.j;
            socketC = c(true, false, false);
            if (this.j != null) {
                vq2Var = null;
            }
        }
        ps3.g(socketC);
        if (vq2Var != null) {
            this.f.getClass();
        }
    }

    public final void g() {
        vq2 vq2Var;
        Socket socketC;
        synchronized (this.d) {
            vq2Var = this.j;
            socketC = c(false, true, false);
            if (this.j != null) {
                vq2Var = null;
            }
        }
        ps3.g(socketC);
        if (vq2Var != null) {
            oj1.a.c(this.e, null);
            this.f.getClass();
            this.f.getClass();
        }
    }

    public final void h(IOException iOException) {
        vq2 vq2Var;
        boolean z;
        Socket socketC;
        synchronized (this.d) {
            vq2Var = null;
            if (iOException instanceof StreamResetException) {
                int i = ((StreamResetException) iOException).a;
                if (i == 5) {
                    int i2 = this.i + 1;
                    this.i = i2;
                    if (i2 > 1) {
                        this.c = null;
                        z = true;
                    }
                    z = false;
                } else {
                    if (i != 6) {
                        this.c = null;
                        z = true;
                    }
                    z = false;
                }
            } else {
                vq2 vq2Var2 = this.j;
                if (vq2Var2 != null && (!vq2Var2.h() || (iOException instanceof ConnectionShutdownException))) {
                    if (this.j.l == 0) {
                        nz2 nz2Var = this.c;
                        if (nz2Var != null && iOException != null) {
                            this.h.a(nz2Var, iOException);
                        }
                        this.c = null;
                    }
                    z = true;
                }
                z = false;
            }
            vq2 vq2Var3 = this.j;
            socketC = c(z, false, true);
            if (this.j == null && this.k) {
                vq2Var = vq2Var3;
            }
        }
        ps3.g(socketC);
        if (vq2Var != null) {
            this.f.getClass();
        }
    }

    public final void i(boolean z, hf1 hf1Var, IOException iOException) {
        vq2 vq2Var;
        Socket socketC;
        boolean z2;
        this.f.getClass();
        synchronized (this.d) {
            if (hf1Var != null) {
                if (hf1Var == this.n) {
                    if (!z) {
                        this.j.l++;
                    }
                    vq2Var = this.j;
                    socketC = c(z, false, true);
                    if (this.j != null) {
                        vq2Var = null;
                    }
                    z2 = this.l;
                }
            }
            throw new IllegalStateException("expected " + this.n + " but was " + hf1Var);
        }
        ps3.g(socketC);
        if (vq2Var != null) {
            this.f.getClass();
        }
        if (iOException != null) {
            oj1.a.c(this.e, iOException);
            this.f.getClass();
        } else if (z2) {
            oj1.a.c(this.e, null);
            this.f.getClass();
        }
    }

    public final String toString() {
        vq2 vq2VarB = b();
        return vq2VarB != null ? vq2VarB.toString() : this.a.toString();
    }
}
