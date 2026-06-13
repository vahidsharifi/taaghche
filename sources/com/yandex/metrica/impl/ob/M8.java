package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class M8 {
    private final Map<String, J8> a = new LinkedHashMap();
    private final L0 b;
    private final C0846y8 c;
    private final I8 d;
    private final I8 e;
    private final Context f;

    public M8(Context context) {
        this.f = context;
        L0 l0 = new L0();
        this.b = l0;
        C0846y8 c0846y8 = new C0846y8(context, "appmetrica_vital.dat", l0);
        this.c = c0846y8;
        P0 p0I = P0.i();
        defpackage.kb.e(p0I, "GlobalServiceLocator.getInstance()");
        L9 l9U = p0I.u();
        defpackage.kb.e(l9U, "GlobalServiceLocator.get…ance().servicePreferences");
        this.d = new I8(l9U, c0846y8);
        Ta taA = Ta.a(context);
        defpackage.kb.e(taA, "DatabaseStorageFactory.getInstance(context)");
        this.e = new I8(new L9(taA.j()), c0846y8);
    }

    public final I8 a() {
        return this.d;
    }

    public final I8 b() {
        return this.e;
    }

    public final synchronized J8 a(C0293c4 c0293c4) {
        J8 j8;
        String strValueOf = String.valueOf(c0293c4.a());
        Map<String, J8> map = this.a;
        j8 = map.get(strValueOf);
        if (j8 == null) {
            j8 = new J8(new J9(Ta.a(this.f).b(c0293c4)), new C0846y8(this.f, "appmetrica_vital_" + c0293c4.a() + ".dat", this.b), strValueOf);
            map.put(strValueOf, j8);
        }
        return j8;
    }
}
