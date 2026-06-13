package com.webengage.sdk.android.utils.m;

import android.content.Context;
import android.net.TrafficStats;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.l;
import com.webengage.sdk.android.utils.m.g;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class d extends com.webengage.sdk.android.utils.m.a {
    public String d;
    public g e;
    private Context f;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.MAX_AGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.LAST_MODIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.ETAG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.EXPIRES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.CACHE_CONTROL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum b {
        MAX_AGE,
        LAST_MODIFIED,
        ETAG,
        EXPIRES,
        CACHE_CONTROL
    }

    public d(Context context, f fVar) {
        super(context, fVar);
        this.d = null;
        this.e = null;
        this.f = null;
        this.d = a(fVar.i());
        this.f = context;
    }

    private String a(String str) {
        return str;
    }

    private String a(Map<String, List<String>> map, b bVar) {
        String str;
        List<String> list;
        int i = a.a[bVar.ordinal()];
        if (i == 1) {
            if (map.get("cache-control") == null) {
                return null;
            }
            String str2 = map.get("cache-control").get(0);
            if (!str2.contains("max-age")) {
                return null;
            }
            int iIndexOf = str2.indexOf(",");
            int iIndexOf2 = str2.indexOf("max-age") + 8;
            if (iIndexOf == -1) {
                iIndexOf = str2.length();
            }
            return str2.substring(iIndexOf2, iIndexOf);
        }
        if (i == 2) {
            str = "last-modified";
            if (map.get("last-modified") == null) {
                return null;
            }
        } else if (i == 3) {
            str = "etag";
            if (map.get("etag") == null) {
                return null;
            }
        } else {
            if (i != 4) {
                if (i != 5 || map.get("cache-control") == null) {
                    return null;
                }
                list = map.get("cache-control");
                return list.get(0);
            }
            str = "expires";
            if (map.get("expires") == null) {
                return null;
            }
        }
        list = map.get(str);
        return list.get(0);
    }

    private void a(Writer writer, Object obj) throws IOException {
        writer.write(obj instanceof Map ? l.b((Map<String, String>) obj) : obj.toString());
        writer.close();
    }

    private g h() {
        OutputStream outputStream;
        g.b bVar = new g.b();
        bVar.b(this.c.h());
        bVar.a(this.c.d());
        TrafficStats.setThreadStatsTag(WebEngageConstant.a);
        bVar.a(this.d);
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.c.i()).openConnection();
            httpURLConnection.setRequestMethod(this.c.g().toString());
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(20000);
            if (this.c.e() != null) {
                for (Map.Entry<String, String> entry : this.c.e().entrySet()) {
                    httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
                httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
            }
            e eVar = e.GET;
            if (!eVar.toString().equalsIgnoreCase(this.c.g().toString())) {
                httpURLConnection.setDoOutput(true);
            }
            httpURLConnection.setDoInput(true);
            Object objF = this.c.f();
            if (objF != null) {
                if (this.c.e() != null && this.c.e().containsKey("Content-Encoding") && "gzip".equalsIgnoreCase(this.c.e().get("Content-Encoding"))) {
                    httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
                    outputStream = httpURLConnection.getOutputStream();
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                    a(new OutputStreamWriter(gZIPOutputStream), objF);
                    gZIPOutputStream.close();
                } else {
                    outputStream = httpURLConnection.getOutputStream();
                    a(new OutputStreamWriter(outputStream), objF);
                }
                outputStream.close();
            }
            bVar.c(httpURLConnection.getResponseCode());
            if (httpURLConnection.getResponseCode() == 304 && eVar.equals(this.c.g())) {
                bVar.a(false);
            }
            HashMap map = new HashMap();
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            if (headerFields != null) {
                for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(entry2.getValue());
                    if (entry2.getKey() != null) {
                        map.put(entry2.getKey().toLowerCase(), arrayList);
                    }
                }
            }
            bVar.a(map);
            g gVarA = bVar.a();
            if (gVarA.i() != 200) {
                if (gVarA.i() < 400) {
                    return gVarA;
                }
                try {
                    return gVarA.d().a(httpURLConnection.getErrorStream()).a();
                } catch (Exception unused) {
                    return gVarA;
                }
            }
            g gVarA2 = gVarA.d().b(l.a(httpURLConnection) ? new GZIPInputStream(httpURLConnection.getInputStream()) : httpURLConnection.getInputStream()).a();
            List<c> list = com.webengage.sdk.android.utils.m.a.a;
            synchronized (list) {
                Iterator<c> it = list.iterator();
                while (it.hasNext()) {
                    gVarA2 = it.next().a(gVarA2, this.f);
                }
            }
            g gVarA3 = gVarA2.d().a(System.currentTimeMillis()).a();
            if (this.c.b() == 3 || !gVarA3.n()) {
                return gVarA3;
            }
            return gVarA3.d().b(new ByteArrayInputStream(b(gVarA3))).a();
        } catch (Exception e) {
            bVar.a(e);
            return bVar.a();
        }
    }

    @Override // com.webengage.sdk.android.utils.m.a
    public g a(g gVar) {
        if (this.e == null) {
            this.e = com.webengage.sdk.android.utils.m.b.b(this.f).b(this.d);
        }
        if (gVar != null) {
            this.e = this.e.d().c(gVar.i()).a();
        }
        return this.e.d().b(this.c.h()).a(this.c.d()).a();
    }

    public byte[] b(g gVar) {
        return com.webengage.sdk.android.utils.m.b.b(this.f).a(gVar);
    }

    @Override // com.webengage.sdk.android.utils.m.a
    public g c() {
        return h();
    }

    @Override // com.webengage.sdk.android.utils.m.a
    public g d() {
        return this.e;
    }

    @Override // com.webengage.sdk.android.utils.m.a
    public boolean e() {
        return false;
    }

    @Override // com.webengage.sdk.android.utils.m.a
    public boolean f() {
        g gVarB = com.webengage.sdk.android.utils.m.b.b(this.f).b(this.d);
        this.e = gVarB;
        return gVarB.n();
    }

    @Override // com.webengage.sdk.android.utils.m.a
    public g g() {
        if (this.e == null) {
            this.e = com.webengage.sdk.android.utils.m.b.b(this.f).b(this.d);
        }
        String strA = a(this.e.j(), b.ETAG);
        String strA2 = a(this.e.j(), b.LAST_MODIFIED);
        if (strA == null && strA2 == null) {
            return h();
        }
        Map<String, String> mapE = this.c.e();
        if (mapE == null) {
            mapE = new HashMap<>();
        }
        if (strA != null) {
            mapE.put("If-None-Match", strA);
        } else {
            mapE.put("If-Modified-Since", strA2);
        }
        this.c = this.c.c().a(mapE).a();
        return h();
    }
}
