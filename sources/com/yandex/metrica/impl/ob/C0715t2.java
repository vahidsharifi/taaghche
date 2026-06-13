package com.yandex.metrica.impl.ob;

import androidx.annotation.Nullable;
import defpackage.p12;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.t2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class C0715t2 {

    @Nullable
    public final Map<String, String> a;
    public final boolean b;

    public C0715t2(@Nullable Map<String, String> map, boolean z) {
        this.a = map;
        this.b = z;
    }

    public String toString() {
        StringBuilder sbA = p12.a("SatelliteClidsInfo{clids=");
        sbA.append(this.a);
        sbA.append(", checked=");
        return defpackage.p0.b(sbA, this.b, '}');
    }
}
