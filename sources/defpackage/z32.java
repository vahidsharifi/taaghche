package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.GraphRequest;
import com.facebook.c;
import defpackage.o32;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class z32 {
    public static SharedPreferences b;
    public static final ConcurrentMap<String, o32> a = new ConcurrentHashMap();
    public static final String[] c = {"version_id", "asset_uri", "use_case", "thresholds", "rules_uri"};

    public static JSONObject a() {
        ArrayList arrayList = new ArrayList(Arrays.asList(c));
        Bundle bundle = new Bundle();
        bundle.putString("fields", TextUtils.join(",", arrayList));
        HashSet<uv1> hashSet = c.a;
        at3.d();
        GraphRequest graphRequestM = GraphRequest.m(String.format("%s/model_asset", c.c));
        graphRequestM.i = true;
        graphRequestM.e = bundle;
        JSONObject jSONObject = graphRequestM.d().b;
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("data");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("version_id", jSONObject3.getString("version_id"));
                jSONObject4.put("use_case", jSONObject3.getString("use_case"));
                jSONObject4.put("thresholds", jSONObject3.getJSONArray("thresholds"));
                jSONObject4.put("asset_uri", jSONObject3.getString("asset_uri"));
                if (jSONObject3.has("rules_uri")) {
                    jSONObject4.put("rules_uri", jSONObject3.getString("rules_uri"));
                }
                jSONObject2.put(jSONObject3.getString("use_case"), jSONObject4);
            }
            return jSONObject2;
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.concurrent.ConcurrentHashMap, java.util.concurrent.ConcurrentMap<java.lang.String, o32>] */
    public static void b() {
        Locale locale;
        if (a.containsKey("SUGGEST_EVENT")) {
            try {
                HashSet<uv1> hashSet = c.a;
                at3.d();
                locale = c.i.getResources().getConfiguration().locale;
            } catch (Exception unused) {
                locale = null;
            }
            if (locale == null || locale.getLanguage().contains("en")) {
                mx0.a(8, new x32());
            }
        }
    }

    @Nullable
    public static o32 c(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("use_case");
            String string2 = jSONObject.getString("asset_uri");
            JSONArray jSONArray = jSONObject.getJSONArray("thresholds");
            int i = Integer.parseInt(jSONObject.getString("version_id"));
            String strOptString = jSONObject.optString("rules_uri", null);
            float[] fArr = new float[jSONArray.length()];
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    fArr[i2] = Float.parseFloat(jSONArray.getString(i2));
                } catch (JSONException unused) {
                }
            }
            return new o32(string, i, string2, strOptString, fArr);
        } catch (JSONException unused2) {
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.concurrent.ConcurrentHashMap, java.util.concurrent.ConcurrentMap<java.lang.String, o32>] */
    @Nullable
    public static String d(String str, float[] fArr, String str2) {
        ?? r0 = a;
        if (!r0.containsKey(str)) {
            return null;
        }
        o32 o32Var = (o32) r0.get(str);
        o32Var.getClass();
        int[] iArr = new int[128];
        byte[] bytes = TextUtils.join(" ", str2.trim().split("\\s+")).getBytes(Charset.forName("UTF-8"));
        int i = 0;
        for (int i2 = 0; i2 < 128; i2++) {
            if (i2 < bytes.length) {
                iArr[i2] = bytes[i2] & ExifInterface.MARKER;
            } else {
                iArr[i2] = 0;
            }
        }
        float[] fArr2 = o32Var.i.b;
        float[] fArr3 = new float[8192];
        for (int i3 = 0; i3 < 1; i3++) {
            for (int i4 = 0; i4 < 128; i4++) {
                int i5 = iArr[(i3 * 128) + i4];
                for (int i6 = 0; i6 < 64; i6++) {
                    fArr3[(i4 * 64) + (8192 * i3) + i6] = fArr2[(i5 * 64) + i6];
                }
            }
        }
        o32.d dVar = o32Var.j;
        float[] fArr4 = dVar.b;
        int[] iArr2 = dVar.a;
        float[] fArrJ = je0.j(fArr3, fArr4, iArr2[2], iArr2[0]);
        o32.d dVar2 = o32Var.k;
        float[] fArr5 = dVar2.b;
        int[] iArr3 = dVar2.a;
        float[] fArrJ2 = je0.j(fArr3, fArr5, iArr3[2], iArr3[0]);
        o32.d dVar3 = o32Var.l;
        float[] fArr6 = dVar3.b;
        int[] iArr4 = dVar3.a;
        float[] fArrJ3 = je0.j(fArr3, fArr6, iArr4[2], iArr4[0]);
        float[] fArr7 = o32Var.m.b;
        int[] iArr5 = o32Var.j.a;
        je0.d(fArrJ, fArr7, (128 - iArr5[2]) + 1, iArr5[0]);
        float[] fArr8 = o32Var.n.b;
        int[] iArr6 = o32Var.k.a;
        je0.d(fArrJ2, fArr8, (128 - iArr6[2]) + 1, iArr6[0]);
        float[] fArr9 = o32Var.o.b;
        int[] iArr7 = o32Var.l.a;
        je0.d(fArrJ3, fArr9, (128 - iArr7[2]) + 1, iArr7[0]);
        int[] iArr8 = o32Var.j.a;
        je0.y(fArrJ, ((128 - iArr8[2]) + 1) * iArr8[0]);
        int[] iArr9 = o32Var.k.a;
        je0.y(fArrJ2, ((128 - iArr9[2]) + 1) * iArr9[0]);
        int[] iArr10 = o32Var.l.a;
        je0.y(fArrJ3, ((128 - iArr10[2]) + 1) * iArr10[0]);
        int[] iArr11 = o32Var.j.a;
        float[] fArrW = je0.w(fArrJ, (128 - iArr11[2]) + 1, iArr11[0], (128 - iArr11[2]) + 1);
        int[] iArr12 = o32Var.k.a;
        float[] fArrW2 = je0.w(fArrJ2, (128 - iArr12[2]) + 1, iArr12[0], (128 - iArr12[2]) + 1);
        int[] iArr13 = o32Var.l.a;
        float[] fArrI = je0.i(je0.i(je0.i(fArrW, fArrW2), je0.w(fArrJ3, (128 - iArr13[2]) + 1, iArr13[0], (128 - iArr13[2]) + 1)), fArr);
        o32.d dVar4 = o32Var.p;
        float[] fArr10 = dVar4.b;
        float[] fArr11 = o32Var.s.b;
        int[] iArr14 = dVar4.a;
        float[] fArrL = je0.l(fArrI, fArr10, fArr11, iArr14[1], iArr14[0]);
        je0.y(fArrL, o32Var.s.a[0]);
        o32.d dVar5 = o32Var.q;
        float[] fArr12 = dVar5.b;
        float[] fArr13 = o32Var.t.b;
        int[] iArr15 = dVar5.a;
        float[] fArrL2 = je0.l(fArrL, fArr12, fArr13, iArr15[1], iArr15[0]);
        je0.y(fArrL2, o32Var.t.a[0]);
        o32.d dVar6 = o32Var.r;
        float[] fArr14 = dVar6.b;
        float[] fArr15 = o32Var.u.b;
        int[] iArr16 = dVar6.a;
        float[] fArrL3 = je0.l(fArrL2, fArr14, fArr15, iArr16[1], iArr16[0]);
        int i7 = o32Var.u.a[0];
        float f = Float.MIN_VALUE;
        for (int i8 = 0; i8 < i7; i8++) {
            if (fArrL3[i8] > f) {
                f = fArrL3[i8];
            }
        }
        for (int i9 = 0; i9 < i7; i9++) {
            fArrL3[i9] = (float) Math.exp(fArrL3[i9] - f);
        }
        float f2 = 0.0f;
        for (int i10 = 0; i10 < i7; i10++) {
            f2 += fArrL3[i10];
        }
        for (int i11 = 0; i11 < i7; i11++) {
            fArrL3[i11] = fArrL3[i11] / f2;
        }
        if (fArrL3.length == 0 || o32Var.f.length == 0) {
            return null;
        }
        if (!o32Var.a.equals("SUGGEST_EVENT")) {
            if (!o32Var.a.equals("DATA_DETECTION_ADDRESS") || fArrL3[1] < o32Var.f[0]) {
                return null;
            }
            return "SHOULD_FILTER";
        }
        if (o32Var.f.length != fArrL3.length) {
            return null;
        }
        while (true) {
            float[] fArr16 = o32Var.f;
            if (i >= fArr16.length) {
                return "other";
            }
            if (fArrL3[i] >= fArr16[i]) {
                return o32.v.get(i);
            }
            i++;
        }
    }
}
