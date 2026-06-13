package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.re, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0677re {
    private Context a;

    public C0677re(Context context) {
        this.a = context;
    }

    public void a() {
        SharedPreferences sharedPreferencesA = C0439i.a(this.a, "_bidoptpreferences");
        if (sharedPreferencesA.getAll().size() > 0) {
            Be be = C0882ze.p;
            String string = sharedPreferencesA.getString(be.b(), null);
            C0882ze c0882ze = new C0882ze(this.a, null);
            if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(c0882ze.b((String) null))) {
                c0882ze.i(string).b();
                sharedPreferencesA.edit().remove(be.b()).apply();
            }
            Map<String, ?> all = sharedPreferencesA.getAll();
            if (all.size() > 0) {
                for (String str : (ArrayList) a(all, C0882ze.q.b())) {
                    String string2 = sharedPreferencesA.getString(new Be(C0882ze.q.b(), str).a(), null);
                    C0882ze c0882ze2 = new C0882ze(this.a, str);
                    if (!TextUtils.isEmpty(string2) && TextUtils.isEmpty(c0882ze2.h(null))) {
                        c0882ze2.j(string2).b();
                    }
                }
            }
            sharedPreferencesA.edit().clear().apply();
        }
    }

    public void b() {
        A8 a8P = Ta.a(this.a).p();
        SharedPreferences sharedPreferencesA = C0439i.a(this.a, "_startupserviceinfopreferences");
        M9 m9 = new M9(a8P, null);
        Be be = C0882ze.p;
        String string = sharedPreferencesA.getString(be.b(), null);
        if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(m9.g().b)) {
            m9.i(string).d();
            sharedPreferencesA.edit().remove(be.b()).apply();
        }
        M9 m92 = new M9(a8P, this.a.getPackageName());
        boolean z = sharedPreferencesA.getBoolean(C0882ze.y.b(), false);
        if (z) {
            m92.a(z).d();
        }
        a(a8P, this.a.getPackageName());
        Iterator it = ((ArrayList) a(sharedPreferencesA.getAll(), C0882ze.q.b())).iterator();
        while (it.hasNext()) {
            a(a8P, (String) it.next());
        }
    }

    private List<String> a(Map<String, ?> map, String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : map.keySet()) {
            if (str2.startsWith(str)) {
                arrayList.add(str2.replace(str, ""));
            }
        }
        return arrayList;
    }

    private void a(A8 a8, String str) {
        M9 m9 = new M9(a8, str);
        C0882ze c0882ze = new C0882ze(this.a, str);
        String strH = c0882ze.h(null);
        if (!TextUtils.isEmpty(strH)) {
            m9.o(strH);
        }
        String strC = c0882ze.c(null);
        if (!TextUtils.isEmpty(strC)) {
            m9.j(strC);
        }
        String strD = c0882ze.d(null);
        if (!TextUtils.isEmpty(strD)) {
            m9.k(strD);
        }
        String strF = c0882ze.f(null);
        if (!TextUtils.isEmpty(strF)) {
            m9.m(strF);
        }
        String strE = c0882ze.e(null);
        if (!TextUtils.isEmpty(strE)) {
            m9.l(strE);
        }
        long jA = c0882ze.a(-1L);
        if (jA != -1) {
            m9.b(jA);
        }
        String strG = c0882ze.g(null);
        if (!TextUtils.isEmpty(strG)) {
            m9.n(strG);
        }
        m9.d();
        c0882ze.f();
    }
}
