package com.facebook;

import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.facebook.e;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.FileTypes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import defpackage.at3;
import defpackage.m83;
import defpackage.n71;
import defpackage.nl2;
import defpackage.np;
import defpackage.o71;
import defpackage.pf1;
import defpackage.sv1;
import defpackage.tw2;
import defpackage.us3;
import defpackage.uv1;
import defpackage.v1;
import defpackage.ze;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class GraphRequest {
    public static final String j;
    public static Pattern k = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    public static volatile String l;

    @Nullable
    public AccessToken a;
    public pf1 b;
    public String c;
    public JSONObject d;
    public Bundle e;
    public c f;
    public Object g;
    public String h;
    public boolean i;

    public static class ParcelableResourceWithMimeType<RESOURCE extends Parcelable> implements Parcelable {
        public static final Parcelable.Creator<ParcelableResourceWithMimeType> CREATOR = new a();
        public final String a;
        public final RESOURCE b;

        public static class a implements Parcelable.Creator<ParcelableResourceWithMimeType> {
            @Override // android.os.Parcelable.Creator
            public final ParcelableResourceWithMimeType createFromParcel(Parcel parcel) {
                return new ParcelableResourceWithMimeType(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final ParcelableResourceWithMimeType[] newArray(int i) {
                return new ParcelableResourceWithMimeType[i];
            }
        }

        public ParcelableResourceWithMimeType(Parcel parcel) {
            this.a = parcel.readString();
            HashSet<uv1> hashSet = com.facebook.c.a;
            at3.d();
            this.b = (RESOURCE) parcel.readParcelable(com.facebook.c.i.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 1;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.a);
            parcel.writeParcelable(this.b, i);
        }
    }

    public static class a implements Runnable {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ com.facebook.e b;

        public a(ArrayList arrayList, com.facebook.e eVar) {
            this.a = arrayList;
            this.b = eVar;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<com.facebook.e$a>] */
        @Override // java.lang.Runnable
        public final void run() {
            for (Pair pair : this.a) {
                ((c) pair.first).a((o71) pair.second);
            }
            Iterator it = this.b.d.iterator();
            while (it.hasNext()) {
                ((e.a) it.next()).a();
            }
        }
    }

    public static class b {
        public final GraphRequest a;
        public final Object b;

        public b(GraphRequest graphRequest, Object obj) {
            this.a = graphRequest;
            this.b = obj;
        }
    }

    public interface c {
        void a(o71 o71Var);
    }

    public interface d {
        void a(String str, String str2);
    }

    public interface e extends c {
        void b();
    }

    public static class f implements d {
        public final OutputStream a;
        public final sv1 b;
        public boolean c = true;
        public boolean d;

        public f(OutputStream outputStream, sv1 sv1Var, boolean z) {
            this.a = outputStream;
            this.b = sv1Var;
            this.d = z;
        }

        @Override // com.facebook.GraphRequest.d
        public final void a(String str, String str2) throws IOException {
            c(str, null, null);
            f("%s", str2);
            h();
            if (this.b != null) {
                com.facebook.c.g();
            }
        }

        public final void b(String str, Object... objArr) throws IOException {
            if (this.d) {
                this.a.write(URLEncoder.encode(String.format(Locale.US, str, objArr), "UTF-8").getBytes());
                return;
            }
            if (this.c) {
                this.a.write("--".getBytes());
                this.a.write(GraphRequest.j.getBytes());
                this.a.write("\r\n".getBytes());
                this.c = false;
            }
            this.a.write(String.format(str, objArr).getBytes());
        }

        public final void c(String str, String str2, String str3) throws IOException {
            if (this.d) {
                this.a.write(String.format("%s=", str).getBytes());
                return;
            }
            b("Content-Disposition: form-data; name=\"%s\"", str);
            if (str2 != null) {
                b("; filename=\"%s\"", str2);
            }
            f("", new Object[0]);
            if (str3 != null) {
                f("%s: %s", FileTypes.HEADER_CONTENT_TYPE, str3);
            }
            f("", new Object[0]);
        }

        public final void d(String str, Uri uri, String str2) throws IOException {
            int iF;
            if (str2 == null) {
                str2 = "content/unknown";
            }
            c(str, str, str2);
            if (this.a instanceof nl2) {
                Cursor cursorQuery = null;
                try {
                    HashSet<uv1> hashSet = com.facebook.c.a;
                    at3.d();
                    cursorQuery = com.facebook.c.i.getContentResolver().query(uri, null, null, null, null);
                    int columnIndex = cursorQuery.getColumnIndex("_size");
                    cursorQuery.moveToFirst();
                    long j = cursorQuery.getLong(columnIndex);
                    cursorQuery.close();
                    ((nl2) this.a).b(j);
                    iF = 0;
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } else {
                HashSet<uv1> hashSet2 = com.facebook.c.a;
                at3.d();
                iF = us3.f(com.facebook.c.i.getContentResolver().openInputStream(uri), this.a) + 0;
            }
            f("", new Object[0]);
            h();
            if (this.b != null) {
                String.format(Locale.ROOT, "<Data: %d>", Integer.valueOf(iF));
                com.facebook.c.g();
            }
        }

        public final void e(String str, ParcelFileDescriptor parcelFileDescriptor, String str2) throws IOException {
            int iF;
            if (str2 == null) {
                str2 = "content/unknown";
            }
            c(str, str, str2);
            OutputStream outputStream = this.a;
            if (outputStream instanceof nl2) {
                ((nl2) outputStream).b(parcelFileDescriptor.getStatSize());
                iF = 0;
            } else {
                iF = us3.f(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), this.a) + 0;
            }
            f("", new Object[0]);
            h();
            if (this.b != null) {
                String.format(Locale.ROOT, "<Data: %d>", Integer.valueOf(iF));
                com.facebook.c.g();
            }
        }

        public final void f(String str, Object... objArr) throws IOException {
            b(str, objArr);
            if (this.d) {
                return;
            }
            b("\r\n", new Object[0]);
        }

        public final void g(String str, Object obj, GraphRequest graphRequest) throws IOException {
            Closeable closeable = this.a;
            if (closeable instanceof tw2) {
                ((tw2) closeable).a(graphRequest);
            }
            if (GraphRequest.l(obj)) {
                a(str, GraphRequest.o(obj));
                return;
            }
            if (obj instanceof Bitmap) {
                c(str, str, "image/png");
                ((Bitmap) obj).compress(Bitmap.CompressFormat.PNG, 100, this.a);
                f("", new Object[0]);
                h();
                if (this.b != null) {
                    com.facebook.c.g();
                    return;
                }
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                c(str, str, "content/unknown");
                this.a.write(bArr);
                f("", new Object[0]);
                h();
                if (this.b != null) {
                    String.format(Locale.ROOT, "<Data: %d>", Integer.valueOf(bArr.length));
                    com.facebook.c.g();
                    return;
                }
                return;
            }
            if (obj instanceof Uri) {
                d(str, (Uri) obj, null);
                return;
            }
            if (obj instanceof ParcelFileDescriptor) {
                e(str, (ParcelFileDescriptor) obj, null);
                return;
            }
            if (!(obj instanceof ParcelableResourceWithMimeType)) {
                throw new IllegalArgumentException("value is not a supported type.");
            }
            ParcelableResourceWithMimeType parcelableResourceWithMimeType = (ParcelableResourceWithMimeType) obj;
            RESOURCE resource = parcelableResourceWithMimeType.b;
            String str2 = parcelableResourceWithMimeType.a;
            if (resource instanceof ParcelFileDescriptor) {
                e(str, (ParcelFileDescriptor) resource, str2);
            } else {
                if (!(resource instanceof Uri)) {
                    throw new IllegalArgumentException("value is not a supported type.");
                }
                d(str, (Uri) resource, str2);
            }
        }

        public final void h() throws IOException {
            if (this.d) {
                this.a.write("&".getBytes());
            } else {
                f("--%s", GraphRequest.j);
            }
        }
    }

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt(11) + 30;
        for (int i = 0; i < iNextInt; i++) {
            sb.append(charArray[secureRandom.nextInt(charArray.length)]);
        }
        j = sb.toString();
    }

    public GraphRequest() {
        this(null, null, null, null, null);
    }

    public static HttpURLConnection c(URL url) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        if (l == null) {
            l = String.format("%s.%s", "FBAndroidSDK", "5.15.3");
            if (!us3.q(null)) {
                l = String.format(Locale.ROOT, "%s/%s", l, null);
            }
        }
        httpURLConnection.setRequestProperty(AbstractSpiCall.HEADER_USER_AGENT, l);
        httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
        httpURLConnection.setChunkedStreamingMode(0);
        return httpURLConnection;
    }

    public static List<o71> f(com.facebook.e eVar) {
        at3.a(eVar);
        try {
            try {
                HttpURLConnection httpURLConnectionW = w(eVar);
                List<o71> listH = h(httpURLConnectionW, eVar);
                us3.g(httpURLConnectionW);
                return listH;
            } catch (Exception e2) {
                List<o71> listA = o71.a(eVar.b, null, new FacebookException(e2));
                s(eVar, listA);
                return listA;
            }
        } catch (Throwable th) {
            us3.g(null);
            throw th;
        }
    }

    public static n71 g(com.facebook.e eVar) {
        at3.a(eVar);
        n71 n71Var = new n71(eVar);
        n71Var.executeOnExecutor(com.facebook.c.b(), new Void[0]);
        return n71Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<defpackage.o71> h(java.net.HttpURLConnection r9, com.facebook.e r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.GraphRequest.h(java.net.HttpURLConnection, com.facebook.e):java.util.List");
    }

    public static boolean k(Object obj) {
        return (obj instanceof Bitmap) || (obj instanceof byte[]) || (obj instanceof Uri) || (obj instanceof ParcelFileDescriptor) || (obj instanceof ParcelableResourceWithMimeType);
    }

    public static boolean l(Object obj) {
        return (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof Date);
    }

    public static GraphRequest m(String str) {
        return new GraphRequest(null, str, null, null, null);
    }

    public static GraphRequest n(@Nullable AccessToken accessToken, String str, JSONObject jSONObject, c cVar) {
        GraphRequest graphRequest = new GraphRequest(accessToken, str, null, pf1.POST, cVar);
        graphRequest.d = jSONObject;
        return graphRequest;
    }

    public static String o(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if ((obj instanceof Boolean) || (obj instanceof Number)) {
            return obj.toString();
        }
        if (obj instanceof Date) {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format(obj);
        }
        throw new IllegalArgumentException("Unsupported parameter type.");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void p(org.json.JSONObject r6, java.lang.String r7, com.facebook.GraphRequest.d r8) {
        /*
            java.util.regex.Pattern r0 = com.facebook.GraphRequest.k
            java.util.regex.Matcher r0 = r0.matcher(r7)
            boolean r1 = r0.matches()
            r2 = 1
            if (r1 == 0) goto L12
            java.lang.String r0 = r0.group(r2)
            goto L13
        L12:
            r0 = r7
        L13:
            java.lang.String r1 = "me/"
            boolean r1 = r0.startsWith(r1)
            r3 = 0
            if (r1 != 0) goto L27
            java.lang.String r1 = "/me/"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L25
            goto L27
        L25:
            r0 = 0
            goto L28
        L27:
            r0 = 1
        L28:
            if (r0 == 0) goto L40
            java.lang.String r0 = ":"
            int r0 = r7.indexOf(r0)
            java.lang.String r1 = "?"
            int r7 = r7.indexOf(r1)
            r1 = 3
            if (r0 <= r1) goto L40
            r1 = -1
            if (r7 == r1) goto L3e
            if (r0 >= r7) goto L40
        L3e:
            r7 = 1
            goto L41
        L40:
            r7 = 0
        L41:
            java.util.Iterator r0 = r6.keys()
        L45:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L66
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r4 = r6.opt(r1)
            if (r7 == 0) goto L61
            java.lang.String r5 = "image"
            boolean r5 = r1.equalsIgnoreCase(r5)
            if (r5 == 0) goto L61
            r5 = 1
            goto L62
        L61:
            r5 = 0
        L62:
            q(r1, r4, r8, r5)
            goto L45
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.GraphRequest.p(org.json.JSONObject, java.lang.String, com.facebook.GraphRequest$d):void");
    }

    public static void q(String str, Object obj, d dVar, boolean z) {
        Class<?> cls = obj.getClass();
        if (JSONObject.class.isAssignableFrom(cls)) {
            JSONObject jSONObject = (JSONObject) obj;
            if (z) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    q(String.format("%s[%s]", str, next), jSONObject.opt(next), dVar, z);
                }
                return;
            }
            if (jSONObject.has("id")) {
                q(str, jSONObject.optString("id"), dVar, z);
                return;
            } else if (jSONObject.has("url")) {
                q(str, jSONObject.optString("url"), dVar, z);
                return;
            } else {
                if (jSONObject.has("fbsdk:create_object")) {
                    q(str, jSONObject.toString(), dVar, z);
                    return;
                }
                return;
            }
        }
        if (JSONArray.class.isAssignableFrom(cls)) {
            JSONArray jSONArray = (JSONArray) obj;
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                q(String.format(Locale.ROOT, "%s[%d]", str, Integer.valueOf(i)), jSONArray.opt(i), dVar, z);
            }
            return;
        }
        if (String.class.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls)) {
            dVar.a(str, obj.toString());
        } else if (Date.class.isAssignableFrom(cls)) {
            dVar.a(str, new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj));
        }
    }

    public static void r(com.facebook.e eVar, sv1 sv1Var, int i, URL url, OutputStream outputStream, boolean z) throws JSONException, IOException {
        String str;
        f fVar = new f(outputStream, sv1Var, z);
        char c2 = 1;
        if (i == 1) {
            GraphRequest graphRequestA = eVar.get(0);
            HashMap map = new HashMap();
            for (String str2 : graphRequestA.e.keySet()) {
                Object obj = graphRequestA.e.get(str2);
                if (k(obj)) {
                    map.put(str2, new b(graphRequestA, obj));
                }
            }
            if (sv1Var != null) {
                com.facebook.c.g();
            }
            Bundle bundle = graphRequestA.e;
            for (String str3 : bundle.keySet()) {
                Object obj2 = bundle.get(str3);
                if (l(obj2)) {
                    fVar.g(str3, obj2, graphRequestA);
                }
            }
            if (sv1Var != null) {
                com.facebook.c.g();
            }
            t(map, fVar);
            JSONObject jSONObject = graphRequestA.d;
            if (jSONObject != null) {
                p(jSONObject, url.getPath(), fVar);
                return;
            }
            return;
        }
        if (us3.q(null)) {
            Iterator<GraphRequest> it = eVar.iterator();
            while (true) {
                if (it.hasNext()) {
                    AccessToken accessToken = it.next().a;
                    if (accessToken != null && (str = accessToken.h) != null) {
                        break;
                    }
                } else if (us3.q(null)) {
                    HashSet<uv1> hashSet = com.facebook.c.a;
                    at3.d();
                    str = com.facebook.c.c;
                }
            }
            str = null;
        } else {
            str = null;
        }
        if (us3.q(str)) {
            throw new FacebookException("App ID was not specified at the request or Settings.");
        }
        fVar.a("batch_app_id", str);
        HashMap map2 = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (GraphRequest graphRequest : eVar) {
            graphRequest.getClass();
            JSONObject jSONObject2 = new JSONObject();
            int i2 = 2;
            Object[] objArr = new Object[2];
            objArr[0] = m83.a();
            objArr[c2] = graphRequest.i();
            String str4 = String.format("%s/%s", objArr);
            graphRequest.a();
            Uri uri = Uri.parse(graphRequest.b(str4, Boolean.TRUE));
            Object[] objArr2 = new Object[2];
            objArr2[0] = uri.getPath();
            objArr2[c2] = uri.getQuery();
            String str5 = String.format("%s?%s", objArr2);
            jSONObject2.put("relative_url", str5);
            jSONObject2.put(FirebaseAnalytics.Param.METHOD, graphRequest.b);
            AccessToken accessToken2 = graphRequest.a;
            if (accessToken2 != null) {
                sv1.a(accessToken2.e);
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> it2 = graphRequest.e.keySet().iterator();
            while (it2.hasNext()) {
                Object obj3 = graphRequest.e.get(it2.next());
                if (k(obj3)) {
                    Locale locale = Locale.ROOT;
                    Object[] objArr3 = new Object[i2];
                    objArr3[0] = np.COL_BOOK_FILE;
                    objArr3[1] = Integer.valueOf(map2.size());
                    String str6 = String.format(locale, "%s%d", objArr3);
                    arrayList.add(str6);
                    map2.put(str6, new b(graphRequest, obj3));
                    i2 = 2;
                }
            }
            if (!arrayList.isEmpty()) {
                jSONObject2.put("attached_files", TextUtils.join(",", arrayList));
            }
            if (graphRequest.d != null) {
                ArrayList arrayList2 = new ArrayList();
                p(graphRequest.d, str5, new com.facebook.d(arrayList2));
                jSONObject2.put(TtmlNode.TAG_BODY, TextUtils.join("&", arrayList2));
            }
            jSONArray.put(jSONObject2);
            c2 = 1;
        }
        Closeable closeable = fVar.a;
        if (closeable instanceof tw2) {
            tw2 tw2Var = (tw2) closeable;
            fVar.c("batch", null, null);
            fVar.b("[", new Object[0]);
            int i3 = 0;
            for (GraphRequest graphRequest2 : eVar) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i3);
                tw2Var.a(graphRequest2);
                if (i3 > 0) {
                    fVar.b(",%s", jSONObject3.toString());
                } else {
                    fVar.b("%s", jSONObject3.toString());
                }
                i3++;
            }
            fVar.b("]", new Object[0]);
            if (fVar.b != null) {
                jSONArray.toString();
                com.facebook.c.g();
            }
        } else {
            fVar.a("batch", jSONArray.toString());
        }
        if (sv1Var != null) {
            com.facebook.c.g();
        }
        t(map2, fVar);
    }

    public static void s(com.facebook.e eVar, List<o71> list) {
        int size = eVar.size();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < size; i++) {
            GraphRequest graphRequestA = eVar.get(i);
            if (graphRequestA.f != null) {
                arrayList.add(new Pair(graphRequestA.f, list.get(i)));
            }
        }
        if (arrayList.size() > 0) {
            a aVar = new a(arrayList, eVar);
            Handler handler = eVar.a;
            if (handler == null) {
                aVar.run();
            } else {
                handler.post(aVar);
            }
        }
    }

    public static void t(Map<String, b> map, f fVar) throws IOException {
        for (String str : map.keySet()) {
            b bVar = map.get(str);
            if (k(bVar.b)) {
                fVar.g(str, bVar.b, bVar.a);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x013d  */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<com.facebook.e$a>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void u(com.facebook.e r13, java.net.HttpURLConnection r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.GraphRequest.u(com.facebook.e, java.net.HttpURLConnection):void");
    }

    public static HttpURLConnection w(com.facebook.e eVar) {
        Iterator<GraphRequest> it = eVar.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                try {
                    break;
                } catch (MalformedURLException e2) {
                    throw new FacebookException("could not construct URL for request", e2);
                }
            }
            GraphRequest next = it.next();
            if (pf1.GET.equals(next.b)) {
                String strSubstring = next.h;
                if (!us3.q(strSubstring)) {
                    if (strSubstring.startsWith("v")) {
                        strSubstring = strSubstring.substring(1);
                    }
                    String[] strArrSplit = strSubstring.split("\\.");
                    if ((strArrSplit.length < 2 || Integer.parseInt(strArrSplit[0]) <= 2) && (Integer.parseInt(strArrSplit[0]) < 2 || Integer.parseInt(strArrSplit[1]) < 4)) {
                        z = false;
                    }
                }
                if (z) {
                    Bundle bundle = next.e;
                    if (!bundle.containsKey("fields") || us3.q(bundle.getString("fields"))) {
                        HashMap<String, String> map = sv1.c;
                        com.facebook.c.g();
                    }
                }
            }
        }
        HttpURLConnection httpURLConnectionC = null;
        try {
            httpURLConnectionC = c(eVar.size() == 1 ? new URL(eVar.get(0).j()) : new URL(m83.a()));
            u(eVar, httpURLConnectionC);
            return httpURLConnectionC;
        } catch (IOException | JSONException e3) {
            us3.g(httpURLConnectionC);
            throw new FacebookException("could not construct request body", e3);
        }
    }

    public final void a() {
        if (this.a != null) {
            if (!this.e.containsKey("access_token")) {
                String str = this.a.e;
                sv1.a(str);
                this.e.putString("access_token", str);
            }
        } else if (!this.i && !this.e.containsKey("access_token")) {
            HashSet<uv1> hashSet = com.facebook.c.a;
            at3.d();
            String str2 = com.facebook.c.c;
            at3.d();
            String str3 = com.facebook.c.e;
            if (!us3.q(str2) && !us3.q(str3)) {
                this.e.putString("access_token", ze.d(str2, "|", str3));
            }
        }
        this.e.putString("sdk", AbstractSpiCall.ANDROID_CLIENT_TYPE);
        this.e.putString("format", "json");
        com.facebook.c.g();
        com.facebook.c.g();
    }

    public final String b(String str, Boolean bool) {
        if (!bool.booleanValue() && this.b == pf1.POST) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str2 : this.e.keySet()) {
            Object obj = this.e.get(str2);
            if (obj == null) {
                obj = "";
            }
            if (l(obj)) {
                builderBuildUpon.appendQueryParameter(str2, o(obj).toString());
            } else if (this.b == pf1.GET) {
                throw new IllegalArgumentException(String.format(Locale.US, "Unsupported parameter type for GET request: %s", obj.getClass().getSimpleName()));
            }
        }
        return builderBuildUpon.toString();
    }

    public final o71 d() {
        GraphRequest[] graphRequestArr = {this};
        at3.b(graphRequestArr, "requests");
        List<o71> listF = f(new com.facebook.e(Arrays.asList(graphRequestArr)));
        if (listF.size() == 1) {
            return listF.get(0);
        }
        throw new FacebookException("invalid state: expected a single response");
    }

    public final n71 e() {
        GraphRequest[] graphRequestArr = {this};
        at3.b(graphRequestArr, "requests");
        return g(new com.facebook.e(Arrays.asList(graphRequestArr)));
    }

    public final String i() {
        return k.matcher(this.c).matches() ? this.c : String.format("%s/%s", this.h, this.c);
    }

    public final String j() {
        String strA;
        String str;
        if (this.b == pf1.POST && (str = this.c) != null && str.endsWith("/videos")) {
            Collection<String> collection = m83.a;
            strA = String.format("https://graph-video.%s", com.facebook.c.c());
        } else {
            strA = m83.a();
        }
        String str2 = String.format("%s/%s", strA, i());
        a();
        return b(str2, Boolean.FALSE);
    }

    public final String toString() {
        StringBuilder sbE = v1.e("{Request: ", " accessToken: ");
        Object obj = this.a;
        if (obj == null) {
            obj = "null";
        }
        sbE.append(obj);
        sbE.append(", graphPath: ");
        sbE.append(this.c);
        sbE.append(", graphObject: ");
        sbE.append(this.d);
        sbE.append(", httpMethod: ");
        sbE.append(this.b);
        sbE.append(", parameters: ");
        sbE.append(this.e);
        sbE.append("}");
        return sbE.toString();
    }

    public final void v(c cVar) {
        com.facebook.c.g();
        com.facebook.c.g();
        this.f = cVar;
    }

    public GraphRequest(@Nullable AccessToken accessToken, String str, Bundle bundle, pf1 pf1Var, c cVar) {
        this.i = false;
        this.a = accessToken;
        this.c = str;
        this.h = null;
        v(cVar);
        this.b = pf1Var == null ? pf1.GET : pf1Var;
        if (bundle != null) {
            this.e = new Bundle(bundle);
        } else {
            this.e = new Bundle();
        }
        if (this.h == null) {
            String.format("getGraphApiVersion: %s", com.facebook.c.l);
            this.h = com.facebook.c.l;
        }
    }
}
