package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Bm;
import com.yandex.metrica.impl.ob.C0580ng;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0782vj {

    @NonNull
    private final Ea a;

    public C0782vj() {
        this(new Ea());
    }

    public void a(@NonNull C0862yj c0862yj, @NonNull Bm.a aVar) {
        C0580ng.o oVar = new C0580ng.o();
        JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("sdk_list");
        if (jSONObjectOptJSONObject != null) {
            Long lA = Bm.a(jSONObjectOptJSONObject, "min_collecting_interval_seconds", (Long) null);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            oVar.b = Bm.a(lA, timeUnit, oVar.b);
            oVar.c = Bm.a(Bm.a(jSONObjectOptJSONObject, "min_first_collecting_delay_seconds", (Long) null), timeUnit, oVar.c);
            oVar.d = Bm.a(Bm.a(jSONObjectOptJSONObject, "min_collecting_delay_after_launch_seconds", (Long) null), timeUnit, oVar.d);
            oVar.e = Bm.a(Bm.a(jSONObjectOptJSONObject, "min_request_retry_interval_seconds", (Long) null), timeUnit, oVar.e);
        }
        c0862yj.a(this.a.a(oVar));
    }

    @VisibleForTesting
    public C0782vj(@NonNull Ea ea) {
        this.a = ea;
    }
}
