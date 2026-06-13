package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.LocationManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0881zd {

    @Nullable
    private final LocationManager a;

    @NonNull
    private final C0266b3 b;

    @NonNull
    private final Bk c = P0.i().w();

    public C0881zd(@NonNull Context context) {
        this.a = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        this.b = C0266b3.a(context);
    }

    @Nullable
    public LocationManager a() {
        return this.a;
    }

    @NonNull
    public Bk b() {
        return this.c;
    }

    @NonNull
    public C0266b3 c() {
        return this.b;
    }
}
