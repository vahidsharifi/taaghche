package com.yandex.metrica.impl.ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.M;
import com.yandex.metrica.impl.ob.Zc;
import defpackage.p12;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0701sd {

    @NonNull
    public final Zc.a a;

    @Nullable
    private Long b;
    private long c;
    private long d;

    @NonNull
    private Location e;

    @NonNull
    private M.b.a f;

    public C0701sd(@NonNull Zc.a aVar, long j, long j2, @NonNull Location location, @NonNull M.b.a aVar2, @Nullable Long l) {
        this.a = aVar;
        this.b = l;
        this.c = j;
        this.d = j2;
        this.e = location;
        this.f = aVar2;
    }

    @NonNull
    public M.b.a a() {
        return this.f;
    }

    @Nullable
    public Long b() {
        return this.b;
    }

    @NonNull
    public Location c() {
        return this.e;
    }

    public long d() {
        return this.d;
    }

    public long e() {
        return this.c;
    }

    public String toString() {
        StringBuilder sbA = p12.a("LocationWrapper{collectionMode=");
        sbA.append(this.a);
        sbA.append(", mIncrementalId=");
        sbA.append(this.b);
        sbA.append(", mReceiveTimestamp=");
        sbA.append(this.c);
        sbA.append(", mReceiveElapsedRealtime=");
        sbA.append(this.d);
        sbA.append(", mLocation=");
        sbA.append(this.e);
        sbA.append(", mChargeType=");
        sbA.append(this.f);
        sbA.append('}');
        return sbA.toString();
    }
}
