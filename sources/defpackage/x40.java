package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.annotation.Nullable;
import com.facebook.c;
import defpackage.s40;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class x40 {
    public static x40 f;
    public final Handler a = new Handler(Looper.getMainLooper());
    public Set<Activity> b = Collections.newSetFromMap(new WeakHashMap());
    public Set<b> c = new HashSet();
    public HashSet<String> d = new HashSet<>();
    public HashMap<Integer, HashSet<String>> e = new HashMap<>();

    public static class a {
        public WeakReference<View> a;
        public String b;

        public a(View view, String str) {
            this.a = new WeakReference<>(view);
            this.b = str;
        }

        @Nullable
        public final View a() {
            WeakReference<View> weakReference = this.a;
            if (weakReference == null) {
                return null;
            }
            return weakReference.get();
        }
    }

    public static class b implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {
        public WeakReference<View> a;

        @Nullable
        public List<kt0> b;
        public HashSet<String> c;
        public final String d;

        public b(View view, Handler handler, HashSet<String> hashSet, String str) {
            this.a = new WeakReference<>(view);
            this.c = hashSet;
            this.d = str;
            handler.postDelayed(this, 200L);
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00f0  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x011d  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x013e  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0169  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x016e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:77:0x016f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static java.util.List<x40.a> a(defpackage.kt0 r8, android.view.View r9, java.util.List<defpackage.mf2> r10, int r11, int r12, java.lang.String r13) {
            /*
                Method dump skipped, instruction units count: 426
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: x40.b.a(kt0, android.view.View, java.util.List, int, int, java.lang.String):java.util.List");
        }

        public static List<View> b(ViewGroup viewGroup) {
            ArrayList arrayList = new ArrayList();
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    arrayList.add(childAt);
                }
            }
            return arrayList;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList, java.util.List<kt0>] */
        /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList, java.util.List<kt0>] */
        public final void c() {
            AdapterView adapterView;
            if (this.b == null || this.a.get() == null) {
                return;
            }
            for (int i = 0; i < this.b.size(); i++) {
                kt0 kt0Var = (kt0) this.b.get(i);
                View view = this.a.get();
                if (kt0Var != null && view != null && (TextUtils.isEmpty(kt0Var.d) || kt0Var.d.equals(this.d))) {
                    List listUnmodifiableList = Collections.unmodifiableList(kt0Var.b);
                    if (listUnmodifiableList.size() <= 25) {
                        for (a aVar : (ArrayList) a(kt0Var, view, listUnmodifiableList, 0, -1, this.d)) {
                            try {
                                View viewA = aVar.a();
                                if (viewA != null) {
                                    WeakReference<View> weakReference = du3.a;
                                    View view2 = viewA;
                                    while (view2 != null) {
                                        if (view2.getClass().getName().equals("com.facebook.react.ReactRootView")) {
                                            break;
                                        }
                                        Object parent = view2.getParent();
                                        if (!(parent instanceof View)) {
                                            break;
                                        } else {
                                            view2 = (View) parent;
                                        }
                                    }
                                    view2 = null;
                                    boolean z = true;
                                    if (view2 != null && du3.j(viewA, view2)) {
                                        View viewA2 = aVar.a();
                                        if (viewA2 != null) {
                                            String str = aVar.b;
                                            View.OnTouchListener onTouchListenerF = du3.f(viewA2);
                                            if (!(onTouchListenerF instanceof go2) || !((go2) onTouchListenerF).e) {
                                                z = false;
                                            }
                                            if (!this.c.contains(str) && !z) {
                                                viewA2.setOnTouchListener(new go2(kt0Var, view, viewA2));
                                                this.c.add(str);
                                            }
                                        }
                                    } else if (!viewA.getClass().getName().startsWith("com.facebook.react")) {
                                        if (!(viewA instanceof AdapterView)) {
                                            View viewA3 = aVar.a();
                                            if (viewA3 != null) {
                                                String str2 = aVar.b;
                                                View.OnClickListener onClickListenerE = du3.e(viewA3);
                                                if (!(onClickListenerE instanceof s40.a) || !((s40.a) onClickListenerE).e) {
                                                    z = false;
                                                }
                                                if (!this.c.contains(str2) && !z) {
                                                    viewA3.setOnClickListener(new s40.a(kt0Var, view, viewA3));
                                                    this.c.add(str2);
                                                }
                                            }
                                        } else if ((viewA instanceof ListView) && (adapterView = (AdapterView) aVar.a()) != null) {
                                            String str3 = aVar.b;
                                            AdapterView.OnItemClickListener onItemClickListener = adapterView.getOnItemClickListener();
                                            if (!(onItemClickListener instanceof s40.b) || !((s40.b) onItemClickListener).e) {
                                                z = false;
                                            }
                                            if (!this.c.contains(str3) && !z) {
                                                adapterView.setOnItemClickListener(new s40.b(kt0Var, view, adapterView));
                                                this.c.add(str3);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                                x40 x40Var = x40.f;
                                HashSet<uv1> hashSet = c.a;
                            }
                        }
                    }
                }
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            c();
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            c();
        }

        @Override // java.lang.Runnable
        public final void run() {
            int length;
            HashSet<uv1> hashSet = c.a;
            at3.d();
            ux0 ux0VarB = vx0.b(c.c);
            if (ux0VarB == null || !ux0VarB.g) {
                return;
            }
            JSONArray jSONArray = ux0VarB.i;
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                try {
                    length = jSONArray.length();
                } catch (IllegalArgumentException | JSONException unused) {
                }
            } else {
                length = 0;
            }
            for (int i = 0; i < length; i++) {
                arrayList.add(kt0.a(jSONArray.getJSONObject(i)));
            }
            this.b = arrayList;
            View view = this.a.get();
            if (view == null) {
                return;
            }
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnGlobalLayoutListener(this);
                viewTreeObserver.addOnScrollChangedListener(this);
            }
            c();
        }
    }

    public static synchronized x40 a() {
        if (f == null) {
            f = new x40();
        }
        return f;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayList, java.util.List<mf2>] */
    public static Bundle b(kt0 kt0Var, View view, View view2) {
        List<te2> listUnmodifiableList;
        Bundle bundle = new Bundle();
        if (kt0Var != null && (listUnmodifiableList = Collections.unmodifiableList(kt0Var.c)) != null) {
            for (te2 te2Var : listUnmodifiableList) {
                String str = te2Var.b;
                if (str != null && str.length() > 0) {
                    bundle.putString(te2Var.a, te2Var.b);
                } else if (te2Var.c.size() > 0) {
                    Iterator<a> it = (te2Var.d.equals("relative") ? b.a(kt0Var, view2, te2Var.c, 0, -1, view2.getClass().getSimpleName()) : b.a(kt0Var, view, te2Var.c, 0, -1, view.getClass().getSimpleName())).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            a next = it.next();
                            if (next.a() != null) {
                                String strI = du3.i(next.a());
                                if (strI.length() > 0) {
                                    bundle.putString(te2Var.a, strI);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        return bundle;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.HashSet, java.util.Set<x40$b>] */
    public final void c() {
        for (Activity activity : this.b) {
            if (activity != null) {
                this.c.add(new b(activity.getWindow().getDecorView().getRootView(), this.a, this.d, activity.getClass().getSimpleName()));
            }
        }
    }
}
