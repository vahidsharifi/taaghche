package defpackage;

import android.net.TrafficStats;
import android.os.AsyncTask;
import android.os.Build;
import com.google.android.exoplayer2.util.FileTypes;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.microsoft.appcenter.http.HttpException;
import defpackage.cf1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class mh0 extends AsyncTask<Void, Void, Object> {
    public static final Pattern h = Pattern.compile("token=[^&]+");
    public static final Pattern i = Pattern.compile("token\":\"[^\"]+\"");
    public static final Pattern j = Pattern.compile("redirect_uri\":\"[^\"]+\"");
    public final String a;
    public final String b;
    public final Map<String, String> c;
    public final cf1.a d;
    public final p83 e;
    public final a f;
    public final boolean g;

    public interface a {
    }

    public mh0(String str, String str2, Map<String, String> map, cf1.a aVar, p83 p83Var, a aVar2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = map;
        this.d = aVar;
        this.e = p83Var;
        this.f = aVar2;
        this.g = z;
    }

    public final qf1 a() throws IOException {
        String strB;
        byte[] byteArray;
        boolean z;
        String headerField;
        cf1.a aVar;
        URL url = new URL(this.a);
        Class[] clsArr = vf1.a;
        if (!"https".equals(url.getProtocol())) {
            throw new IOException("App Center support only HTTPS connection.");
        }
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        if (!(uRLConnectionOpenConnection instanceof HttpsURLConnection)) {
            throw new IOException("App Center supports only HTTPS connection.");
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
        if (Build.VERSION.SDK_INT <= 21) {
            httpsURLConnection.setSSLSocketFactory(new ni3());
        }
        httpsURLConnection.setConnectTimeout(10000);
        httpsURLConnection.setReadTimeout(10000);
        try {
            httpsURLConnection.setRequestMethod(this.b);
            if (!this.b.equals("POST") || (aVar = this.d) == null) {
                strB = null;
                byteArray = null;
                z = false;
            } else {
                strB = aVar.b();
                byteArray = strB.getBytes("UTF-8");
                z = this.g && byteArray.length >= 1400;
                if (!this.c.containsKey(FileTypes.HEADER_CONTENT_TYPE)) {
                    this.c.put(FileTypes.HEADER_CONTENT_TYPE, AbstractSpiCall.ACCEPT_JSON_VALUE);
                }
            }
            if (z) {
                this.c.put("Content-Encoding", "gzip");
            }
            for (Map.Entry<String, String> entry : this.c.entrySet()) {
                httpsURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            if (isCancelled()) {
                return null;
            }
            cf1.a aVar2 = this.d;
            if (aVar2 != null) {
                aVar2.a(url, this.c);
            }
            if (byteArray != null) {
                if (by2.a <= 2 && strB.length() < 4096) {
                    String strReplaceAll = h.matcher(strB).replaceAll("token=***");
                    if (AbstractSpiCall.ACCEPT_JSON_VALUE.equals(this.c.get(FileTypes.HEADER_CONTENT_TYPE))) {
                        new JSONObject(strReplaceAll).toString(2);
                    }
                }
                if (z) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(byteArray.length);
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    gZIPOutputStream.write(byteArray);
                    gZIPOutputStream.close();
                    byteArray = byteArrayOutputStream.toByteArray();
                }
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setFixedLengthStreamingMode(byteArray.length);
                OutputStream outputStream = httpsURLConnection.getOutputStream();
                for (int i2 = 0; i2 < byteArray.length; i2 += 1024) {
                    try {
                        outputStream.write(byteArray, i2, Math.min(byteArray.length - i2, 1024));
                        if (isCancelled()) {
                            break;
                        }
                    } catch (Throwable th) {
                        outputStream.close();
                        throw th;
                    }
                }
                outputStream.close();
            }
            if (isCancelled()) {
                return null;
            }
            int responseCode = httpsURLConnection.getResponseCode();
            String strB2 = b(httpsURLConnection);
            if (by2.a <= 2 && ((headerField = httpsURLConnection.getHeaderField(FileTypes.HEADER_CONTENT_TYPE)) == null || headerField.startsWith("text/") || headerField.startsWith("application/"))) {
                j.matcher(i.matcher(strB2).replaceAll("token\":\"***\"")).replaceAll("redirect_uri\":\"***\"");
            }
            HashMap map = new HashMap();
            for (Map.Entry<String, List<String>> entry2 : httpsURLConnection.getHeaderFields().entrySet()) {
                map.put(entry2.getKey(), entry2.getValue().iterator().next());
            }
            qf1 qf1Var = new qf1(responseCode, strB2, map);
            if (responseCode < 200 || responseCode >= 300) {
                throw new HttpException(qf1Var);
            }
            return qf1Var;
        } finally {
            httpsURLConnection.disconnect();
        }
    }

    public final String b(HttpsURLConnection httpsURLConnection) throws IOException {
        StringBuilder sb = new StringBuilder(Math.max(httpsURLConnection.getContentLength(), 16));
        int responseCode = httpsURLConnection.getResponseCode();
        InputStream errorStream = (responseCode < 200 || responseCode >= 400) ? httpsURLConnection.getErrorStream() : httpsURLConnection.getInputStream();
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(errorStream, "UTF-8");
            char[] cArr = new char[1024];
            do {
                int i2 = inputStreamReader.read(cArr);
                if (i2 <= 0) {
                    break;
                }
                sb.append(cArr, 0, i2);
            } while (!isCancelled());
            return sb.toString();
        } finally {
            errorStream.close();
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Void[] voidArr) {
        TrafficStats.setThreadStatsTag(-667034599);
        try {
            e = a();
        } catch (Exception e) {
            e = e;
        } catch (Throwable th) {
            TrafficStats.clearThreadStatsTag();
            throw th;
        }
        TrafficStats.clearThreadStatsTag();
        return e;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.HashSet, java.util.Set<mh0>] */
    @Override // android.os.AsyncTask
    public final void onCancelled(Object obj) {
        if ((obj instanceof qf1) || (obj instanceof HttpException)) {
            onPostExecute(obj);
            return;
        }
        lh0 lh0Var = (lh0) this.f;
        synchronized (lh0Var) {
            lh0Var.a.remove(this);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashSet, java.util.Set<mh0>] */
    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        lh0 lh0Var = (lh0) this.f;
        synchronized (lh0Var) {
            lh0Var.a.remove(this);
        }
        if (obj instanceof Exception) {
            this.e.b((Exception) obj);
        } else {
            this.e.a((qf1) obj);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.HashSet, java.util.Set<mh0>] */
    @Override // android.os.AsyncTask
    public final void onPreExecute() {
        lh0 lh0Var = (lh0) this.f;
        synchronized (lh0Var) {
            lh0Var.a.add(this);
        }
    }
}
