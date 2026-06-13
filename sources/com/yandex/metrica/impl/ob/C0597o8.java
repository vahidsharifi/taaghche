package com.yandex.metrica.impl.ob;

import androidx.annotation.Nullable;
import defpackage.p12;
import defpackage.s31;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0597o8 {

    @Nullable
    public final String a;

    @Nullable
    public final String b;

    public C0597o8(@Nullable String str, @Nullable String str2) {
        this.a = str;
        this.b = str2;
    }

    public String toString() {
        StringBuilder sbA = p12.a("RuntimeConfig{errorEnvironment='");
        s31.b(sbA, this.a, '\'', ", handlerVersion='");
        sbA.append(this.b);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }
}
