package defpackage;

import androidx.core.os.EnvironmentCompat;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.c;
import com.facebook.e;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes.dex */
public final class o71 {
    public static final /* synthetic */ int d = 0;
    public final HttpURLConnection a;
    public final JSONObject b;
    public final FacebookRequestError c;

    public o71(HttpURLConnection httpURLConnection, JSONObject jSONObject, FacebookRequestError facebookRequestError) {
        this.a = httpURLConnection;
        this.b = jSONObject;
        this.c = facebookRequestError;
    }

    public static List<o71> a(List<GraphRequest> list, HttpURLConnection httpURLConnection, FacebookException facebookException) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            list.get(i);
            arrayList.add(new o71(httpURLConnection, null, new FacebookRequestError(httpURLConnection, facebookException)));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.o71 b(com.facebook.GraphRequest r22, java.net.HttpURLConnection r23, java.lang.Object r24, java.lang.Object r25) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o71.b(com.facebook.GraphRequest, java.net.HttpURLConnection, java.lang.Object, java.lang.Object):o71");
    }

    public static List<o71> c(InputStream inputStream, HttpURLConnection httpURLConnection, e eVar) throws Throwable {
        Object obj;
        String strT = us3.t(inputStream);
        strT.getClass();
        HashMap<String, String> map = sv1.c;
        c.g();
        Object objNextValue = new JSONTokener(strT).nextValue();
        int size = eVar.size();
        ArrayList arrayList = new ArrayList(size);
        if (size == 1) {
            eVar.get(0);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TtmlNode.TAG_BODY, objNextValue);
                jSONObject.put("code", httpURLConnection != null ? httpURLConnection.getResponseCode() : 200);
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                obj = jSONArray;
            } catch (IOException e) {
                arrayList.add(new o71(httpURLConnection, null, new FacebookRequestError(httpURLConnection, e)));
                obj = objNextValue;
            } catch (JSONException e2) {
                arrayList.add(new o71(httpURLConnection, null, new FacebookRequestError(httpURLConnection, e2)));
                obj = objNextValue;
            }
        } else {
            obj = objNextValue;
        }
        if (obj instanceof JSONArray) {
            JSONArray jSONArray2 = (JSONArray) obj;
            if (jSONArray2.length() == size) {
                for (int i = 0; i < jSONArray2.length(); i++) {
                    try {
                        arrayList.add(b(eVar.get(i), httpURLConnection, jSONArray2.get(i), objNextValue));
                    } catch (FacebookException e3) {
                        arrayList.add(new o71(httpURLConnection, null, new FacebookRequestError(httpURLConnection, e3)));
                    } catch (JSONException e4) {
                        arrayList.add(new o71(httpURLConnection, null, new FacebookRequestError(httpURLConnection, e4)));
                    }
                }
                HashMap<String, String> map2 = sv1.c;
                c.g();
                return arrayList;
            }
        }
        throw new FacebookException("Unexpected number of results");
    }

    public final String toString() {
        String str;
        try {
            Locale locale = Locale.US;
            Object[] objArr = new Object[1];
            HttpURLConnection httpURLConnection = this.a;
            objArr[0] = Integer.valueOf(httpURLConnection != null ? httpURLConnection.getResponseCode() : 200);
            str = String.format(locale, "%d", objArr);
        } catch (IOException unused) {
            str = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        return "{Response:  responseCode: " + str + ", graphObject: " + this.b + ", error: " + this.c + "}";
    }
}
