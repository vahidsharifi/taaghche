package com.yandex.metrica.impl.ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.id, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0453id extends P2<Location> {
    public static final long d = TimeUnit.MINUTES.toMillis(2);
    public static final List<String> e = Arrays.asList("gps", "network");

    @NonNull
    private a c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.id$a */
    public static class a {
        public final long a;

        public a(long j, long j2, long j3) {
            this.a = j;
        }
    }

    public C0453id(@Nullable C0706si c0706si) {
        this(new a(d, 200L, 50L), c0706si != null ? c0706si.c : O.e.d, (c0706si != null ? c0706si.c : O.e.d) * 2);
    }

    @Override // com.yandex.metrica.impl.ob.Q0
    public boolean a(@NonNull Object obj) {
        Location location = (Location) obj;
        return e.contains(location.getProvider()) && (this.a.b() || this.a.d() || a(location, (Location) this.a.a()));
    }

    @Override // com.yandex.metrica.impl.ob.Q0
    public long b(@NonNull C0706si c0706si) {
        return c0706si.c;
    }

    @Override // com.yandex.metrica.impl.ob.Q0
    public long a(@NonNull C0706si c0706si) {
        return c0706si.c * 2;
    }

    @VisibleForTesting
    public C0453id(@NonNull a aVar, long j, long j2) {
        super(j, j2);
        this.c = aVar;
    }

    private boolean a(@Nullable Location location, @Nullable Location location2) {
        boolean zEquals;
        long j = this.c.a;
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z = time > j;
        boolean z2 = time < (-j);
        boolean z3 = time > 0;
        if (z) {
            return true;
        }
        if (!z2) {
            int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
            boolean z4 = accuracy > 0;
            boolean z5 = accuracy < 0;
            boolean z6 = ((long) accuracy) > 200;
            String provider = location.getProvider();
            String provider2 = location2.getProvider();
            if (provider == null) {
                zEquals = provider2 == null;
            } else {
                zEquals = provider.equals(provider2);
            }
            if (z5) {
                return true;
            }
            if (z3 && !z4) {
                return true;
            }
            if (z3 && !z6 && zEquals) {
                return true;
            }
        }
        return false;
    }
}
