package com.yandex.metrica.impl.ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.b;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0738u0 implements InterfaceC0789w1 {
    private Location a;
    private Boolean b;
    private Boolean c;
    private Boolean d;
    private Map<String, String> e = new LinkedHashMap();
    private Map<String, String> f = new LinkedHashMap();

    @Nullable
    private String g;
    private boolean h;
    private C0566n2 i;

    private static boolean a(Object obj) {
        return obj == null;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void a(boolean z) {
        this.c = Boolean.valueOf(z);
        b();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void b(boolean z) {
        this.b = Boolean.valueOf(z);
        b();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void c(String str, String str2) {
        this.f.put(str, str2);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void setStatisticsSending(boolean z) {
        this.d = Boolean.valueOf(z);
        b();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void setUserProfileID(@Nullable String str) {
        this.g = str;
    }

    private void b(@Nullable Map<String, String> map, @NonNull b.a aVar) {
        if (U2.b(map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            aVar.a.withErrorEnvironmentValue(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void a(@Nullable Location location) {
        this.a = location;
    }

    public com.yandex.metrica.b a(com.yandex.metrica.b bVar) {
        if (this.h) {
            return bVar;
        }
        b.a aVar = new b.a(bVar.apiKey);
        Map<String, String> map = bVar.b;
        aVar.j = bVar.i;
        aVar.e = map;
        aVar.b = bVar.a;
        aVar.a.withPreloadInfo(bVar.preloadInfo);
        aVar.b(bVar.location);
        if (U2.a((Object) bVar.d)) {
            aVar.c = bVar.d;
        }
        if (U2.a((Object) bVar.appVersion)) {
            aVar.a.withAppVersion(bVar.appVersion);
        }
        if (U2.a(bVar.f)) {
            aVar.g = Integer.valueOf(bVar.f.intValue());
        }
        if (U2.a(bVar.e)) {
            aVar.a(bVar.e.intValue());
        }
        if (U2.a(bVar.g)) {
            aVar.h = Integer.valueOf(bVar.g.intValue());
        }
        if (U2.a(bVar.logs) && bVar.logs.booleanValue()) {
            aVar.a.withLogs();
        }
        if (U2.a(bVar.sessionTimeout)) {
            aVar.a.withSessionTimeout(bVar.sessionTimeout.intValue());
        }
        if (U2.a(bVar.crashReporting)) {
            aVar.a.withCrashReporting(bVar.crashReporting.booleanValue());
        }
        if (U2.a(bVar.nativeCrashReporting)) {
            aVar.a.withNativeCrashReporting(bVar.nativeCrashReporting.booleanValue());
        }
        if (U2.a(bVar.locationTracking)) {
            aVar.f(bVar.locationTracking.booleanValue());
        }
        if (U2.a((Object) bVar.c)) {
            aVar.f = bVar.c;
        }
        if (U2.a(bVar.firstActivationAsUpdate)) {
            aVar.a.handleFirstActivationAsUpdate(bVar.firstActivationAsUpdate.booleanValue());
        }
        if (U2.a(bVar.statisticsSending)) {
            aVar.g(bVar.statisticsSending.booleanValue());
        }
        if (U2.a(bVar.k)) {
            aVar.l = Boolean.valueOf(bVar.k.booleanValue());
        }
        if (U2.a(bVar.maxReportsInDatabaseCount)) {
            aVar.e(bVar.maxReportsInDatabaseCount.intValue());
        }
        if (U2.a(bVar.l)) {
            aVar.m = bVar.l;
        }
        if (U2.a((Object) bVar.userProfileID)) {
            aVar.d(bVar.userProfileID);
        }
        if (U2.a(bVar.revenueAutoTrackingEnabled)) {
            aVar.a.withRevenueAutoTrackingEnabled(bVar.revenueAutoTrackingEnabled.booleanValue());
        }
        if (U2.a(bVar.appOpenTrackingEnabled)) {
            aVar.a.withAppOpenTrackingEnabled(bVar.appOpenTrackingEnabled.booleanValue());
        }
        a(this.e, aVar);
        a(bVar.h, aVar);
        b(this.f, aVar);
        b(bVar.errorEnvironment, aVar);
        Boolean bool = this.b;
        if (a(bVar.locationTracking) && U2.a(bool)) {
            aVar.f(bool.booleanValue());
        }
        Location location = this.a;
        if (a((Object) bVar.location) && U2.a(location)) {
            aVar.b(location);
        }
        Boolean bool2 = this.d;
        if (a(bVar.statisticsSending) && U2.a(bool2)) {
            aVar.g(bool2.booleanValue());
        }
        if (!U2.a((Object) bVar.userProfileID) && U2.a((Object) this.g)) {
            aVar.d(this.g);
        }
        this.h = true;
        this.a = null;
        this.b = null;
        this.d = null;
        this.e.clear();
        this.f.clear();
        this.g = null;
        return aVar.c();
    }

    private void b() {
        C0566n2 c0566n2 = this.i;
        if (c0566n2 != null) {
            c0566n2.a(this.b, this.d, this.c);
        }
    }

    private void a(@Nullable Map<String, String> map, @NonNull b.a aVar) {
        if (U2.b(map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            aVar.i.put(entry.getKey(), entry.getValue());
        }
    }

    public void a(C0566n2 c0566n2) {
        this.i = c0566n2;
    }
}
