package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.google.android.exoplayer2.extractor.mp3.IndexSeeker;
import com.google.firebase.perf.FirebasePerformance;
import defpackage.rm0;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import nene.downloadmanager.downloader.async.AsyncTaskCanceledException;
import nene.downloadmanager.exceptions.downloadfail.NeneDownloadFailException;
import nene.downloadmanager.exceptions.downloadfail.NeneNetworkBadResponseException;
import nene.downloadmanager.exceptions.downloadfail.NeneNetworkException;
import nene.downloadmanager.exceptions.downloadfail.NeneNetworkNotConnectedException;
import nene.downloadmanager.exceptions.downloadfail.NeneNetworkServer4xxException;
import nene.downloadmanager.exceptions.downloadfail.NeneNetworkServer5xxException;
import nene.downloadmanager.exceptions.downloadfail.NeneNetworkUnauthorizedException;
import nene.downloadmanager.exceptions.downloadfail.NeneNoCategoryException;
import nene.downloadmanager.exceptions.downloadfail.NeneStorageException;
import nene.downloadmanager.exceptions.downloadfail.TaghcheNetworkTokenExpiredException;

/* JADX INFO: loaded from: classes3.dex */
public final class v53 extends c82<Void, Object, Integer> {
    public static final String x = f72.b("SegmentDownloader");
    public static final Pattern y = Pattern.compile("\\s*bytes\\s+(\\d+)-(\\d+)/(\\d+)");
    public final int i;
    public final String j;
    public a k;
    public w53 s;
    public int u;
    public gn0 w;
    public int l = 10;
    public HttpURLConnection m = null;
    public InputStream n = null;
    public BufferedOutputStream o = null;
    public wn3 p = new wn3();
    public long q = 0;
    public long r = 0;
    public byte[] t = new byte[1024];
    public long v = 0;

    public interface a {
    }

    public v53(a aVar, w53 w53Var, gn0 gn0Var) {
        int i = w53Var.a;
        this.i = i;
        this.k = aVar;
        this.s = w53Var;
        this.w = gn0Var;
        this.j = it1.a("SegmentDownloader[", i, "]");
    }

    public static boolean n(int i) {
        return i == 100 || i == 200;
    }

    public static String v(int i) {
        if (i == 10) {
            return "UNDEFINED";
        }
        if (i == 100) {
            return FirebasePerformance.HttpMethod.CONNECT;
        }
        if (i == 200) {
            return "RECEIVE";
        }
        if (i == 300) {
            return "FINISH";
        }
        if (i == 400) {
            return "FAIL";
        }
        if (i == 500) {
            return "CANCEL";
        }
        String strA = it1.a(" **ERROR state=", i, "**");
        f72.f(x, "State is not correct: " + i);
        return strA;
    }

    @Override // defpackage.c82
    public final Integer c(Void[] voidArr) throws Throwable {
        kx0.h();
        try {
            if (this.s.e()) {
                u(300);
            } else {
                o();
                s();
                this.u = 0;
                this.v = System.currentTimeMillis();
                while (!this.s.e()) {
                    l();
                    p();
                    t();
                }
                r();
            }
        } catch (AsyncTaskCanceledException unused) {
            u(500);
        } catch (NeneDownloadFailException e) {
            if (u(400)) {
                q(0, false);
                this.a = e;
            }
        } catch (Exception e2) {
            NeneDownloadFailException neneDownloadFailException = new NeneDownloadFailException(h0.a(new StringBuilder(), this.j, " Unexpected error"), e2);
            if (u(400)) {
                q(0, false);
                this.a = neneDownloadFailException;
            }
        }
        BufferedOutputStream bufferedOutputStream = this.o;
        if (bufferedOutputStream != null) {
            try {
                bufferedOutputStream.flush();
            } catch (IOException unused2) {
            } catch (Exception e3) {
                f72.g(x, this.j + " Error when flushing output file", e3);
            }
            try {
                g82.a(this.o);
            } catch (Exception e4) {
                f72.g(x, this.j + " Error when closing output file", e4);
            }
            this.o = null;
        }
        k();
        kx0.h();
        return Integer.valueOf(this.l);
    }

    @Override // defpackage.c82
    public final void f(Integer num) {
        hn0 hn0Var = (hn0) this.k;
        hn0Var.getClass();
        hn0Var.l(this.i, 500);
    }

