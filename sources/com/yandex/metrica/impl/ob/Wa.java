package com.yandex.metrica.impl.ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.yandex.metrica.PreloadInfo;
import com.yandex.metrica.YandexMetricaConfig;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Wa implements InterfaceC0274bb<YandexMetricaConfig> {

    @NonNull
    private final Km a;

    @NonNull
    private final C0426hb b;

    @VisibleForTesting
    public Wa(@NonNull Km km, @NonNull C0426hb c0426hb) {
        this.a = km;
        this.b = c0426hb;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0274bb
    @NonNull
    public JSONObject a(@Nullable YandexMetricaConfig yandexMetricaConfig) {
        YandexMetricaConfig yandexMetricaConfig2 = yandexMetricaConfig;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (yandexMetricaConfig2 != null) {
                JSONObject jSONObjectPutOpt = jSONObject2.put("api_key", yandexMetricaConfig2.apiKey).putOpt("app_version", yandexMetricaConfig2.appVersion).putOpt("session_timeout", yandexMetricaConfig2.sessionTimeout).putOpt("crash_reporting", yandexMetricaConfig2.crashReporting).putOpt("native_crash_reporting", yandexMetricaConfig2.nativeCrashReporting).putOpt(FirebaseAnalytics.Param.LOCATION, a(yandexMetricaConfig2.location)).putOpt("location_tracking", yandexMetricaConfig2.locationTracking).putOpt("logs", yandexMetricaConfig2.logs);
                PreloadInfo preloadInfo = yandexMetricaConfig2.preloadInfo;
                jSONObjectPutOpt.putOpt("preload_info", preloadInfo == null ? null : new JSONObject().putOpt("tracking_id", preloadInfo.getTrackingId()).putOpt("additional_parameters", Bm.f(preloadInfo.getAdditionalParams()))).putOpt("first_activation_as_update", yandexMetricaConfig2.firstActivationAsUpdate).putOpt("statistics_sending", yandexMetricaConfig2.statisticsSending).putOpt("max_reports_in_database_count", yandexMetricaConfig2.maxReportsInDatabaseCount).putOpt("error_environment", Bm.f(yandexMetricaConfig2.errorEnvironment)).putOpt("user_profile_id", yandexMetricaConfig2.userProfileID).putOpt("revenue_auto_tracking_enabled", yandexMetricaConfig2.revenueAutoTrackingEnabled).putOpt("sessions_auto_tracking_enabled", yandexMetricaConfig2.sessionsAutoTrackingEnabled).putOpt("app_open_tracking_enabled", yandexMetricaConfig2.appOpenTrackingEnabled);
                if (yandexMetricaConfig2 instanceof com.yandex.metrica.b) {
                    com.yandex.metrica.b bVar = (com.yandex.metrica.b) yandexMetricaConfig2;
                    JSONObject jSONObjectPutOpt2 = jSONObject2.putOpt("device_type", bVar.a).putOpt("clids", Bm.f(bVar.b)).putOpt("distribution_referrer", bVar.c);
                    List<String> list = bVar.d;
                    JSONObject jSONObjectPutOpt3 = jSONObjectPutOpt2.putOpt("custom_hosts", list == null ? null : list.isEmpty() ? new JSONArray() : Bm.b((List<?>) list)).putOpt("app_build_number", bVar.e).putOpt("dispatch_period_seconds", bVar.f).putOpt("max_reports_count", bVar.g).putOpt("app_environment", Bm.f(bVar.h)).putOpt("preload_info_auto_tracking", bVar.i).putOpt("permissions_collection", bVar.j).putOpt("anr_monitoring", bVar.k);
                    this.b.getClass();
                    jSONObjectPutOpt3.putOpt("pulse_config", null).putOpt("rtm_config", null).put("crash_transformer_set", bVar.l != null);
                }
            }
            jSONObject.putOpt("config", jSONObject2).putOpt("process_name", ((Gm) this.a).b());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    @Nullable
    private JSONObject a(@Nullable Location location) {
        if (location == null) {
            return null;
        }
        return new JSONObject().putOpt("provider", location.getProvider()).put(CrashlyticsController.FIREBASE_TIMESTAMP, location.getTime()).put("precision", location.getAccuracy()).put("altitude", location.getAltitude()).put("lon", location.getLongitude()).put("lat", location.getLatitude()).put("direction", location.getBearing()).put("speed", location.getSpeed());
    }
}
