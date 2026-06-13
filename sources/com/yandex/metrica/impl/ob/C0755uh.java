package com.yandex.metrica.impl.ob;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;
import com.yandex.metrica.impl.ob.P3;
import io.adtrace.sdk.Constants;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.uh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0755uh implements InterfaceC0656qh<C0581nh> {

    @NonNull
    private final C0531lh a;

    public C0755uh(@NonNull C0531lh c0531lh) {
        this.a = c0531lh;
    }

    public void a(@NonNull Uri.Builder builder, @NonNull C0581nh c0581nh) {
        Ig igA;
        builder.path("analytics/startup");
        builder.appendQueryParameter(this.a.a("deviceid"), c0581nh.g());
        builder.appendQueryParameter(this.a.a("deviceid2"), c0581nh.h());
        M2 m2V = P0.i().v();
        C0476jc c0476jcA = c0581nh.a();
        if (m2V.c()) {
            builder.appendQueryParameter(this.a.a("adv_id"), "");
            builder.appendQueryParameter(this.a.a("oaid"), "");
            builder.appendQueryParameter(this.a.a("yandex_adv_id"), "");
        } else {
            a(builder, c0476jcA.a(), "adv_id");
            a(builder, c0476jcA.b(), "oaid");
            a(builder, c0476jcA.c(), "yandex_adv_id");
        }
        builder.appendQueryParameter(this.a.a("app_set_id"), c0581nh.d());
        builder.appendQueryParameter(this.a.a("app_set_id_scope"), c0581nh.e());
        builder.appendQueryParameter(this.a.a("app_platform"), AbstractSpiCall.ANDROID_CLIENT_TYPE);
        builder.appendQueryParameter(this.a.a("protocol_version"), ExifInterface.GPS_MEASUREMENT_2D);
        builder.appendQueryParameter(this.a.a("analytics_sdk_version_name"), "5.0.1");
        builder.appendQueryParameter(this.a.a("model"), c0581nh.n());
        builder.appendQueryParameter(this.a.a("manufacturer"), c0581nh.m());
        builder.appendQueryParameter(this.a.a("os_version"), c0581nh.p());
        builder.appendQueryParameter(this.a.a("screen_width"), String.valueOf(c0581nh.v()));
        builder.appendQueryParameter(this.a.a("screen_height"), String.valueOf(c0581nh.u()));
        builder.appendQueryParameter(this.a.a("screen_dpi"), String.valueOf(c0581nh.t()));
        builder.appendQueryParameter(this.a.a("scalefactor"), String.valueOf(c0581nh.s()));
        builder.appendQueryParameter(this.a.a("locale"), c0581nh.l());
        builder.appendQueryParameter(this.a.a("device_type"), c0581nh.j());
        builder.appendQueryParameter(this.a.a("queries"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("query_hosts"), String.valueOf(2));
        String strA = this.a.a(SettingsJsonConstants.FEATURES_KEY);
        String[] strArr = {this.a.a("easy_collecting"), this.a.a("egress"), this.a.a("package_info"), this.a.a("socket"), this.a.a("permissions_collecting"), this.a.a("features_collecting"), this.a.a("location_collecting"), this.a.a("wakeup"), this.a.a("lbs_collecting"), this.a.a("google_aid"), this.a.a("huawei_oaid"), this.a.a("throttling"), this.a.a("wifi_around"), this.a.a("wifi_connected"), this.a.a("cells_around"), this.a.a("sim_info"), this.a.a("sdk_list"), this.a.a("identity_light_collecting"), this.a.a("gpl_collecting"), this.a.a("ui_parsing"), this.a.a("ui_collecting_for_bridge"), this.a.a("ui_event_sending"), this.a.a("ui_raw_event_sending"), this.a.a("cell_additional_info"), this.a.a("cell_additional_info_connected_only"), this.a.a("ssl_pinning")};
        int i = O2.a;
        builder.appendQueryParameter(strA, TextUtils.join(",", strArr));
        builder.appendQueryParameter(this.a.a("socket"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("app_id"), c0581nh.q());
        builder.appendQueryParameter(this.a.a("location_collecting"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("app_debuggable"), c0581nh.A());
        builder.appendQueryParameter(this.a.a("sdk_list"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("wakeup"), String.valueOf(1));
        if (c0581nh.M()) {
            String strE = c0581nh.E();
            if (!TextUtils.isEmpty(strE)) {
                builder.appendQueryParameter(this.a.a("country_init"), strE);
            }
        } else {
            builder.appendQueryParameter(this.a.a("detect_locale"), String.valueOf(1));
        }
        P3.a aVarC = c0581nh.C();
        if (!U2.b(aVarC.b())) {
            builder.appendQueryParameter(this.a.a("distribution_customization"), String.valueOf(1));
            builder.appendQueryParameter(this.a.a("clids_set"), Bm.c(aVarC.b()));
            int iOrdinal = aVarC.a().ordinal();
            builder.appendQueryParameter(this.a.a("clids_set_source"), iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? "" : "retail" : "satellite" : "api");
            String strF = c0581nh.F();
            String strG = c0581nh.G();
            if (TextUtils.isEmpty(strF) && (igA = c0581nh.I().a()) != null) {
                strF = igA.a;
                strG = igA.d.a;
            }
            if (!TextUtils.isEmpty(strF)) {
                builder.appendQueryParameter(this.a.a(Constants.INSTALL_REFERRER), strF);
                if (strG == null) {
                    strG = "null";
                }
                builder.appendQueryParameter(this.a.a("install_referrer_source"), strG);
            }
        }
        String strX = c0581nh.x();
        if (!TextUtils.isEmpty(strX)) {
            builder.appendQueryParameter(this.a.a("uuid"), strX);
        }
        builder.appendQueryParameter(this.a.a(NotificationCompat.MessagingStyle.Message.KEY_TIMESTAMP), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("requests"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("stat_sending"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("permissions"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("identity_light_collecting"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("ui_parsing"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("ui_collecting_for_bridge"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("ui_event_sending"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("ui_raw_event_sending"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("retry_policy"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("throttling"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("cache_control"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("mediascope_api_keys"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("diagnostics"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("permissions_collecting"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("app_system_flag"), c0581nh.B());
        builder.appendQueryParameter(this.a.a("auto_inapp_collecting"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("attribution"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("easy_collecting"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("egress"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("startup_update"), String.valueOf(1));
    }

    private void a(@NonNull Uri.Builder builder, @NonNull C0352ec c0352ec, @NonNull String str) {
        if (!c0352ec.a()) {
            builder.appendQueryParameter(this.a.a(str), "");
        } else {
            builder.appendQueryParameter(this.a.a(str), c0352ec.a.b);
        }
    }
}
