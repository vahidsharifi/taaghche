package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0580ng;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Bj {

    @NonNull
    private Ma a;

    @NonNull
    private final Dj b;

    public Bj() {
        this(new Ma(), new Dj());
    }

    @NonNull
    public Nl a(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull C0580ng.u uVar) {
        Ma ma = this.a;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject != null) {
            uVar.b = jSONObjectOptJSONObject.optBoolean("text_size_collecting", uVar.b);
            uVar.c = jSONObjectOptJSONObject.optBoolean("relative_text_size_collecting", uVar.c);
            uVar.d = jSONObjectOptJSONObject.optBoolean("text_visibility_collecting", uVar.d);
            uVar.e = jSONObjectOptJSONObject.optBoolean("text_style_collecting", uVar.e);
            uVar.j = jSONObjectOptJSONObject.optBoolean("info_collecting", uVar.j);
            uVar.k = jSONObjectOptJSONObject.optBoolean("non_content_view_collecting", uVar.k);
            uVar.l = jSONObjectOptJSONObject.optBoolean("text_length_collecting", uVar.l);
            uVar.m = jSONObjectOptJSONObject.optBoolean("view_hierarchical", uVar.m);
            uVar.o = jSONObjectOptJSONObject.optBoolean("ignore_filtered", uVar.o);
            uVar.p = jSONObjectOptJSONObject.optBoolean("web_view_urls_collecting", uVar.p);
            uVar.f = jSONObjectOptJSONObject.optInt("too_long_text_bound", uVar.f);
            uVar.g = jSONObjectOptJSONObject.optInt("truncated_text_bound", uVar.g);
            uVar.h = jSONObjectOptJSONObject.optInt("max_entities_count", uVar.h);
            uVar.i = jSONObjectOptJSONObject.optInt("max_full_content_length", uVar.i);
            uVar.q = jSONObjectOptJSONObject.optInt("web_view_url_limit", uVar.q);
            uVar.n = this.b.a(jSONObjectOptJSONObject.optJSONArray("filters"));
        }
        return ma.a(uVar);
    }

    @VisibleForTesting
    public Bj(@NonNull Ma ma, @NonNull Dj dj) {
        this.a = ma;
        this.b = dj;
    }
}
