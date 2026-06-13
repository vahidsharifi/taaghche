package com.yandex.metrica.impl.ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0343e3 extends Location {

    @Nullable
    private final String a;

    private C0343e3(@NonNull Location location, @Nullable String str) {
        super(location);
        this.a = str;
    }

    public static C0343e3 b(@NonNull Location location) {
        return new C0343e3(new Location(location), "");
    }

    @Nullable
    public String a() {
        return this.a;
    }

    public static C0343e3 a(@NonNull Location location) {
        Location location2 = new Location(location);
        String provider = location2.getProvider();
        location2.setProvider("");
        return new C0343e3(location2, provider);
    }
}
