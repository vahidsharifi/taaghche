package defpackage;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes3.dex */
public final class nz2 {
    public final l4 a;
    public final Proxy b;
    public final InetSocketAddress c;

    public nz2(l4 l4Var, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (l4Var == null) {
            throw new NullPointerException("address == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.a = l4Var;
        this.b = proxy;
        this.c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nz2) {
            nz2 nz2Var = (nz2) obj;
            if (nz2Var.a.equals(this.a) && nz2Var.b.equals(this.b) && nz2Var.c.equals(this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("Route{");
        sbA.append(this.c);
        sbA.append("}");
        return sbA.toString();
    }
}
