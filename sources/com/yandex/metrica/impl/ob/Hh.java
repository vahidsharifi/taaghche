package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import defpackage.p12;
import defpackage.s31;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Hh {

    @NonNull
    public final List<Kh> a;

    @NonNull
    public final String b;
    public final long c;
    public final boolean d;
    public final boolean e;

    public Hh(@NonNull List<Kh> list, @NonNull String str, long j, boolean z, boolean z2) {
        this.a = Collections.unmodifiableList(list);
        this.b = str;
        this.c = j;
        this.d = z;
        this.e = z2;
    }

    public String toString() {
        StringBuilder sbA = p12.a("SdkFingerprintingState{sdkItemList=");
        sbA.append(this.a);
        sbA.append(", etag='");
        s31.b(sbA, this.b, '\'', ", lastAttemptTime=");
        sbA.append(this.c);
        sbA.append(", hasFirstCollectionOccurred=");
        sbA.append(this.d);
        sbA.append(", shouldRetry=");
        return defpackage.p0.b(sbA, this.e, '}');
    }
}
