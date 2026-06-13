package defpackage;

import androidx.webkit.ProxyConfig;
import defpackage.tf1;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class l4 {
    public final tf1 a;
    public final em0 b;
    public final SocketFactory c;
    public final ag d;
    public final List<sl2> e;
    public final List<c80> f;
    public final ProxySelector g;
    public final Proxy h;
    public final SSLSocketFactory i;
    public final HostnameVerifier j;
    public final py k;

    public l4(String str, int i, em0 em0Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, py pyVar, ag agVar, Proxy proxy, List<sl2> list, List<c80> list2, ProxySelector proxySelector) {
        tf1.a aVar = new tf1.a();
        String str2 = sSLSocketFactory != null ? "https" : ProxyConfig.MATCH_HTTP;
        if (str2.equalsIgnoreCase(ProxyConfig.MATCH_HTTP)) {
            aVar.a = ProxyConfig.MATCH_HTTP;
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException(th3.a("unexpected scheme: ", str2));
            }
            aVar.a = "https";
        }
        if (str == null) {
            throw new NullPointerException("host == null");
        }
        String strC = ps3.c(tf1.p(str, 0, str.length(), false));
        if (strC == null) {
            throw new IllegalArgumentException(th3.a("unexpected host: ", str));
        }
        aVar.d = strC;
        if (i <= 0 || i > 65535) {
            throw new IllegalArgumentException(ad0.d("unexpected port: ", i));
        }
        aVar.e = i;
        this.a = aVar.b();
        if (em0Var == null) {
            throw new NullPointerException("dns == null");
        }
        this.b = em0Var;
        if (socketFactory == null) {
            throw new NullPointerException("socketFactory == null");
        }
        this.c = socketFactory;
        if (agVar == null) {
            throw new NullPointerException("proxyAuthenticator == null");
        }
        this.d = agVar;
        if (list == null) {
            throw new NullPointerException("protocols == null");
        }
        this.e = ps3.p(list);
        if (list2 == null) {
            throw new NullPointerException("connectionSpecs == null");
        }
        this.f = ps3.p(list2);
        if (proxySelector == null) {
            throw new NullPointerException("proxySelector == null");
        }
        this.g = proxySelector;
        this.h = proxy;
        this.i = sSLSocketFactory;
        this.j = hostnameVerifier;
        this.k = pyVar;
    }

    public final boolean a(l4 l4Var) {
        return this.b.equals(l4Var.b) && this.d.equals(l4Var.d) && this.e.equals(l4Var.e) && this.f.equals(l4Var.f) && this.g.equals(l4Var.g) && ps3.m(this.h, l4Var.h) && ps3.m(this.i, l4Var.i) && ps3.m(this.j, l4Var.j) && ps3.m(this.k, l4Var.k) && this.a.e == l4Var.a.e;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l4) {
            l4 l4Var = (l4) obj;
            if (this.a.equals(l4Var.a) && a(l4Var)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        Proxy proxy = this.h;
        int iHashCode2 = (iHashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.i;
        int iHashCode3 = (iHashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.j;
        int iHashCode4 = (iHashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        py pyVar = this.k;
        return iHashCode4 + (pyVar != null ? pyVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("Address{");
        sbA.append(this.a.d);
        sbA.append(":");
        sbA.append(this.a.e);
        if (this.h != null) {
            sbA.append(", proxy=");
            sbA.append(this.h);
        } else {
            sbA.append(", proxySelector=");
            sbA.append(this.g);
        }
        sbA.append("}");
        return sbA.toString();
    }
}
