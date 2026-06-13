package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Xl {

    @NonNull
    private final Rm a;

    @NonNull
    private final W0 b;

    @NonNull
    private final Dl c;
    private final boolean d;
    private boolean e;
    private long f;

    public Xl(boolean z) {
        this(z, new Qm(), Rh.a(), new Dl());
    }

    public void a() {
        long jA = this.a.a();
        W0 w0 = this.b;
        Dl dl = this.c;
        long j = jA - this.f;
        boolean z = this.d;
        boolean z2 = this.e;
        dl.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time_millis", j).put("force", z).put("rescanned", z2);
        } catch (Throwable unused) {
        }
        w0.reportEvent("ui_parsing_bridge_time", jSONObject.toString());
    }

    public void b() {
        this.f = this.a.a();
    }

    @VisibleForTesting
    public Xl(boolean z, @NonNull Rm rm, @NonNull W0 w0, @NonNull Dl dl) {
        this.e = false;
        this.d = z;
        this.a = rm;
        this.b = w0;
        this.c = dl;
    }

    public void a(boolean z) {
        this.e = z;
    }
}
