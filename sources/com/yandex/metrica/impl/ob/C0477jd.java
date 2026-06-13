package com.yandex.metrica.impl.ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0477jd {

    @Nullable
    private Xc a;

    @NonNull
    private AbstractC0315d0 b;

    @Nullable
    private Location c = null;
    private long d;

    @NonNull
    private R2 e;

    @NonNull
    private Dd f;

    @NonNull
    private Bc g;

    public C0477jd(@Nullable Xc xc, @NonNull AbstractC0315d0 abstractC0315d0, @Nullable Location location, long j, @NonNull R2 r2, @NonNull Dd dd, @NonNull Bc bc) {
        this.a = xc;
        this.b = abstractC0315d0;
        this.d = j;
        this.e = r2;
        this.f = dd;
        this.g = bc;
    }

    private boolean b(@Nullable Location location) {
        Xc xc;
        if (location != null && (xc = this.a) != null) {
            if (this.c == null) {
                return true;
            }
            boolean zA = this.e.a(this.d, xc.a, "isSavedLocationOutdated");
            boolean z = location.distanceTo(this.c) > this.a.b;
            boolean z2 = this.c == null || location.getTime() - this.c.getTime() >= 0;
            if ((zA || z) && z2) {
                return true;
            }
        }
        return false;
    }

    public void a(@Nullable Location location) {
        if (b(location)) {
            this.c = location;
            this.d = System.currentTimeMillis();
            this.b.a(location);
            this.f.a();
            this.g.a();
        }
    }

    public void a(@Nullable Xc xc) {
        this.a = xc;
    }
}
