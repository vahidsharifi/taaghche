package defpackage;

import com.google.android.exoplayer2.util.FileTypes;
import com.google.firebase.perf.FirebasePerformance;
import defpackage.nj1;
import defpackage.nx2;
import defpackage.pz2;
import defpackage.tf1;
import defpackage.yv2;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;

/* JADX INFO: loaded from: classes3.dex */
public final class iy2 implements nj1 {
    public final qb2 a;
    public volatile if3 b;
    public Object c;
    public volatile boolean d;

    public iy2(qb2 qb2Var) {
        this.a = qb2Var;
    }

    @Override // defpackage.nj1
    public final nx2 a(nj1.a aVar) throws IOException {
        nx2 nx2VarB;
        yv2 yv2VarC;
        hf1 hf1Var;
        yv2 yv2Var = ((wq2) aVar).f;
        wq2 wq2Var = (wq2) aVar;
        bu buVar = wq2Var.g;
        wt0 wt0Var = wq2Var.h;
        if3 if3Var = new if3(this.a.r, b(yv2Var.a), buVar, wt0Var, this.c);
        this.b = if3Var;
        int i = 0;
        nx2 nx2Var = null;
        while (!this.d) {
            try {
                try {
                    nx2VarB = wq2Var.b(yv2Var, if3Var, null, null);
                    if (nx2Var != null) {
                        nx2.a aVar2 = new nx2.a(nx2VarB);
                        nx2.a aVar3 = new nx2.a(nx2Var);
                        aVar3.g = null;
                        nx2 nx2VarA = aVar3.a();
                        if (nx2VarA.g != null) {
                            throw new IllegalArgumentException("priorResponse.body != null");
                        }
                        aVar2.j = nx2VarA;
                        nx2VarB = aVar2.a();
                    }
                    try {
                        yv2VarC = c(nx2VarB, if3Var.c);
                    } catch (IOException e) {
                        if3Var.g();
                        throw e;
                    }
                } catch (IOException e2) {
                    if (!d(e2, if3Var, !(e2 instanceof ConnectionShutdownException), yv2Var)) {
                        throw e2;
                    }
                } catch (RouteException e3) {
                    if (!d(e3.b, if3Var, false, yv2Var)) {
                        throw e3.a;
                    }
                }
                if (yv2VarC == null) {
                    if3Var.g();
                    return nx2VarB;
                }
                ps3.f(nx2VarB.g);
                int i2 = i + 1;
                if (i2 > 20) {
                    if3Var.g();
                    throw new ProtocolException(ad0.d("Too many follow-up requests: ", i2));
                }
                if (f(nx2VarB, yv2VarC.a)) {
                    synchronized (if3Var.d) {
                        hf1Var = if3Var.n;
                    }
                    if (hf1Var != null) {
                        throw new IllegalStateException("Closing the body of " + nx2VarB + " didn't close its backing stream. Bad interceptor?");
                    }
                } else {
                    if3Var.g();
                    if3Var = new if3(this.a.r, b(yv2VarC.a), buVar, wt0Var, this.c);
                    this.b = if3Var;
                }
                nx2Var = nx2VarB;
                yv2Var = yv2VarC;
                i = i2;
            } catch (Throwable th) {
                if3Var.h(null);
                if3Var.g();
                throw th;
            }
        }
        if3Var.g();
        throw new IOException("Canceled");
    }

