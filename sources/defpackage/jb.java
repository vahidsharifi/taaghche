package defpackage;

import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.facebook.FacebookException;
import com.facebook.c;
import defpackage.nt0;
import defpackage.yx2;
import io.adtrace.sdk.Constants;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class jb implements Serializable {
    public static final HashSet<String> f = new HashSet<>();
    public final JSONObject a;
    public final boolean b;
    public final boolean c;
    public final String d;
    public final String e;

    public static class a implements Serializable {
        private Object readResolve() {
            return new jb(null, false, false, null);
        }
    }

    public static class b implements Serializable {
        public final String a;
        public final boolean b;
        public final boolean c;
        public final String d;

        public b(String str, boolean z, boolean z2, String str2) {
            this.a = str;
            this.b = z;
            this.c = z2;
            this.d = str2;
        }

        private Object readResolve() {
            return new jb(this.a, this.b, this.c, this.d);
        }
    }

    public jb(String str, @NonNull String str2, Double d, Bundle bundle, boolean z, boolean z2, @Nullable UUID uuid) throws JSONException {
        String str3;
        this.b = z;
        this.c = z2;
        this.d = str2;
        c(str2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("_eventName", str2);
        jSONObject.put("_eventName_md5", b(str2));
        jSONObject.put("_logTime", System.currentTimeMillis() / 1000);
        jSONObject.put("_ui", str);
        if (uuid != null) {
            jSONObject.put("_session_id", uuid);
        }
        if (bundle != null) {
            HashMap map = new HashMap();
            for (String str4 : bundle.keySet()) {
                c(str4);
                Object obj = bundle.get(str4);
                if (!(obj instanceof String) && !(obj instanceof Number)) {
                    throw new FacebookException(String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", obj, str4));
                }
                map.put(str4, obj.toString());
            }
            if (b50.a && map.size() != 0) {
                try {
                    ArrayList<String> arrayList = new ArrayList(map.keySet());
                    JSONObject jSONObject2 = new JSONObject();
                    for (String str5 : arrayList) {
                        String str6 = (String) map.get(str5);
                        float[] fArr = new float[30];
                        Arrays.fill(fArr, 0.0f);
                        String strD = z32.d("DATA_DETECTION_ADDRESS", fArr, str6);
                        if (strD != null && strD.equals("SHOULD_FILTER")) {
                            map.remove(str5);
                            if (!b50.b) {
                                str6 = "";
                            }
                            jSONObject2.put(str5, str6);
                        }
                    }
                    if (jSONObject2.length() != 0) {
                        map.put("_onDeviceParams", jSONObject2.toString());
                    }
                } catch (Exception unused) {
                }
            }
            String str7 = this.d;
            if (yx2.a) {
                HashMap map2 = new HashMap();
                for (String str8 : new ArrayList(map.keySet())) {
                    try {
                        for (yx2.a aVar : new ArrayList(yx2.b)) {
                            if (aVar != null && str7.equals(aVar.a)) {
                                for (String str9 : aVar.b.keySet()) {
                                    if (str8.equals(str9)) {
                                        str3 = aVar.b.get(str9);
                                        break;
                                    }
                                }
                            }
                        }
                    } catch (Exception unused2) {
                    }
                    str3 = null;
                    if (str3 != null) {
                        map2.put(str8, str3);
                        map.remove(str8);
                    }
                }
                if (map2.size() > 0) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObject3.put((String) entry.getKey(), entry.getValue());
                        }
                        map.put("_restrictedParams", jSONObject3.toString());
                    } catch (JSONException unused3) {
                    }
                }
            }
            String str10 = this.d;
            if (nt0.a) {
                ArrayList<String> arrayList2 = new ArrayList(map.keySet());
                for (nt0.a aVar2 : new ArrayList(nt0.b)) {
                    if (aVar2.a.equals(str10)) {
                        for (String str11 : arrayList2) {
                            if (aVar2.b.contains(str11)) {
                                map.remove(str11);
                            }
                        }
                    }
                }
            }
            for (String str12 : map.keySet()) {
                jSONObject.put(str12, map.get(str12));
            }
        }
        if (d != null) {
            jSONObject.put("_valueToSum", d.doubleValue());
        }
        if (this.c) {
            jSONObject.put("_inBackground", "1");
        }
        if (this.b) {
            jSONObject.put("_implicitlyLogged", "1");
        } else {
            jSONObject.toString();
            HashMap<String, String> map3 = sv1.c;
            c.g();
        }
        this.a = jSONObject;
        this.e = a();
    }

    public static String b(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(Constants.MD5);
            byte[] bytes = str.getBytes("UTF-8");
            messageDigest.update(bytes, 0, bytes.length);
            return tb.a(messageDigest.digest());
        } catch (UnsupportedEncodingException unused) {
            HashSet<uv1> hashSet = c.a;
            return "1";
        } catch (NoSuchAlgorithmException unused2) {
            HashSet<uv1> hashSet2 = c.a;
            return "0";
        }
    }

    public static void c(String str) {
        boolean zContains;
        if (str == null || str.length() == 0 || str.length() > 40) {
            if (str == null) {
                str = "<None Provided>";
            }
            throw new FacebookException(String.format(Locale.ROOT, "Identifier '%s' must be less than %d characters", str, 40));
        }
        HashSet<String> hashSet = f;
        synchronized (hashSet) {
            zContains = hashSet.contains(str);
        }
        if (zContains) {
            return;
        }
        if (!str.matches("^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$")) {
            throw new FacebookException(String.format("Skipping event named '%s' due to illegal name - must be under 40 chars and alphanumeric, _, - or space, and not start with a space or hyphen.", str));
        }
        synchronized (hashSet) {
            hashSet.add(str);
        }
    }

    private Object writeReplace() {
        return new b(this.a.toString(), this.b, this.c, this.e);
    }

    public final String a() {
        if (Build.VERSION.SDK_INT > 19) {
            return b(this.a.toString());
        }
        ArrayList<String> arrayList = new ArrayList();
        Iterator<String> itKeys = this.a.keys();
        while (itKeys.hasNext()) {
            arrayList.add(itKeys.next());
        }
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        for (String str : arrayList) {
            sb.append(str);
            sb.append(" = ");
            sb.append(this.a.optString(str));
            sb.append('\n');
        }
        return b(sb.toString());
    }

    public final String toString() {
        return String.format("\"%s\", implicit: %b, json: %s", this.a.optString("_eventName"), Boolean.valueOf(this.b), this.a.toString());
    }

    public jb(String str, boolean z, boolean z2, String str2) {
        JSONObject jSONObject = new JSONObject(str);
        this.a = jSONObject;
        this.b = z;
        this.d = jSONObject.optString("_eventName");
        this.e = str2;
        this.c = z2;
    }
}
