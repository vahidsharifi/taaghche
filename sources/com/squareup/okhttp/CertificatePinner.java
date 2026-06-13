package com.squareup.okhttp;

import com.squareup.okhttp.internal.Util;
import defpackage.kt;
import defpackage.p12;
import defpackage.th3;
import defpackage.v1;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes2.dex */
public final class CertificatePinner {
    public static final CertificatePinner DEFAULT = new Builder().build();
    private final Map<String, Set<kt>> hostnameToPins;

    public static final class Builder {
        private final Map<String, Set<kt>> hostnameToPins = new LinkedHashMap();

        public Builder add(String str, String... strArr) {
            if (str == null) {
                throw new IllegalArgumentException("hostname == null");
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Set<kt> setPut = this.hostnameToPins.put(str, Collections.unmodifiableSet(linkedHashSet));
            if (setPut != null) {
                linkedHashSet.addAll(setPut);
            }
            for (String str2 : strArr) {
                if (!str2.startsWith("sha1/")) {
                    throw new IllegalArgumentException(th3.a("pins must start with 'sha1/': ", str2));
                }
                kt ktVarB = kt.b(str2.substring(5));
                if (ktVarB == null) {
                    throw new IllegalArgumentException(th3.a("pins must be base64: ", str2));
                }
                linkedHashSet.add(ktVarB);
            }
            return this;
        }

        public CertificatePinner build() {
            return new CertificatePinner(this);
        }
    }

    public static String pin(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        StringBuilder sbA = p12.a("sha1/");
        sbA.append(sha1((X509Certificate) certificate).a());
        return sbA.toString();
    }

    private static kt sha1(X509Certificate x509Certificate) {
        return Util.sha1(kt.y(x509Certificate.getPublicKey().getEncoded()));
    }

    public void check(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        Set<kt> setFindMatchingPins = findMatchingPins(str);
        if (setFindMatchingPins == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (setFindMatchingPins.contains(sha1((X509Certificate) list.get(i)))) {
                return;
            }
        }
        StringBuilder sbE = v1.e("Certificate pinning failure!", "\n  Peer certificate chain:");
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i2);
            sbE.append("\n    ");
            sbE.append(pin(x509Certificate));
            sbE.append(": ");
            sbE.append(x509Certificate.getSubjectDN().getName());
        }
        sbE.append("\n  Pinned certificates for ");
        sbE.append(str);
        sbE.append(":");
        for (kt ktVar : setFindMatchingPins) {
            sbE.append("\n    sha1/");
            sbE.append(ktVar.a());
        }
        throw new SSLPeerUnverifiedException(sbE.toString());
    }

    public Set<kt> findMatchingPins(String str) {
        Set<kt> set;
        Set<kt> set2 = this.hostnameToPins.get(str);
        int iIndexOf = str.indexOf(46);
        if (iIndexOf != str.lastIndexOf(46)) {
            Map<String, Set<kt>> map = this.hostnameToPins;
            StringBuilder sbA = p12.a("*.");
            sbA.append(str.substring(iIndexOf + 1));
            set = map.get(sbA.toString());
        } else {
            set = null;
        }
        if (set2 == null && set == null) {
            return null;
        }
        if (set2 == null || set == null) {
            return set2 != null ? set2 : set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(set2);
        linkedHashSet.addAll(set);
        return linkedHashSet;
    }

    private CertificatePinner(Builder builder) {
        this.hostnameToPins = Util.immutableMap(builder.hostnameToPins);
    }

    public void check(String str, Certificate... certificateArr) throws SSLPeerUnverifiedException {
        check(str, Arrays.asList(certificateArr));
    }
}
