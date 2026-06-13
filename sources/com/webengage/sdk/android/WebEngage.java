package com.webengage.sdk.android;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import androidx.work.PeriodicWorkRequest;
import com.webengage.sdk.android.PushChannelConfiguration;
import com.webengage.sdk.android.WebEngageConfig;
import com.webengage.sdk.android.actions.database.ReportingStrategy;
import com.webengage.sdk.android.actions.render.CallToAction;
import com.webengage.sdk.android.actions.render.PushNotificationData;
import com.webengage.sdk.android.actions.rules.RuleExecutor;
import com.webengage.sdk.android.callbacks.CustomPushRender;
import com.webengage.sdk.android.callbacks.CustomPushRerender;
import com.webengage.sdk.android.callbacks.InAppNotificationCallbacks;
import com.webengage.sdk.android.callbacks.LifeCycleCallbacks;
import com.webengage.sdk.android.callbacks.PushNotificationCallbacks;
import com.webengage.sdk.android.callbacks.StateChangeCallbacks;
import com.webengage.sdk.android.s;
import com.webengage.sdk.android.utils.Provider;
import defpackage.p12;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class WebEngage extends AbstractWebEngage {
    private static Context a = null;
    private static j b = null;
    private static WebEngageConfig c = null;
    private static volatile AbstractWebEngage d = null;
    private static z e = null;
    private static final Object f = new Object();
    private static boolean g = false;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LocationTrackingStrategy.values().length];
            a = iArr;
            try {
                iArr[LocationTrackingStrategy.ACCURACY_BEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[LocationTrackingStrategy.ACCURACY_CITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[LocationTrackingStrategy.ACCURACY_COUNTRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[LocationTrackingStrategy.DISABLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private WebEngage(android.content.Context r12) {
        /*
            Method dump skipped, instruction units count: 742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.WebEngage.<init>(android.content.Context):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.webengage.sdk.android.WebEngageConfig a(com.webengage.sdk.android.WebEngageConfig r3, com.webengage.sdk.android.WebEngageConfig r4, com.webengage.sdk.android.j r5) {
        /*
            Method dump skipped, instruction units count: 534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.WebEngage.a(com.webengage.sdk.android.WebEngageConfig, com.webengage.sdk.android.WebEngageConfig, com.webengage.sdk.android.j):com.webengage.sdk.android.WebEngageConfig");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(android.content.Context r8) {
        /*
            r7 = this;
            java.lang.String r0 = "WebEngage"
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L5c
            r2 = 24
            java.lang.String r3 = "webengage_volatile_prefs.txt"
            java.lang.String r4 = "webengage_prefs.txt"
            r5 = 0
            r6 = 1
            if (r1 < r2) goto L1b
            boolean r1 = r8.deleteSharedPreferences(r4)     // Catch: java.lang.Exception -> L5c
            boolean r2 = r8.deleteSharedPreferences(r3)     // Catch: java.lang.Exception -> L5c
            if (r2 != 0) goto L32
            if (r1 == 0) goto L30
            goto L32
        L1b:
            com.webengage.sdk.android.Analytics r1 = r7.analytics()     // Catch: java.lang.Exception -> L5c
            com.webengage.sdk.android.f r1 = r1.a()     // Catch: java.lang.Exception -> L5c
            boolean r2 = r1.a(r4)     // Catch: java.lang.Exception -> L5c
            boolean r1 = r1.a(r3)     // Catch: java.lang.Exception -> L5c
            if (r1 != 0) goto L32
            if (r2 == 0) goto L30
            goto L32
        L30:
            r1 = 0
            goto L33
        L32:
            r1 = 1
        L33:
            boolean r2 = com.webengage.sdk.android.actions.database.i.a(r8)     // Catch: java.lang.Exception -> L5c
            if (r2 != 0) goto L3e
            if (r1 == 0) goto L3c
            goto L3e
        L3c:
            r1 = 0
            goto L3f
        L3e:
            r1 = 1
        L3f:
            boolean r2 = com.webengage.sdk.android.actions.database.y.a(r8)     // Catch: java.lang.Exception -> L5c
            if (r2 != 0) goto L4a
            if (r1 == 0) goto L48
            goto L4a
        L48:
            r1 = 0
            goto L4b
        L4a:
            r1 = 1
        L4b:
            boolean r8 = com.webengage.sdk.android.utils.m.b.a(r8)     // Catch: java.lang.Exception -> L5c
            if (r8 != 0) goto L53
            if (r1 == 0) goto L54
        L53:
            r5 = 1
        L54:
            if (r5 == 0) goto L62
            java.lang.String r8 = "Deleted all saved data"
            com.webengage.sdk.android.Logger.w(r0, r8)     // Catch: java.lang.Exception -> L5c
            goto L62
        L5c:
            r8 = move-exception
            java.lang.String r1 = "Some error occurred while clearing data"
            com.webengage.sdk.android.Logger.e(r0, r1, r8)
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.WebEngage.a(android.content.Context):void");
    }

    private void a(Map<String, Object> map) {
        startService(o.a(g0.b, k.b("gcm_registered", null, map, null, a), a), a);
    }

    public static WebEngageConfig b(Context context) {
        Object obj;
        WebEngageConfig.Builder builder = new WebEngageConfig.Builder();
        Bundle bundleC = com.webengage.sdk.android.utils.l.c(context);
        if (bundleC != null) {
            if (bundleC.containsKey("com.webengage.sdk.android.environment")) {
                builder.a(bundleC.getString("com.webengage.sdk.android.environment"));
            }
            if (bundleC.containsKey("com.webengage.sdk.android.alternate_interface_id")) {
                builder.a(bundleC.getBoolean("com.webengage.sdk.android.alternate_interface_id"));
            }
            if (bundleC.containsKey("com.webengage.sdk.android.small_icon")) {
                builder.setPushSmallIcon(bundleC.getInt("com.webengage.sdk.android.small_icon"));
            }
            if (bundleC.containsKey("com.webengage.sdk.android.large_icon")) {
                builder.setPushLargeIcon(bundleC.getInt("com.webengage.sdk.android.large_icon"));
            }
            if (bundleC.containsKey("com.webengage.sdk.android.accent_color")) {
                builder.setPushAccentColor(bundleC.getInt("com.webengage.sdk.android.accent_color"));
            }
            String string = bundleC.containsKey("com.webengage.sdk.android.push.channel.name") ? bundleC.getString("com.webengage.sdk.android.push.channel.name") : "Marketing";
            int i = bundleC.containsKey("com.webengage.sdk.android.push.channel.importance") ? bundleC.getInt("com.webengage.sdk.android.push.channel.importance") : 3;
            PushChannelConfiguration.Builder builder2 = new PushChannelConfiguration.Builder();
            builder2.setNotificationChannelName(string);
            builder2.setNotificationChannelImportance(i);
            if (bundleC.containsKey("com.webengage.sdk.android.push.channel.description")) {
                builder2.setNotificationChannelDescription(bundleC.getString("com.webengage.sdk.android.push.channel.description"));
            }
            if (bundleC.containsKey("com.webengage.sdk.android.push.channel.group")) {
                builder2.setNotificationChannelGroup(bundleC.getString("com.webengage.sdk.android.push.channel.group"));
            }
            if (bundleC.containsKey("com.webengage.sdk.android.push.channel.light_color")) {
                builder2.setNotificationChannelLightColor(bundleC.getInt("com.webengage.sdk.android.push.channel.light_color"));
            }
            if (bundleC.containsKey("com.webengage.sdk.android.push.channel.lock_screen_visibility")) {
                builder2.setNotificationChannelLockScreenVisibility(bundleC.getInt("com.webengage.sdk.android.push.channel.lock_screen_visibility"));
            }
            if (bundleC.containsKey("com.webengage.sdk.android.push.channel.show_badge")) {
                builder2.setNotificationChannelShowBadge(bundleC.getBoolean("com.webengage.sdk.android.push.channel.show_badge"));
            }
            if (bundleC.containsKey("com.webengage.sdk.android.push.channel.sound")) {
                builder2.setNotificationChannelSound(bundleC.getString("com.webengage.sdk.android.push.channel.sound"));
            }
            if (bundleC.containsKey("com.webengage.sdk.android.push.channel.vibration")) {
                builder2.setNotificationChannelVibration(bundleC.getBoolean("com.webengage.sdk.android.push.channel.vibration"));
            }
            PushChannelConfiguration pushChannelConfigurationBuild = builder2.build();
            if (pushChannelConfigurationBuild != null) {
                builder.setDefaultPushChannelConfiguration(pushChannelConfigurationBuild);
            }
            if (bundleC.containsKey("com.webengage.sdk.android.location_tracking")) {
                builder.setLocationTracking(bundleC.getBoolean("com.webengage.sdk.android.location_tracking"));
            }
            if (bundleC.containsKey("com.webengage.sdk.android.auto_gcm_registration")) {
                builder.setAutoGCMRegistrationFlag(bundleC.getBoolean("com.webengage.sdk.android.auto_gcm_registration"));
            }
            if (bundleC.containsKey("com.webengage.sdk.android.project_number")) {
                Object obj2 = bundleC.get("com.webengage.sdk.android.project_number");
                if (obj2 instanceof String) {
                    String str = (String) obj2;
                    if (str.length() > 0) {
                        builder.setGCMProjectNumber(str.substring(1));
                    }
                }
            }
            if (bundleC.containsKey("com.webengage.sdk.android.key") && (obj = bundleC.get("com.webengage.sdk.android.key")) != null) {
                builder.setWebEngageKey(obj.toString());
            }
            if (bundleC.containsKey("com.webengage.sdk.android.debug")) {
                builder.setDebugMode(bundleC.getBoolean("com.webengage.sdk.android.debug"));
            }
            if (bundleC.containsKey("com.webengage.sdk.android.crash_tracking")) {
                builder.b(bundleC.getBoolean("com.webengage.sdk.android.crash_tracking"));
            }
        }
        return builder.build();
    }

    public static void engage(Context context) {
        engage(context, null);
    }

    public static void engage(Context context, WebEngageConfig webEngageConfig) {
        Queue<f0> queueA;
        if (context == null) {
            throw new IllegalArgumentException("Context found null while initializing WebEngage SDK");
        }
        if (d == null) {
            synchronized (f) {
                if (d == null) {
                    g = true;
                    a = context.getApplicationContext();
                    b = new j(a);
                    try {
                        Logger.setLogLevel(-1);
                        WebEngageConfig webEngageConfigA = a(b(a), webEngageConfig, b);
                        c = webEngageConfigA;
                        if (webEngageConfigA.getDebugMode()) {
                            Logger.setLogLevel(1);
                        } else {
                            Logger.setLogLevel(-1);
                        }
                        Logger.d("WebEngage", "Initializing WebEngage SDK");
                        if (c.isValid(a)) {
                            d = new WebEngage(a);
                        } else {
                            d = new p0(c);
                            Logger.e("WebEngage", "Invalid WebEngage config");
                            Logger.e("WebEngage", "WebEngage Initialization failed");
                        }
                        try {
                            z zVar = e;
                            if (zVar != null && (queueA = zVar.a()) != null && queueA.size() > 0) {
                                Logger.d("WebEngage", "Executing tasks that have been submitted before webengage initialization, count: " + queueA.size());
                                while (!queueA.isEmpty()) {
                                    f0 f0VarPoll = queueA.poll();
                                    if (f0VarPoll != null) {
                                        if (f0VarPoll instanceof q0) {
                                            ((q0) f0VarPoll).a(d);
                                        } else if (f0VarPoll instanceof g) {
                                            ((g) f0VarPoll).a(c.a(a));
                                        } else if (f0VarPoll instanceof o0) {
                                            Context context2 = a;
                                            ((o0) f0VarPoll).a(k0.a(context2, c.a(context2)));
                                        }
                                    }
                                }
                            }
                        } catch (Exception e2) {
                            Logger.e("WebEngage", "Some error occurred while executing all queued tasks: " + e2.toString());
                        }
                    } catch (Exception e3) {
                        Logger.e("WebEngage", "Some Error occurred during initialization : " + e3.toString());
                        Logger.e("WebEngage", "WebEngage Initialization Failed");
                    }
                }
            }
        }
    }

    public static AbstractWebEngage get() {
        synchronized (f) {
            if (d != null) {
                return d;
            }
            if (!g) {
                Logger.d("WebEngage", "Returning queued implementation of WebEngage");
                if (e == null) {
                    e = new z(new WebEngageConfig.Builder().build());
                }
                return e;
            }
            Logger.d("WebEngage", "Returning no-op implementation of WebEngage");
            if (c == null) {
                c = new WebEngageConfig.Builder().build();
            }
            d = new p0(c);
            return d;
        }
    }

    public static Context getApplicationContext() {
        return a;
    }

    public static boolean isEngaged() {
        boolean z;
        synchronized (f) {
            z = g && d != null && (d instanceof WebEngage);
        }
        return z;
    }

    public static void registerCustomPushRenderCallback(CustomPushRender customPushRender) {
        i.a(customPushRender);
    }

    public static void registerCustomPushRerenderCallback(CustomPushRerender customPushRerender) {
        i.a(customPushRerender);
    }

    public static void registerInAppNotificationCallback(InAppNotificationCallbacks inAppNotificationCallbacks) {
        i.a(inAppNotificationCallbacks);
    }

    public static void registerLifeCycleCallback(LifeCycleCallbacks lifeCycleCallbacks) {
        i.b(lifeCycleCallbacks);
    }

    public static void registerPushNotificationCallback(PushNotificationCallbacks pushNotificationCallbacks) {
        i.a(pushNotificationCallbacks);
    }

    public static void registerStateChangeCallback(StateChangeCallbacks stateChangeCallbacks) {
        if (isEngaged()) {
            i.a(stateChangeCallbacks, c.a(a), a);
        } else {
            i.a(stateChangeCallbacks, null, null);
        }
    }

    public static void startService(Intent intent, Context context) {
        startService(intent, context, null);
    }

    public static void startService(Intent intent, Context context, BroadcastReceiver broadcastReceiver) {
        if (context == null || intent == null) {
            Logger.e("WebEngage", "Invalid Parameters to start a service");
        } else {
            v0.b(context, intent, broadcastReceiver);
        }
    }

    public static void unregisterInAppNotificationCallback(InAppNotificationCallbacks inAppNotificationCallbacks) {
        i.b(inAppNotificationCallbacks);
    }

    public static void unregisterLifeCycleCallback(LifeCycleCallbacks lifeCycleCallbacks) {
        i.c(lifeCycleCallbacks);
    }

    public static void unregisterPushNotificationCallback(PushNotificationCallbacks pushNotificationCallbacks) {
        i.b(pushNotificationCallbacks);
    }

    public static void unregisterStateChangeCallback(StateChangeCallbacks stateChangeCallbacks) {
        i.a(stateChangeCallbacks);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void a(BroadcastReceiver broadcastReceiver) {
        startService(o.a(g0.o, null, a), a, broadcastReceiver);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void a(Intent intent) {
        startService(o.a(g0.c, intent.getExtras(), a), a);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void a(Intent intent, BroadcastReceiver broadcastReceiver) {
        PushNotificationData pushNotificationData;
        Intent intentA;
        boolean zOnPushNotificationActionClicked;
        CallToAction callToActionById;
        if (intent != null) {
            try {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    if (extras.containsKey("hashed_notification_id")) {
                        try {
                            pushNotificationData = new PushNotificationData(new JSONObject(analytics().a().c(extras.getString("id"))), a);
                        } catch (JSONException e2) {
                            Logger.e("WebEngage", "Exception while getting push notification data from sharedprefs", e2);
                            analytics().b(e2);
                            pushNotificationData = null;
                        }
                        if (!extras.containsKey("notification_main_intent")) {
                            if (pushNotificationData != null) {
                                HashMap map = new HashMap();
                                map.put("id", pushNotificationData.getVariationId());
                                map.put("experiment_id", pushNotificationData.getExperimentId());
                                if (extras.containsKey("call_to_action")) {
                                    map.put("call_to_action", extras.getString("call_to_action"));
                                }
                                HashMap map2 = new HashMap();
                                map2.put("amplified", Boolean.valueOf(pushNotificationData.isAmplified()));
                                analytics().a(k.b("push_notification_close", map, map2, null, a));
                                i.a(a).onPushNotificationDismissed(a, pushNotificationData);
                                return;
                            }
                            return;
                        }
                        boolean z = extras.getBoolean("dismiss_flag", true);
                        if (z) {
                            ((NotificationManager) a.getSystemService("notification")).cancel(extras.getInt("hashed_notification_id", -1));
                        }
                        if (Build.VERSION.SDK_INT < 31) {
                            a.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                        }
                        String string = extras.containsKey("event") ? extras.getString("event") : "push_notification_click";
                        HashMap map3 = new HashMap();
                        map3.put("id", extras.getString("id"));
                        map3.put("call_to_action", extras.getString("call_to_action"));
                        map3.put("experiment_id", extras.getString("experiment_id"));
                        HashMap map4 = new HashMap();
                        map4.put("dismiss_flag", Boolean.valueOf(z));
                        Map mapA = com.webengage.sdk.android.utils.l.a(extras.getBundle("event_data"));
                        if (pushNotificationData != null) {
                            if (mapA == null) {
                                mapA = new HashMap();
                            }
                            mapA.put("amplified", Boolean.valueOf(pushNotificationData.isAmplified()));
                        }
                        analytics().a(k.b(string, map3, mapA, map4, a));
                        boolean z2 = false;
                        if (pushNotificationData != null) {
                            if (extras.getBoolean("notification_main_intent")) {
                                zOnPushNotificationActionClicked = i.a(a).onPushNotificationClicked(a, pushNotificationData);
                            } else if (extras.getBoolean("notification_main_intent")) {
                                zOnPushNotificationActionClicked = false;
                            } else {
                                if ("push_notification_rating_submitted".equals(string)) {
                                    pushNotificationData.getRatingV1().setRateValue(((Integer) mapA.get("we_wk_rating")).intValue());
                                }
                                zOnPushNotificationActionClicked = i.a(a).onPushNotificationActionClicked(a, pushNotificationData, extras.getString("call_to_action"));
                            }
                            if (!zOnPushNotificationActionClicked && com.webengage.sdk.android.utils.i.b()) {
                                String string2 = extras.getString("call_to_action");
                                com.webengage.sdk.android.utils.i.a("com.webengage.cordova.WebEngagePlugin", "handlePushClick", new Class[]{String.class, Bundle.class}, new Object[]{(string2 == null || (callToActionById = pushNotificationData.getCallToActionById(string2)) == null) ? null : callToActionById.getAction(), pushNotificationData.getCustomData()});
                            }
                            z2 = zOnPushNotificationActionClicked;
                        }
                        if (z2) {
                            return;
                        } else {
                            intentA = o.a(g0.f, intent, a);
                        }
                    } else {
                        intentA = o.a(g0.f, intent, a);
                    }
                    startService(intentA, a, broadcastReceiver);
                }
            } catch (Exception e3) {
                Logger.e("WebEngage", "Exception while handling notification click/close", e3);
            }
        }
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void a(Location location, BroadcastReceiver broadcastReceiver) {
        HashMap map = new HashMap();
        map.put("latitude", Double.valueOf(location.getLatitude()));
        map.put("longitude", Double.valueOf(location.getLongitude()));
        startService(o.a(g0.b, k.b("user_update_geo_info", map, null, null, a), a), a, broadcastReceiver);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void a(s.a aVar, BroadcastReceiver broadcastReceiver) {
        if (aVar != null) {
            HashMap map = new HashMap();
            map.put("geofence_id", aVar.a());
            map.put("transition_type", Integer.valueOf(aVar.c()));
            if (aVar.b() != null) {
                map.put("latitude", Double.valueOf(aVar.b().getLatitude()));
                map.put("longitude", Double.valueOf(aVar.b().getLongitude()));
            }
            startService(o.a(g0.b, k.b("geofence_transition", map, null, null, a), a), a, broadcastReceiver);
        }
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public Analytics analytics() {
        return c.a(a);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void b(BroadcastReceiver broadcastReceiver) {
        startService(o.a(g0.d, null, a), a, broadcastReceiver);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void b(Intent intent) {
        HashMap map = new HashMap();
        map.put("value", Boolean.TRUE);
        startService(o.a(g0.h, k.b("we_wk_leave_intent", null, map, null, a), a), a);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void b(Intent intent, BroadcastReceiver broadcastReceiver) {
        long longExtra = intent.getLongExtra("delay_value", 0L);
        HashMap map = new HashMap();
        map.put("value", Long.valueOf(longExtra + 1));
        startService(o.a(g0.h, k.b("we_wk_page_delay", null, map, null, a), a), a, broadcastReceiver);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void c(BroadcastReceiver broadcastReceiver) {
        startService(o.a(g0.n, null, a), a, broadcastReceiver);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void c(Intent intent) {
        Map<String, Object> mapA;
        Map<String, Object> mapA2;
        HashMap map;
        Bundle extras = intent.getExtras();
        if (extras != null) {
            String string = extras.getString("id");
            String string2 = extras.getString("experiment_id");
            map = new HashMap();
            map.put("id", string);
            map.put("experiment_id", string2);
            mapA2 = com.webengage.sdk.android.utils.l.a(extras.getBundle("event_data"));
            mapA = com.webengage.sdk.android.utils.l.a(extras.getBundle("extra_data"));
        } else {
            mapA = null;
            mapA2 = null;
            map = null;
        }
        startService(o.a(g0.h, k.b("we_wk_push_notification_rerender", map, mapA2, mapA, a), a), a, null);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void c(Intent intent, BroadcastReceiver broadcastReceiver) {
        long longExtra = intent.getLongExtra("delay_value", 0L);
        HashMap map = new HashMap();
        map.put("value", Long.valueOf(longExtra + 1));
        startService(o.a(g0.h, k.b("we_wk_session_delay", null, map, null, a), a), a, broadcastReceiver);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void d(BroadcastReceiver broadcastReceiver) {
        startService(o.a(g0.m, null, a), a, broadcastReceiver);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void e(BroadcastReceiver broadcastReceiver) {
        Intent intent = new Intent(a, (Class<?>) ExecutorService.class);
        intent.putExtra("action_name", 1);
        startService(intent, a, broadcastReceiver);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void f(BroadcastReceiver broadcastReceiver) {
        startService(o.a(g0.l, null, a), a, broadcastReceiver);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void filterCustomEvents(boolean z) {
        c = c.getCurrentState().c(z).build();
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public WebEngageConfig getWebEngageConfig() {
        return c;
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void receive(Intent intent) {
        if (intent == null) {
            Logger.e("WebEngage", "Push intent is null");
        } else {
            a(intent);
        }
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void receive(Bundle bundle) {
        if (bundle == null) {
            Logger.e("WebEngage", "Push bundle is null");
            return;
        }
        Intent intent = new Intent();
        intent.putExtras(bundle);
        receive(intent);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void receive(Map<String, String> map) {
        if (map == null) {
            Logger.e("WebEngage", "Push data is null");
            return;
        }
        Bundle bundleA = com.webengage.sdk.android.utils.l.a(map);
        if (bundleA != null) {
            receive(bundleA);
        }
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public RuleExecutor ruleExecutor() {
        return com.webengage.sdk.android.actions.rules.h.b();
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setEventReportingStrategy(ReportingStrategy reportingStrategy) {
        if (reportingStrategy == null) {
            Logger.e("WebEngage", "Reporting Strategy is null");
        } else {
            c = c.getCurrentState().setEventReportingStrategy(reportingStrategy).build();
            b.a(reportingStrategy);
        }
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setEveryActivityIsScreen(boolean z) {
        c = c.getCurrentState().setEveryActivityIsScreen(z).build();
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setHuaweiRegistrationID(String str) {
        if (str == null || str.isEmpty()) {
            Logger.e("WebEngage", "Invalid Huawei Token");
            return;
        }
        if (str.equals(analytics().a().e())) {
            return;
        }
        analytics().a().e(str);
        HashMap map = new HashMap();
        map.put("gcm_regId", str);
        map.put("provider", Provider.HW.name());
        a(map);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setLocationTracking(boolean z) {
        WebEngageConfig webEngageConfig = c;
        if (webEngageConfig == null) {
            return;
        }
        try {
            c = webEngageConfig.getCurrentState().setLocationTracking(z).build();
            if (z) {
                q.a(a).a(10800000L, 3600000L, 20000.0f, 104);
            } else {
                q.a(a).b();
            }
            b.a(z);
        } catch (Exception e2) {
            StringBuilder sbA = p12.a("Some error occurred during changing location tracking flag : ");
            sbA.append(e2.toString());
            Logger.e("WebEngage", sbA.toString());
        }
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setLocationTrackingStrategy(LocationTrackingStrategy locationTrackingStrategy) {
        WebEngageConfig webEngageConfig = c;
        if (webEngageConfig == null || locationTrackingStrategy == null) {
            return;
        }
        try {
            c = webEngageConfig.getCurrentState().setLocationTrackingStrategy(locationTrackingStrategy).build();
            int i = a.a[locationTrackingStrategy.ordinal()];
            if (i == 1) {
                q.a(a).a(PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS, 300000L, 1000.0f, 100);
            } else if (i == 2) {
                q.a(a).a(10800000L, 3600000L, 20000.0f, 104);
            } else if (i == 3) {
                q.a(a).a(43200000L, 43200000L, 100000.0f, 104);
            } else if (i == 4) {
                q.a(a).b();
            }
            b.a(locationTrackingStrategy);
        } catch (Exception e2) {
            StringBuilder sbA = p12.a("Some error occurred while setting location tracking strategy: ");
            sbA.append(e2.toString());
            Logger.e("WebEngage", sbA.toString());
        }
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setLogLevel(int i) {
        Logger.setLogLevel(i);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setRegistrationID(String str) {
        setRegistrationID(str, null);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setRegistrationID(String str, String str2) {
        if (str == null || str.isEmpty()) {
            Logger.e("WebEngage", "Invalid GCM Parameters");
            return;
        }
        if (str.equals(analytics().a().h())) {
            return;
        }
        analytics().a().f(str);
        c = c.getCurrentState().setGCMProjectNumber(str2).build();
        HashMap map = new HashMap();
        map.put("gcm_regId", str);
        if (str2 != null) {
            map.put("gcm_project_number", str2);
        }
        map.put("provider", Provider.FCM.name());
        a(map);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setXiaomiRegistrationID(String str) {
        if (str == null || str.isEmpty()) {
            Logger.e("WebEngage", "Invalid Xiaomi Token");
            return;
        }
        if (str.equals(analytics().a().p())) {
            return;
        }
        analytics().a().h(str);
        HashMap map = new HashMap();
        map.put("gcm_regId", str);
        map.put("provider", Provider.MI.name());
        a(map);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public User user() {
        return k0.a(a, analytics());
    }
}
