package defpackage;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import butterknife.internal.ButterKnifeProcessor;
import com.facebook.GraphRequest;
import com.facebook.c;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class tu3 implements View.OnClickListener {
    public static final Set<Integer> e = new HashSet();

    @Nullable
    public View.OnClickListener a;
    public WeakReference<View> b;
    public WeakReference<View> c;
    public String d;

    public tu3(View view, View view2, String str) {
        this.a = du3.e(view);
        this.c = new WeakReference<>(view);
        this.b = new WeakReference<>(view2);
        this.d = str.toLowerCase().replace("activity", "");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    public static void a(String str, String str2, float[] fArr) {
        if (mh3.b.contains(str)) {
            HashSet<uv1> hashSet = c.a;
            at3.d();
            xb xbVar = new xb(c.i, (String) null);
            Bundle bundle = new Bundle();
            bundle.putString("_is_suggested_event", "1");
            bundle.putString("_button_text", str2);
            xbVar.d(str, bundle);
            return;
        }
        if (mh3.c.contains(str)) {
            Bundle bundle2 = new Bundle();
            try {
                bundle2.putString("event_name", str);
                JSONObject jSONObject = new JSONObject();
                StringBuilder sb = new StringBuilder();
                for (float f : fArr) {
                    sb.append(f);
                    sb.append(",");
                }
                jSONObject.put("dense", sb.toString());
                jSONObject.put("button_text", str2);
                bundle2.putString(TtmlNode.TAG_METADATA, jSONObject.toString());
                Locale locale = Locale.US;
                HashSet<uv1> hashSet2 = c.a;
                at3.d();
                GraphRequest graphRequestN = GraphRequest.n(null, String.format(locale, "%s/suggested_events", c.c), null, null);
                graphRequestN.e = bundle2;
                graphRequestN.d();
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashSet, java.util.Set<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.HashSet, java.util.Set<java.lang.Integer>] */
    public static void b(View view, View view2, String str) {
        Field declaredField;
        Field declaredField2;
        int iHashCode = view.hashCode();
        if (e.contains(Integer.valueOf(iHashCode))) {
            return;
        }
        tu3 tu3Var = new tu3(view, view2, str);
        Object obj = null;
        try {
            try {
                declaredField = Class.forName(ButterKnifeProcessor.VIEW_TYPE).getDeclaredField("mListenerInfo");
            } catch (ClassNotFoundException | NoSuchFieldException unused) {
                declaredField = null;
            }
            try {
                declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
            } catch (ClassNotFoundException | NoSuchFieldException unused2) {
                declaredField2 = null;
            }
            if (declaredField == null || declaredField2 == null) {
                view.setOnClickListener(tu3Var);
            } else {
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                try {
                    declaredField.setAccessible(true);
                    obj = declaredField.get(view);
                } catch (IllegalAccessException unused3) {
                }
                if (obj == null) {
                    view.setOnClickListener(tu3Var);
                } else {
                    declaredField2.set(obj, tu3Var);
                }
            }
        } catch (Exception unused4) {
        }
        e.add(Integer.valueOf(iHashCode));
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        View.OnClickListener onClickListener = this.a;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        View view2 = this.b.get();
        View view3 = this.c.get();
        if (view2 == null || view3 == null) {
            return;
        }
        try {
            Map<String, String> map = mk2.a;
            JSONObject jSONObject = new JSONObject();
            for (View viewH = view3; viewH != null; viewH = du3.h(viewH)) {
                lh3.c(viewH, jSONObject);
            }
            String strX = us3.x(jSONObject.toString());
            if (strX == null) {
                return;
            }
            String strI = du3.i(view3);
            ?? r3 = mk2.a;
            String str = r3.containsKey(strX) ? (String) r3.get(strX) : null;
            if (str == null) {
                z = false;
            } else {
                if (!str.equals("other")) {
                    us3.u(new ru3(str, strI));
                }
                z = true;
            }
            if (z) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(Promotion.ACTION_VIEW, lh3.b(view2, view3));
            jSONObject2.put("screenname", this.d);
            us3.u(new su3(this, jSONObject2, strI, strX));
        } catch (Exception unused) {
        }
    }
}
