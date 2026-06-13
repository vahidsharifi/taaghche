package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Xf;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class Kd {
    @NonNull
    public Xf.a a(@NonNull Wc wc) {
        Xf.a aVar = new Xf.a();
        aVar.b = wc.f() == null ? aVar.b : wc.f().longValue();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        aVar.c = timeUnit.toSeconds(wc.d());
        aVar.f = timeUnit.toSeconds(wc.c());
        aVar.g = wc.b() == null ? 0 : C0317d2.a(wc.b());
        aVar.h = wc.e() == null ? 3 : C0317d2.a(wc.e());
        JSONArray jSONArrayA = wc.a();
        if (jSONArrayA != null) {
            aVar.d = C0317d2.b(jSONArrayA);
        }
        JSONArray jSONArrayG = wc.g();
        if (jSONArrayG != null) {
            aVar.e = C0317d2.a(jSONArrayG);
        }
        return aVar;
    }
}
