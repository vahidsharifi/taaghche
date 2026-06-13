package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0281bi {

    @NonNull
    private final C0427hc a;

    @NonNull
    private final Context b;

    @Nullable
    private String c;

    @Nullable
    private String d;
    private boolean e;

    @NonNull
    private Ti f;

    public C0281bi(@NonNull Context context, @NonNull Ti ti) {
        this(context, ti, P0.i().t());
    }

    @NonNull
    public String a() {
        C0327dc c0327dc;
        C0327dc c0327dc2;
        JSONObject jSONObject = new JSONObject();
        if (!this.e) {
            C0476jc c0476jcA = this.a.a(this.b);
            C0352ec c0352ecA = c0476jcA.a();
            String str = null;
            this.c = (!c0352ecA.a() || (c0327dc2 = c0352ecA.a) == null) ? null : c0327dc2.b;
            C0352ec c0352ecB = c0476jcA.b();
            if (c0352ecB.a() && (c0327dc = c0352ecB.a) != null) {
                str = c0327dc.b;
            }
            this.d = str;
            this.e = true;
        }
        try {
            a(jSONObject, "uuid", this.f.V());
            a(jSONObject, "device_id", this.f.i());
            a(jSONObject, "google_aid", this.c);
            a(jSONObject, "huawei_aid", this.d);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    @VisibleForTesting
    public C0281bi(@NonNull Context context, @NonNull Ti ti, @NonNull C0427hc c0427hc) {
        this.e = false;
        this.b = context;
        this.f = ti;
        this.a = c0427hc;
    }

    public void a(@NonNull Ti ti) {
        this.f = ti;
    }

    private void a(@NonNull JSONObject jSONObject, @NonNull String str, @Nullable String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }
}
