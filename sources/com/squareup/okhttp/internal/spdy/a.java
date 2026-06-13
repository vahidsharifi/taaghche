package com.squareup.okhttp.internal.spdy;

import androidx.exifinterface.media.ExifInterface;
import androidx.webkit.ProxyConfig;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import defpackage.fs;
import defpackage.hd3;
import defpackage.kt;
import defpackage.p12;
import defpackage.sb2;
import defpackage.tq2;
import defpackage.wf1;
import defpackage.zn;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final Header[] a;
    public static final Map<kt, Integer> b;

    /* JADX INFO: renamed from: com.squareup.okhttp.internal.spdy.a$a, reason: collision with other inner class name */
    public static final class C0103a {
        public final tq2 b;
        public final List<Header> a = new ArrayList();
        public Header[] e = new Header[8];
        public int f = 7;
        public int g = 0;
        public int h = 0;
        public int c = 4096;
        public int d = 4096;

        public C0103a(hd3 hd3Var) {
            Logger logger = sb2.a;
            this.b = new tq2(hd3Var);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.squareup.okhttp.internal.spdy.Header>] */
        public final void a() {
            this.a.clear();
            Arrays.fill(this.e, (Object) null);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
        }

        public final int b(int i) {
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
                    Header[] headerArr = this.e;
                    i -= headerArr[length].hpackSize;
                    this.h -= headerArr[length].hpackSize;
                    this.g--;
                    i3++;
                }
                Header[] headerArr2 = this.e;
                System.arraycopy(headerArr2, i2 + 1, headerArr2, i2 + 1 + i3, this.g);
                this.f += i3;
            }
            return i3;
        }

        public final kt c(int i) {
            if (i >= 0 && i <= a.a.length - 1) {
                return a.a[i].name;
            }
            return this.e[this.f + 1 + (i - a.a.length)].name;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.squareup.okhttp.internal.spdy.Header>] */
        public final void d(Header header) {
            this.a.add(header);
            int i = header.hpackSize;
            int i2 = this.d;
            if (i > i2) {
                a();
                return;
            }
            b((this.h + i) - i2);
            int i3 = this.g + 1;
            Header[] headerArr = this.e;
            if (i3 > headerArr.length) {
                Header[] headerArr2 = new Header[headerArr.length * 2];
                System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                this.f = this.e.length - 1;
                this.e = headerArr2;
            }
            int i4 = this.f;
            this.f = i4 - 1;
            this.e[i4] = header;
            this.g++;
            this.h += i;
        }

        public final kt e() {
            int i = this.b.readByte() & ExifInterface.MARKER;
            boolean z = (i & 128) == 128;
            int iF = f(i, 127);
            if (!z) {
                return this.b.d(iF);
            }
            wf1 wf1Var = wf1.d;
            tq2 tq2Var = this.b;
            long j = iF;
            tq2Var.Q(j);
            byte[] bArrX = tq2Var.a.X(j);
            wf1Var.getClass();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            wf1.a aVar = wf1Var.a;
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
                        aVar = wf1Var.a;
                    } else {
                        i3 = i4;
                    }
                }
            }
            while (i3 > 0) {
                wf1.a aVar2 = aVar.a[(i2 << (8 - i3)) & 255];
                if (aVar2.a != null || aVar2.c > i3) {
                    break;
                }
                byteArrayOutputStream.write(aVar2.b);
                i3 -= aVar2.c;
                aVar = wf1Var.a;
            }
            return kt.y(byteArrayOutputStream.toByteArray());
        }

        public final int f(int i, int i2) {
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

        public b(fs fsVar) {
            this.a = fsVar;
        }

        public final void a(kt ktVar) {
            c(ktVar.V(), 127);
            this.a.l0(ktVar);
        }

        public final void b(List<Header> list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                kt ktVarA0 = list.get(i).name.a0();
                Integer num = a.b.get(ktVarA0);
                if (num != null) {
                    c(num.intValue() + 1, 15);
                    a(list.get(i).value);
                } else {
                    this.a.o0(0);
                    a(ktVarA0);
                    a(list.get(i).value);
                }
            }
        }

        public final void c(int i, int i2) {
            if (i < i2) {
                this.a.o0(i | 0);
                return;
            }
            this.a.o0(i2 | 0);
            int i3 = i - i2;
            while (i3 >= 128) {
                this.a.o0(128 | (i3 & 127));
                i3 >>>= 7;
            }
            this.a.o0(i3);
        }
    }

    static {
        Header header = new Header(Header.TARGET_AUTHORITY, "");
        int i = 0;
        kt ktVar = Header.TARGET_METHOD;
        kt ktVar2 = Header.TARGET_PATH;
        kt ktVar3 = Header.TARGET_SCHEME;
        kt ktVar4 = Header.RESPONSE_STATUS;
        Header[] headerArr = {header, new Header(ktVar, "GET"), new Header(ktVar, "POST"), new Header(ktVar2, "/"), new Header(ktVar2, "/index.html"), new Header(ktVar3, ProxyConfig.MATCH_HTTP), new Header(ktVar3, "https"), new Header(ktVar4, "200"), new Header(ktVar4, "204"), new Header(ktVar4, "206"), new Header(ktVar4, "304"), new Header(ktVar4, "400"), new Header(ktVar4, "404"), new Header(ktVar4, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header("content-type", ""), new Header("cookie", ""), new Header("date", ""), new Header("etag", ""), new Header("expect", ""), new Header("expires", ""), new Header(Constants.MessagePayloadKeys.FROM, ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header(zn.COL_LINK, ""), new Header(FirebaseAnalytics.Param.LOCATION, ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header("refresh", ""), new Header("retry-after", ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};
        a = headerArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(headerArr.length);
        while (true) {
            Header[] headerArr2 = a;
            if (i >= headerArr2.length) {
                b = Collections.unmodifiableMap(linkedHashMap);
                return;
            } else {
                if (!linkedHashMap.containsKey(headerArr2[i].name)) {
                    linkedHashMap.put(headerArr2[i].name, Integer.valueOf(i));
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
