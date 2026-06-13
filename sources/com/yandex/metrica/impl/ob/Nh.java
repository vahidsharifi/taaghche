package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0605og;
import defpackage.xy3;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Nh {

    @NonNull
    private final Oh a;

    @NonNull
    private final xy3 b;

    public Nh() {
        this(new Oh(), Rh.a());
    }

    public void a(@NonNull C0605og.e.b bVar) {
        this.b.b("provided_request_result", this.a.a(bVar));
    }

    public void b(@NonNull C0605og.e.a aVar) {
        String string;
        xy3 xy3Var = this.b;
        this.a.getClass();
        try {
            string = new JSONObject().put("id", aVar.a).toString();
        } catch (Throwable th) {
            string = th.toString();
        }
        xy3Var.b("provided_request_send", string);
    }

    @VisibleForTesting
    public Nh(@NonNull Oh oh, @NonNull xy3 xy3Var) {
        this.a = oh;
        this.b = xy3Var;
    }

    public void a(@NonNull C0605og.e.a aVar) {
        String string;
        xy3 xy3Var = this.b;
        this.a.getClass();
        try {
            string = new JSONObject().put("id", aVar.a).toString();
        } catch (Throwable th) {
            string = th.toString();
        }
        xy3Var.b("provided_request_schedule", string);
    }
}
