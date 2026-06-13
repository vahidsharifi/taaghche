package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.widget.ImageView;
import com.facebook.GraphRequest;
import com.facebook.c;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class vs implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ String b;

    public vs(View view, String str) {
        this.a = view;
        this.b = str;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject;
        HashSet<uv1> hashSet = c.a;
        at3.d();
        Context context = c.i;
        at3.d();
        String str = c.c;
        View view = this.a;
        String str2 = this.b;
        if (zs.a.contains(str2)) {
            return;
        }
        zs.a.add(str2);
        try {
            jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            String[] strArrSplit = str2.split("\\.", -1);
            int length = strArrSplit.length - 1;
            View viewH = view;
            while (viewH != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("classname", viewH.getClass().getCanonicalName());
                jSONObject2.put(FirebaseAnalytics.Param.INDEX, strArrSplit[length]);
                jSONObject2.put("id", viewH.getId());
                String strValueOf = "";
                jSONObject2.put("text", je0.v(viewH) ? "" : du3.i(viewH));
                jSONObject2.put(w61.COL_TAG, viewH.getTag() == null ? "" : String.valueOf(viewH.getTag()));
                if (viewH.getContentDescription() != null) {
                    strValueOf = String.valueOf(viewH.getContentDescription());
                }
                jSONObject2.put("description", strValueOf);
                jSONArray.put(jSONObject2);
                viewH = du3.h(viewH);
                length--;
            }
            JSONArray jSONArray2 = new JSONArray();
            for (int length2 = jSONArray.length() - 1; length2 >= 0; length2--) {
                jSONArray2.put(jSONArray.get(length2));
            }
            jSONObject.put("path", jSONArray2);
            jSONObject.put("is_from_click", true);
            if (view instanceof ImageView) {
                Bitmap bitmap = ((BitmapDrawable) ((ImageView) view).getDrawable()).getBitmap();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                jSONObject.put("image", Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0));
            }
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        if (jSONObject.length() > 0) {
            String string = new JSONArray((Collection) Arrays.asList(jSONObject.toString())).toString();
            ge geVarC = ge.c(context);
            if (geVarC == null || geVarC.b() == null) {
                return;
            }
            String strB = tb.b();
            Bundle bundle = new Bundle();
            try {
                bundle.putString("app_version", strB);
                bundle.putString("indexed_button_list", string);
                GraphRequest graphRequestN = GraphRequest.n(null, String.format(Locale.US, "%s/button_indexing", str), null, null);
                graphRequestN.e = bundle;
                graphRequestN.d();
            } catch (Exception unused2) {
            }
        }
    }
}
