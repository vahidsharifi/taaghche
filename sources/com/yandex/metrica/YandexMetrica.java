package com.yandex.metrica;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.webkit.WebView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.impl.ob.C0642q3;
import com.yandex.metrica.impl.ob.C0884zg;
import com.yandex.metrica.plugins.YandexMetricaPlugins;
import com.yandex.metrica.profile.UserProfile;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class YandexMetrica {
    public static void activate(@NonNull Context context, @NonNull YandexMetricaConfig yandexMetricaConfig) {
        C0884zg.a().a(context, yandexMetricaConfig);
    }

    public static void activateReporter(@NonNull Context context, @NonNull ReporterConfig reporterConfig) {
        C0884zg.a().a(context, reporterConfig);
    }

    public static void enableActivityAutoTracking(@NonNull Application application) {
        C0884zg.a().a(application);
    }

    public static int getLibraryApiLevel() {
        return 105;
    }

    @NonNull
    public static String getLibraryVersion() {
        return "5.0.1";
    }

    @NonNull
    public static YandexMetricaPlugins getPluginExtension() {
        return C0642q3.a();
    }

    @NonNull
    public static IReporter getReporter(@NonNull Context context, @NonNull String str) {
        return C0884zg.a().a(context, str);
    }

    @MainThread
    public static void initWebViewReporting(@NonNull WebView webView) {
        C0884zg.a().a(webView);
    }

    public static void pauseSession(@Nullable Activity activity) {
        C0884zg.a().a(activity);
    }

    public static void putErrorEnvironmentValue(@NonNull String str, @Nullable String str2) {
        C0884zg.a().a(str, str2);
    }

    public static void reportAppOpen(@NonNull Activity activity) {
        C0884zg.a().b(activity);
    }

    public static void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
        C0884zg.a().a(eCommerceEvent);
    }

    public static void reportError(@NonNull String str, @Nullable Throwable th) {
        C0884zg.a().a(str, th);
    }

    public static void reportEvent(@NonNull String str) {
        C0884zg.a().b(str);
    }

    @Deprecated
    public static void reportNativeCrash(@NonNull String str) {
        C0884zg.a().d(str);
    }

    public static void reportReferralUrl(@NonNull String str) {
        C0884zg.a().e(str);
    }

    public static void reportRevenue(@NonNull Revenue revenue) {
        C0884zg.a().a(revenue);
    }

    public static void reportUnhandledException(@NonNull Throwable th) {
        C0884zg.a().a(th);
    }

    public static void reportUserProfile(@NonNull UserProfile userProfile) {
        C0884zg.a().a(userProfile);
    }

    public static void requestAppMetricaDeviceID(@NonNull AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
        C0884zg.a().a(appMetricaDeviceIDListener);
    }

    public static void requestDeferredDeeplink(@NonNull DeferredDeeplinkListener deferredDeeplinkListener) {
        C0884zg.a().a(deferredDeeplinkListener);
    }

    public static void requestDeferredDeeplinkParameters(@NonNull DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        C0884zg.a().a(deferredDeeplinkParametersListener);
    }

    public static void resumeSession(@Nullable Activity activity) {
        C0884zg.a().c(activity);
    }

    public static void sendEventsBuffer() {
        C0884zg.a().i();
    }

    public static void setLocation(@Nullable Location location) {
        C0884zg.a().a(location);
    }

    public static void setLocationTracking(boolean z) {
        C0884zg.a().a(z);
    }

    public static void setStatisticsSending(@NonNull Context context, boolean z) {
        C0884zg.a().b(context, z);
    }

    public static void setUserProfileID(@Nullable String str) {
        C0884zg.a().f(str);
    }

    public static void reportAppOpen(@NonNull String str) {
        C0884zg.a().a(str);
    }

    public static void reportError(@NonNull String str, @Nullable String str2) {
        C0884zg.a().a(str, str2, null);
    }

    public static void reportEvent(@NonNull String str, @Nullable String str2) {
        C0884zg.a().b(str, str2);
    }

    public static void setLocationTracking(@NonNull Context context, boolean z) {
        C0884zg.a().a(context, z);
    }

    public static void reportAppOpen(@NonNull Intent intent) {
        C0884zg.a().a(intent);
    }

    public static void reportError(@NonNull String str, @Nullable String str2, @Nullable Throwable th) {
        C0884zg.a().a(str, str2, th);
    }

    public static void reportEvent(@NonNull String str, @Nullable Map<String, Object> map) {
        C0884zg.a().a(str, map);
    }
}
