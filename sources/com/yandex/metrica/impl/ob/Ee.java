package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.p12;
import defpackage.s31;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Ee implements C0<a, Oe> {

    @NonNull
    public final Oe a;

    @NonNull
    public final List<a> b;

    public static class a {

        @Nullable
        public final String a;

        @NonNull
        public final JSONObject b;

        @NonNull
        public final E0 c;

        public a(@Nullable String str, @NonNull JSONObject jSONObject, @NonNull E0 e0) {
            this.a = str;
            this.b = jSONObject;
            this.c = e0;
        }

        public String toString() {
            StringBuilder sbA = p12.a("Candidate{trackingId='");
            s31.b(sbA, this.a, '\'', ", additionalParams=");
            sbA.append(this.b);
            sbA.append(", source=");
            sbA.append(this.c);
            sbA.append('}');
            return sbA.toString();
        }
    }

    public Ee(@NonNull Oe oe, @NonNull List<a> list) {
        this.a = oe;
        this.b = list;
    }

    @Override // com.yandex.metrica.impl.ob.C0
    @NonNull
    public List<a> a() {
        return this.b;
    }

    @Override // com.yandex.metrica.impl.ob.C0
    @Nullable
    public Oe b() {
        return this.a;
    }

    public String toString() {
        StringBuilder sbA = p12.a("PreloadInfoData{chosenPreloadInfo=");
        sbA.append(this.a);
        sbA.append(", candidates=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }
}
