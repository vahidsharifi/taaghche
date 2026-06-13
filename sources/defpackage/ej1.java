package defpackage;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.facebook.GraphRequest;
import com.facebook.c;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class ej1 {
    public static boolean a(@Nullable String str) {
        File fileB = b();
        if (fileB == null || str == null) {
            return false;
        }
        return new File(fileB, str).delete();
    }

    @Nullable
    public static File b() {
        HashSet<uv1> hashSet = c.a;
        at3.d();
        File file = new File(c.i.getCacheDir(), "instrument");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    @Nullable
    public static JSONObject c(@Nullable String str) {
        File fileB = b();
        if (fileB == null || str == null) {
            return null;
        }
        try {
            return new JSONObject(us3.t(new FileInputStream(new File(fileB, str))));
        } catch (Exception unused) {
            a(str);
            return null;
        }
    }

    public static void d(String str, JSONArray jSONArray, GraphRequest.c cVar) {
        if (jSONArray.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, jSONArray.toString());
            HashSet<uv1> hashSet = c.a;
            at3.d();
            GraphRequest.n(null, String.format("%s/instruments", c.c), jSONObject, cVar).e();
        } catch (JSONException unused) {
        }
    }

    public static void e(@Nullable String str, @Nullable String str2) {
        File fileB = b();
        if (fileB == null || str == null || str2 == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(fileB, str));
            fileOutputStream.write(str2.getBytes());
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }
}
