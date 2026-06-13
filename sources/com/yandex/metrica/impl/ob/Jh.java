package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Jh {

    @NonNull
    private final T9 a;

    @NonNull
    private final Ih b;

    @NonNull
    private final W0 c;

    public Jh(@NonNull T9 t9) {
        this(t9, new Ih(), Rh.a());
    }

    public void a() {
        W0 w0 = this.c;
        Ih ih = this.b;
        List<Kh> list = ((Hh) this.a.b()).a;
        ih.getClass();
        ArrayList<Kh> arrayList = new ArrayList();
        for (Kh kh : list) {
            ArrayList arrayList2 = new ArrayList(kh.b.size());
            for (String str : kh.b) {
                if (B2.a(str)) {
                    arrayList2.add(str);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new Kh(kh.a, arrayList2));
            }
        }
        JSONObject jSONObject = new JSONObject();
        for (Kh kh2 : arrayList) {
            try {
                jSONObject.put(kh2.a, new JSONObject().put("classes", new JSONArray((Collection) kh2.b)));
            } catch (Throwable unused) {
            }
        }
        w0.reportEvent("sdk_list", jSONObject.toString());
    }

    public Jh(@NonNull T9 t9, @NonNull Ih ih, @NonNull W0 w0) {
        this.a = t9;
        this.b = ih;
        this.c = w0;
    }
}
