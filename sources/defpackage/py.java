package defpackage;

import io.adtrace.sdk.Constants;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes3.dex */
public final class py {
    public static final py c = new py(new LinkedHashSet(new ArrayList()), null);
    public final Set<a> a;
    public final tj1 b;

    public static final class a {
        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            ((a) obj).getClass();
            throw null;
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            new StringBuilder().append((String) null);
            throw null;
        }
    }

    public py(Set<a> set, tj1 tj1Var) {
        this.a = set;
        this.b = tj1Var;
    }

    public static String b(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        StringBuilder sbA = p12.a("sha256/");
        sbA.append(kt.y(((X509Certificate) certificate).getPublicKey().getEncoded()).h(Constants.SHA256).a());
        return sbA.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List listEmptyList = Collections.emptyList();
        Iterator<a> it = this.a.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw null;
        }
        if (listEmptyList.isEmpty()) {
            return;
        }
        tj1 tj1Var = this.b;
        if (tj1Var != 0) {
            list = tj1Var.b(list, str);
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (listEmptyList.size() > 0) {
                ((a) listEmptyList.get(0)).getClass();
                throw null;
            }
        }
        StringBuilder sbE = v1.e("Certificate pinning failure!", "\n  Peer certificate chain:");
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i2);
            sbE.append("\n    ");
            sbE.append(b(x509Certificate));
            sbE.append(": ");
            sbE.append(x509Certificate.getSubjectDN().getName());
        }
        sbE.append("\n  Pinned certificates for ");
        sbE.append(str);
        sbE.append(":");
        int size3 = listEmptyList.size();
        for (int i3 = 0; i3 < size3; i3++) {
            a aVar = (a) listEmptyList.get(i3);
            sbE.append("\n    ");
            sbE.append(aVar);
        }
        throw new SSLPeerUnverifiedException(sbE.toString());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof py) {
            py pyVar = (py) obj;
            if (ps3.m(this.b, pyVar.b) && this.a.equals(pyVar.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        tj1 tj1Var = this.b;
        return this.a.hashCode() + ((tj1Var != null ? tj1Var.hashCode() : 0) * 31);
    }
}
