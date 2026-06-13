package defpackage;

import android.os.Bundle;
import android.util.Patterns;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class kx0 {
    public static HashMap a = null;
    public static HashMap b = null;
    public static HashMap c = null;
    public static JSONObject d = null;
    public static boolean e = false;
    public static bp2 f = null;
    public static long h = -1;
    public static final String[] g = {"androidx.test.platform.app.InstrumentationRegistry", "androidx.test.InstrumentationRegistry", "androidx.test.InstrumentationRegistry"};
    public static final kx0 i = new kx0();
    public static final pf4 j = new pf4(1);
    public static final nc4 k = new nc4();

    public static void a(int i2, int i3, String str, int i4, String str2) {
        bp2 bp2Var = f;
        if (bp2Var != null) {
            bp2Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putInt("keyAddToFinishedUserId", i2);
            bundle.putInt("keyAddToFinishedBookId", i3);
            bundle.putString("keyAddToFinishedComment", str);
            bundle.putInt("keyAddToFinishedRate", i4);
            bundle.putString("keyAddToFinishedClickTime", str2);
            bp2Var.c("dsk_add_to_finished", bundle);
        }
    }

    public static void b(int i2, boolean z, String str, String str2) {
        bp2 bp2Var = f;
        if (bp2Var != null) {
            bp2Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putInt("keyAlarmNotifClickUserId", i2);
            bundle.putBoolean("keyAlarmNotifClicked", z);
            bundle.putString("keyAlarmNotifClickSetTime", str);
            bundle.putString("keyAlarmNotifClickTime", str2);
            bp2Var.c("dsk_alarm_notif_clicked", bundle);
        }
    }

    public static void c(int i2, String str, String str2) {
        bp2 bp2Var = f;
        if (bp2Var != null) {
            Bundle bundleC = ze.c("keyAlarmSetUserId", i2, "keyAlarmSetTime", str);
            bundleC.putString("keyAlarmSetRepeatDays", str2);
            bp2Var.c("dsk_alarm_set", bundleC);
        }
    }

    public static a11 d(tz0 tz0Var) {
        yp0 yp0Var = yp0.a;
        v90[] v90VarArr = yo2.a;
        yl2 uz0Var = new uz0(tz0Var, ql0.b.plus(yp0Var));
        int i2 = a11.a;
        return uz0Var instanceof a11 ? (a11) uz0Var : new e11(uz0Var);
    }

    public static void e(int i2, int i3) {
        bp2 bp2Var = f;
        if (bp2Var != null) {
            bp2Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putInt("keyBookClickedUserId", i2);
            bundle.putInt("keyBookClickedBookId", i3);
            bp2Var.c("dsk_book_clicked", bundle);
        }
    }

    public static String f(Class cls, String str) {
        StringBuilder sb = new StringBuilder();
        for (Field field : cls.getFields()) {
            if (str.length() > 0) {
                sb.append(str);
                sb.append('.');
            }
            sb.append(field.getName());
            sb.append("=");
            try {
                Object obj = field.get(null);
                if (obj != null) {
                    sb.append(obj.toString());
                }
            } catch (IllegalAccessException unused) {
                sb.append("N/A");
            } catch (IllegalArgumentException unused2) {
                sb.append("N/A");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public static Object g(int i2) {
        if (i2 < 2 || i2 > 1073741824 || Integer.highestOneBit(i2) != i2) {
            throw new IllegalArgumentException(v1.b(52, "must be power of 2 between 2^1 and 2^30: ", i2));
        }
        return i2 <= 256 ? new byte[i2] : i2 <= 65536 ? new short[i2] : new int[i2];
    }

    public static String h() {
        StringBuilder sb = new StringBuilder();
        Thread threadCurrentThread = Thread.currentThread();
        sb.append("[Thread id:");
        sb.append(threadCurrentThread.getId());
        sb.append(" name:");
        sb.append(threadCurrentThread.getName());
        sb.append("]");
        return sb.toString();
    }

    public static Bundle i() {
        String[] strArr = g;
        Exception e2 = null;
        for (int i2 = 0; i2 < 3; i2++) {
            try {
                return (Bundle) Class.forName(strArr[i2]).getMethod("getArguments", new Class[0]).invoke(null, new Object[0]);
            } catch (Exception e3) {
                e2 = e3;
            }
        }
        throw new IllegalStateException(e2);
    }

    @Nullable
    public static float[] j(JSONObject jSONObject, String str) {
        if (!e) {
            return null;
        }
        float[] fArr = new float[30];
        Arrays.fill(fArr, 0.0f);
        try {
            String lowerCase = str.toLowerCase();
            JSONObject jSONObject2 = new JSONObject(jSONObject.optJSONObject(Promotion.ACTION_VIEW).toString());
            String strOptString = jSONObject.optString("screenname");
            JSONArray jSONArray = new JSONArray();
            p(jSONObject2, jSONArray);
            t(fArr, o(jSONObject2));
            JSONObject jSONObjectK = k(jSONObject2);
            if (jSONObjectK == null) {
                return null;
            }
            t(fArr, n(jSONObjectK, jSONArray, strOptString, jSONObject2.toString(), lowerCase));
        } catch (JSONException unused) {
        }
        return fArr;
    }

    @Nullable
    public static JSONObject k(JSONObject jSONObject) {
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return jSONObject;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                JSONObject jSONObjectK = k(jSONArrayOptJSONArray.getJSONObject(i2));
                if (jSONObjectK != null) {
                    return jSONObjectK;
                }
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    public static void l(File file) {
        try {
            d = new JSONObject();
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            d = new JSONObject(new String(bArr, "UTF-8"));
            HashMap map = new HashMap();
            a = map;
            map.put("ENGLISH", "1");
            a.put("GERMAN", ExifInterface.GPS_MEASUREMENT_2D);
            a.put("SPANISH", ExifInterface.GPS_MEASUREMENT_3D);
            a.put("JAPANESE", "4");
            HashMap map2 = new HashMap();
            b = map2;
            map2.put("VIEW_CONTENT", "0");
            b.put("SEARCH", "1");
            b.put("ADD_TO_CART", ExifInterface.GPS_MEASUREMENT_2D);
            b.put("ADD_TO_WISHLIST", ExifInterface.GPS_MEASUREMENT_3D);
            b.put("INITIATE_CHECKOUT", "4");
            b.put("ADD_PAYMENT_INFO", "5");
            b.put("PURCHASE", "6");
            b.put("LEAD", "7");
            b.put("COMPLETE_REGISTRATION", "8");
            HashMap map3 = new HashMap();
            c = map3;
            map3.put("BUTTON_TEXT", "1");
            c.put("PAGE_TITLE", ExifInterface.GPS_MEASUREMENT_2D);
            c.put("RESOLVED_DOCUMENT_LINK", ExifInterface.GPS_MEASUREMENT_3D);
            c.put("BUTTON_ID", "4");
            e = true;
        } catch (Exception unused) {
        }
    }

    public static boolean m(String[] strArr, String[] strArr2) {
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (str2.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static float[] n(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3) {
        float[] fArr = new float[30];
        Arrays.fill(fArr, 0.0f);
        fArr[3] = jSONArray.length() > 1 ? r2 - 1 : 0;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                if ((jSONArray.getJSONObject(i2).optInt("classtypebitmask") & 32) > 0) {
                    fArr[9] = fArr[9] + 1.0f;
                }
            } catch (JSONException unused) {
            }
        }
        fArr[13] = -1.0f;
        fArr[14] = -1.0f;
        String str4 = str + '|' + str3;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        w(jSONObject, sb, sb2);
        String string = sb.toString();
        String string2 = sb2.toString();
        fArr[15] = r("COMPLETE_REGISTRATION", "BUTTON_TEXT", string2) ? 1.0f : 0.0f;
        fArr[16] = r("COMPLETE_REGISTRATION", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
        fArr[17] = r("COMPLETE_REGISTRATION", "BUTTON_ID", string) ? 1.0f : 0.0f;
        fArr[18] = str2.contains("password") ? 1.0f : 0.0f;
        fArr[19] = q("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", str2) ? 1.0f : 0.0f;
        fArr[20] = q("(?i)(sign in)|login|signIn", str2) ? 1.0f : 0.0f;
        fArr[21] = q("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", str2) ? 1.0f : 0.0f;
        fArr[22] = r("PURCHASE", "BUTTON_TEXT", string2) ? 1.0f : 0.0f;
        fArr[24] = r("PURCHASE", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
        fArr[25] = q("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", string2) ? 1.0f : 0.0f;
        fArr[27] = q("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str4) ? 1.0f : 0.0f;
        fArr[28] = r("LEAD", "BUTTON_TEXT", string2) ? 1.0f : 0.0f;
        fArr[29] = r("LEAD", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
        return fArr;
    }

    public static float[] o(JSONObject jSONObject) {
        float[] fArr = new float[30];
        Arrays.fill(fArr, 0.0f);
        String lowerCase = jSONObject.optString("text").toLowerCase();
        String lowerCase2 = jSONObject.optString("hint").toLowerCase();
        String lowerCase3 = jSONObject.optString("classname").toLowerCase();
        int iOptInt = jSONObject.optInt("inputtype", -1);
        String[] strArr = {lowerCase, lowerCase2};
        if (m(new String[]{"$", "amount", "price", "total"}, strArr)) {
            double d2 = fArr[0];
            Double.isNaN(d2);
            Double.isNaN(d2);
            fArr[0] = (float) (d2 + 1.0d);
        }
        if (m(new String[]{"password", "pwd"}, strArr)) {
            double d3 = fArr[1];
            Double.isNaN(d3);
            Double.isNaN(d3);
            fArr[1] = (float) (d3 + 1.0d);
        }
        if (m(new String[]{"tel", "phone"}, strArr)) {
            double d4 = fArr[2];
            Double.isNaN(d4);
            Double.isNaN(d4);
            fArr[2] = (float) (d4 + 1.0d);
        }
        if (m(new String[]{FirebaseAnalytics.Event.SEARCH}, strArr)) {
            double d5 = fArr[4];
            Double.isNaN(d5);
            Double.isNaN(d5);
            fArr[4] = (float) (d5 + 1.0d);
        }
        if (iOptInt >= 0) {
            double d6 = fArr[5];
            Double.isNaN(d6);
            Double.isNaN(d6);
            fArr[5] = (float) (d6 + 1.0d);
        }
        if (iOptInt == 3 || iOptInt == 2) {
            double d7 = fArr[6];
            Double.isNaN(d7);
            Double.isNaN(d7);
            fArr[6] = (float) (d7 + 1.0d);
        }
        if (iOptInt == 32 || Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
            double d8 = fArr[7];
            Double.isNaN(d8);
            Double.isNaN(d8);
            fArr[7] = (float) (d8 + 1.0d);
        }
        if (lowerCase3.contains("checkbox")) {
            double d9 = fArr[8];
            Double.isNaN(d9);
            Double.isNaN(d9);
            fArr[8] = (float) (d9 + 1.0d);
        }
        if (m(new String[]{"complete", "confirm", "done", "submit"}, new String[]{lowerCase})) {
            double d10 = fArr[10];
            Double.isNaN(d10);
            Double.isNaN(d10);
            fArr[10] = (float) (d10 + 1.0d);
        }
        if (lowerCase3.contains("radio") && lowerCase3.contains("button")) {
            double d11 = fArr[12];
            Double.isNaN(d11);
            Double.isNaN(d11);
            fArr[12] = (float) (d11 + 1.0d);
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                t(fArr, o(jSONArrayOptJSONArray.getJSONObject(i2)));
            }
        } catch (JSONException unused) {
        }
        return fArr;
    }

    public static boolean p(JSONObject jSONObject, JSONArray jSONArray) {
        boolean z;
        boolean z2;
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return true;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            int i2 = 0;
            while (true) {
                if (i2 >= jSONArrayOptJSONArray.length()) {
                    z = false;
                    z2 = false;
                    break;
                }
                if (jSONArrayOptJSONArray.getJSONObject(i2).optBoolean("is_interacted")) {
                    z = true;
                    z2 = true;
                    break;
                }
                i2++;
            }
            JSONArray jSONArray2 = new JSONArray();
            if (z) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                    jSONArray.put(jSONArrayOptJSONArray.getJSONObject(i3));
                }
            } else {
                for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i4);
                    if (p(jSONObject2, jSONArray)) {
                        jSONArray2.put(jSONObject2);
                        z2 = true;
                    }
                }
                jSONObject.put("childviews", jSONArray2);
            }
            return z2;
        } catch (JSONException unused) {
            return false;
        }
    }

    public static boolean q(String str, String str2) {
        return Pattern.compile(str).matcher(str2).find();
    }

    public static boolean r(String str, String str2, String str3) {
        return q(d.optJSONObject("rulesForLanguage").optJSONObject((String) a.get("ENGLISH")).optJSONObject("rulesForEvent").optJSONObject((String) b.get(str)).optJSONObject("positiveRules").optString((String) c.get(str2)), str3);
    }

    public static int s(Object obj, Object obj2, int i2, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int i3;
        int i4;
        int iQ = jk2.q(obj);
        int i5 = iQ & i2;
        int iU = u(obj3, i5);
        if (iU == 0) {
            return -1;
        }
        int i6 = i2 ^ (-1);
        int i7 = iQ & i6;
        int i8 = -1;
        while (true) {
            i3 = iU - 1;
            i4 = iArr[i3];
            if ((i4 & i6) == i7 && m80.b(obj, objArr[i3]) && (objArr2 == null || m80.b(obj2, objArr2[i3]))) {
                break;
            }
            int i9 = i4 & i2;
            if (i9 == 0) {
                return -1;
            }
            i8 = i3;
            iU = i9;
        }
        int i10 = i4 & i2;
        if (i8 == -1) {
            v(obj3, i5, i10);
        } else {
            iArr[i8] = (i10 & i2) | (iArr[i8] & i6);
        }
        return i3;
    }

    public static void t(float[] fArr, float[] fArr2) {
        for (int i2 = 0; i2 < fArr.length; i2++) {
            fArr[i2] = fArr[i2] + fArr2[i2];
        }
    }

    public static int u(Object obj, int i2) {
        return obj instanceof byte[] ? ((byte[]) obj)[i2] & ExifInterface.MARKER : obj instanceof short[] ? ((short[]) obj)[i2] & 65535 : ((int[]) obj)[i2];
    }

    public static void v(Object obj, int i2, int i3) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i2] = (byte) i3;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i2] = (short) i3;
        } else {
            ((int[]) obj)[i2] = i3;
        }
    }

    public static void w(JSONObject jSONObject, StringBuilder sb, StringBuilder sb2) {
        String lowerCase = jSONObject.optString("text", "").toLowerCase();
        String lowerCase2 = jSONObject.optString("hint", "").toLowerCase();
        if (!lowerCase.isEmpty()) {
            sb.append(lowerCase);
            sb.append(" ");
        }
        if (!lowerCase2.isEmpty()) {
            sb2.append(lowerCase2);
            sb2.append(" ");
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            w(jSONObject, sb, sb2);
        }
    }
}
