package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Bm;
import com.yandex.metrica.impl.ob.C0580ng;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0583nj {

    @NonNull
    private final C0698sa a;

    public C0583nj() {
        this(new C0698sa());
    }

    public void a(@NonNull C0862yj c0862yj, @NonNull Bm.a aVar) {
        if (c0862yj.e().f) {
            C0580ng.j jVar = new C0580ng.j();
            JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("identity_light_collecting");
            if (jSONObjectOptJSONObject != null) {
                jVar.b = jSONObjectOptJSONObject.optLong("min_interval_seconds", jVar.b);
            }
            c0862yj.a(this.a.a(jVar));
        }
    }

    @VisibleForTesting
    public C0583nj(@NonNull C0698sa c0698sa) {
        this.a = c0698sa;
    }
}
