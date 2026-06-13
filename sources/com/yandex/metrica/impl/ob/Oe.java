package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.p12;
import defpackage.s31;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Oe implements F0 {

    @Nullable
    public final String a;

    @NonNull
    public final JSONObject b;
    public final boolean c;
    public final boolean d;

    @NonNull
    public final E0 e;

    public Oe(@Nullable String str, @NonNull JSONObject jSONObject, boolean z, boolean z2, @NonNull E0 e0) {
        this.a = str;
        this.b = jSONObject;
        this.c = z;
        this.d = z2;
        this.e = e0;
    }

    @Override // com.yandex.metrica.impl.ob.F0
    @NonNull
    public E0 a() {
        return this.e;
    }

    public String toString() {
        StringBuilder sbA = p12.a("PreloadInfoState{trackingId='");
        s31.b(sbA, this.a, '\'', ", additionalParameters=");
        sbA.append(this.b);
        sbA.append(", wasSet=");
        sbA.append(this.c);
        sbA.append(", autoTrackingEnabled=");
        sbA.append(this.d);
        sbA.append(", source=");
        sbA.append(this.e);
        sbA.append('}');
        return sbA.toString();
    }
}
