package defpackage;

import androidx.exifinterface.media.ExifInterface;
import androidx.webkit.ProxyConfig;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import defpackage.xf1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class he1 {
    public static final v81[] a;
    public static final Map<kt, Integer> b;

    public static final class a {
        public final tq2 b;
        public final List<v81> a = new ArrayList();
        public v81[] e = new v81[8];
        public int f = 7;
        public int g = 0;
        public int h = 0;
        public final int c = 4096;
        public int d = 4096;

        public a(hd3 hd3Var) {
            Logger logger = sb2.a;
            this.b = new tq2(hd3Var);
        }

        public final int a(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.e.length;
                while (true) {
                    length--;
                    i2 = this.f;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    v81[] v81VarArr = this.e;
                    i -= v81VarArr[length].c;
                    this.h -= v81VarArr[length].c;
                    this.g--;
                    i3++;
                }
                v81[] v81VarArr2 = this.e;
                System.arraycopy(v81VarArr2, i2 + 1, v81VarArr2, i2 + 1 + i3, this.g);
                this.f += i3;
            }
            return i3;
        }

        public final kt b(int i) {
            if (i >= 0 && i <= he1.a.length + (-1)) {
                return he1.a[i].a;
            }
            int length = this.f + 1 + (i - he1.a.length);
            if (length >= 0) {
                v81[] v81VarArr = this.e;
                if (length < v81VarArr.length) {
                    return v81VarArr[length].a;
                }
            }
            StringBuilder sbA = p12.a("Header index too large ");
            sbA.append(i + 1);
            throw new IOException(sbA.toString());
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<v81>] */
        public final void c(v81 v81Var) {
            this.a.add(v81Var);
            int i = v81Var.c;
            int i2 = this.d;
            if (i > i2) {
                Arrays.fill(this.e, (Object) null);
                this.f = this.e.length - 1;
                this.g = 0;
                this.h = 0;
                return;
            }
            a((this.h + i) - i2);
            int i3 = this.g + 1;
            v81[] v81VarArr = this.e;
            if (i3 > v81VarArr.length) {
                v81[] v81VarArr2 = new v81[v81VarArr.length * 2];
                System.arraycopy(v81VarArr, 0, v81VarArr2, v81VarArr.length, v81VarArr.length);
                this.f = this.e.length - 1;
                this.e = v81VarArr2;
            }
            int i4 = this.f;
            this.f = i4 - 1;
            this.e[i4] = v81Var;
            this.g++;
            this.h += i;
        }

        public final kt d() {
            int i = this.b.readByte() & ExifInterface.MARKER;
            boolean z = (i & 128) == 128;
            int iE = e(i, 127);
            if (!z) {
                return this.b.d(iE);
            }
            xf1 xf1Var = xf1.d;
            tq2 tq2Var = this.b;
            long j = iE;
            tq2Var.Q(j);
            byte[] bArrX = tq2Var.a.X(j);
            xf1Var.getClass();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            xf1.a aVar = xf1Var.a;
            int i2 = 0;
            int i3 = 0;
            for (byte b : bArrX) {
                i2 = (i2 << 8) | (b & ExifInterface.MARKER);
                i3 += 8;
                while (i3 >= 8) {
                    int i4 = i3 - 8;
                    aVar = aVar.a[(i2 >>> i4) & 255];
                    if (aVar.a == null) {
                        byteArrayOutputStream.write(aVar.b);
                        i3 -= aVar.c;
                        aVar = xf1Var.a;
                    } else {
                        i3 = i4;
                    }
                }
            }
            while (i3 > 0) {
                xf1.a aVar2 = aVar.a[(i2 << (8 - i3)) & 255];
                if (aVar2.a != null || aVar2.c > i3) {
                    break;
                }
                byteArrayOutputStream.write(aVar2.b);
                i3 -= aVar2.c;
                aVar = xf1Var.a;
            }
            return kt.y(byteArrayOutputStream.toByteArray());
        }

        public final int e(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int i5 = this.b.readByte() & ExifInterface.MARKER;
                if ((i5 & 128) == 0) {
                    return i2 + (i5 << i4);
                }
                i2 += (i5 & 127) << i4;
                i4 += 7;
            }
        }
    }

    public static final class b {
        public final fs a;
        public boolean c;
        public int b = Integer.MAX_VALUE;
        public v81[] e = new v81[8];
        public int f = 7;
        public int g = 0;
        public int h = 0;
        public int d = 4096;

        public b(fs fsVar) {
            this.a = fsVar;
        }

        public final int a(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.e.length;
                while (true) {
                    length--;
                    i2 = this.f;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    v81[] v81VarArr = this.e;
                    i -= v81VarArr[length].c;
                    this.h -= v81VarArr[length].c;
                    this.g--;
                    i3++;
                }
                v81[] v81VarArr2 = this.e;
                System.arraycopy(v81VarArr2, i2 + 1, v81VarArr2, i2 + 1 + i3, this.g);
                v81[] v81VarArr3 = this.e;
                int i4 = this.f;
                Arrays.fill(v81VarArr3, i4 + 1, i4 + 1 + i3, (Object) null);
                this.f += i3;
            }
            return i3;
        }

        public final void b(v81 v81Var) {
            int i = v81Var.c;
            int i2 = this.d;
            if (i > i2) {
                Arrays.fill(this.e, (Object) null);
                this.f = this.e.length - 1;
                this.g = 0;
                this.h = 0;
                return;
            }
            a((this.h + i) - i2);
            int i3 = this.g + 1;
            v81[] v81VarArr = this.e;
            if (i3 > v81VarArr.length) {
                v81[] v81VarArr2 = new v81[v81VarArr.length * 2];
                System.arraycopy(v81VarArr, 0, v81VarArr2, v81VarArr.length, v81VarArr.length);
                this.f = this.e.length - 1;
                this.e = v81VarArr2;
            }
            int i4 = this.f;
            this.f = i4 - 1;
            this.e[i4] = v81Var;
            this.g++;
            this.h += i;
        }

        public final void c(int i) {
            int iMin = Math.min(i, 16384);
            int i2 = this.d;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.b = Math.min(this.b, iMin);
            }
            this.c = true;
            this.d = iMin;
            int i3 = this.h;
            if (iMin < i3) {
                if (iMin != 0) {
                    a(i3 - iMin);
                    return;
                }
                Arrays.fill(this.e, (Object) null);
                this.f = this.e.length - 1;
                this.g = 0;
                this.h = 0;
            }
        }

        public final void d(kt ktVar) {
            xf1.d.getClass();
            long j = 0;
            long j2 = 0;
            for (int i = 0; i < ktVar.V(); i++) {
                j2 += (long) xf1.c[ktVar.j(i) & ExifInterface.MARKER];
            }
            if (((int) ((j2 + 7) >> 3)) >= ktVar.V()) {
                f(ktVar.V(), 127, 0);
                this.a.l0(ktVar);
                return;
            }
            fs fsVar = new fs();
            xf1.d.getClass();
            int i2 = 0;
            for (int i3 = 0; i3 < ktVar.V(); i3++) {
                int iJ = ktVar.j(i3) & ExifInterface.MARKER;
                int i4 = xf1.b[iJ];
                byte b = xf1.c[iJ];
                j = (j << b) | ((long) i4);
                i2 += b;
                while (i2 >= 8) {
                    i2 -= 8;
                    fsVar.r((int) (j >> i2));
                }
            }
            if (i2 > 0) {
                fsVar.r((int) ((j << (8 - i2)) | ((long) (255 >>> i2))));
            }
            kt ktVarZ = fsVar.Z();
            f(ktVarZ.a.length, 127, 128);
            this.a.l0(ktVarZ);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void e(java.util.List<defpackage.v81> r14) {
            /*
                Method dump skipped, instruction units count: 242
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: he1.b.e(java.util.List):void");
        }

        public final void f(int i, int i2, int i3) {
            if (i < i2) {
                this.a.o0(i | i3);
                return;
            }
            this.a.o0(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.a.o0(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.a.o0(i4);
        }
    }

    static {
        v81 v81Var = new v81(v81.i, "");
        int i = 0;
        kt ktVar = v81.f;
        kt ktVar2 = v81.g;
        kt ktVar3 = v81.h;
        kt ktVar4 = v81.e;
        v81[] v81VarArr = {v81Var, new v81(ktVar, "GET"), new v81(ktVar, "POST"), new v81(ktVar2, "/"), new v81(ktVar2, "/index.html"), new v81(ktVar3, ProxyConfig.MATCH_HTTP), new v81(ktVar3, "https"), new v81(ktVar4, "200"), new v81(ktVar4, "204"), new v81(ktVar4, "206"), new v81(ktVar4, "304"), new v81(ktVar4, "400"), new v81(ktVar4, "404"), new v81(ktVar4, "500"), new v81("accept-charset", ""), new v81("accept-encoding", "gzip, deflate"), new v81("accept-language", ""), new v81("accept-ranges", ""), new v81("accept", ""), new v81("access-control-allow-origin", ""), new v81("age", ""), new v81("allow", ""), new v81("authorization", ""), new v81("cache-control", ""), new v81("content-disposition", ""), new v81("content-encoding", ""), new v81("content-language", ""), new v81("content-length", ""), new v81("content-location", ""), new v81("content-range", ""), new v81("content-type", ""), new v81("cookie", ""), new v81("date", ""), new v81("etag", ""), new v81("expect", ""), new v81("expires", ""), new v81(Constants.MessagePayloadKeys.FROM, ""), new v81("host", ""), new v81("if-match", ""), new v81("if-modified-since", ""), new v81("if-none-match", ""), new v81("if-range", ""), new v81("if-unmodified-since", ""), new v81("last-modified", ""), new v81(zn.COL_LINK, ""), new v81(FirebaseAnalytics.Param.LOCATION, ""), new v81("max-forwards", ""), new v81("proxy-authenticate", ""), new v81("proxy-authorization", ""), new v81("range", ""), new v81("referer", ""), new v81("refresh", ""), new v81("retry-after", ""), new v81("server", ""), new v81("set-cookie", ""), new v81("strict-transport-security", ""), new v81("transfer-encoding", ""), new v81("user-agent", ""), new v81("vary", ""), new v81("via", ""), new v81("www-authenticate", "")};
        a = v81VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(v81VarArr.length);
        while (true) {
            v81[] v81VarArr2 = a;
            if (i >= v81VarArr2.length) {
                b = Collections.unmodifiableMap(linkedHashMap);
                return;
            } else {
                if (!linkedHashMap.containsKey(v81VarArr2[i].a)) {
                    linkedHashMap.put(v81VarArr2[i].a, Integer.valueOf(i));
                }
                i++;
            }
        }
    }

    public static kt a(kt ktVar) {
        int iV = ktVar.V();
        for (int i = 0; i < iV; i++) {
            byte bJ = ktVar.j(i);
            if (bJ >= 65 && bJ <= 90) {
                StringBuilder sbA = p12.a("PROTOCOL_ERROR response malformed: mixed case name: ");
                sbA.append(ktVar.o0());
                throw new IOException(sbA.toString());
            }
        }
        return ktVar;
    }
}
