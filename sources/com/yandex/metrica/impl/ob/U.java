package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;
import defpackage.p12;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class U {

    @NonNull
    private final C0391g1 a;

    @NonNull
    private final C0391g1 b;

    @NonNull
    private final C0391g1 c;

    @NonNull
    private final C0391g1 d;

    @NonNull
    private final C0391g1 e;

    @NonNull
    private final C0391g1 f;

    @NonNull
    private final C0391g1 g;

    @NonNull
    private final C0391g1 h;

    @NonNull
    private final C0391g1 i;

    @NonNull
    private final C0391g1 j;

    @NonNull
    private final C0391g1 k;
    private final long l;

    @Nullable
    private final Ll m;

    @NonNull
    private final C0248ab n;
    private final long o;

    @NonNull
    private final Ai p;

    public U(@NonNull Ti ti, @NonNull C0476jc c0476jc, @Nullable Map<String, String> map) {
        this(a(ti.V()), a(ti.i()), a(ti.k()), a(ti.G()), a(ti.q()), a(Bm.a(Bm.a(ti.o()))), a(Bm.a(map)), new C0391g1(c0476jc.a().a == null ? null : c0476jc.a().a.b, c0476jc.a().b, c0476jc.a().c), new C0391g1(c0476jc.b().a == null ? null : c0476jc.b().a.b, c0476jc.b().b, c0476jc.b().c), new C0391g1(c0476jc.c().a != null ? c0476jc.c().a.b : null, c0476jc.c().b, c0476jc.c().c), a(Bm.b(ti.h())), new Ll(ti), ti.m(), C0439i.a(), ti.C() + ((long) ti.O().a()), a(ti.f().y));
    }

    @NonNull
    public C0391g1 a() {
        return this.g;
    }

    @NonNull
    public C0391g1 b() {
        return this.k;
    }

    @NonNull
    public C0391g1 c() {
        return this.b;
    }

    @NonNull
    public C0391g1 d() {
        return this.c;
    }

    @NonNull
    public C0248ab e() {
        return this.n;
    }

    @NonNull
    public Ai f() {
        return this.p;
    }

    @NonNull
    public C0391g1 g() {
        return this.h;
    }

    @NonNull
    public C0391g1 h() {
        return this.e;
    }

    @NonNull
    public C0391g1 i() {
        return this.i;
    }

    public long j() {
        return this.o;
    }

    @NonNull
    public C0391g1 k() {
        return this.d;
    }

    @NonNull
    public C0391g1 l() {
        return this.f;
    }

    public long m() {
        return this.l;
    }

    @Nullable
    public Ll n() {
        return this.m;
    }

    @NonNull
    public C0391g1 o() {
        return this.a;
    }

    @NonNull
    public C0391g1 p() {
        return this.j;
    }

    public String toString() {
        StringBuilder sbA = p12.a("ClientIdentifiersHolder{mUuidData=");
        sbA.append(this.a);
        sbA.append(", mDeviceIdData=");
        sbA.append(this.b);
        sbA.append(", mDeviceIdHashData=");
        sbA.append(this.c);
        sbA.append(", mReportAdUrlData=");
        sbA.append(this.d);
        sbA.append(", mGetAdUrlData=");
        sbA.append(this.e);
        sbA.append(", mResponseClidsData=");
        sbA.append(this.f);
        sbA.append(", mClientClidsForRequestData=");
        sbA.append(this.g);
        sbA.append(", mGaidData=");
        sbA.append(this.h);
        sbA.append(", mHoaidData=");
        sbA.append(this.i);
        sbA.append(", yandexAdvIdData=");
        sbA.append(this.j);
        sbA.append(", customSdkHostsData=");
        sbA.append(this.k);
        sbA.append(", customSdkHosts=");
        sbA.append(this.k);
        sbA.append(", mServerTimeOffset=");
        sbA.append(this.l);
        sbA.append(", mUiAccessConfig=");
        sbA.append(this.m);
        sbA.append(", diagnosticsConfigsHolder=");
        sbA.append(this.n);
        sbA.append(", nextStartupTime=");
        sbA.append(this.o);
        sbA.append(", features=");
        sbA.append(this.p);
        sbA.append('}');
        return sbA.toString();
    }

    @NonNull
    private static Bundle a(@NonNull Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("value", parcelable);
        return bundle;
    }

    @Nullable
    private static Ll b(@NonNull Bundle bundle) {
        return (Ll) a(bundle.getBundle("UiAccessConfig"), Ll.class.getClassLoader());
    }

    public void c(@NonNull Bundle bundle) {
        bundle.putBundle("Uuid", a(this.a));
        bundle.putBundle("DeviceId", a(this.b));
        bundle.putBundle("DeviceIdHash", a(this.c));
        bundle.putBundle("AdUrlReport", a(this.d));
        bundle.putBundle("AdUrlGet", a(this.e));
        bundle.putBundle("Clids", a(this.f));
        bundle.putBundle("RequestClids", a(this.g));
        bundle.putBundle("GAID", a(this.h));
        bundle.putBundle("HOAID", a(this.i));
        bundle.putBundle("YANDEX_ADV_ID", a(this.j));
        bundle.putBundle("CUSTOM_SDK_HOSTS", a(this.k));
        bundle.putBundle("UiAccessConfig", a(this.m));
        bundle.putBundle("DiagnosticsConfigsHolder", a(this.n));
        bundle.putLong("ServerTimeOffset", this.l);
        bundle.putLong("NextStartupTime", this.o);
        bundle.putBundle(SettingsJsonConstants.FEATURES_KEY, a(this.p));
    }

    @Nullable
    private static Parcelable a(@Nullable Bundle bundle, @Nullable ClassLoader classLoader) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(classLoader);
        return bundle.getParcelable("value");
    }

    @NonNull
    private static C0391g1 b(@NonNull Bundle bundle, @NonNull String str) {
        C0391g1 c0391g1 = (C0391g1) a(bundle.getBundle(str), C0391g1.class.getClassLoader());
        return c0391g1 == null ? new C0391g1(null, EnumC0341e1.UNKNOWN, "bundle serialization error") : c0391g1;
    }

    @NonNull
    private static C0248ab a(@NonNull Bundle bundle) {
        C0248ab c0248ab = (C0248ab) a(bundle.getBundle("DiagnosticsConfigsHolder"), C0248ab.class.getClassLoader());
        return c0248ab == null ? new C0248ab() : c0248ab;
    }

    @NonNull
    private static Ai a(@NonNull Bundle bundle, @NonNull String str) {
        Ai ai = (Ai) a(bundle.getBundle(str), Ai.class.getClassLoader());
        return ai == null ? new Ai(null, EnumC0341e1.UNKNOWN, "bundle serialization error") : ai;
    }

    @NonNull
    private static C0391g1 a(@Nullable String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        return new C0391g1(str, zIsEmpty ? EnumC0341e1.UNKNOWN : EnumC0341e1.OK, zIsEmpty ? "no identifier in startup state" : null);
    }

    @NonNull
    private static Ai a(@Nullable Boolean bool) {
        boolean z = bool != null;
        return new Ai(bool, z ? EnumC0341e1.OK : EnumC0341e1.UNKNOWN, z ? null : "no identifier in startup state");
    }

    public U(@NonNull Bundle bundle) {
        this(b(bundle, "Uuid"), b(bundle, "DeviceId"), b(bundle, "DeviceIdHash"), b(bundle, "AdUrlReport"), b(bundle, "AdUrlGet"), b(bundle, "Clids"), b(bundle, "RequestClids"), b(bundle, "GAID"), b(bundle, "HOAID"), b(bundle, "YANDEX_ADV_ID"), b(bundle, "CUSTOM_SDK_HOSTS"), b(bundle), a(bundle), bundle.getLong("ServerTimeOffset"), bundle.getLong("NextStartupTime"), a(bundle, SettingsJsonConstants.FEATURES_KEY));
    }

    public U(@NonNull C0391g1 c0391g1, @NonNull C0391g1 c0391g12, @NonNull C0391g1 c0391g13, @NonNull C0391g1 c0391g14, @NonNull C0391g1 c0391g15, @NonNull C0391g1 c0391g16, @NonNull C0391g1 c0391g17, @NonNull C0391g1 c0391g18, @NonNull C0391g1 c0391g19, @NonNull C0391g1 c0391g110, @NonNull C0391g1 c0391g111, @Nullable Ll ll, @NonNull C0248ab c0248ab, long j, long j2, @NonNull Ai ai) {
        this.a = c0391g1;
        this.b = c0391g12;
        this.c = c0391g13;
        this.d = c0391g14;
        this.e = c0391g15;
        this.f = c0391g16;
        this.g = c0391g17;
        this.h = c0391g18;
        this.i = c0391g19;
        this.j = c0391g110;
        this.k = c0391g111;
        this.m = ll;
        this.n = c0248ab;
        this.l = j;
        this.o = j2;
        this.p = ai;
    }
}
