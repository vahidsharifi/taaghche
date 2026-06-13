package com.yandex.metrica.impl.ob;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.yandex.metrica.impl.ob.C0763v0;
import com.yandex.metrica.impl.ob.T1;
import com.yandex.metrica.impl.ob.W4;

/* JADX INFO: loaded from: classes2.dex */
public class V4 extends X1<C0631ph, C0763v0.a> {

    @NonNull
    private final Y4 o;

    @NonNull
    private final C0489k0 p;

    @NonNull
    private final Z4 q;

    @NonNull
    private final W4.b r;

    @NonNull
    private final Rm s;

    @NonNull
    private C0865ym t;

    @NonNull
    private final String u;

    @NonNull
    private final J8 v;

    @Nullable
    private X4 w;

    public V4(@NonNull Y4 y4, @NonNull C0489k0 c0489k0, @NonNull Z4 z4, @NonNull J8 j8) {
        this(y4, c0489k0, z4, j8, new W4.b(), new Qm(), new C0865ym(), new C0631ph(), new C0713t0());
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public boolean A() {
        return super.A() & (!m());
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public void a(@NonNull Uri.Builder builder) {
        C0631ph c0631ph = (C0631ph) this.j;
        X4 x4 = this.w;
        c0631ph.getClass();
        builder.appendPath("diagnostic");
        builder.appendQueryParameter("deviceid", x4.g());
        builder.appendQueryParameter("uuid", x4.x());
        builder.appendQueryParameter("app_platform", AbstractSpiCall.ANDROID_CLIENT_TYPE);
        builder.appendQueryParameter("analytics_sdk_version_name", "5.0.1");
        builder.appendQueryParameter("analytics_sdk_build_number", "45001730");
        builder.appendQueryParameter("analytics_sdk_build_type", x4.k());
        if (x4.k().contains("source") && !TextUtils.isEmpty("fb7e0efe03cf04247ae82fcaf243871b99308f0f")) {
            builder.appendQueryParameter("commit_hash", "fb7e0efe03cf04247ae82fcaf243871b99308f0f");
        }
        builder.appendQueryParameter("app_version_name", x4.f());
        builder.appendQueryParameter("app_build_number", x4.b());
        builder.appendQueryParameter("model", x4.n());
        builder.appendQueryParameter("manufacturer", x4.m());
        builder.appendQueryParameter("os_version", x4.p());
        builder.appendQueryParameter("os_api_level", String.valueOf(x4.o()));
        builder.appendQueryParameter("screen_width", String.valueOf(x4.v()));
        builder.appendQueryParameter("screen_height", String.valueOf(x4.u()));
        builder.appendQueryParameter("screen_dpi", String.valueOf(x4.t()));
        builder.appendQueryParameter("scalefactor", String.valueOf(x4.s()));
        builder.appendQueryParameter("locale", x4.l());
        builder.appendQueryParameter("device_type", x4.j());
        builder.appendQueryParameter("app_id", x4.q());
        builder.appendQueryParameter("api_key_128", x4.C());
        builder.appendQueryParameter("app_debuggable", x4.A());
        builder.appendQueryParameter("is_rooted", x4.i());
        builder.appendQueryParameter("app_framework", x4.c());
    }

    @Override // com.yandex.metrica.impl.ob.T1
    @NonNull
    public T1.a b() {
        return T1.a.DIAGNOSTIC;
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public void b(@Nullable Throwable th) {
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public boolean o() {
        X4 x4A = this.o.a();
        this.w = x4A;
        if (!(x4A.y() && !U2.b(this.w.D()))) {
            return false;
        }
        a(this.w.D());
        W4.b bVar = this.r;
        C0489k0 c0489k0 = this.p;
        X4 x4 = this.w;
        Z4 z4 = this.q;
        J8 j8 = this.v;
        bVar.getClass();
        byte[] bArrA = new W4(c0489k0, x4, z4, new C0444i4(j8), new Pn(1024, "diagnostic event name", Cm.a()), new Pn(204800, "diagnostic event value", Cm.a()), new Qm()).a();
        byte[] bArrB = null;
        try {
            this.t.getClass();
            bArrB = V0.b(bArrA);
        } catch (Throwable unused) {
        }
        if (!U2.a(bArrB)) {
            a("Content-Encoding", "gzip");
            bArrA = bArrB;
        }
        a(bArrA);
        return true;
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public boolean p() {
        boolean zP = super.p();
        a(this.s.a());
        return zP;
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public boolean r() {
        C0763v0.a aVarB = B();
        return aVarB != null && "accepted".equals(aVarB.a);
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public void t() {
    }

    @VisibleForTesting
    public V4(@NonNull Y4 y4, @NonNull C0489k0 c0489k0, @NonNull Z4 z4, @NonNull J8 j8, @NonNull W4.b bVar, @NonNull Rm rm, @NonNull C0865ym c0865ym, @NonNull C0631ph c0631ph, @NonNull C0713t0 c0713t0) {
        super(c0713t0, c0631ph);
        this.o = y4;
        this.p = c0489k0;
        this.q = z4;
        this.v = j8;
        this.r = bVar;
        this.s = rm;
        this.t = c0865ym;
        this.u = V4.class.getName() + "@" + Integer.toHexString(hashCode());
    }

    @Override // com.yandex.metrica.impl.ob.T1
    @NonNull
    public String a() {
        return this.u;
    }
}
