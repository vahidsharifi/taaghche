package com.yandex.metrica.impl.ob;

import androidx.annotation.Nullable;
import defpackage.p12;
import defpackage.s31;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0813x0 {

    @Nullable
    public final Map<String, String> a;

    @Nullable
    public final String b;

    @Nullable
    public final String c;

    public C0813x0(@Nullable String str, @Nullable Map<String, String> map, @Nullable String str2) {
        this.b = str;
        this.a = map;
        this.c = str2;
    }

    public String toString() {
        StringBuilder sbA = p12.a("DeferredDeeplinkState{mParameters=");
        sbA.append(this.a);
        sbA.append(", mDeeplink='");
        s31.b(sbA, this.b, '\'', ", mUnparsedReferrer='");
        sbA.append(this.c);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }
}
