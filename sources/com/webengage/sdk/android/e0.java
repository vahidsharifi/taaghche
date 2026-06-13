package com.webengage.sdk.android;

import android.content.Context;
import com.webengage.sdk.android.c0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class e0 {
    private static volatile e0 a;
    public Map<g0, LinkedHashSet<c0>> b;
    private Context c;
    private List<h0> d = null;

    private e0(Context context) {
        this.b = null;
        this.c = null;
        this.c = context.getApplicationContext();
        this.b = new HashMap();
        a();
    }

    public static e0 a(Context context) {
        if (a == null) {
            synchronized (e0.class) {
                if (a == null) {
                    a = new e0(context);
                }
            }
        }
        return a;
    }

    private LinkedHashSet<c0> a(c0.a[] aVarArr) {
        LinkedHashSet<c0> linkedHashSet = new LinkedHashSet<>();
        if (aVarArr != null) {
            for (c0.a aVar : aVarArr) {
                if (aVar != null) {
                    linkedHashSet.add(aVar.a(this.c));
                }
            }
        }
        return linkedHashSet;
    }

    private void a() {
        for (g0 g0Var : g0.values()) {
            this.b.put(g0Var, a(g0Var.a()));
        }
    }

    public LinkedHashSet<c0> a(g0 g0Var) {
        return this.b.get(g0Var);
    }

    public void a(g0 g0Var, Object obj) {
        List<h0> listB = a(this.c).b();
        if (b(g0Var, obj, listB)) {
            LinkedHashSet<c0> linkedHashSetA = a(this.c).a(g0Var);
            if (linkedHashSetA != null) {
                Iterator<c0> it = linkedHashSetA.iterator();
                while (it.hasNext()) {
                    it.next().a(g0Var, obj);
                }
            }
            a(g0Var, obj, listB);
        }
    }

    public void a(g0 g0Var, Object obj, List<h0> list) {
        if (list != null) {
            Iterator<h0> it = list.iterator();
            while (it.hasNext()) {
                it.next().a(g0Var, obj);
            }
        }
    }

    public void a(h0 h0Var) {
        if (this.d == null) {
            this.d = new ArrayList();
        }
        this.d.add(h0Var);
    }

    public List<h0> b() {
        return this.d;
    }

    public boolean b(g0 g0Var, Object obj, List<h0> list) {
        boolean z;
        if (list == null) {
            return true;
        }
        Iterator<h0> it = list.iterator();
        while (true) {
            while (it.hasNext()) {
                z = z && it.next().b(g0Var, obj);
            }
            return z;
        }
    }
}
