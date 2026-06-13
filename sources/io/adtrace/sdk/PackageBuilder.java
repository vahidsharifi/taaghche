package io.adtrace.sdk;

import android.content.ContentResolver;
import android.text.TextUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.CrashlyticsAnalyticsListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.adtrace.sdk.ActivityHandler;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class PackageBuilder {
    private static ILogger logger = AdTraceFactory.getLogger();
    private a activityStateCopy;
    private AdTraceConfig adTraceConfig;
    private AdTraceLocation adTraceLocation;
    public AdTraceAttribution attribution;
    private long createdAt;
    public String deeplink;
    private io.adtrace.sdk.a deviceInfo;
    public Map<String, String> extraParameters;
    private ActivityHandler.InternalState internalState;
    public String rawReferrer;
    public String referrer;
    public String reftag;
    private SessionParameters sessionParameters;
    public SharedPreferencesManager sharedPreferencesManager;
    public long clickTimeInSeconds = -1;
    public long clickTimeInMilliseconds = -1;
    public long installBeginTimeInSeconds = -1;

    public class a {
        public int a;
        public int b;
        public int c;
        public long d;
        public long e;
        public long f;
        public String g;
        public String h;

        public a(ActivityState activityState) {
            this.a = -1;
            this.b = -1;
            this.c = -1;
            this.d = -1L;
            this.e = -1L;
            this.f = -1L;
            this.g = null;
            this.h = null;
            if (activityState == null) {
                return;
            }
            this.a = activityState.eventCount;
            this.b = activityState.sessionCount;
            this.c = activityState.subsessionCount;
            this.d = activityState.timeSpent;
            this.e = activityState.lastInterval;
            this.f = activityState.sessionLength;
            this.g = activityState.uuid;
            this.h = activityState.pushToken;
        }
    }

    public PackageBuilder(AdTraceConfig adTraceConfig, io.adtrace.sdk.a aVar, ActivityState activityState, SessionParameters sessionParameters, ActivityHandler.InternalState internalState, long j) {
        this.createdAt = j;
        this.deviceInfo = aVar;
        this.adTraceConfig = adTraceConfig;
        this.internalState = internalState;
        this.activityStateCopy = new a(activityState);
        this.sessionParameters = sessionParameters;
        this.adTraceLocation = new AdTraceLocation(adTraceConfig.context);
        this.sharedPreferencesManager = new SharedPreferencesManager(adTraceConfig.context);
    }

    public static void addBoolean(Map<String, String> map, String str, Boolean bool) {
        if (bool == null) {
            return;
        }
        addLong(map, str, bool.booleanValue() ? 1L : 0L);
    }

    private static void addDate(Map<String, String> map, String str, Date date) {
        if (date == null) {
            return;
        }
        addString(map, str, Util.dateFormatter.format(date));
    }

    private static void addDateInMilliseconds(Map<String, String> map, String str, long j) {
        if (j <= 0) {
            return;
        }
        addDate(map, str, new Date(j));
    }

    private static void addDateInSeconds(Map<String, String> map, String str, long j) {
        if (j <= 0) {
            return;
        }
        addDate(map, str, new Date(j * 1000));
    }

    private static void addDouble(Map<String, String> map, String str, Double d) {
        if (d == null) {
            return;
        }
        addString(map, str, Util.formatString("%.5f", d));
    }

    private static void addDuration(Map<String, String> map, String str, long j) {
        if (j < 0) {
            return;
        }
        addLong(map, str, (j + 500) / 1000);
    }

    private static void addLong(Map<String, String> map, String str, long j) {
        if (j < 0) {
            return;
        }
        addString(map, str, Long.toString(j));
    }

    public static void addMapJson(Map<String, String> map, String str, Map<String, String> map2) {
        if (map2 == null || map2.size() == 0) {
            return;
        }
        addString(map, str, new JSONObject(map2).toString());
    }

    public static void addString(Map<String, String> map, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        map.put(str, str2);
    }

    private void checkDeviceIds(Map<String, String> map) {
        if (map == null || map.containsKey("mac_sha1") || map.containsKey("mac_md5") || map.containsKey("android_id") || map.containsKey("gps_adid")) {
            return;
        }
        logger.error("Missing device id's. Please check if Proguard is correctly set with AdTrace SDK", new Object[0]);
    }

    private boolean containsPlayIds(Map<String, String> map) {
        if (map == null) {
            return false;
        }
        return map.containsKey("tracking_enabled") || map.containsKey("gps_adid");
    }

    private Map<String, String> getAttributionParameters(String str) {
        ContentResolver contentResolver = this.adTraceConfig.context.getContentResolver();
        HashMap map = new HashMap();
        Map<String, String> imeiParameters = Reflection.getImeiParameters(this.adTraceConfig.context, logger);
        if (imeiParameters != null) {
            map.putAll(imeiParameters);
        }
        this.deviceInfo.b(this.adTraceConfig.context);
        addString(map, "android_uuid", this.activityStateCopy.g);
        addBoolean(map, "tracking_enabled", this.deviceInfo.c);
        addString(map, "gps_adid", this.deviceInfo.a);
        addString(map, "gps_adid_src", this.deviceInfo.b);
        if (!containsPlayIds(map)) {
            logger.warn("Google Advertising ID not detected, fallback to non Google Play identifiers will take place", new Object[0]);
            this.deviceInfo.a(this.adTraceConfig.context);
            addString(map, "mac_sha1", this.deviceInfo.e);
            addString(map, "mac_md5", this.deviceInfo.f);
            addString(map, "android_id", this.deviceInfo.g);
        }
        addString(map, "api_level", this.deviceInfo.q);
        addString(map, "app_secret", this.adTraceConfig.appSecret);
        addString(map, "app_token", this.adTraceConfig.appToken);
        addString(map, "app_version", this.deviceInfo.k);
        Boolean bool = Boolean.TRUE;
        addBoolean(map, "attribution_deeplink", bool);
        addDateInMilliseconds(map, "created_at", this.createdAt);
        addBoolean(map, "device_known", this.adTraceConfig.deviceKnown);
        addString(map, "device_name", this.deviceInfo.m);
        addString(map, "device_type", this.deviceInfo.l);
        addString(map, "environment", this.adTraceConfig.environment);
        addBoolean(map, "event_buffering_enabled", Boolean.valueOf(this.adTraceConfig.eventBufferingEnabled));
        addString(map, "fire_adid", Util.getFireAdvertisingId(contentResolver));
        addBoolean(map, "fire_tracking_enabled", Util.getFireTrackingEnabled(contentResolver));
        addString(map, "initiated_by", str);
        addBoolean(map, "needs_response_details", bool);
        addString(map, "os_name", this.deviceInfo.o);
        addString(map, "os_version", this.deviceInfo.p);
        addString(map, "package_name", this.deviceInfo.j);
        addString(map, "push_token", this.activityStateCopy.h);
        addString(map, "secret_id", this.adTraceConfig.secretId);
        checkDeviceIds(map);
        return map;
    }

    private Map<String, String> getClickParameters(String str) {
        ContentResolver contentResolver = this.adTraceConfig.context.getContentResolver();
        HashMap map = new HashMap();
        Map<String, String> imeiParameters = Reflection.getImeiParameters(this.adTraceConfig.context, logger);
        if (imeiParameters != null) {
            map.putAll(imeiParameters);
        }
        this.deviceInfo.b(this.adTraceConfig.context);
        addString(map, "android_uuid", this.activityStateCopy.g);
        addBoolean(map, "tracking_enabled", this.deviceInfo.c);
        addString(map, "gps_adid", this.deviceInfo.a);
        addString(map, "gps_adid_src", this.deviceInfo.b);
        if (!containsPlayIds(map)) {
            logger.warn("Google Advertising ID not detected, fallback to non Google Play identifiers will take place", new Object[0]);
            this.deviceInfo.a(this.adTraceConfig.context);
            addString(map, "mac_sha1", this.deviceInfo.e);
            addString(map, "mac_md5", this.deviceInfo.f);
            addString(map, "android_id", this.deviceInfo.g);
        }
        AdTraceAttribution adTraceAttribution = this.attribution;
        if (adTraceAttribution != null) {
            addString(map, "tracker", adTraceAttribution.trackerName);
            addString(map, "campaign", this.attribution.campaign);
            addString(map, "adgroup", this.attribution.adgroup);
            addString(map, "creative", this.attribution.creative);
        }
        addString(map, "api_level", this.deviceInfo.q);
        addString(map, "app_secret", this.adTraceConfig.appSecret);
        addString(map, "app_token", this.adTraceConfig.appToken);
        addString(map, "app_version", this.deviceInfo.k);
        Boolean bool = Boolean.TRUE;
        addBoolean(map, "attribution_deeplink", bool);
        addString(map, "default_tracker", this.adTraceConfig.defaultTracker);
        addMapJson(map, Constants.CALLBACK_PARAMETERS, this.sessionParameters.callbackParameters);
        addDateInMilliseconds(map, "click_time", this.clickTimeInMilliseconds);
        addDateInSeconds(map, "click_time", this.clickTimeInSeconds);
        addLong(map, "connectivity_type", Util.getConnectivityType(this.adTraceConfig.context));
        addString(map, "country", this.deviceInfo.s);
        addString(map, "cpu_type", this.deviceInfo.z);
        addDateInMilliseconds(map, "created_at", this.createdAt);
        addString(map, Constants.DEEPLINK, this.deeplink);
        addBoolean(map, "device_known", this.adTraceConfig.deviceKnown);
        addString(map, "device_manufacturer", this.deviceInfo.n);
        addString(map, "device_name", this.deviceInfo.m);
        addString(map, "device_type", this.deviceInfo.l);
        addString(map, "display_height", this.deviceInfo.x);
        addString(map, "display_width", this.deviceInfo.w);
        addString(map, "environment", this.adTraceConfig.environment);
        addBoolean(map, "event_buffering_enabled", Boolean.valueOf(this.adTraceConfig.eventBufferingEnabled));
        addString(map, "fb_id", this.deviceInfo.h);
        addString(map, "fire_adid", Util.getFireAdvertisingId(contentResolver));
        addBoolean(map, "fire_tracking_enabled", Util.getFireTrackingEnabled(contentResolver));
        addString(map, "hardware_name", this.deviceInfo.y);
        addDateInSeconds(map, "install_begin_time", this.installBeginTimeInSeconds);
        addString(map, "installed_at", this.deviceInfo.B);
        addString(map, "language", this.deviceInfo.r);
        addDuration(map, "last_interval", this.activityStateCopy.e);
        addString(map, "mcc", Util.getMcc(this.adTraceConfig.context));
        addString(map, "mnc", Util.getMnc(this.adTraceConfig.context));
        addBoolean(map, "needs_response_details", bool);
        addLong(map, "network_type", Util.getNetworkType(this.adTraceConfig.context));
        addString(map, "os_build", this.deviceInfo.A);
        addString(map, "os_name", this.deviceInfo.o);
        addString(map, "os_version", this.deviceInfo.p);
        addString(map, "package_name", this.deviceInfo.j);
        addMapJson(map, CrashlyticsAnalyticsListener.EVENT_PARAMS_KEY, this.extraParameters);
        addMapJson(map, Constants.PARTNER_PARAMETERS, this.sessionParameters.partnerParameters);
        addString(map, "push_token", this.activityStateCopy.h);
        addString(map, "raw_referrer", this.rawReferrer);
        addString(map, Constants.REFERRER, this.referrer);
        addString(map, Constants.REFTAG, this.reftag);
        addString(map, "screen_density", this.deviceInfo.v);
        addString(map, "screen_format", this.deviceInfo.u);
        addString(map, "screen_size", this.deviceInfo.t);
        addString(map, "secret_id", this.adTraceConfig.secretId);
        addLong(map, "session_count", this.activityStateCopy.b);
        addDuration(map, "session_length", this.activityStateCopy.f);
        addString(map, "source", str);
        addLong(map, "subsession_count", this.activityStateCopy.c);
        addDuration(map, "time_spent", this.activityStateCopy.d);
        addString(map, "updated_at", this.deviceInfo.C);
        checkDeviceIds(map);
        return map;
    }

    private ActivityPackage getDefaultActivityPackage(ActivityKind activityKind) {
        ActivityPackage activityPackage = new ActivityPackage(activityKind);
        activityPackage.setClientSdk(this.deviceInfo.i);
        return activityPackage;
    }

    private String getEventSuffix(AdTraceEvent adTraceEvent) {
        Double d = adTraceEvent.revenue;
        return d == null ? Util.formatString("'%s'", adTraceEvent.eventToken) : Util.formatString("(%.5f %s, '%s')", d, adTraceEvent.currency, adTraceEvent.eventToken);
    }

    private Map<String, String> getGdprParameters() {
        ContentResolver contentResolver = this.adTraceConfig.context.getContentResolver();
        HashMap map = new HashMap();
        Map<String, String> imeiParameters = Reflection.getImeiParameters(this.adTraceConfig.context, logger);
        if (imeiParameters != null) {
            map.putAll(imeiParameters);
        }
        this.deviceInfo.b(this.adTraceConfig.context);
        addString(map, "android_uuid", this.activityStateCopy.g);
        addBoolean(map, "tracking_enabled", this.deviceInfo.c);
        addString(map, "gps_adid", this.deviceInfo.a);
        addString(map, "gps_adid_src", this.deviceInfo.b);
        if (!containsPlayIds(map)) {
            logger.warn("Google Advertising ID not detected, fallback to non Google Play identifiers will take place", new Object[0]);
            this.deviceInfo.a(this.adTraceConfig.context);
            addString(map, "mac_sha1", this.deviceInfo.e);
            addString(map, "mac_md5", this.deviceInfo.f);
            addString(map, "android_id", this.deviceInfo.g);
        }
        addString(map, "api_level", this.deviceInfo.q);
        addString(map, "app_secret", this.adTraceConfig.appSecret);
        addString(map, "app_token", this.adTraceConfig.appToken);
        addString(map, "app_version", this.deviceInfo.k);
        Boolean bool = Boolean.TRUE;
        addBoolean(map, "attribution_deeplink", bool);
        addDateInMilliseconds(map, "created_at", this.createdAt);
        addBoolean(map, "device_known", this.adTraceConfig.deviceKnown);
        addString(map, "device_name", this.deviceInfo.m);
        addString(map, "device_type", this.deviceInfo.l);
        addString(map, "environment", this.adTraceConfig.environment);
        addBoolean(map, "event_buffering_enabled", Boolean.valueOf(this.adTraceConfig.eventBufferingEnabled));
        addString(map, "fire_adid", Util.getFireAdvertisingId(contentResolver));
        addBoolean(map, "fire_tracking_enabled", Util.getFireTrackingEnabled(contentResolver));
        addBoolean(map, "needs_response_details", bool);
        addString(map, "os_name", this.deviceInfo.o);
        addString(map, "os_version", this.deviceInfo.p);
        addString(map, "package_name", this.deviceInfo.j);
        addString(map, "push_token", this.activityStateCopy.h);
        addString(map, "secret_id", this.adTraceConfig.secretId);
        checkDeviceIds(map);
        return map;
    }

    private Map<String, String> getInfoParameters(String str) {
        ContentResolver contentResolver = this.adTraceConfig.context.getContentResolver();
        HashMap map = new HashMap();
        Map<String, String> imeiParameters = Reflection.getImeiParameters(this.adTraceConfig.context, logger);
        if (imeiParameters != null) {
            map.putAll(imeiParameters);
        }
        this.deviceInfo.b(this.adTraceConfig.context);
        addString(map, "android_uuid", this.activityStateCopy.g);
        addBoolean(map, "tracking_enabled", this.deviceInfo.c);
        addString(map, "gps_adid", this.deviceInfo.a);
        addString(map, "gps_adid_src", this.deviceInfo.b);
        if (!containsPlayIds(map)) {
            logger.warn("Google Advertising ID not detected, fallback to non Google Play identifiers will take place", new Object[0]);
            this.deviceInfo.a(this.adTraceConfig.context);
            addString(map, "mac_sha1", this.deviceInfo.e);
            addString(map, "mac_md5", this.deviceInfo.f);
            addString(map, "android_id", this.deviceInfo.g);
        }
        addString(map, "app_secret", this.adTraceConfig.appSecret);
        addString(map, "app_token", this.adTraceConfig.appToken);
        Boolean bool = Boolean.TRUE;
        addBoolean(map, "attribution_deeplink", bool);
        addDateInMilliseconds(map, "created_at", this.createdAt);
        addBoolean(map, "device_known", this.adTraceConfig.deviceKnown);
        addString(map, "environment", this.adTraceConfig.environment);
        addBoolean(map, "event_buffering_enabled", Boolean.valueOf(this.adTraceConfig.eventBufferingEnabled));
        addString(map, "fire_adid", Util.getFireAdvertisingId(contentResolver));
        addBoolean(map, "fire_tracking_enabled", Util.getFireTrackingEnabled(contentResolver));
        addBoolean(map, "needs_response_details", bool);
        addString(map, "push_token", this.activityStateCopy.h);
        addString(map, "secret_id", this.adTraceConfig.secretId);
        addString(map, "source", str);
        checkDeviceIds(map);
        return map;
    }

    private Map<String, String> getSessionParameters(boolean z) {
        ContentResolver contentResolver = this.adTraceConfig.context.getContentResolver();
        HashMap map = new HashMap();
        Map<String, String> imeiParameters = Reflection.getImeiParameters(this.adTraceConfig.context, logger);
        if (imeiParameters != null) {
            map.putAll(imeiParameters);
        }
        if (!z) {
            addMapJson(map, Constants.CALLBACK_PARAMETERS, this.sessionParameters.callbackParameters);
            addMapJson(map, Constants.PARTNER_PARAMETERS, this.sessionParameters.partnerParameters);
        }
        this.deviceInfo.b(this.adTraceConfig.context);
        addString(map, "android_uuid", this.activityStateCopy.g);
        addBoolean(map, "tracking_enabled", this.deviceInfo.c);
        addString(map, "gps_adid", this.deviceInfo.a);
        addString(map, "gps_adid_src", this.deviceInfo.b);
        if (!containsPlayIds(map)) {
            logger.warn("Google Advertising ID not detected, fallback to non Google Play identifiers will take place", new Object[0]);
            this.deviceInfo.a(this.adTraceConfig.context);
            addString(map, "mac_sha1", this.deviceInfo.e);
            addString(map, "mac_md5", this.deviceInfo.f);
            addString(map, "android_id", this.deviceInfo.g);
        }
        addString(map, "api_level", this.deviceInfo.q);
        addString(map, "app_secret", this.adTraceConfig.appSecret);
        addString(map, "app_token", this.adTraceConfig.appToken);
        addString(map, "app_version", this.deviceInfo.k);
        Boolean bool = Boolean.TRUE;
        addBoolean(map, "attribution_deeplink", bool);
        addLong(map, "connectivity_type", Util.getConnectivityType(this.adTraceConfig.context));
        addString(map, "country", this.deviceInfo.s);
        addString(map, "cpu_type", this.deviceInfo.z);
        addDateInMilliseconds(map, "created_at", this.createdAt);
        addBoolean(map, "device_known", this.adTraceConfig.deviceKnown);
        addString(map, "device_manufacturer", this.deviceInfo.n);
        addString(map, "device_name", this.deviceInfo.m);
        addString(map, "device_type", this.deviceInfo.l);
        addString(map, "display_height", this.deviceInfo.x);
        addString(map, "display_width", this.deviceInfo.w);
        addString(map, "environment", this.adTraceConfig.environment);
        addBoolean(map, "event_buffering_enabled", Boolean.valueOf(this.adTraceConfig.eventBufferingEnabled));
        addString(map, "fb_id", this.deviceInfo.h);
        addString(map, "fire_adid", Util.getFireAdvertisingId(contentResolver));
        addBoolean(map, "fire_tracking_enabled", Util.getFireTrackingEnabled(contentResolver));
        addString(map, "hardware_name", this.deviceInfo.y);
        addString(map, "installed_at", this.deviceInfo.B);
        addString(map, "language", this.deviceInfo.r);
        addDuration(map, "last_interval", this.activityStateCopy.e);
        addString(map, "mcc", Util.getMcc(this.adTraceConfig.context));
        addString(map, "mnc", Util.getMnc(this.adTraceConfig.context));
        addBoolean(map, "needs_response_details", bool);
        addLong(map, "network_type", Util.getNetworkType(this.adTraceConfig.context));
        addString(map, "os_build", this.deviceInfo.A);
        addString(map, "os_name", this.deviceInfo.o);
        addString(map, "os_version", this.deviceInfo.p);
        addString(map, "package_name", this.deviceInfo.j);
        addString(map, "push_token", this.activityStateCopy.h);
        addString(map, "screen_density", this.deviceInfo.v);
        addString(map, "screen_format", this.deviceInfo.u);
        addString(map, "screen_size", this.deviceInfo.t);
        addString(map, "secret_id", this.adTraceConfig.secretId);
        addLong(map, "session_count", this.activityStateCopy.b);
        addDuration(map, "session_length", this.activityStateCopy.f);
        addLong(map, "subsession_count", this.activityStateCopy.c);
        addDuration(map, "time_spent", this.activityStateCopy.d);
        addString(map, "updated_at", this.deviceInfo.C);
        if (this.adTraceConfig.enableInstalledApps && this.sharedPreferencesManager.canSendingInstalledApps(System.currentTimeMillis())) {
            addString(map, "installed_apps", this.deviceInfo.D);
            this.sharedPreferencesManager.setLastInstalledAppsSendingTime(System.currentTimeMillis());
        }
        if (this.internalState.isEnableLocation() && this.sharedPreferencesManager.canSendingLocation(System.currentTimeMillis()) && this.adTraceLocation.getLongitude() != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && this.adTraceLocation.getLatitude() != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            addDouble(map, "latitude", Double.valueOf(this.adTraceLocation.getLatitude()));
            addDouble(map, "longitude", Double.valueOf(this.adTraceLocation.getLongitude()));
            this.sharedPreferencesManager.setLastLocationSendingTime(System.currentTimeMillis());
        }
        checkDeviceIds(map);
        return map;
    }

    public ActivityPackage buildAttributionPackage(String str) {
        Map<String, String> attributionParameters = getAttributionParameters(str);
        ActivityPackage defaultActivityPackage = getDefaultActivityPackage(ActivityKind.ATTRIBUTION);
        defaultActivityPackage.setPath("attribution");
        defaultActivityPackage.setSuffix("");
        defaultActivityPackage.setParameters(attributionParameters);
        return defaultActivityPackage;
    }

    public ActivityPackage buildClickPackage(String str) {
        Map<String, String> clickParameters = getClickParameters(str);
        ActivityPackage defaultActivityPackage = getDefaultActivityPackage(ActivityKind.CLICK);
        defaultActivityPackage.setPath("/sdk_click");
        defaultActivityPackage.setSuffix("");
        defaultActivityPackage.setClickTimeInMilliseconds(this.clickTimeInMilliseconds);
        defaultActivityPackage.setClickTimeInSeconds(this.clickTimeInSeconds);
        defaultActivityPackage.setInstallBeginTimeInSeconds(this.installBeginTimeInSeconds);
        defaultActivityPackage.setParameters(clickParameters);
        return defaultActivityPackage;
    }

    public ActivityPackage buildEventPackage(AdTraceEvent adTraceEvent, boolean z) {
        Map<String, String> eventParameters = getEventParameters(adTraceEvent, z);
        ActivityPackage defaultActivityPackage = getDefaultActivityPackage(ActivityKind.EVENT);
        defaultActivityPackage.setPath("/event");
        defaultActivityPackage.setSuffix(getEventSuffix(adTraceEvent));
        defaultActivityPackage.setParameters(eventParameters);
        if (z) {
            defaultActivityPackage.setCallbackParameters(adTraceEvent.callbackParameters);
            defaultActivityPackage.setPartnerParameters(adTraceEvent.partnerParameters);
        }
        return defaultActivityPackage;
    }

    public ActivityPackage buildGdprPackage() {
        Map<String, String> gdprParameters = getGdprParameters();
        ActivityPackage defaultActivityPackage = getDefaultActivityPackage(ActivityKind.GDPR);
        defaultActivityPackage.setPath("/gdpr_forget_device");
        defaultActivityPackage.setSuffix("");
        defaultActivityPackage.setParameters(gdprParameters);
        return defaultActivityPackage;
    }

    public ActivityPackage buildInfoPackage(String str) {
        Map<String, String> infoParameters = getInfoParameters(str);
        ActivityPackage defaultActivityPackage = getDefaultActivityPackage(ActivityKind.INFO);
        defaultActivityPackage.setPath("/sdk_info");
        defaultActivityPackage.setSuffix("");
        defaultActivityPackage.setParameters(infoParameters);
        return defaultActivityPackage;
    }

    public ActivityPackage buildSessionPackage(boolean z) {
        Map<String, String> sessionParameters = getSessionParameters(z);
        ActivityPackage defaultActivityPackage = getDefaultActivityPackage(ActivityKind.SESSION);
        defaultActivityPackage.setPath("/session");
        defaultActivityPackage.setSuffix("");
        defaultActivityPackage.setParameters(sessionParameters);
        return defaultActivityPackage;
    }

    public Map<String, String> getEventParameters(AdTraceEvent adTraceEvent, boolean z) {
        ContentResolver contentResolver = this.adTraceConfig.context.getContentResolver();
        HashMap map = new HashMap();
        Map<String, String> imeiParameters = Reflection.getImeiParameters(this.adTraceConfig.context, logger);
        if (imeiParameters != null) {
            map.putAll(imeiParameters);
        }
        if (!z) {
            addMapJson(map, Constants.CALLBACK_PARAMETERS, Util.mergeParameters(this.sessionParameters.callbackParameters, adTraceEvent.callbackParameters, "Callback"));
            addMapJson(map, Constants.PARTNER_PARAMETERS, Util.mergeParameters(this.sessionParameters.partnerParameters, adTraceEvent.partnerParameters, "Partner"));
        }
        this.deviceInfo.b(this.adTraceConfig.context);
        addString(map, "android_uuid", this.activityStateCopy.g);
        addBoolean(map, "tracking_enabled", this.deviceInfo.c);
        addString(map, "gps_adid", this.deviceInfo.a);
        addString(map, "gps_adid_src", this.deviceInfo.b);
        if (!containsPlayIds(map)) {
            logger.warn("Google Advertising ID not detected, fallback to non Google Play identifiers will take place", new Object[0]);
            this.deviceInfo.a(this.adTraceConfig.context);
            addString(map, "mac_sha1", this.deviceInfo.e);
            addString(map, "mac_md5", this.deviceInfo.f);
            addString(map, "android_id", this.deviceInfo.g);
        }
        addString(map, "api_level", this.deviceInfo.q);
        addString(map, "app_secret", this.adTraceConfig.appSecret);
        addString(map, "app_token", this.adTraceConfig.appToken);
        addString(map, "app_version", this.deviceInfo.k);
        Boolean bool = Boolean.TRUE;
        addBoolean(map, "attribution_deeplink", bool);
        addLong(map, "connectivity_type", Util.getConnectivityType(this.adTraceConfig.context));
        addString(map, "country", this.deviceInfo.s);
        addString(map, "cpu_type", this.deviceInfo.z);
        addDateInMilliseconds(map, "created_at", this.createdAt);
        addString(map, FirebaseAnalytics.Param.CURRENCY, adTraceEvent.currency);
        addBoolean(map, "device_known", this.adTraceConfig.deviceKnown);
        addString(map, "device_manufacturer", this.deviceInfo.n);
        addString(map, "device_name", this.deviceInfo.m);
        addString(map, "device_type", this.deviceInfo.l);
        addString(map, "display_height", this.deviceInfo.x);
        addString(map, "display_width", this.deviceInfo.w);
        addString(map, "environment", this.adTraceConfig.environment);
        addString(map, "event_callback_id", adTraceEvent.callbackId);
        addLong(map, "event_count", this.activityStateCopy.a);
        addBoolean(map, "event_buffering_enabled", Boolean.valueOf(this.adTraceConfig.eventBufferingEnabled));
        addString(map, "event_token", adTraceEvent.eventToken);
        addString(map, "event_value", adTraceEvent.eventValue);
        addString(map, "fb_id", this.deviceInfo.h);
        addString(map, "fire_adid", Util.getFireAdvertisingId(contentResolver));
        addBoolean(map, "fire_tracking_enabled", Util.getFireTrackingEnabled(contentResolver));
        addString(map, "hardware_name", this.deviceInfo.y);
        addString(map, "language", this.deviceInfo.r);
        addString(map, "mcc", Util.getMcc(this.adTraceConfig.context));
        addString(map, "mnc", Util.getMnc(this.adTraceConfig.context));
        addBoolean(map, "needs_response_details", bool);
        addLong(map, "network_type", Util.getNetworkType(this.adTraceConfig.context));
        addString(map, "os_build", this.deviceInfo.A);
        addString(map, "os_name", this.deviceInfo.o);
        addString(map, "os_version", this.deviceInfo.p);
        addString(map, "package_name", this.deviceInfo.j);
        addString(map, "push_token", this.activityStateCopy.h);
        addDouble(map, "revenue", adTraceEvent.revenue);
        addString(map, "screen_density", this.deviceInfo.v);
        addString(map, "screen_format", this.deviceInfo.u);
        addString(map, "screen_size", this.deviceInfo.t);
        addString(map, "secret_id", this.adTraceConfig.secretId);
        addLong(map, "session_count", this.activityStateCopy.b);
        addDuration(map, "session_length", this.activityStateCopy.f);
        addLong(map, "subsession_count", this.activityStateCopy.c);
        addDuration(map, "time_spent", this.activityStateCopy.d);
        checkDeviceIds(map);
        return map;
    }
}
