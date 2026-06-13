package com.yandex.metrica.impl.ob;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0680rh extends AbstractC0705sh<Sd> {

    @NonNull
    private final C0606oh b;
    private long c;

    public C0680rh() {
        this(new C0606oh());
    }

    public void a(@NonNull Uri.Builder builder, @NonNull Sd sd) {
        a(builder);
        builder.appendPath(FirebaseAnalytics.Param.LOCATION);
        builder.appendQueryParameter("deviceid", sd.g());
        builder.appendQueryParameter("device_type", sd.j());
        builder.appendQueryParameter("uuid", sd.x());
        builder.appendQueryParameter("analytics_sdk_version_name", "5.0.1");
        builder.appendQueryParameter("analytics_sdk_build_number", "45001730");
        builder.appendQueryParameter("analytics_sdk_build_type", sd.k());
        String strK = sd.k();
        if (strK != null && strK.contains("source") && !TextUtils.isEmpty("fb7e0efe03cf04247ae82fcaf243871b99308f0f")) {
            builder.appendQueryParameter("commit_hash", "fb7e0efe03cf04247ae82fcaf243871b99308f0f");
        }
        builder.appendQueryParameter("app_version_name", sd.f());
        builder.appendQueryParameter("app_build_number", sd.b());
        builder.appendQueryParameter("os_version", sd.p());
        builder.appendQueryParameter("os_api_level", String.valueOf(sd.o()));
        builder.appendQueryParameter("is_rooted", sd.i());
        builder.appendQueryParameter("app_framework", sd.c());
        builder.appendQueryParameter("app_id", sd.q());
        builder.appendQueryParameter("app_platform", AbstractSpiCall.ANDROID_CLIENT_TYPE);
        builder.appendQueryParameter("request_id", String.valueOf(this.c));
        builder.appendQueryParameter("app_set_id", sd.d());
        builder.appendQueryParameter("app_set_id_scope", sd.e());
        this.b.a(builder, sd.a());
    }

    @VisibleForTesting
    public C0680rh(@NonNull C0606oh c0606oh) {
        this.b = c0606oh;
    }

    public void a(long j) {
        this.c = j;
    }
}
