package com.yandex.metrica.impl.ob;

import androidx.annotation.WorkerThread;
import defpackage.at2;
import defpackage.b02;
import defpackage.c40;
import defpackage.p12;
import defpackage.qe2;
import defpackage.w61;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class K8 {
    private JSONObject a;
    private final N8 b;
    private final N8 c;
    private final String d;
    private final L8 e;

    public K8(N8 n8, N8 n82, String str, L8 l8) {
        this.b = n8;
        this.c = n82;
        this.d = str;
        this.e = l8;
    }

    @WorkerThread
    public final synchronized JSONObject a() {
        JSONObject jSONObject;
        if (this.a == null) {
            JSONObject jSONObjectA = this.e.a(a(this.b), a(this.c));
            this.a = jSONObjectA;
            a(jSONObjectA);
        }
        jSONObject = this.a;
        if (jSONObject == null) {
            defpackage.kb.m("fileContents");
            throw null;
        }
        return jSONObject;
    }

    private final JSONObject a(N8 n8) {
        try {
            String strC = n8.c();
            return strC != null ? new JSONObject(strC) : new JSONObject();
        } catch (Throwable th) {
            a(th);
            return new JSONObject();
        }
    }

    @WorkerThread
    public final synchronized void a(JSONObject jSONObject) {
        String string = jSONObject.toString();
        defpackage.kb.e(string, "contents.toString()");
        try {
            this.b.a(string);
        } catch (Throwable th) {
            a(th);
        }
        try {
            this.c.a(string);
        } catch (Throwable th2) {
            a(th2);
        }
    }

    private final void a(Throwable th) {
        ((Qh) Rh.a()).reportEvent("vital_data_provider_exception", b02.m(new qe2(w61.COL_TAG, this.d), new qe2("exception", ((c40) at2.a(th.getClass())).b())));
        W0 w0A = Rh.a();
        StringBuilder sbA = p12.a("Error during reading vital data for tag = ");
        sbA.append(this.d);
        ((Qh) w0A).reportError(sbA.toString(), th);
    }
}
