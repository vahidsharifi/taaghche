package com.yandex.metrica.impl.ob;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Hl;
import com.yandex.metrica.impl.ob.Zl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0809wl {

    @NonNull
    private static final List<Class> l;

    @NonNull
    private static final List<Class> m;

    @NonNull
    private final TreeSet<Float> a = new TreeSet<>();

    @NonNull
    private final List<Hl> b = new ArrayList();

    @NonNull
    private final C0361el c;

    @NonNull
    private final List<Il> d;

    @NonNull
    private final List<Uk> e;

    @NonNull
    private final C0586nm f;

    @NonNull
    private final Wk g;

    @NonNull
    private final C0362em h;

    @NonNull
    private final C0412gm i;

    @NonNull
    private final C0259am j;

    @NonNull
    private final C0636pm k;

    static {
        ArrayList arrayList = new ArrayList();
        l = arrayList;
        ArrayList arrayList2 = new ArrayList();
        m = arrayList2;
        arrayList.add(ListView.class);
        arrayList.add(GridView.class);
        a(arrayList, "androidx.recyclerview.widget.RecyclerView");
        a(arrayList, "androidx.viewpager.widget.ViewPager");
        a(arrayList, "androidx.viewpager2.widget.ViewPager2");
        a(arrayList2, "androidx.coordinatorlayout.widget.CoordinatorLayout");
        a(arrayList2, "androidx.drawerlayout.widget.DrawerLayout");
        a(arrayList2, "androidx.slidingpanelayout.widget.SlidingPaneLayout");
        a(arrayList2, "androidx.swiperefreshlayout.widget.SwipeRefreshLayout");
        a(arrayList2, "androidx.core.widget.NestedScrollView");
        a(arrayList2, "androidx.constraintlayout.widget.ConstraintLayout");
        a(arrayList2, "androidx.appcompat.widget.ContentFrameLayout");
        arrayList2.add(AbsoluteLayout.class);
        arrayList2.add(FrameLayout.class);
        arrayList2.add(LinearLayout.class);
        arrayList2.add(RelativeLayout.class);
        arrayList2.add(TableLayout.class);
        arrayList2.add(ScrollView.class);
        arrayList2.add(GridLayout.class);
    }

    @VisibleForTesting
    public C0809wl(@NonNull C0362em c0362em, @NonNull C0586nm c0586nm, @NonNull Wk wk, @NonNull C0361el c0361el, @NonNull List<Il> list, @NonNull List<Uk> list2, @NonNull C0412gm c0412gm, @NonNull C0259am c0259am, @NonNull C0636pm c0636pm) {
        this.h = c0362em;
        this.f = c0586nm;
        this.g = wk;
        this.c = c0361el;
        this.d = list;
        this.e = list2;
        this.i = c0412gm;
        this.j = c0259am;
        this.k = c0636pm;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00bb, code lost:
    
        r1 = r1.a();
     */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.yandex.metrica.impl.ob.C0759ul a(@androidx.annotation.Nullable com.yandex.metrica.impl.ob.Zl r22, @androidx.annotation.NonNull android.view.View r23, int r24) {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0809wl.a(com.yandex.metrica.impl.ob.Zl, android.view.View, int):com.yandex.metrica.impl.ob.ul");
    }

    @Nullable
    public C0759ul b(@Nullable Zl zl, @NonNull View view, int i) {
        try {
            if (this.j.a(view)) {
                return null;
            }
            return a(zl, view, i);
        } catch (Throwable th) {
            this.i.a("ui_parsing_view", th);
            return null;
        }
    }

    @NonNull
    public final List<Hl> b() {
        return this.b;
    }

    @NonNull
    private Zl a(@NonNull TextView textView, @NonNull String str, @NonNull String str2, int i, boolean z, @NonNull Zl.a aVar) {
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        Hl.b bVar;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        DisplayMetrics displayMetrics;
        CharSequence text = textView.getText();
        String string = text == null ? "" : text.toString();
        boolean z2 = textView.getVisibility() == 0;
        try {
            displayMetrics = textView.getContext().getResources().getDisplayMetrics();
            fValueOf = Float.valueOf(textView.getTextSize());
            try {
                fValueOf2 = Float.valueOf(fValueOf.floatValue() / displayMetrics.density);
            } catch (Throwable unused) {
                fValueOf2 = null;
            }
        } catch (Throwable unused2) {
            fValueOf = null;
            fValueOf2 = null;
        }
        try {
            fValueOf3 = Float.valueOf(fValueOf.floatValue() / displayMetrics.scaledDensity);
        } catch (Throwable unused3) {
            fValueOf3 = null;
        }
        Float f = fValueOf;
        Float f2 = fValueOf2;
        if (f != null && this.h.e) {
            this.a.add(f);
        }
        int iA = this.f.a(textView);
        TextUtils.TruncateAt ellipsize = textView.getEllipsize();
        if (ellipsize == null) {
            bVar = Hl.b.NONE;
        } else {
            int i2 = Hl.a.a[ellipsize.ordinal()];
            if (i2 == 1) {
                bVar = Hl.b.START;
            } else if (i2 == 2) {
                bVar = Hl.b.END;
            } else if (i2 == 3) {
                bVar = Hl.b.MIDDLE;
            } else if (i2 != 4) {
                bVar = Hl.b.UNKNOWN;
            } else {
                bVar = Hl.b.MARQUEE;
            }
        }
        Hl.b bVar2 = bVar;
        Typeface typeface = textView.getTypeface();
        if (typeface == null && !U2.a(20)) {
            typeface = Typeface.create(Typeface.DEFAULT, 0);
        }
        if (typeface != null) {
            boolValueOf = Boolean.valueOf(typeface.isBold());
            boolValueOf2 = Boolean.valueOf(typeface.isItalic());
        } else {
            boolValueOf = null;
            boolValueOf2 = null;
        }
        Hl hl = new Hl(str, str2, null, i, z, aVar, string, f, f2, fValueOf3, Integer.toHexString(textView.getCurrentTextColor()), boolValueOf, boolValueOf2, z2, iA, bVar2);
        Iterator<Uk> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().a(hl);
        }
        this.b.add(hl);
        return hl;
    }

    @NonNull
    public TreeSet<Float> a() {
        return this.a;
    }

    @NonNull
    public List<View> a(@NonNull View view, int i) {
        ArrayList arrayList = new ArrayList();
        try {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int iMin = Math.min(this.g.a(i), viewGroup.getChildCount());
                for (int i2 = 0; i2 < iMin; i2++) {
                    arrayList.add(viewGroup.getChildAt(i2));
                }
            }
        } catch (Throwable th) {
            this.i.a("ui_parsing_children", th);
        }
        return arrayList;
    }

    private boolean a(@NonNull List<Class> list, @NonNull View view) {
        Iterator<Class> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().isInstance(view)) {
                return true;
            }
        }
        return false;
    }

    private static void a(@NonNull List<Class> list, @NonNull String str) {
        Class clsB = B2.b(str);
        if (clsB != null) {
            list.add(clsB);
        }
    }
}