    public final l4 b(tf1 tf1Var) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        py pyVar;
        if (tf1Var.a.equals("https")) {
            qb2 qb2Var = this.a;
            SSLSocketFactory sSLSocketFactory2 = qb2Var.l;
            HostnameVerifier hostnameVerifier2 = qb2Var.n;
            pyVar = qb2Var.o;
            sSLSocketFactory = sSLSocketFactory2;
            hostnameVerifier = hostnameVerifier2;
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            pyVar = null;
        }
        String str = tf1Var.d;
        int i = tf1Var.e;
        qb2 qb2Var2 = this.a;
        return new l4(str, i, qb2Var2.s, qb2Var2.k, sSLSocketFactory, hostnameVerifier, pyVar, qb2Var2.p, qb2Var2.b, qb2Var2.c, qb2Var2.d, qb2Var2.h);
    }

    public final yv2 c(nx2 nx2Var, nz2 nz2Var) throws ProtocolException {
        String strB;
        int i = nx2Var.c;
        String str = nx2Var.a.b;
        if (i == 307 || i == 308) {
            if (!str.equals("GET") && !str.equals(FirebasePerformance.HttpMethod.HEAD)) {
                return null;
            }
        } else {
            if (i == 401) {
                this.a.q.getClass();
                return null;
            }
            if (i == 503) {
                nx2 nx2Var2 = nx2Var.j;
                if ((nx2Var2 == null || nx2Var2.c != 503) && e(nx2Var, Integer.MAX_VALUE) == 0) {
                    return nx2Var.a;
                }
                return null;
            }
            if (i == 407) {
                if (nz2Var.b.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                this.a.p.getClass();
                return null;
            }
            if (i == 408) {
                if (!this.a.A) {
                    return null;
                }
                nx2 nx2Var3 = nx2Var.j;
                if ((nx2Var3 == null || nx2Var3.c != 408) && e(nx2Var, 0) <= 0) {
                    return nx2Var.a;
                }
                return null;
            }
            switch (i) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        if (!this.a.z || (strB = nx2Var.b("Location")) == null) {
            return null;
        }
        tf1.a aVarM = nx2Var.a.a.m(strB);
        tf1 tf1VarB = aVarM != null ? aVarM.b() : null;
        if (tf1VarB == null) {
            return null;
        }
        if (!tf1VarB.a.equals(nx2Var.a.a.a) && !this.a.y) {
            return null;
        }
        yv2 yv2Var = nx2Var.a;
        yv2Var.getClass();
        yv2.a aVar = new yv2.a(yv2Var);
        if (m80.g(str)) {
            boolean zEquals = str.equals("PROPFIND");
            if (!str.equals("PROPFIND")) {
                aVar.d("GET", null);
            } else {
                aVar.d(str, zEquals ? nx2Var.a.d : null);
            }
            if (!zEquals) {
                aVar.e("Transfer-Encoding");
                aVar.e("Content-Length");
                aVar.e(FileTypes.HEADER_CONTENT_TYPE);
            }
        }
        if (!f(nx2Var, tf1VarB)) {
            aVar.e("Authorization");
        }
        aVar.g(tf1VarB);
        return aVar.b();
    }

    public final boolean d(IOException iOException, if3 if3Var, boolean z, yv2 yv2Var) {
        pz2.a aVar;
        if3Var.h(iOException);
        if (!this.a.A) {
            return false;
        }
        if (z && (iOException instanceof FileNotFoundException)) {
            return false;
        }
        if (!(iOException instanceof ProtocolException) && (!(iOException instanceof InterruptedIOException) ? ((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException) : !((iOException instanceof SocketTimeoutException) && !z))) {
            return if3Var.c != null || (((aVar = if3Var.b) != null && aVar.a()) || if3Var.h.b());
        }
        return false;
    }

    public final int e(nx2 nx2Var, int i) {
        String strB = nx2Var.b("Retry-After");
        if (strB == null) {
            return i;
        }
        if (strB.matches("\\d+")) {
            return Integer.valueOf(strB).intValue();
        }
        return Integer.MAX_VALUE;
    }

    public final boolean f(nx2 nx2Var, tf1 tf1Var) {
        tf1 tf1Var2 = nx2Var.a.a;
        return tf1Var2.d.equals(tf1Var.d) && tf1Var2.e == tf1Var.e && tf1Var2.a.equals(tf1Var.a);
    }
}
