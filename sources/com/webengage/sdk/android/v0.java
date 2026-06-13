package com.webengage.sdk.android;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import defpackage.p12;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class v0 {
    private static Map<String, u0> a = new HashMap();

    private static synchronized u0 a(Context context, Intent intent) {
        ServiceInfo serviceInfo;
        ResolveInfo resolveInfoResolveService = context.getApplicationContext().getPackageManager().resolveService(intent, 0);
        if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null) {
            return null;
        }
        String str = serviceInfo.name;
        if (a.get(str) == null) {
            a.put(str, new u0(context, intent));
        }
        return a.get(str);
    }

    private static void a(Context context, Intent intent, BroadcastReceiver broadcastReceiver) {
        BroadcastReceiver.PendingResult pendingResultGoAsync = broadcastReceiver != null ? broadcastReceiver.goAsync() : null;
        u0 u0VarA = a(context.getApplicationContext(), intent);
        if (u0VarA != null) {
            u0VarA.a(intent, pendingResultGoAsync);
        }
    }

    public static void b(Context context, Intent intent, BroadcastReceiver broadcastReceiver) {
        String string;
        try {
            context.getApplicationContext().startService(intent);
        } catch (IllegalStateException e) {
            StringBuilder sbA = p12.a("Exception while starting service: ");
            sbA.append(e.toString());
            Logger.e("WebEngage", sbA.toString());
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    a(context, intent, broadcastReceiver);
                } catch (Exception unused) {
                    string = "Exception while connecting to service: " + intent;
                    Logger.e("WebEngage", string);
                }
            }
        } catch (Exception e2) {
            StringBuilder sbA2 = p12.a("Exception: ");
            sbA2.append(e2.toString());
            string = sbA2.toString();
            Logger.e("WebEngage", string);
        }
    }
}
