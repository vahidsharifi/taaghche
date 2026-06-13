package com.yandex.metrica.impl.ob;

import android.location.LocationManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0577nd {

    @NonNull
    public final Cc a;

    @Nullable
    public final LocationManager b;

    @Nullable
    public final Xc c;

    @VisibleForTesting
    public C0577nd(@NonNull Cc cc, @NonNull Ti ti, @Nullable Xc xc, @Nullable LocationManager locationManager, @NonNull Dd dd, @NonNull Bc bc) {
        this.a = cc;
        this.c = xc;
        this.b = locationManager;
    }

    public static C0577nd a(@NonNull C0851yd c0851yd, @NonNull Dd dd, @NonNull Bc bc, @Nullable LocationManager locationManager) {
        return new C0577nd(c0851yd.a, c0851yd.b, c0851yd.c, locationManager, dd, bc);
    }
}
