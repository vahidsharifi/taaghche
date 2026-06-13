package com.yandex.metrica.impl.ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import defpackage.p12;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ri, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0681ri {

    @NonNull
    public final List<Pair<String, a>> a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ri$a */
    public static class a {

        @NonNull
        public final String a;

        public a(@NonNull String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    public C0681ri(@NonNull List<Pair<String, a>> list) {
        this.a = list;
    }

    public String toString() {
        StringBuilder sbA = p12.a("AttributionConfig{deeplinkConditions=");
        sbA.append(this.a);
        sbA.append('}');
        return sbA.toString();
    }
}
