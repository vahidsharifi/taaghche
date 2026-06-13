package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.facebook.c;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class us {
    public static us f;
    public final Handler a = new Handler(Looper.getMainLooper());
    public Set<Activity> b = Collections.newSetFromMap(new WeakHashMap());
    public Set<a> c = new HashSet();
    public HashSet<String> d = new HashSet<>();
    public HashMap<Integer, HashSet<String>> e = new HashMap<>();

    public static class a implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {
        public static volatile Set<String> e = new HashSet();
        public static volatile float f = -1.0f;
        public WeakReference<View> a;
        public final String b;
        public HashSet<String> c;
        public HashMap<String, WeakReference<View>> d = new HashMap<>();

        public a(View view, String str, HashSet<String> hashSet, Handler handler) {
            this.a = new WeakReference<>(view);
            this.b = str;
            this.c = hashSet;
            if (f < 0.0f) {
                f = view.getContext().getResources().getDisplayMetrics().density;
            }
            handler.postDelayed(this, 200L);
        }

        /* JADX WARN: Type inference failed for: r14v1, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
        /* JADX WARN: Type inference failed for: r14v3, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
        @Nullable
        public final JSONObject a(View view, int i, String str, boolean z) {
            boolean z2;
            StringBuilder sbE = v1.e(str, ".");
            sbE.append(String.valueOf(i));
            String string = sbE.toString();
            JSONObject jSONObject = new JSONObject();
            try {
                z2 = view.isClickable() || (view instanceof Button);
                if (z2) {
                    this.d.put(string, new WeakReference<>(view));
                }
            } catch (JSONException unused) {
                us usVar = us.f;
                HashSet<uv1> hashSet = c.a;
            }
            if ((!(view instanceof TextView) && !(view instanceof ImageView)) || (!z && !z2)) {
                JSONArray jSONArray = new JSONArray();
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    int i2 = 0;
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = viewGroup.getChildAt(i3);
                        if (childAt.getVisibility() == 0) {
                            int i4 = i2 + 1;
                            JSONObject jSONObjectA = a(childAt, i2, string, z || z2);
                            if (jSONObjectA != null) {
                                jSONArray.put(jSONObjectA);
                            } else {
                                jSONArray.put(new JSONObject("{\"classname\": \"placeholder\", \"id\": 1}"));
                            }
                            i2 = i4;
                        }
                    }
                }
                if (jSONArray.length() > 0) {
                    du3.l(view, jSONObject);
                    jSONObject.put("childviews", jSONArray);
                    return jSONObject;
                }
                return null;
            }
            if (e.contains(string)) {
                return null;
            }
            e.add(string);
            du3.l(view, jSONObject);
            du3.k(view, jSONObject, f);
            return jSONObject;
        }

        public final void b() {
            View view = this.a.get();
            if (view != null) {
                JSONObject jSONObjectA = a(view, -1, this.b, false);
                if (jSONObjectA != null) {
                    String str = this.b;
                    Set<String> set = zs.a;
                    c.b().execute(new ys(str, jSONObjectA));
                }
                for (Map.Entry<String, WeakReference<View>> entry : this.d.entrySet()) {
                    String key = entry.getKey();
                    View view2 = entry.getValue().get();
                    if (view2 != null) {
                        boolean z = true;
                        if (!(view2 instanceof AdapterView)) {
                            try {
                                View.OnClickListener onClickListenerE = du3.e(view2);
                                if (!(onClickListenerE instanceof ws) || !((ws) onClickListenerE).c) {
                                    z = false;
                                }
                                if (!this.c.contains(key) && !z) {
                                    view2.setOnClickListener(new ws(view2, key));
                                    this.c.add(key);
                                }
                            } catch (Exception unused) {
                                us usVar = us.f;
                                HashSet<uv1> hashSet = c.a;
                            }
                        } else if (view2 instanceof ListView) {
                            ListView listView = (ListView) view2;
                            try {
                                AdapterView.OnItemClickListener onItemClickListener = listView.getOnItemClickListener();
                                if (!(onItemClickListener instanceof xs) || !((xs) onItemClickListener).c) {
                                    z = false;
                                }
                                if (!this.c.contains(key) && !z) {
                                    listView.setOnItemClickListener(new xs(listView, key));
                                    this.c.add(key);
                                }
                            } catch (Exception unused2) {
                                us usVar2 = us.f;
                                HashSet<uv1> hashSet2 = c.a;
                            }
                        }
                    }
                }
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            b();
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            b();
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Map<java.lang.String, bv2>, java.util.concurrent.ConcurrentHashMap] */
        @Override // java.lang.Runnable
        public final void run() {
            HashSet<uv1> hashSet = c.a;
            at3.d();
            String str = c.c;
            Map<String, bv2> map = dv2.a;
            bv2 bv2Var = str != null ? (bv2) dv2.a.get(str) : null;
            if (bv2Var == null || !bv2Var.a) {
                return;
            }
            b();
        }
    }

    public static synchronized us a() {
        if (f == null) {
            f = new us();
        }
        return f;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.HashSet, java.util.Set<us$a>] */
    public final void b() {
        for (Activity activity : this.b) {
            if (activity != null) {
                this.c.add(new a(activity.getWindow().getDecorView().getRootView(), activity.getClass().getSimpleName(), this.d, this.a));
            }
        }
    }
}
