package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0580ng;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Cj {

    @NonNull
    private final Na a;

    @NonNull
    private final Dj b;

    public Cj() {
        this(new Na(), new Dj());
    }

    @NonNull
    public void a(@NonNull C0862yj c0862yj, @NonNull JSONObject jSONObject) {
        Na na = this.a;
        C0580ng.v vVar = new C0580ng.v();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ui_parsing");
        if (jSONObjectOptJSONObject != null) {
            vVar.b = jSONObjectOptJSONObject.optInt("too_long_text_bound", vVar.b);
            vVar.c = jSONObjectOptJSONObject.optInt("truncated_text_bound", vVar.c);
            vVar.d = jSONObjectOptJSONObject.optInt("max_visited_children_in_level", vVar.d);
            vVar.e = Bm.a(Bm.a(jSONObjectOptJSONObject, "after_create_timeout", (Long) null), TimeUnit.SECONDS, vVar.e);
            vVar.f = jSONObjectOptJSONObject.optBoolean("relative_text_size_calculation", vVar.f);
            vVar.g = jSONObjectOptJSONObject.optBoolean("error_reporting", vVar.g);
            vVar.h = jSONObjectOptJSONObject.optBoolean("parsing_allowed_by_default", vVar.h);
            vVar.i = this.b.a(jSONObjectOptJSONObject.optJSONArray("filters"));
        }
        c0862yj.a(na.a(vVar));
    }

    @VisibleForTesting
    public Cj(@NonNull Na na, @NonNull Dj dj) {
        this.a = na;
        this.b = dj;
    }
}
