package defpackage;

import defpackage.c80;
import defpackage.qb2;
import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes3.dex */
public final class d80 {
    public final List<c80> a;
    public int b = 0;
    public boolean c;
    public boolean d;

    public d80(List<c80> list) {
        this.a = list;
    }

    public final c80 a(SSLSocket sSLSocket) throws UnknownServiceException {
        c80 c80Var;
        boolean z;
        int i = this.b;
        int size = this.a.size();
        while (true) {
            if (i >= size) {
                c80Var = null;
                break;
            }
            c80Var = this.a.get(i);
            if (c80Var.a(sSLSocket)) {
                this.b = i + 1;
                break;
            }
            i++;
        }
        if (c80Var == null) {
            StringBuilder sbA = p12.a("Unable to find acceptable protocols. isFallback=");
            sbA.append(this.d);
            sbA.append(", modes=");
            sbA.append(this.a);
            sbA.append(", supported protocols=");
            sbA.append(Arrays.toString(sSLSocket.getEnabledProtocols()));
            throw new UnknownServiceException(sbA.toString());
        }
        int i2 = this.b;
        while (true) {
            if (i2 >= this.a.size()) {
                z = false;
                break;
            }
            if (this.a.get(i2).a(sSLSocket)) {
                z = true;
                break;
            }
            i2++;
        }
        this.c = z;
        qb2.a aVar = oj1.a;
        boolean z2 = this.d;
        aVar.getClass();
        String[] strArrS = c80Var.c != null ? ps3.s(y20.b, sSLSocket.getEnabledCipherSuites(), c80Var.c) : sSLSocket.getEnabledCipherSuites();
        String[] strArrS2 = c80Var.d != null ? ps3.s(ps3.o, sSLSocket.getEnabledProtocols(), c80Var.d) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        Comparator<String> comparator = y20.b;
        byte[] bArr = ps3.a;
        int length = supportedCipherSuites.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                i3 = -1;
                break;
            }
            if (comparator.compare(supportedCipherSuites[i3], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i3++;
        }
        if (z2 && i3 != -1) {
            String str = supportedCipherSuites[i3];
            int length2 = strArrS.length + 1;
            String[] strArr = new String[length2];
            System.arraycopy(strArrS, 0, strArr, 0, strArrS.length);
            strArr[length2 - 1] = str;
            strArrS = strArr;
        }
        c80.a aVar2 = new c80.a(c80Var);
        aVar2.c(strArrS);
        aVar2.f(strArrS2);
        c80 c80Var2 = new c80(aVar2);
        String[] strArr2 = c80Var2.d;
        if (strArr2 != null) {
            sSLSocket.setEnabledProtocols(strArr2);
        }
        String[] strArr3 = c80Var2.c;
        if (strArr3 != null) {
            sSLSocket.setEnabledCipherSuites(strArr3);
        }
        return c80Var;
    }
}
