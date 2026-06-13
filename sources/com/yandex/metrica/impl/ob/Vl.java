package com.yandex.metrica.impl.ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Vl {

    @NonNull
    private final InterfaceC0610ol a;

    @NonNull
    private final InterfaceC0560ml b;

    @NonNull
    private final InterfaceC0585nl c;

    @NonNull
    private final InterfaceC0510kl d;

    @NonNull
    private final String e;

    public Vl(@NonNull InterfaceC0610ol interfaceC0610ol, @NonNull InterfaceC0560ml interfaceC0560ml, @NonNull InterfaceC0585nl interfaceC0585nl, @NonNull InterfaceC0510kl interfaceC0510kl, @NonNull String str) {
        this.a = interfaceC0610ol;
        this.b = interfaceC0560ml;
        this.c = interfaceC0585nl;
        this.d = interfaceC0510kl;
        this.e = str;
    }

    @NonNull
    public JSONObject a(@NonNull Activity activity, @NonNull Jl jl, @NonNull Nl nl, @NonNull C0361el c0361el, long j) {
        JSONObject jSONObjectA = this.a.a(activity, j);
        try {
            this.c.a(jSONObjectA, new JSONObject(), this.e);
            this.c.a(jSONObjectA, this.b.a(jl, nl, c0361el, (jSONObjectA.toString().getBytes().length + (this.d.a(new JSONObject()).toString().getBytes().length - 2)) - 2), this.e);
        } catch (Throwable unused) {
        }
        return jSONObjectA;
    }
}
