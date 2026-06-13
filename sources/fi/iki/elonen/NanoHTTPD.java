package fi.iki.elonen;

import androidx.browser.trusted.sharing.ShareTarget;
import androidx.core.app.NotificationCompat;
import androidx.webkit.internal.AssetHelper;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.FileTypes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.squareup.okhttp.internal.http.StatusLine;
import defpackage.jt0;
import defpackage.p12;
import defpackage.t6;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NanoHTTPD {
    public static final Pattern h = Pattern.compile("([ |\t]*Content-Disposition[ |\t]*:)(.*)", 2);
    public static final Pattern i = Pattern.compile("([ |\t]*content-type[ |\t]*:)(.*)", 2);
    public static final Pattern j = Pattern.compile("[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]");
    public static final Logger k = Logger.getLogger(NanoHTTPD.class.getName());
    public final int b;
    public volatile ServerSocket c;
    public Thread e;
    public g d = new g();
    public final String a = "localhost";
    public q g = new j();
    public a f = new f();

    public interface a {
    }

    public class b implements Runnable {
        public final InputStream a;
        public final Socket b;

        public b(InputStream inputStream, Socket socket) {
            this.a = inputStream;
            this.b = socket;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Socket socket;
            OutputStream outputStream = null;
            try {
                try {
                    outputStream = this.b.getOutputStream();
                    ((j) NanoHTTPD.this.g).getClass();
                    k kVar = NanoHTTPD.this.new k(new i(), this.a, outputStream, this.b.getInetAddress());
                    while (!this.b.isClosed()) {
                        kVar.d();
                    }
                    NanoHTTPD.e(outputStream);
                    NanoHTTPD.e(this.a);
                    socket = this.b;
                } catch (Exception e) {
                    if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                        NanoHTTPD.k.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
                    }
                    NanoHTTPD.e(outputStream);
                    NanoHTTPD.e(this.a);
                    socket = this.b;
                }
                NanoHTTPD.e(socket);
                ((f) NanoHTTPD.this.f).a(this);
            } catch (Throwable th) {
                NanoHTTPD.e(outputStream);
                NanoHTTPD.e(this.a);
                NanoHTTPD.e(this.b);
                ((f) NanoHTTPD.this.f).a(this);
                throw th;
            }
        }
    }

    public static class c {
        public static final Pattern e = Pattern.compile("[ |\t]*([^/^ ^;^,]+/[^ ^;^,]+)", 2);
        public static final Pattern f = Pattern.compile("[ |\t]*(charset)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);
        public static final Pattern g = Pattern.compile("[ |\t]*(boundary)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);
        public final String a;
        public final String b;
        public final String c;
        public final String d;

        public c(String str) {
            this.a = str;
            if (str != null) {
                this.b = a(str, e, "", 1);
                this.c = a(str, f, null, 2);
            } else {
                this.b = "";
                this.c = "UTF-8";
            }
            if (ShareTarget.ENCODING_TYPE_MULTIPART.equalsIgnoreCase(this.b)) {
                this.d = a(str, g, null, 2);
            } else {
                this.d = null;
            }
        }

        public final String a(String str, Pattern pattern, String str2, int i) {
            Matcher matcher = pattern.matcher(str);
            return matcher.find() ? matcher.group(i) : str2;
        }

        public final String b() {
            String str = this.c;
            return str == null ? C.ASCII_NAME : str;
        }
    }

    public static class d {
    }

    public class e implements Iterable<String> {
        public final HashMap<String, String> a = new HashMap<>();
        public final ArrayList<d> b = new ArrayList<>();

        public e(Map<String, String> map) {
            String str = map.get("cookie");
            if (str != null) {
                for (String str2 : str.split(";")) {
                    String[] strArrSplit = str2.trim().split("=");
                    if (strArrSplit.length == 2) {
                        this.a.put(strArrSplit[0], strArrSplit[1]);
                    }
                }
            }
        }

        public final void a(m mVar) {
            Iterator<d> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().getClass();
                mVar.a("Set-Cookie", String.format("%s=%s; expires=%s", null, null, null));
            }
        }

        @Override // java.lang.Iterable
        public final Iterator<String> iterator() {
            return this.a.keySet().iterator();
        }
    }

    public static class f implements a {
        public long a;
        public final List<b> b = Collections.synchronizedList(new ArrayList());

        public final void a(b bVar) {
            this.b.remove(bVar);
        }

        public final void b(b bVar) {
            this.a++;
            Thread thread = new Thread(bVar);
            thread.setDaemon(true);
            StringBuilder sbA = p12.a("NanoHttpd Request Processor (#");
            sbA.append(this.a);
            sbA.append(")");
            thread.setName(sbA.toString());
            this.b.add(bVar);
            thread.start();
        }
    }

    public static class g {
    }

    public static class h implements o {
        public final File a;
        public final FileOutputStream b;

        public h(File file) throws IOException {
            File fileCreateTempFile = File.createTempFile("NanoHTTPD-", "", file);
            this.a = fileCreateTempFile;
            this.b = new FileOutputStream(fileCreateTempFile);
        }

        public final String a() {
            return this.a.getAbsolutePath();
        }

        @Override // fi.iki.elonen.NanoHTTPD.o
        public final void delete() throws Exception {
            NanoHTTPD.e(this.b);
            if (this.a.delete()) {
                return;
            }
            StringBuilder sbA = p12.a("could not delete temporary file: ");
            sbA.append(this.a.getAbsolutePath());
            throw new Exception(sbA.toString());
        }
    }

    public static class i implements p {
        public final File a;
        public final List<o> b;

        public i() {
            File file = new File(System.getProperty("java.io.tmpdir"));
            this.a = file;
            if (!file.exists()) {
                file.mkdirs();
            }
            this.b = new ArrayList();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<fi.iki.elonen.NanoHTTPD$o>] */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<fi.iki.elonen.NanoHTTPD$o>] */
        public final void a() {
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                try {
                    ((o) it.next()).delete();
                } catch (Exception e) {
                    NanoHTTPD.k.log(Level.WARNING, "could not delete file ", (Throwable) e);
                }
            }
            this.b.clear();
        }
    }

    public class j implements q {
    }

    public class k implements l {
        public final p a;
        public final OutputStream b;
        public final BufferedInputStream c;
        public int d;
        public int e;
        public int f;
        public Map<String, List<String>> g;
        public Map<String, String> h;
        public e i;
        public String j;
        public String k;
        public String l;

        public k(p pVar, InputStream inputStream, OutputStream outputStream, InetAddress inetAddress) {
            this.a = pVar;
            this.c = new BufferedInputStream(inputStream, 8192);
            this.b = outputStream;
            this.k = (inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) ? "127.0.0.1" : inetAddress.getHostAddress().toString();
            if (!inetAddress.isLoopbackAddress() && !inetAddress.isAnyLocalAddress()) {
                inetAddress.getHostName().getClass();
            }
            this.h = new HashMap();
        }

        public final void a(BufferedReader bufferedReader, Map<String, String> map, Map<String, List<String>> map2, Map<String, String> map3) throws ResponseException {
            String strB;
            m.d dVar = m.d.BAD_REQUEST;
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(line);
                if (!stringTokenizer.hasMoreTokens()) {
                    throw new ResponseException(dVar, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
                }
                map.put(FirebaseAnalytics.Param.METHOD, stringTokenizer.nextToken());
                if (!stringTokenizer.hasMoreTokens()) {
                    throw new ResponseException(dVar, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
                }
                String strNextToken = stringTokenizer.nextToken();
                int iIndexOf = strNextToken.indexOf(63);
                if (iIndexOf >= 0) {
                    c(strNextToken.substring(iIndexOf + 1), map2);
                    strB = NanoHTTPD.b(strNextToken.substring(0, iIndexOf));
                } else {
                    strB = NanoHTTPD.b(strNextToken);
                }
                if (stringTokenizer.hasMoreTokens()) {
                    this.l = stringTokenizer.nextToken();
                } else {
                    this.l = "HTTP/1.1";
                    NanoHTTPD.k.log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
                }
                String line2 = bufferedReader.readLine();
                while (line2 != null && !line2.trim().isEmpty()) {
                    int iIndexOf2 = line2.indexOf(58);
                    if (iIndexOf2 >= 0) {
                        map3.put(line2.substring(0, iIndexOf2).trim().toLowerCase(Locale.US), line2.substring(iIndexOf2 + 1).trim());
                    }
                    line2 = bufferedReader.readLine();
                }
                map.put(NotificationCompat.MessagingStyle.Message.KEY_DATA_URI, strB);
            } catch (IOException e) {
                StringBuilder sbA = p12.a("SERVER INTERNAL ERROR: IOException: ");
                sbA.append(e.getMessage());
                throw new ResponseException(sbA.toString(), e);
            }
        }

        public final void b(c cVar, ByteBuffer byteBuffer, Map<String, List<String>> map, Map<String, String> map2) throws Throwable {
            byte b;
            m.d dVar;
            Matcher matcher;
            c cVar2 = cVar;
            m.d dVar2 = m.d.BAD_REQUEST;
            m.d dVar3 = m.d.INTERNAL_ERROR;
            try {
                int[] iArrF = f(byteBuffer, cVar2.d.getBytes());
                if (iArrF.length < 2) {
                    throw new ResponseException(dVar2, "BAD REQUEST: Content type is multipart/form-data but contains less than two boundary strings.");
                }
                int i = 1024;
                byte[] bArr = new byte[1024];
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                while (i3 < iArrF.length - 1) {
                    byteBuffer.position(iArrF[i3]);
                    int iRemaining = byteBuffer.remaining() < i ? byteBuffer.remaining() : 1024;
                    byteBuffer.get(bArr, i2, iRemaining);
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, i2, iRemaining), Charset.forName(cVar.b())), iRemaining);
                    String line = bufferedReader.readLine();
                    if (line == null || !line.contains(cVar2.d)) {
                        throw new ResponseException(dVar2, "BAD REQUEST: Content type is multipart/form-data but chunk does not start with boundary.");
                    }
                    String line2 = bufferedReader.readLine();
                    String string = null;
                    String strTrim = null;
                    int i5 = i4;
                    int i6 = 2;
                    String strGroup = null;
                    while (line2 != null && line2.trim().length() > 0) {
                        Matcher matcher2 = NanoHTTPD.h.matcher(line2);
                        if (matcher2.matches()) {
                            dVar = dVar2;
                            Matcher matcher3 = NanoHTTPD.j.matcher(matcher2.group(2));
                            while (matcher3.find()) {
                                String str = strGroup;
                                String strGroup2 = matcher3.group(1);
                                if ("name".equalsIgnoreCase(strGroup2)) {
                                    string = matcher3.group(2);
                                } else {
                                    if ("filename".equalsIgnoreCase(strGroup2)) {
                                        strGroup = matcher3.group(2);
                                        if (strGroup.isEmpty()) {
                                            matcher = matcher3;
                                        } else if (i5 > 0) {
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(string);
                                            matcher = matcher3;
                                            sb.append(String.valueOf(i5));
                                            i5++;
                                            string = sb.toString();
                                        } else {
                                            matcher = matcher3;
                                            i5++;
                                        }
                                    }
                                    matcher3 = matcher;
                                }
                                matcher = matcher3;
                                strGroup = str;
                                matcher3 = matcher;
                            }
                        } else {
                            dVar = dVar2;
                        }
                        Matcher matcher4 = NanoHTTPD.i.matcher(line2);
                        if (matcher4.matches()) {
                            strTrim = matcher4.group(2).trim();
                        }
                        line2 = bufferedReader.readLine();
                        i6++;
                        dVar2 = dVar;
                    }
                    m.d dVar4 = dVar2;
                    int i7 = 0;
                    while (true) {
                        int i8 = i6 - 1;
                        if (i6 <= 0) {
                            break;
                        }
                        do {
                            b = bArr[i7];
                            i7++;
                        } while (b != 10);
                        i6 = i8;
                    }
                    if (i7 >= iRemaining - 4) {
                        throw new ResponseException(dVar3, "Multipart header size exceeds MAX_HEADER_SIZE.");
                    }
                    int i9 = iArrF[i3] + i7;
                    i3++;
                    int i10 = iArrF[i3] - 4;
                    byteBuffer.position(i9);
                    List<String> arrayList = map.get(string);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        map.put(string, arrayList);
                    }
                    if (strTrim == null) {
                        byte[] bArr2 = new byte[i10 - i9];
                        byteBuffer.get(bArr2);
                        arrayList.add(new String(bArr2, cVar.b()));
                    } else {
                        String strJ = j(byteBuffer, i9, i10 - i9);
                        if (map2.containsKey(string)) {
                            int i11 = 2;
                            while (true) {
                                if (!map2.containsKey(string + i11)) {
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                            map2.put(string + i11, strJ);
                        } else {
                            map2.put(string, strJ);
                        }
                        arrayList.add(strGroup);
                    }
                    cVar2 = cVar;
                    i4 = i5;
                    dVar2 = dVar4;
                    i = 1024;
                    i2 = 0;
                }
            } catch (ResponseException e) {
                throw e;
            } catch (Exception e2) {
                throw new ResponseException(dVar3, e2.toString());
            }
        }

        public final void c(String str, Map<String, List<String>> map) {
            String strTrim;
            String strB;
            if (str == null) {
                this.j = "";
                return;
            }
            this.j = str;
            StringTokenizer stringTokenizer = new StringTokenizer(str, "&");
            while (stringTokenizer.hasMoreTokens()) {
                String strNextToken = stringTokenizer.nextToken();
                int iIndexOf = strNextToken.indexOf(61);
                if (iIndexOf >= 0) {
                    strTrim = NanoHTTPD.b(strNextToken.substring(0, iIndexOf)).trim();
                    strB = NanoHTTPD.b(strNextToken.substring(iIndexOf + 1));
                } else {
                    strTrim = NanoHTTPD.b(strNextToken).trim();
                    strB = "";
                }
                List<String> arrayList = map.get(strTrim);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    map.put(strTrim, arrayList);
                }
                arrayList.add(strB);
            }
        }

        /* JADX WARN: Type inference failed for: r0v35, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
        /* JADX WARN: Type inference failed for: r4v19, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
        /* JADX WARN: Type inference failed for: r4v25, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
        /* JADX WARN: Type inference failed for: r4v7, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
        /* JADX WARN: Type inference failed for: r8v13, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
        public final void d() {
            byte[] bArr;
            boolean z;
            m.d dVar = m.d.INTERNAL_ERROR;
            m mVarF = null;
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    bArr = new byte[8192];
                                    z = false;
                                    this.d = 0;
                                    this.e = 0;
                                    this.c.mark(8192);
                                } catch (IOException e) {
                                    NanoHTTPD.d(dVar, AssetHelper.DEFAULT_MIME_TYPE, "SERVER INTERNAL ERROR: IOException: " + e.getMessage()).y(this.b);
                                    NanoHTTPD.e(this.b);
                                }
                            } catch (SocketTimeoutException e2) {
                                throw e2;
                            }
                        } catch (SSLException e3) {
                            NanoHTTPD.d(dVar, AssetHelper.DEFAULT_MIME_TYPE, "SSL PROTOCOL FAILURE: " + e3.getMessage()).y(this.b);
                            NanoHTTPD.e(this.b);
                        }
                    } catch (ResponseException e4) {
                        NanoHTTPD.d(e4.a(), AssetHelper.DEFAULT_MIME_TYPE, e4.getMessage()).y(this.b);
                        NanoHTTPD.e(this.b);
                    }
                    try {
                        int i = this.c.read(bArr, 0, 8192);
                        if (i == -1) {
                            NanoHTTPD.e(this.c);
                            NanoHTTPD.e(this.b);
                            throw new SocketException("NanoHttpd Shutdown");
                        }
                        while (i > 0) {
                            int i2 = this.e + i;
                            this.e = i2;
                            int iE = e(bArr, i2);
                            this.d = iE;
                            if (iE > 0) {
                                break;
                            }
                            BufferedInputStream bufferedInputStream = this.c;
                            int i3 = this.e;
                            i = bufferedInputStream.read(bArr, i3, 8192 - i3);
                        }
                        if (this.d < this.e) {
                            this.c.reset();
                            this.c.skip(this.d);
                        }
                        this.g = new HashMap();
                        ?? r4 = this.h;
                        if (r4 == 0) {
                            this.h = new HashMap();
                        } else {
                            r4.clear();
                        }
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, this.e)));
                        HashMap map = new HashMap();
                        a(bufferedReader, map, this.g, this.h);
                        String str = this.k;
                        if (str != null) {
                            this.h.put("remote-addr", str);
                            this.h.put("http-client-ip", this.k);
                        }
                        int iA = jt0.a((String) map.get(FirebaseAnalytics.Param.METHOD));
                        this.f = iA;
                        if (iA == 0) {
                            throw new ResponseException(m.d.BAD_REQUEST, "BAD REQUEST: Syntax error. HTTP verb " + ((String) map.get(FirebaseAnalytics.Param.METHOD)) + " unhandled.");
                        }
                        this.i = new e(this.h);
                        String str2 = (String) this.h.get("connection");
                        boolean z2 = "HTTP/1.1".equals(this.l) && (str2 == null || !str2.matches("(?i).*close.*"));
                        mVarF = NanoHTTPD.this.f(this);
                        if (mVarF == null) {
                            throw new ResponseException(dVar, "SERVER INTERNAL ERROR: Serve() returned a null response.");
                        }
                        String str3 = (String) this.h.get("accept-encoding");
                        this.i.a(mVarF);
                        mVarF.X(this.f);
                        if (NanoHTTPD.this.g(mVarF) && str3 != null && str3.contains("gzip")) {
                            z = true;
                        }
                        mVarF.R(z);
                        mVarF.V(z2);
                        mVarF.y(this.b);
                        if (!z2 || mVarF.g()) {
                            throw new SocketException("NanoHttpd Shutdown");
                        }
                        NanoHTTPD.e(mVarF);
                        ((i) this.a).a();
                    } catch (SSLException e5) {
                        throw e5;
                    } catch (IOException unused) {
                        NanoHTTPD.e(this.c);
                        NanoHTTPD.e(this.b);
                        throw new SocketException("NanoHttpd Shutdown");
                    }
                } catch (SocketException e6) {
                    throw e6;
                }
            } catch (Throwable th) {
                NanoHTTPD.e(null);
                ((i) this.a).a();
                throw th;
            }
        }

        public final int e(byte[] bArr, int i) {
            int i2;
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                if (i4 >= i) {
                    return 0;
                }
                if (bArr[i3] == 13 && bArr[i4] == 10 && (i2 = i3 + 3) < i && bArr[i3 + 2] == 13 && bArr[i2] == 10) {
                    return i3 + 4;
                }
                if (bArr[i3] == 10 && bArr[i4] == 10) {
                    return i3 + 2;
                }
                i3 = i4;
            }
        }

        public final int[] f(ByteBuffer byteBuffer, byte[] bArr) {
            int[] iArr = new int[0];
            if (byteBuffer.remaining() < bArr.length) {
                return iArr;
            }
            int length = bArr.length + 4096;
            byte[] bArr2 = new byte[length];
            int iRemaining = byteBuffer.remaining() < length ? byteBuffer.remaining() : length;
            byteBuffer.get(bArr2, 0, iRemaining);
            int length2 = iRemaining - bArr.length;
            int i = 0;
            do {
                for (int i2 = 0; i2 < length2; i2++) {
                    for (int i3 = 0; i3 < bArr.length && bArr2[i2 + i3] == bArr[i3]; i3++) {
                        if (i3 == bArr.length - 1) {
                            int[] iArr2 = new int[iArr.length + 1];
                            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                            iArr2[iArr.length] = i + i2;
                            iArr = iArr2;
                        }
                    }
                }
                i += length2;
                System.arraycopy(bArr2, length - bArr.length, bArr2, 0, bArr.length);
                length2 = length - bArr.length;
                if (byteBuffer.remaining() < length2) {
                    length2 = byteBuffer.remaining();
                }
                byteBuffer.get(bArr2, bArr.length, length2);
            } while (length2 > 0);
            return iArr;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<java.lang.String, java.util.List<java.lang.String>>] */
        /* JADX WARN: Type inference failed for: r3v0, types: [java.util.HashMap, java.util.Map<java.lang.String, java.util.List<java.lang.String>>] */
        @Deprecated
        public final Map<String, String> g() {
            HashMap map = new HashMap();
            for (String str : this.g.keySet()) {
                map.put(str, ((List) this.g.get(str)).get(0));
            }
            return map;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final RandomAccessFile h() {
            try {
                i iVar = (i) this.a;
                h hVar = new h(iVar.a);
                iVar.b.add(hVar);
                return new RandomAccessFile(hVar.a(), "rw");
            } catch (Exception e) {
                throw new Error(e);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
        /* JADX WARN: Type inference failed for: r3v16, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
        public final void i(Map<String, String> map) {
            long j;
            DataOutput dataOutputH;
            ByteArrayOutputStream byteArrayOutputStream;
            ByteBuffer map2;
            RandomAccessFile randomAccessFile = 0;
            try {
                if (this.h.containsKey("content-length")) {
                    j = Long.parseLong((String) this.h.get("content-length"));
                } else {
                    j = this.d < this.e ? r4 - r3 : 0L;
                }
                if (j < 1024) {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    dataOutputH = new DataOutputStream(byteArrayOutputStream);
                } else {
                    dataOutputH = h();
                    byteArrayOutputStream = null;
                    randomAccessFile = dataOutputH;
                }
                byte[] bArr = new byte[512];
                while (this.e >= 0 && j > 0) {
                    int i = this.c.read(bArr, 0, (int) Math.min(j, 512L));
                    this.e = i;
                    j -= (long) i;
                    if (i > 0) {
                        dataOutputH.write(bArr, 0, i);
                    }
                }
                if (byteArrayOutputStream != null) {
                    map2 = ByteBuffer.wrap(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
                } else {
                    map2 = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length());
                    randomAccessFile.seek(0L);
                }
                if (t6.a(3, this.f)) {
                    c cVar = new c((String) this.h.get("content-type"));
                    if (!ShareTarget.ENCODING_TYPE_MULTIPART.equalsIgnoreCase(cVar.b)) {
                        byte[] bArr2 = new byte[map2.remaining()];
                        map2.get(bArr2);
                        String strTrim = new String(bArr2, cVar.b()).trim();
                        if (ShareTarget.ENCODING_TYPE_URL_ENCODED.equalsIgnoreCase(cVar.b)) {
                            c(strTrim, this.g);
                        } else if (strTrim.length() != 0) {
                            map.put("postData", strTrim);
                        }
                    } else {
                        if (cVar.d == null) {
                            throw new ResponseException(m.d.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but boundary missing. Usage: GET /example/file.html");
                        }
                        b(cVar, map2, this.g, map);
                    }
                } else if (t6.a(2, this.f)) {
                    map.put(FirebaseAnalytics.Param.CONTENT, j(map2, 0, map2.limit()));
                }
                NanoHTTPD.e(randomAccessFile);
            } catch (Throwable th) {
                NanoHTTPD.e(null);
                throw th;
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final String j(ByteBuffer byteBuffer, int i, int i2) throws Throwable {
            FileOutputStream fileOutputStream;
            h hVar;
            ByteBuffer byteBufferDuplicate;
            if (i2 <= 0) {
                return "";
            }
            try {
                try {
                    i iVar = (i) this.a;
                    hVar = new h(iVar.a);
                    iVar.b.add(hVar);
                    byteBufferDuplicate = byteBuffer.duplicate();
                    fileOutputStream = new FileOutputStream(hVar.a());
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = null;
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                FileChannel channel = fileOutputStream.getChannel();
                byteBufferDuplicate.position(i).limit(i + i2);
                channel.write(byteBufferDuplicate.slice());
                String strA = hVar.a();
                NanoHTTPD.e(fileOutputStream);
                return strA;
            } catch (Exception e2) {
                e = e2;
                throw new Error(e);
            } catch (Throwable th2) {
                th = th2;
                NanoHTTPD.e(fileOutputStream);
                throw th;
            }
        }
    }

    public interface l {
    }

    public static class m implements Closeable {
        public c a;
        public String b;
        public InputStream c;
        public long d;
        public final Map<String, String> e = new a();
        public final Map<String, String> f = new HashMap();
        public int g;
        public boolean h;
        public boolean i;
        public boolean j;

        public class a extends HashMap<String, String> {
            public a() {
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final Object put(Object obj, Object obj2) {
                String str = (String) obj;
                String str2 = (String) obj2;
                m.this.f.put(str == null ? str : str.toLowerCase(), str2);
                return (String) super.put(str, str2);
            }
        }

        public static class b extends FilterOutputStream {
            public b(OutputStream outputStream) {
                super(outputStream);
            }

            public final void a() throws IOException {
                ((FilterOutputStream) this).out.write("0\r\n\r\n".getBytes());
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int i) throws IOException {
                write(new byte[]{(byte) i}, 0, 1);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr) throws IOException {
                write(bArr, 0, bArr.length);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr, int i, int i2) throws IOException {
                if (i2 == 0) {
                    return;
                }
                ((FilterOutputStream) this).out.write(String.format("%x\r\n", Integer.valueOf(i2)).getBytes());
                ((FilterOutputStream) this).out.write(bArr, i, i2);
                ((FilterOutputStream) this).out.write("\r\n".getBytes());
            }
        }

        public interface c {
        }

        public enum d implements c {
            /* JADX INFO: Fake field, exist only in values array */
            SWITCH_PROTOCOL(101, "Switching Protocols"),
            OK(200, "OK"),
            /* JADX INFO: Fake field, exist only in values array */
            CREATED(201, "Created"),
            /* JADX INFO: Fake field, exist only in values array */
            ACCEPTED(202, "Accepted"),
            /* JADX INFO: Fake field, exist only in values array */
            NO_CONTENT(204, "No Content"),
            PARTIAL_CONTENT(206, "Partial Content"),
            /* JADX INFO: Fake field, exist only in values array */
            MULTI_STATUS(207, "Multi-Status"),
            /* JADX INFO: Fake field, exist only in values array */
            REDIRECT(301, "Moved Permanently"),
            /* JADX INFO: Fake field, exist only in values array */
            FOUND(302, "Found"),
            /* JADX INFO: Fake field, exist only in values array */
            REDIRECT_SEE_OTHER(303, "See Other"),
            /* JADX INFO: Fake field, exist only in values array */
            NOT_MODIFIED(304, "Not Modified"),
            /* JADX INFO: Fake field, exist only in values array */
            TOO_MANY_REQUESTS(StatusLine.HTTP_TEMP_REDIRECT, "Temporary Redirect"),
            BAD_REQUEST(400, "Bad Request"),
            /* JADX INFO: Fake field, exist only in values array */
            TOO_MANY_REQUESTS(401, "Unauthorized"),
            /* JADX INFO: Fake field, exist only in values array */
            EXPECTATION_FAILED(403, "Forbidden"),
            NOT_FOUND(404, "Not Found"),
            /* JADX INFO: Fake field, exist only in values array */
            EXPECTATION_FAILED(405, "Method Not Allowed"),
            /* JADX INFO: Fake field, exist only in values array */
            TOO_MANY_REQUESTS(406, "Not Acceptable"),
            /* JADX INFO: Fake field, exist only in values array */
            EXPECTATION_FAILED(408, "Request Timeout"),
            /* JADX INFO: Fake field, exist only in values array */
            TOO_MANY_REQUESTS(409, "Conflict"),
            /* JADX INFO: Fake field, exist only in values array */
            EXPECTATION_FAILED(410, "Gone"),
            /* JADX INFO: Fake field, exist only in values array */
            TOO_MANY_REQUESTS(411, "Length Required"),
            /* JADX INFO: Fake field, exist only in values array */
            EXPECTATION_FAILED(412, "Precondition Failed"),
            /* JADX INFO: Fake field, exist only in values array */
            TOO_MANY_REQUESTS(413, "Payload Too Large"),
            /* JADX INFO: Fake field, exist only in values array */
            EXPECTATION_FAILED(415, "Unsupported Media Type"),
            /* JADX INFO: Fake field, exist only in values array */
            TOO_MANY_REQUESTS(416, "Requested Range Not Satisfiable"),
            /* JADX INFO: Fake field, exist only in values array */
            EXPECTATION_FAILED(417, "Expectation Failed"),
            /* JADX INFO: Fake field, exist only in values array */
            TOO_MANY_REQUESTS(ConfigFetchHandler.HTTP_TOO_MANY_REQUESTS, "Too Many Requests"),
            INTERNAL_ERROR(500, "Internal Server Error"),
            /* JADX INFO: Fake field, exist only in values array */
            NOT_IMPLEMENTED(501, "Not Implemented"),
            /* JADX INFO: Fake field, exist only in values array */
            SERVICE_UNAVAILABLE(503, "Service Unavailable"),
            /* JADX INFO: Fake field, exist only in values array */
            UNSUPPORTED_HTTP_VERSION(505, "HTTP Version Not Supported");

            public final int a;
            public final String b;

            d(int i, String str) {
                this.a = i;
                this.b = str;
            }
        }

        public m(c cVar, String str, InputStream inputStream, long j) {
            this.a = cVar;
            this.b = str;
            if (inputStream == null) {
                this.c = new ByteArrayInputStream(new byte[0]);
                this.d = 0L;
            } else {
                this.c = inputStream;
                this.d = j;
            }
            this.h = this.d < 0;
            this.j = true;
        }

        public final void E(OutputStream outputStream, long j) throws IOException {
            byte[] bArr = new byte[(int) 16384];
            boolean z = j == -1;
            while (true) {
                if (j <= 0 && !z) {
                    return;
                }
                int i = this.c.read(bArr, 0, (int) (z ? 16384L : Math.min(j, 16384L)));
                if (i <= 0) {
                    return;
                }
                outputStream.write(bArr, 0, i);
                if (!z) {
                    j -= (long) i;
                }
            }
        }

        public final void I(OutputStream outputStream, long j) throws IOException {
            if (!this.i) {
                E(outputStream, j);
                return;
            }
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
            E(gZIPOutputStream, -1L);
            gZIPOutputStream.finish();
        }

        public final long N(PrintWriter printWriter, long j) {
            String strB = b("content-length");
            if (strB != null) {
                try {
                    j = Long.parseLong(strB);
                } catch (NumberFormatException unused) {
                    NanoHTTPD.k.severe("content-length was no number " + strB);
                }
            }
            printWriter.print("Content-Length: " + j + "\r\n");
            return j;
        }

        public final void R(boolean z) {
            this.i = z;
        }

        public final void V(boolean z) {
            this.j = z;
        }

        public final void X(int i) {
            this.g = i;
        }

        public final void a(String str, String str2) {
            this.e.put(str, str2);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
        public final String b(String str) {
            return (String) this.f.get(str.toLowerCase());
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            InputStream inputStream = this.c;
            if (inputStream != null) {
                inputStream.close();
            }
        }

        public final boolean g() {
            return "close".equals(b("connection"));
        }

        public final void x(PrintWriter printWriter, String str, String str2) {
            printWriter.append((CharSequence) str).append(": ").append((CharSequence) str2).append("\r\n");
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
        public final void y(OutputStream outputStream) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            try {
                if (this.a == null) {
                    throw new Error("sendResponse(): Status can't be null.");
                }
                PrintWriter printWriter = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(outputStream, new c(this.b).b())), false);
                PrintWriter printWriterAppend = printWriter.append("HTTP/1.1 ");
                d dVar = (d) this.a;
                dVar.getClass();
                printWriterAppend.append("" + dVar.a + " " + dVar.b).append(" \r\n");
                String str = this.b;
                if (str != null) {
                    x(printWriter, FileTypes.HEADER_CONTENT_TYPE, str);
                }
                if (b("date") == null) {
                    x(printWriter, "Date", simpleDateFormat.format(new Date()));
                }
                for (Map.Entry entry : this.e.entrySet()) {
                    x(printWriter, (String) entry.getKey(), (String) entry.getValue());
                }
                if (b("connection") == null) {
                    x(printWriter, "Connection", this.j ? "keep-alive" : "close");
                }
                if (b("content-length") != null) {
                    this.i = false;
                }
                if (this.i) {
                    x(printWriter, "Content-Encoding", "gzip");
                    this.h = true;
                }
                long jN = this.c != null ? this.d : 0L;
                if (this.g != 5 && this.h) {
                    x(printWriter, "Transfer-Encoding", "chunked");
                } else if (!this.i) {
                    jN = N(printWriter, jN);
                }
                printWriter.append("\r\n");
                printWriter.flush();
                if (this.g == 5 || !this.h) {
                    I(outputStream, jN);
                } else {
                    b bVar = new b(outputStream);
                    I(bVar, -1L);
                    bVar.a();
                }
                outputStream.flush();
                NanoHTTPD.e(this.c);
            } catch (IOException e) {
                NanoHTTPD.k.log(Level.SEVERE, "Could not send response to the client", (Throwable) e);
            }
        }
    }

    public class n implements Runnable {
        public IOException b;
        public boolean c = false;
        public final int a = 5000;

        public n() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            InetSocketAddress inetSocketAddress;
            try {
                ServerSocket serverSocket = NanoHTTPD.this.c;
                if (NanoHTTPD.this.a != null) {
                    NanoHTTPD nanoHTTPD = NanoHTTPD.this;
                    inetSocketAddress = new InetSocketAddress(nanoHTTPD.a, nanoHTTPD.b);
                } else {
                    inetSocketAddress = new InetSocketAddress(NanoHTTPD.this.b);
                }
                serverSocket.bind(inetSocketAddress);
                this.c = true;
                do {
                    try {
                        Socket socketAccept = NanoHTTPD.this.c.accept();
                        int i = this.a;
                        if (i > 0) {
                            socketAccept.setSoTimeout(i);
                        }
                        InputStream inputStream = socketAccept.getInputStream();
                        NanoHTTPD nanoHTTPD2 = NanoHTTPD.this;
                        a aVar = nanoHTTPD2.f;
                        nanoHTTPD2.getClass();
                        ((f) aVar).b(nanoHTTPD2.new b(inputStream, socketAccept));
                    } catch (IOException e) {
                        NanoHTTPD.k.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                    }
                } while (!NanoHTTPD.this.c.isClosed());
            } catch (IOException e2) {
                this.b = e2;
            }
        }
    }

    public interface o {
        void delete();
    }

    public interface p {
    }

    public interface q {
    }

    public NanoHTTPD(int i2) {
        this.b = i2;
    }

    public static String b(String str) {
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException e2) {
            k.log(Level.WARNING, "Encoding not supported, ignored", (Throwable) e2);
            return null;
        }
    }

    public static m c(m.c cVar, String str, InputStream inputStream, long j2) {
        return new m(cVar, str, inputStream, j2);
    }

    public static m d(m.c cVar, String str, String str2) {
        byte[] bytes;
        c cVar2 = new c(str);
        if (str2 == null) {
            return c(cVar, str, new ByteArrayInputStream(new byte[0]), 0L);
        }
        try {
            if (!Charset.forName(cVar2.b()).newEncoder().canEncode(str2) && cVar2.c == null) {
                cVar2 = new c(str + "; charset=UTF-8");
            }
            bytes = str2.getBytes(cVar2.b());
        } catch (UnsupportedEncodingException e2) {
            k.log(Level.SEVERE, "encoding problem, responding nothing", (Throwable) e2);
            bytes = new byte[0];
        }
        return c(cVar, cVar2.a, new ByteArrayInputStream(bytes), bytes.length);
    }

    public static final void e(Object obj) {
        if (obj != null) {
            try {
                if (obj instanceof Closeable) {
                    ((Closeable) obj).close();
                } else if (obj instanceof Socket) {
                    ((Socket) obj).close();
                } else {
                    if (!(obj instanceof ServerSocket)) {
                        throw new IllegalArgumentException("Unknown object to close");
                    }
                    ((ServerSocket) obj).close();
                }
            } catch (IOException e2) {
                k.log(Level.SEVERE, "Could not close", (Throwable) e2);
            }
        }
    }

    public m f(l lVar) {
        HashMap map = new HashMap();
        k kVar = (k) lVar;
        int i2 = kVar.f;
        if (t6.a(2, i2) || t6.a(3, i2)) {
            try {
                ((k) lVar).i(map);
            } catch (ResponseException e2) {
                return d(e2.a, AssetHelper.DEFAULT_MIME_TYPE, e2.getMessage());
            } catch (IOException e3) {
                m.d dVar = m.d.INTERNAL_ERROR;
                StringBuilder sbA = p12.a("SERVER INTERNAL ERROR: IOException: ");
                sbA.append(e3.getMessage());
                return d(dVar, AssetHelper.DEFAULT_MIME_TYPE, sbA.toString());
            }
        }
        ((HashMap) kVar.g()).put("NanoHttpd.QUERY_STRING", kVar.j);
        return d(m.d.NOT_FOUND, AssetHelper.DEFAULT_MIME_TYPE, "Not Found");
    }

    public final boolean g(m mVar) {
        String str = mVar.b;
        return str != null && (str.toLowerCase().contains("text/") || mVar.b.toLowerCase().contains("/json"));
    }

    public static final class ResponseException extends Exception {
        public final m.d a;

        public ResponseException(m.d dVar, String str) {
            super(str);
            this.a = dVar;
        }

        public final m.d a() {
            return this.a;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResponseException(String str, Exception exc) {
            super(str, exc);
            m.d dVar = m.d.INTERNAL_ERROR;
            this.a = dVar;
        }
    }
}