    @Override // defpackage.c82
    public final void g(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 300) {
            a aVar = this.k;
            long j = this.s.g;
            hn0 hn0Var = (hn0) aVar;
            if (j > hn0Var.g.c(this).a.g) {
                hn0Var.h(this, j);
            }
            hn0Var.l(this.i, 300);
            return;
        }
        if (iIntValue != 400) {
            ((hn0) this.k).g(this, null);
            return;
        }
        Exception exc = this.a;
        ((hn0) this.k).g(this, NeneDownloadFailException.a(exc));
    }

    @Override // defpackage.c82
    public final void h(Object... objArr) {
        if (e()) {
            return;
        }
        int iIntValue = ((Integer) objArr[0]).intValue();
        if (iIntValue == 1000) {
            hn0 hn0Var = (hn0) this.k;
            hn0Var.getClass();
            hn0Var.l(this.i, 100);
            return;
        }
        if (iIntValue != 2000) {
            if (iIntValue != 3000) {
                return;
            }
            ((hn0) this.k).h(this, ((Long) objArr[1]).longValue());
            return;
        }
        ((Long) objArr[1]).longValue();
        long jLongValue = ((Long) objArr[2]).longValue();
        long jLongValue2 = ((Long) objArr[3]).longValue();
        String str = objArr[4] == null ? null : (String) objArr[4];
        hn0 hn0Var2 = (hn0) this.k;
        hn0Var2.g.c(this).a.g(jLongValue);
        if (!TextUtils.isEmpty(str) && hn0Var2.l == null) {
            hn0Var2.l = str;
        }
        xm0 xm0Var = hn0Var2.f;
        if (xm0Var.h < 0) {
            xm0Var.h = jLongValue2;
            ArrayList<w53> arrayListA = w53.a(hn0Var2.a.a, xm0Var.b, xm0Var.c, jLongValue2, xm0Var.d, (String) xm0Var.e);
            hn0Var2.g.a.size();
            long j = arrayListA.get(0).d;
            if (arrayListA.size() > 1) {
                for (int i = 1; i < arrayListA.size(); i++) {
                    w53 w53Var = arrayListA.get(i);
                    try {
                        String str2 = w53Var.f;
                        int i2 = g82.a;
                        g82.b(new File(str2));
                        w53Var.f(0L);
                        w53Var.f(0L);
                        hn0Var2.a(w53Var, false);
                    } catch (NeneStorageException e) {
                        hn0Var2.d(e);
                        return;
                    }
                }
            }
        }
        long j2 = hn0Var2.f.h;
        hn0Var2.l(this.i, 200);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.LinkedList, java.util.List<x20>] */
    public final void k() {
        InputStream inputStream = this.n;
        if (inputStream != null) {
            try {
                g82.a(inputStream);
            } catch (Exception e) {
                f72.g(x, "Error when closing input stream", e);
            }
            this.n = null;
        }
        HttpURLConnection httpURLConnection = this.m;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e2) {
                f72.g(x, "Error when disconnecting HTTP connection", e2);
            }
            this.m = null;
        }
        wn3 wn3Var = this.p;
        wn3Var.a.clear();
        wn3Var.b = 0;
        wn3Var.c = 0L;
        wn3Var.d = 0L;
    }

    public final void l() throws Throwable {
        boolean z;
        IOException e;
        String string;
        o();
        boolean z2 = false;
        int i = 0;
        while (!z2) {
            b();
            k();
            i++;
            try {
                w53 w53Var = this.s;
                TextUtils.isEmpty(w53Var.b);
                URL url = new URL(w53Var.b);
                if (!(url.getProtocol().equalsIgnoreCase(ProxyConfig.MATCH_HTTP) || url.getProtocol().equalsIgnoreCase("https"))) {
                    throw new NeneNoCategoryException("URL protocol is not HTTP(S), URL: " + url);
                }
                int responseCode = -1;
                try {
                    url.toString();
                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                    this.m = httpURLConnection;
                    httpURLConnection.setConnectTimeout(20000);
                    this.m.setReadTimeout(20000);
                    this.m.setRequestProperty("Accept-Encoding", "identity");
                    StringBuilder sb = new StringBuilder();
                    sb.append("bytes=");
                    w53 w53Var2 = this.s;
                    sb.append(w53Var2.c + w53Var2.g);
                    sb.append("-");
                    sb.append(this.s.b() == 4611686018427387903L ? "" : Long.valueOf(this.s.b()));
                    string = sb.toString();
                    this.m.setRequestProperty("Range", string);
                    this.m.connect();
                    responseCode = this.m.getResponseCode();
                    this.n = this.m.getInputStream();
                } catch (IOException e2) {
                    z = z2;
                    e = e2;
                }
                if (responseCode <= 0) {
                    throw new IOException("Could not connect to '" + url + '\'');
                }
                b();
                if (responseCode == 206) {
                    z2 = true;
                } else {
                    try {
                        throw new NeneNetworkBadResponseException("HTTP response code is not correct (it must be 206), server does not support resume, Response code: " + responseCode + " Header Range: '" + string + "', URL: " + url);
                    } catch (IOException e3) {
                        e = e3;
                        z = true;
                    }
                }
                m(i, e, responseCode, "Network problem when connecting '" + url + '\'');
                z2 = z;
            } catch (MalformedURLException e4) {
                StringBuilder sbA = p12.a("URL is not valid, URL: ");
                w53 w53Var3 = this.s;
                TextUtils.isEmpty(w53Var3.b);
                sbA.append(w53Var3.b);
                sbA.append(", File: ");
                sbA.append(this.s.f);
                throw new NeneNoCategoryException(sbA.toString(), e4);
            }
        }
    }

    public final void m(int i, IOException iOException, int i2, String str) throws Throwable {
        Throwable neneNetworkNotConnectedException;
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.v;
        boolean z2 = false;
        if (f72.c(0) && i2 <= 0) {
            StringBuilder sb = new StringBuilder(str.length() + 16);
            s31.b(sb, this.j, ' ', str);
            if (i > 0) {
                sb.append(" (");
                sb.append("Try ");
                sb.append(i);
                z = true;
            } else {
                z = false;
            }
            if (jCurrentTimeMillis > 100) {
                if (z) {
                    sb.append(", ");
                } else {
                    sb.append(" (");
                    z = true;
                }
                sb.append("No network activity for ");
                sb.append(jCurrentTimeMillis / 1000);
                sb.append(" seconds");
            }
            if (z) {
                sb.append(')');
            }
            str = sb.toString();
        }
        if (i2 <= 0 && (i < 5 || jCurrentTimeMillis <= IndexSeeker.MIN_TIME_BETWEEN_POINTS_US)) {
            if (i > 0) {
                try {
                    Thread.sleep(5000L);
                    return;
                } catch (InterruptedException e) {
                    b();
                    f72.g(x, this.j + " There is a disturbance in the force!", e);
                    return;
                }
            }
            return;
        }
        int i3 = NeneNetworkException.c;
        if (i2 > 0) {
            StringBuilder sbA = p12.a(str);
            sbA.append(i2 > 0 ? it1.a(" (HTTP status code: ", i2, ")") : "");
            String string = sbA.toString();
            neneNetworkNotConnectedException = i2 != 432 ? i2 != 401 ? (i2 < 400 || i2 > 499) ? (i2 < 500 || i2 > 599) ? new NeneNetworkException(string) : new NeneNetworkServer5xxException(string) : new NeneNetworkServer4xxException(string) : new NeneNetworkUnauthorizedException(string) : new TaghcheNetworkTokenExpiredException(string);
        } else {
            Context context = e72.a;
            int i4 = g82.a;
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                z2 = true;
            }
            neneNetworkNotConnectedException = !z2 ? new NeneNetworkNotConnectedException(str) : new NeneNetworkException(str);
        }
        neneNetworkNotConnectedException.initCause(iOException);
        throw neneNetworkNotConnectedException;
    }

    public final void o() {
        if (u(100)) {
            j(1000);
        }
    }

    public final void p() throws NeneNetworkBadResponseException {
        String headerField = this.m.getHeaderField("Content-Range");
        if (TextUtils.isEmpty(headerField)) {
            StringBuilder sbA = p12.a("No Content-Range header field in response, URL: ");
            sbA.append(this.m);
            throw new NeneNetworkBadResponseException(sbA.toString());
        }
        Matcher matcher = y.matcher(headerField);
        if (!matcher.find()) {
            StringBuilder sbA2 = uh3.a("Value of Content-Range header field cannot be parsed: ", headerField, ", URL: ");
            sbA2.append(this.m);
            throw new NeneNetworkBadResponseException(sbA2.toString());
        }
        try {
            long j = Long.parseLong(matcher.group(1));
            long j2 = Long.parseLong(matcher.group(2));
            long j3 = Long.parseLong(matcher.group(3));
            w53 w53Var = this.s;
            if (j != w53Var.c + w53Var.g || j2 < j || j2 > w53Var.b() || j3 <= j2) {
                StringBuilder sbA3 = uh3.a("Value of Content-Rangeis not good: ", headerField, ", SegmentInfo: ");
                sbA3.append(this.s.toString());
                throw new NeneNetworkBadResponseException(sbA3.toString());
            }
            this.s.g(j2);
            this.p.a(0L);
            String headerField2 = this.m.getHeaderField("Content-MD5");
            if (TextUtils.isEmpty(headerField2)) {
                headerField2 = null;
            }
            if (u(200)) {
                j(2000, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), headerField2);
            }
        } catch (NumberFormatException e) {
            StringBuilder sbA4 = uh3.a("Value of Content-Range header field cannot be parsed: ", headerField, ", URL: ");
            sbA4.append(this.m);
            throw new NeneNetworkBadResponseException(sbA4.toString(), e);
        }
    }

    public final void q(int i, boolean z) {
        long j = i;
        long j2 = this.r + j;
        this.r = j2;
        if (j2 <= 0) {
            return;
        }
        this.p.a(j);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z || jCurrentTimeMillis >= this.q + 500) {
            this.q = jCurrentTimeMillis;
            this.r = 0L;
            j(3000, Long.valueOf(this.s.g));
        }
    }

    public final void r() throws NeneStorageException {
        BufferedOutputStream bufferedOutputStream = this.o;
        if (bufferedOutputStream != null) {
            try {
                bufferedOutputStream.flush();
                this.o.close();
                this.o = null;
            } catch (IOException e) {
                StringBuilder sbA = p12.a("Exception when closing file stream, File: ");
                sbA.append(this.s.f);
                throw new NeneStorageException(sbA.toString(), e);
            }
        }
        u(300);
    }

    public final void s() throws NeneStorageException, AsyncTaskCanceledException, NeneNoCategoryException {
        b();
        w53 w53Var = this.s;
        long j = w53Var.g;
        if ((w53Var.b() - (w53Var.c + w53Var.g)) + 1 <= 0) {
            StringBuilder sbA = p12.a("Some data about segment range is not correct, ");
            sbA.append(this.s.toString());
            throw new NeneNoCategoryException(sbA.toString());
        }
        try {
            if (this.w == null) {
                this.o = new BufferedOutputStream(new FileOutputStream(this.s.f, true));
                return;
            }
            gn0 gn0Var = this.w;
            w53 w53Var2 = this.s;
            this.o = new BufferedOutputStream(((rm0.b) gn0Var).a(w53Var2.f, w53Var2.h, w53Var2.i));
        } catch (FileNotFoundException e) {
            StringBuilder sbA2 = p12.a("Exception when opening segment file: ");
            sbA2.append(this.s.f);
            throw new NeneStorageException(sbA2.toString(), e);
        }
    }

    public final void t() throws Throwable {
        this.u++;
        int i = 0;
        while (i >= 0) {
            b();
            try {
                int i2 = this.n.read(this.t);
                if (i2 <= 0) {
                    if (i2 >= 0) {
                        f72.f(x, "readCount == 0, Did not expect this to happen");
                        int i3 = this.u;
                        StringBuilder sbA = p12.a("Return value of InputStream.read() was 0, URL: ");
                        sbA.append(this.m);
                        m(i3, new EOFException(sbA.toString()), -1, "readCount == 0, Did not expect this to happen");
                        return;
                    }
                    if (this.s.e()) {
                        return;
                    }
                    int i4 = this.u;
                    StringBuilder sbA2 = p12.a("Connection closed early when read from input stream, URL: ");
                    sbA2.append(this.m);
                    m(i4, new EOFException(sbA2.toString()), -1, "Connection closed");
                    return;
                }
                this.u = 0;
                this.v = System.currentTimeMillis();
                w53 w53Var = this.s;
                long j = i2;
                if (w53Var.g + j > w53Var.d()) {
                    StringBuilder sbA3 = p12.a("File sent by server is larger than expected, URL: ");
                    sbA3.append(this.m);
                    throw new NeneNoCategoryException(sbA3.toString());
                }
                try {
                    this.o.write(this.t, 0, i2);
                    w53 w53Var2 = this.s;
                    w53Var2.f(w53Var2.g + j);
                    q(i2, true);
                    i = i2;
                } catch (IOException e) {
                    StringBuilder sbA4 = p12.a("Exception when writing downloaded data to file: ");
                    sbA4.append(this.s.f);
                    throw new NeneStorageException(sbA4.toString(), e);
                }
            } catch (IOException e2) {
                m(this.u, e2, -1, "Network problem when read from input stream");
                return;
            }
        }
    }

    public final boolean u(int i) {
        int i2 = this.l;
        if (i == i2) {
            return false;
        }
        if (i2 != 10 && (i2 != 100 ? i2 != 200 || (i != 100 && i != 500 && i != 400 && i != 300) : i != 200 && i != 500 && i != 400)) {
            v(i2);
            v(i);
        }
        v(this.l);
        v(i);
        this.l = i;
        return true;
    }
}
