package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.T1;

/* JADX INFO: loaded from: classes2.dex */
public class L9 extends K9 implements Sh, N8 {
    public static final Be c = new Be("LOCATION_TRACKING_ENABLED", null);
    public static final Be d = new Be("PREF_KEY_OFFSET", null);
    public static final Be e = new Be("UNCHECKED_TIME", null);
    public static final Be f = new Be("STATISTICS_RESTRICTED_IN_MAIN", null);
    public static final Be g;
    public static final Be h;
    public static final Be i;
    public static final Be j;
    public static final Be k;
    public static final Be l;
    public static final Be m;
    private static final Be n;
    public static final Be o;
    public static final Be p;
    public static final Be q;
    public static final Be r;
    public static final Be s;
    public static final Be t;
    public static final Be u;
    public static final Be v;
    public static final Be w;

    static {
        new Be("SDKFCE", null);
        new Be("FST", null);
        new Be("LSST", null);
        new Be("FSDKFCO", null);
        new Be("SRSDKFC", null);
        new Be("LSDKFCAT", null);
        g = new Be("LAST_IDENTITY_LIGHT_SEND_TIME", null);
        h = new Be("NEXT_REPORT_SEND_ATTEMPT_NUMBER", null);
        i = new Be("NEXT_LOCATION_SEND_ATTEMPT_NUMBER", null);
        j = new Be("NEXT_STARTUP_SEND_ATTEMPT_NUMBER", null);
        k = new Be("LAST_REPORT_SEND_ATTEMPT_TIME", null);
        l = new Be("LAST_LOCATION_SEND_ATTEMPT_TIME", null);
        m = new Be("LAST_STARTUP_SEND_ATTEMPT_TIME", null);
        n = new Be("LAST_MIGRATION_VERSION", null);
        o = new Be("LAST_WIFI_SCANNING_ATTEMPT_TIME", null);
        p = new Be("LAST_LBS_SCANNING_ATTEMPT_TIME", null);
        q = new Be("LAST_GPS_SCANNING_ATTEMPT_TIME", null);
        r = new Be("LAST_FUSED_SCANNING_ATTEMPT_TIME", null);
        s = new Be("SATELLITE_PRELOAD_INFO_CHECKED", null);
        t = new Be("SATELLITE_CLIDS_CHECKED", null);
        u = new Be("CERTIFICATE_REQUEST_ETAG", null);
        v = new Be("CERTIFICATE_REQUEST_NEXT_ATTEMPT_TIME", null);
        w = new Be("VITAL_DATA", null);
    }

    public L9(A8 a8) {
        super(a8);
    }

    @Deprecated
    public int a(int i2) {
        return a(n.a(), i2);
    }

    public long b(int i2) {
        return a(d.a(), i2);
    }

    public L9 c(boolean z) {
        return (L9) b(e.a(), z);
    }

    public void d(boolean z) {
        b(c.a(), z).d();
    }

    public long e(long j2) {
        return a(p.a(), j2);
    }

    @Nullable
    public Boolean f() {
        Be be = f;
        if (c(be.a())) {
            return Boolean.valueOf(a(be.a(), true));
        }
        return null;
    }

    public boolean g() {
        return a(c.a(), false);
    }

    public L9 h(long j2) {
        return (L9) b(q.a(), j2);
    }

    public L9 i(long j2) {
        return (L9) b(g.a(), j2);
    }

    public L9 j(long j2) {
        return (L9) b(p.a(), j2);
    }

    public L9 k(long j2) {
        return (L9) b(o.a(), j2);
    }

    public L9 l(long j2) {
        return (L9) b(d.a(), j2);
    }

    public boolean a(boolean z) {
        return a(e.a(), z);
    }

    public L9 b(boolean z) {
        return (L9) b(f.a(), z);
    }

    public long c(long j2) {
        return a(q.a(), j2);
    }

    public long d(long j2) {
        return a(g.a(), j2);
    }

    public L9 g(long j2) {
        return (L9) b(r.a(), j2);
    }

    public L9 h() {
        return (L9) b(t.a(), true);
    }

    public L9 i() {
        return (L9) b(s.a(), true);
    }

    @NonNull
    @Deprecated
    public L9 j() {
        return (L9) f(n.a());
    }

    public boolean k() {
        return a(s.a(), false);
    }

    public boolean l() {
        return a(t.a(), false);
    }

    public int a(@NonNull T1.a aVar, int i2) {
        Be beB = b(aVar);
        return beB == null ? i2 : a(beB.a(), i2);
    }

    public L9 b(@NonNull T1.a aVar, int i2) {
        Be beB = b(aVar);
        return beB != null ? (L9) b(beB.a(), i2) : this;
    }

    @Override // com.yandex.metrica.impl.ob.N8
    @Nullable
    public String c() {
        return a(w.a(), (String) null);
    }

    public long f(long j2) {
        return a(o.a(), j2);
    }

    public long a(@NonNull T1.a aVar, long j2) {
        Be beA = a(aVar);
        return beA == null ? j2 : a(beA.a(), j2);
    }

    public L9 b(@NonNull T1.a aVar, long j2) {
        Be beA = a(aVar);
        return beA != null ? (L9) b(beA.a(), j2) : this;
    }

    @NonNull
    public L9 a(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        return (L9) b(new Be("LAST_SOCKET_REPORT_TIMES_" + str + "_" + str2, null).a(), str3);
    }

    public long b(long j2) {
        return a(r.a(), j2);
    }

    @Override // com.yandex.metrica.impl.ob.Sh
    @Nullable
    public String b() {
        return a(u.a(), (String) null);
    }

    @Override // com.yandex.metrica.impl.ob.Sh
    @NonNull
    public Sh b(@NonNull String str) {
        return (Sh) b(u.a(), str);
    }

    private Be b(@NonNull T1.a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            return h;
        }
        if (iOrdinal == 1) {
            return i;
        }
        if (iOrdinal != 2) {
            return null;
        }
        return j;
    }

    @Override // com.yandex.metrica.impl.ob.Sh
    public long a() {
        return a(v.a(), 0L);
    }

    @Override // com.yandex.metrica.impl.ob.Sh
    @NonNull
    public Sh a(long j2) {
        return (Sh) b(v.a(), j2);
    }

    @Override // com.yandex.metrica.impl.ob.N8
    public void a(@NonNull String str) {
        b(w.a(), str);
    }

    private Be a(@NonNull T1.a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            return k;
        }
        if (iOrdinal == 1) {
            return l;
        }
        if (iOrdinal != 2) {
            return null;
        }
        return m;
    }
}
