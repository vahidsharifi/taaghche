package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import defpackage.p12;
import defpackage.s31;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Kh {

    @NonNull
    public final String a;

    @NonNull
    public final List<String> b;

    public Kh(@NonNull String str, @NonNull List<String> list) {
        this.a = str;
        this.b = list;
    }

    public String toString() {
        StringBuilder sbA = p12.a("SdkItem{name='");
        s31.b(sbA, this.a, '\'', ", classes=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }
}
