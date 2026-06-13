package defpackage;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.util.FileTypes;
import defpackage.cf1;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class kc2 implements ii1 {
    public final xh0 a;
    public final cf1 b;
    public String c = "https://mobile.events.data.microsoft.com/OneCollector/1.0";

    public static class a implements cf1.a {
        public final xh0 a;
        public final hv1 b;

        public a(xh0 xh0Var, hv1 hv1Var) {
            this.a = xh0Var;
            this.b = hv1Var;
        }

        @Override // cf1.a
        public final void a(URL url, Map<String, String> map) {
            if (by2.a <= 2) {
                url.toString();
                HashMap map2 = new HashMap(map);
                String str = (String) map2.get("apikey");
                if (str != null) {
                    StringBuilder sb = new StringBuilder();
                    Matcher matcher = vf1.d.matcher(str);
                    int iEnd = 0;
                    while (matcher.find()) {
                        sb.append(str.substring(iEnd, matcher.start()));
                        sb.append("-***");
                        sb.append(matcher.group(1));
                        iEnd = matcher.end();
                    }
                    if (iEnd < str.length()) {
                        sb.append(str.substring(iEnd));
                    }
                    map2.put("apikey", sb.toString());
                }
                String str2 = (String) map2.get("Tickets");
                if (str2 != null) {
                    map2.put("Tickets", vf1.c.matcher(str2).replaceAll(":***"));
                }
                map2.toString();
            }
        }

        @Override // cf1.a
        public final String b() {
            StringBuilder sb = new StringBuilder();
            Iterator<gv1> it = this.b.a.iterator();
            while (it.hasNext()) {
                sb.append(this.a.c(it.next()));
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    public kc2(@NonNull cf1 cf1Var, @NonNull xh0 xh0Var) {
        this.a = xh0Var;
        this.b = cf1Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    @Override // defpackage.ii1
    public final o83 e(String str, UUID uuid, hv1 hv1Var, p83 p83Var) {
        HashMap map = new HashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<gv1> it = hv1Var.a.iterator();
        while (it.hasNext()) {
            linkedHashSet.addAll(it.next().c());
        }
        StringBuilder sb = new StringBuilder();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            sb.append(",");
        }
        if (!linkedHashSet.isEmpty()) {
            sb.deleteCharAt(sb.length() - 1);
        }
        map.put("apikey", sb.toString());
        JSONObject jSONObject = new JSONObject();
        Iterator<gv1> it3 = hv1Var.a.iterator();
        while (it3.hasNext()) {
            List<String> list = ((f60) it3.next()).m.b.a;
            if (list != null) {
                for (String str2 : list) {
                    String str3 = (String) el3.a.get(str2);
                    if (str3 != null) {
                        try {
                            jSONObject.put(str2, str3);
                        } catch (JSONException unused) {
                        }
                    }
                }
            }
        }
        if (jSONObject.length() > 0) {
            map.put("Tickets", jSONObject.toString());
            if (da.b) {
                map.put("Strict", Boolean.TRUE.toString());
            }
        }
        map.put(FileTypes.HEADER_CONTENT_TYPE, "application/x-json-stream; charset=utf-8");
        map.put("Client-Version", String.format("ACS-Android-Java-no-%s-no", "3.3.1"));
        map.put("Upload-Time", String.valueOf(System.currentTimeMillis()));
        return this.b.B(this.c, "POST", map, new a(this.a, hv1Var), p83Var);
    }

    @Override // defpackage.ii1
    public final void i() {
        this.b.i();
    }
}
