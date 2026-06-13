package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.p12;
import defpackage.s31;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0327dc {

    @NonNull
    public final a a;

    @Nullable
    public final String b;

    @Nullable
    public final Boolean c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dc$a */
    public enum a {
        GOOGLE,
        HMS,
        YANDEX
    }

    public C0327dc(@NonNull a aVar, @Nullable String str, @Nullable Boolean bool) {
        this.a = aVar;
        this.b = str;
        this.c = bool;
    }

    public String toString() {
        StringBuilder sbA = p12.a("AdTrackingInfo{provider=");
        sbA.append(this.a);
        sbA.append(", advId='");
        s31.b(sbA, this.b, '\'', ", limitedAdTracking=");
        sbA.append(this.c);
        sbA.append('}');
        return sbA.toString();
    }
}
