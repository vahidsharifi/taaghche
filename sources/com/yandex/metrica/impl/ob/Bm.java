package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.yandex.metrica.impl.ob.C0437hm;
import com.yandex.metrica.impl.ob.C0580ng;
import defpackage.ry3;
import io.adtrace.sdk.Constants;
import java.lang.reflect.Array;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Bm {

    public static class a extends JSONObject {
        public a() {
        }

        @Nullable
        public Long a(String str) {
            try {
                return Long.valueOf(getLong(str));
            } catch (Throwable unused) {
                return null;
            }
        }

        public String b(String str) {
            if (!has(str) || !has(str)) {
                return "";
            }
            try {
                return getString(str);
            } catch (Throwable unused) {
                return "";
            }
        }

        public String c(String str) {
            if (has(str)) {
                try {
                    return getString(str);
                } catch (Throwable unused) {
                }
            }
            return "";
        }

        public boolean d(String str) {
            try {
                return JSONObject.NULL != get(str);
            } catch (Throwable unused) {
                return false;
            }
        }

        public a(String str) {
            super(str);
        }
    }

    @NonNull
    public static <T> T a(@Nullable T t, @NonNull T t2) {
        return t == null ? t2 : t;
    }

    @Nullable
    public static String a(@NonNull Context context, @NonNull String str) {
        byte[] bArrA = a(context, Base64.decode(str.getBytes("UTF-8"), 0));
        if (bArrA == null) {
            return null;
        }
        try {
            return new String(V0.a(new String(bArrA, "UTF-8")), "UTF-8");
        } catch (Throwable unused) {
            return null;
        }
    }

    @NonNull
    public static byte[] b(@NonNull String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(Constants.MD5);
        messageDigest.reset();
        messageDigest.update(str.getBytes("UTF-8"));
        return messageDigest.digest();
    }

    @NonNull
    public static String c(Map<String, String> map) {
        if (U2.b(map)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append(":");
            sb.append(entry.getValue());
            sb.append(",");
        }
        sb.setLength(sb.length() - 1);
        return sb.toString();
    }

    public static boolean d(@Nullable Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return false;
        }
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            try {
                Integer.parseInt(it.next().getValue());
            } catch (Throwable unused) {
                return false;
            }
        }
        return true;
    }

    @Nullable
    public static JSONObject e(@Nullable Map map) {
        if (U2.b(map)) {
            return null;
        }
        return U2.a(19) ? new JSONObject(map) : h(map);
    }

    @Nullable
    public static JSONObject f(@Nullable Map map) {
        if (map == null) {
            return null;
        }
        return map.isEmpty() ? new JSONObject() : e(map);
    }

    @Nullable
    public static String g(@Nullable Map map) {
        if (U2.b(map)) {
            return null;
        }
        return U2.a(19) ? new JSONObject(map).toString() : a((Object) map).toString();
    }

    @NonNull
    private static JSONObject h(@NonNull Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String string = entry.getKey().toString();
            if (string != null) {
                linkedHashMap.put(string, a(entry.getValue()));
            }
        }
        return new JSONObject(linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map<java.lang.String, java.lang.String> i(java.util.Map<java.lang.String, java.lang.String> r9) {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            if (r9 == 0) goto L6e
            java.util.Set r9 = r9.entrySet()
            java.util.Iterator r9 = r9.iterator()
        Lf:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L6e
            java.lang.Object r1 = r9.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L43
            java.lang.String r3 = ":"
            boolean r3 = r2.contains(r3)
            if (r3 != 0) goto L43
            java.lang.String r3 = ","
            boolean r3 = r2.contains(r3)
            if (r3 != 0) goto L43
            java.lang.String r3 = "&"
            boolean r2 = r2.contains(r3)
            if (r2 != 0) goto L43
            r2 = 1
            goto L44
        L43:
            r2 = 0
        L44:
            if (r2 == 0) goto Lf
            java.lang.Object r2 = r1.getValue()
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L5f
            r6 = -1
            long r2 = java.lang.Long.parseLong(r2)     // Catch: java.lang.NumberFormatException -> L59
            goto L5a
        L59:
            r2 = r6
        L5a:
            int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r8 == 0) goto L5f
            goto L60
        L5f:
            r4 = 0
        L60:
            if (r4 == 0) goto Lf
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            r0.put(r2, r1)
            goto Lf
        L6e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.Bm.i(java.util.Map):java.util.Map");
    }

    @Nullable
    public static HashMap<String, String> d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return b(new JSONObject(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static C0790w2 f(@Nullable String str) {
        ry3 ry3Var;
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("width");
                int iOptInt2 = jSONObject.optInt("height");
                int iOptInt3 = jSONObject.optInt("dpi");
                float fOptDouble = (float) jSONObject.optDouble("scaleFactor", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                String strOptString = jSONObject.optString("deviceType");
                ry3[] ry3VarArrValues = ry3.values();
                int i = 0;
                while (true) {
                    if (i >= 3) {
                        ry3Var = null;
                        break;
                    }
                    ry3 ry3Var2 = ry3VarArrValues[i];
                    if (ry3Var2.a.equals(strOptString)) {
                        ry3Var = ry3Var2;
                        break;
                    }
                    i++;
                }
                return new C0790w2(iOptInt, iOptInt2, iOptInt3, fOptDouble, ry3Var);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Nullable
    public static String b(@NonNull Context context, @Nullable String str) {
        String strA;
        try {
            strA = V0.a(str.getBytes("UTF-8"));
        } catch (Throwable unused) {
            strA = null;
        }
        return Base64.encodeToString(a(context, strA.getBytes("UTF-8")), 0);
    }

    @NonNull
    public static HashMap<String, String> e(@NonNull String str) {
        return b(new JSONObject(str));
    }

    @NonNull
    public static Map<String, String> a(@Nullable String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                int iIndexOf = str2.indexOf(":");
                if (iIndexOf != -1) {
                    map.put(str2.substring(0, iIndexOf), str2.substring(iIndexOf + 1));
                }
            }
        }
        return map;
    }

    @Nullable
    public static String c(@Nullable List<String> list) {
        if (U2.b(list)) {
            return null;
        }
        if (U2.a(19)) {
            return new JSONArray((Collection) list).toString();
        }
        return a((Object) list).toString();
    }

    @Nullable
    private static JSONArray b(@Nullable Collection<?> collection) {
        if (collection == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList(collection.size());
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(a(it.next()));
            }
            return new JSONArray((Collection) arrayList);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static List<String> c(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                ArrayList arrayList = new ArrayList(jSONArray.length());
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        arrayList.add(jSONArray.getString(i));
                    } catch (Throwable unused) {
                        return arrayList;
                    }
                }
                return arrayList;
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static long a(@Nullable Long l, @NonNull TimeUnit timeUnit, long j) {
        return l == null ? j : timeUnit.toMillis(l.longValue());
    }

    @Nullable
    public static JSONArray b(@Nullable List<?> list) {
        if (U2.b(list)) {
            return null;
        }
        if (U2.a(19)) {
            return new JSONArray((Collection) list);
        }
        return b((Collection<?>) list);
    }

    @Nullable
    private static byte[] a(@NonNull Context context, @NonNull byte[] bArr) {
        try {
            byte[] bArrB = b(context.getPackageName());
            byte[] bArr2 = new byte[bArr.length];
            for (int i = 0; i < bArr.length; i++) {
                bArr2[i] = (byte) (bArr[i] ^ bArrB[i % bArrB.length]);
            }
            return bArr2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Ll c(@NonNull JSONObject jSONObject) {
        C0362em c0362em;
        C0580ng.i iVar = new C0580ng.i();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("upc");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("uecc");
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("ucfbc");
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("ruecc");
        boolean zOptBoolean = jSONObject.optBoolean("upe", iVar.q);
        boolean zOptBoolean2 = jSONObject.optBoolean("uece", iVar.r);
        boolean zOptBoolean3 = jSONObject.optBoolean("ucfbe", iVar.s);
        boolean zOptBoolean4 = jSONObject.optBoolean("ruece", iVar.w);
        if (jSONObjectOptJSONObject == null) {
            c0362em = null;
        } else {
            C0580ng.v vVar = new C0580ng.v();
            c0362em = new C0362em(jSONObjectOptJSONObject.optInt("tltb", vVar.b), jSONObjectOptJSONObject.optInt("ttb", vVar.c), jSONObjectOptJSONObject.optInt("mvcl", vVar.d), jSONObjectOptJSONObject.optLong("act", vVar.e), jSONObjectOptJSONObject.optBoolean("rtsc", vVar.f), jSONObjectOptJSONObject.optBoolean("er", vVar.g), jSONObjectOptJSONObject.optBoolean("pabd", vVar.h), a(jSONObjectOptJSONObject.optJSONArray("f")));
        }
        return new Ll(zOptBoolean, zOptBoolean2, zOptBoolean3, zOptBoolean4, c0362em, jSONObjectOptJSONObject2 == null ? null : a(jSONObjectOptJSONObject2, C0788w0.b()), jSONObjectOptJSONObject3 == null ? null : a(jSONObjectOptJSONObject3, C0788w0.a()), jSONObjectOptJSONObject4 != null ? a(jSONObjectOptJSONObject4, C0788w0.b()) : null);
    }

    @Nullable
    public static HashMap<String, String> b(JSONObject jSONObject) {
        if (JSONObject.NULL.equals(jSONObject)) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            if (strOptString != null) {
                map.put(next, strOptString);
            }
        }
        return map;
    }

    @VisibleForTesting
    public static Object a(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            if (obj.getClass().isArray()) {
                int length = Array.getLength(obj);
                ArrayList arrayList = new ArrayList(length);
                for (int i = 0; i < length; i++) {
                    arrayList.add(a(Array.get(obj, i)));
                }
                return new JSONArray((Collection) arrayList);
            }
            if (obj instanceof Collection) {
                return b((Collection<?>) obj);
            }
            return obj instanceof Map ? h((Map) obj) : obj;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static String b(@Nullable JSONObject jSONObject, String str) {
        if (jSONObject != null && jSONObject.has(str)) {
            try {
                return jSONObject.getString(str);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Nullable
    public static List<String> b(@Nullable JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.getString(i));
        }
        return arrayList;
    }

    @Nullable
    public static String a(@Nullable Map<String, String> map) {
        if (map == null) {
            return null;
        }
        return map.isEmpty() ? "" : g(map);
    }

    @Nullable
    public static Long a(@Nullable JSONObject jSONObject, @NonNull String str, @Nullable Long l) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return l;
        }
        try {
            return Long.valueOf(jSONObject.getLong(str));
        } catch (Throwable unused) {
            return l;
        }
    }

    @Nullable
    public static String b(@Nullable Map<String, List<String>> map) {
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                JSONArray jSONArrayB = b((List<?>) entry.getValue());
                if (jSONArrayB != null) {
                    jSONObject.put(entry.getKey(), jSONArrayB.toString());
                }
            }
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public static String a(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @NonNull String str) {
        String strB = b(jSONObject, str);
        if (jSONObject2 == null || !jSONObject2.has(str)) {
            return strB;
        }
        try {
            return jSONObject2.getString(str);
        } catch (Throwable unused) {
            return strB;
        }
    }

    @Nullable
    public static Integer a(@Nullable JSONObject jSONObject, @NonNull String str, @Nullable Integer num) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return num;
        }
        try {
            return Integer.valueOf(jSONObject.getInt(str));
        } catch (Throwable unused) {
            return num;
        }
    }

    public static boolean a(@Nullable JSONObject jSONObject, @NonNull String str, boolean z) {
        Boolean boolA = a(jSONObject, str, (Boolean) null);
        return boolA == null ? z : boolA.booleanValue();
    }

    @Nullable
    public static Boolean a(@Nullable JSONObject jSONObject, @NonNull String str, @Nullable Boolean bool) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return bool;
        }
        try {
            return Boolean.valueOf(jSONObject.getBoolean(str));
        } catch (Throwable unused) {
            return bool;
        }
    }

    public static JSONArray a(Collection<Yj> collection) {
        JSONArray jSONArray = new JSONArray();
        if (collection != null) {
            Iterator<Yj> it = collection.iterator();
            while (it.hasNext()) {
                try {
                    jSONArray.put(a(it.next()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    public static JSONObject a(Yj yj) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cell_id", yj.b());
        jSONObject.put("signal_strength", yj.p());
        jSONObject.put("lac", yj.e());
        jSONObject.put("country_code", yj.k());
        jSONObject.put("operator_id", yj.l());
        jSONObject.put("operator_name", yj.n());
        jSONObject.put("is_connected", yj.q());
        jSONObject.put("cell_type", yj.c());
        jSONObject.put("pci", yj.o());
        jSONObject.put("last_visible_time_offset", yj.d());
        jSONObject.put("lte_rsrq", yj.h());
        jSONObject.put("lte_rssnr", yj.j());
        jSONObject.put("arfcn", yj.a());
        jSONObject.put("lte_rssi", yj.i());
        jSONObject.put("lte_bandwidth", yj.f());
        jSONObject.put("lte_cqi", yj.g());
        return jSONObject;
    }

    public static JSONObject a(@NonNull Ll ll) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("upe", ll.a).put("uece", ll.b).put("ruece", ll.d).put("ucfbe", ll.c);
        C0362em c0362em = ll.e;
        JSONObject jSONObjectPutOpt = jSONObjectPut.putOpt("upc", c0362em == null ? null : new JSONObject().put("tltb", c0362em.a).put("ttb", c0362em.b).put("mvcl", c0362em.c).put("act", c0362em.d).put("rtsc", c0362em.e).put("er", c0362em.f).put("pabd", c0362em.g).put("f", a(c0362em.h)));
        Nl nl = ll.f;
        JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("uecc", nl == null ? null : a(nl));
        Nl nl2 = ll.h;
        JSONObject jSONObjectPutOpt3 = jSONObjectPutOpt2.putOpt("ruecc", nl2 == null ? null : a(nl2));
        Nl nl3 = ll.g;
        return jSONObjectPutOpt3.putOpt("ucfbc", nl3 != null ? a(nl3) : null);
    }

    private static JSONObject a(@NonNull Nl nl) {
        return new JSONObject().put("tsc", nl.a).put("rtsc1", nl.b).put("tvc", nl.c).put("tsc1", nl.d).put("ic", nl.e).put("ncvc", nl.f).put("tlc", nl.g).put("vh", nl.h).put("if", nl.i).put("wvuc", nl.j).put("tltb", nl.k).put("ttb", nl.l).put("mec", nl.m).put("mfcl", nl.n).put("wvul", nl.o).put("f", a(nl.p));
    }

    private static Nl a(@NonNull JSONObject jSONObject, @NonNull C0580ng.u uVar) {
        return new Nl(jSONObject.optBoolean("tsc", uVar.b), jSONObject.optBoolean("rtsc1", uVar.c), jSONObject.optBoolean("tvc", uVar.d), jSONObject.optBoolean("tsc1", uVar.e), jSONObject.optBoolean("ic", uVar.j), jSONObject.optBoolean("ncvc", uVar.k), jSONObject.optBoolean("tlc", uVar.l), jSONObject.optBoolean("vh", uVar.m), jSONObject.optBoolean("if", uVar.o), jSONObject.optBoolean("wvuc", uVar.p), jSONObject.optInt("tltb", uVar.f), jSONObject.optInt("ttb", uVar.g), jSONObject.optInt("mec", uVar.h), jSONObject.optInt("mfcl", uVar.i), jSONObject.optInt("wvul", uVar.q), a(jSONObject.optJSONArray("f")));
    }

    @NonNull
    private static JSONArray a(@NonNull List<C0437hm> list) {
        JSONArray jSONArray = new JSONArray();
        for (C0437hm c0437hm : list) {
            try {
                jSONArray.put(new JSONObject().put("ft", c0437hm.a.a).put("fv", c0437hm.b));
            } catch (Throwable unused) {
            }
        }
        return jSONArray;
    }

    @NonNull
    private static List<C0437hm> a(@Nullable JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    arrayList.add(new C0437hm(C0437hm.b.a(jSONObject.getInt("ft")), jSONObject.optString("fv")));
                } catch (Throwable unused) {
                }
            }
        }
        return arrayList;
    }

    @NonNull
    public static C0248ab a(@NonNull JSONObject jSONObject) {
        return new C0248ab(a(jSONObject, "activation"), a(jSONObject, "satellite_clids"), a(jSONObject, "preload_info"));
    }

    @NonNull
    public static JSONObject a(@NonNull C0248ab c0248ab) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("activation", a(c0248ab.a));
            jSONObject.putOpt("preload_info", a(c0248ab.c));
            jSONObject.putOpt("satellite_clids", a(c0248ab.b));
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    @Nullable
    private static Za a(@NonNull JSONObject jSONObject, @NonNull String str) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject != null) {
            return new Za(jSONObjectOptJSONObject.optLong("exp_t"), jSONObjectOptJSONObject.optInt("interval"));
        }
        return null;
    }

    @Nullable
    private static JSONObject a(@Nullable Za za) {
        if (za == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("exp_t", za.a).put("interval", za.b);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    @Nullable
    public static String a(@Nullable C0790w2 c0790w2) {
        JSONObject jSONObject;
        if (c0790w2 == null) {
            jSONObject = null;
        } else {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("width", c0790w2.e()).put("height", c0790w2.c()).put("dpi", c0790w2.b()).put("scaleFactor", c0790w2.d()).putOpt("deviceType", c0790w2.a() == null ? null : c0790w2.a().a);
            } catch (Throwable unused) {
            }
        }
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.toString();
    }
}
