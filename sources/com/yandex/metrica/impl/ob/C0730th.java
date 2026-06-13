package com.yandex.metrica.impl.ob;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.th, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0730th extends AbstractC0705sh<C0556mh> {

    @NonNull
    private final C0606oh b;

    @Nullable
    private C0506kh c;
    private long d;

    public C0730th() {
        this(new C0606oh());
    }

    public void a(@NonNull C0506kh c0506kh) {
        this.c = c0506kh;
    }

    @VisibleForTesting
    public C0730th(@NonNull C0606oh c0606oh) {
        this.b = c0606oh;
    }

    public void a(long j) {
        this.d = j;
    }

    public void a(@NonNull Uri.Builder builder, @NonNull C0556mh c0556mh) {
        a(builder);
        builder.path("report");
        C0506kh c0506kh = this.c;
        if (c0506kh != null) {
            builder.appendQueryParameter("deviceid", O2.a(c0506kh.a, c0556mh.g()));
            builder.appendQueryParameter("uuid", O2.a(this.c.b, c0556mh.x()));
            a(builder, "analytics_sdk_version", this.c.c);
            a(builder, "analytics_sdk_version_name", this.c.d);
            builder.appendQueryParameter("app_version_name", O2.a(this.c.g, c0556mh.f()));
            builder.appendQueryParameter("app_build_number", O2.a(this.c.i, c0556mh.b()));
            builder.appendQueryParameter("os_version", O2.a(this.c.j, c0556mh.p()));
            a(builder, "os_api_level", this.c.k);
            a(builder, "analytics_sdk_build_number", this.c.e);
            a(builder, "analytics_sdk_build_type", this.c.f);
            a(builder, "app_debuggable", this.c.h);
            builder.appendQueryParameter("locale", O2.a(this.c.l, c0556mh.l()));
            builder.appendQueryParameter("is_rooted", O2.a(this.c.m, c0556mh.i()));
            builder.appendQueryParameter("app_framework", O2.a(this.c.n, c0556mh.c()));
            a(builder, "attribution_id", this.c.o);
            C0506kh c0506kh2 = this.c;
            String str = c0506kh2.f;
            String str2 = c0506kh2.p;
            if (str != null && str.contains("source") && !TextUtils.isEmpty(str2)) {
                builder.appendQueryParameter("commit_hash", str2);
            }
        }
        builder.appendQueryParameter("api_key_128", c0556mh.C());
        builder.appendQueryParameter("app_id", c0556mh.q());
        builder.appendQueryParameter("app_platform", AbstractSpiCall.ANDROID_CLIENT_TYPE);
        builder.appendQueryParameter("model", c0556mh.n());
        builder.appendQueryParameter("manufacturer", c0556mh.m());
        builder.appendQueryParameter("screen_width", String.valueOf(c0556mh.v()));
        builder.appendQueryParameter("screen_height", String.valueOf(c0556mh.u()));
        builder.appendQueryParameter("screen_dpi", String.valueOf(c0556mh.t()));
        builder.appendQueryParameter("scalefactor", String.valueOf(c0556mh.s()));
        builder.appendQueryParameter("device_type", c0556mh.j());
        a(builder, "clids_set", c0556mh.F());
        builder.appendQueryParameter("app_set_id", c0556mh.d());
        builder.appendQueryParameter("app_set_id_scope", c0556mh.e());
        this.b.a(builder, c0556mh.a());
        builder.appendQueryParameter("request_id", String.valueOf(this.d));
    }

    private void a(Uri.Builder builder, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }
}
