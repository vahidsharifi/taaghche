package io.adtrace.sdk;

import android.content.Context;
import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public String A;
    public String B;
    public String C;
    public String D;
    public String a;
    public String b;
    public Boolean c;
    public boolean d = false;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;
    public String t;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public String z;

    /* JADX WARN: Can't wrap try/catch for region: R(30:0|2|(2:86|3)|6|(1:13)(1:(1:12)(1:11))|14|(1:(1:(1:(1:19)(1:20))(1:21))(1:22))(1:23)|24|(2:26|(1:28)(1:29))|30|(1:32)(2:33|(1:35)(2:36|(1:38)(1:39)))|40|(1:43)|44|(2:83|45)|(2:48|(1:50)(14:51|54|(1:60)(1:59)|61|(5:64|(1:66)(1:67)|(2:69|89)(1:90)|70|62)|88|71|81|72|75|84|76|77|78))(1:47)|53|54|(2:56|60)(0)|61|(1:62)|88|71|81|72|75|84|76|77|78) */
    /* JADX WARN: Can't wrap try/catch for region: R(31:0|2|(2:86|3)|6|(1:13)(1:(1:12)(1:11))|14|(1:(1:(1:(1:19)(1:20))(1:21))(1:22))(1:23)|24|(2:26|(1:28)(1:29))|30|(1:32)(2:33|(1:35)(2:36|(1:38)(1:39)))|40|(1:43)|44|83|45|(2:48|(1:50)(14:51|54|(1:60)(1:59)|61|(5:64|(1:66)(1:67)|(2:69|89)(1:90)|70|62)|88|71|81|72|75|84|76|77|78))(1:47)|53|54|(2:56|60)(0)|61|(1:62)|88|71|81|72|75|84|76|77|78) */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x017e, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a(android.content.Context r18, java.lang.String r19) {
        /*
            Method dump skipped, instruction units count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adtrace.sdk.a.<init>(android.content.Context, java.lang.String):void");
    }

    public final void a(Context context) {
        if (this.d) {
            return;
        }
        if (!Util.checkPermission(context, "android.permission.ACCESS_WIFI_STATE")) {
            AdTraceFactory.getLogger().warn("Missing permission: ACCESS_WIFI_STATE", new Object[0]);
        }
        String macAddress = Util.getMacAddress(context);
        this.e = macAddress == null ? null : Util.sha1(macAddress);
        this.f = macAddress != null ? Util.md5(macAddress.replaceAll(":", "")) : null;
        this.g = Util.getAndroidId(context);
        this.d = true;
    }

    public final void b(Context context) {
        String gpsAdid;
        this.b = null;
        int i = 0;
        while (true) {
            if (i >= 3) {
                break;
            }
            try {
                gpsAdid = GooglePlayServicesClient.getGooglePlayServicesInfo(context).getGpsAdid();
                this.a = gpsAdid;
            } catch (Exception unused) {
            }
            if (gpsAdid != null) {
                this.b = NotificationCompat.CATEGORY_SERVICE;
                break;
            }
            String playAdId = Util.getPlayAdId(context);
            this.a = playAdId;
            if (playAdId != null) {
                this.b = "library";
                break;
            }
            i++;
        }
        for (int i2 = 0; i2 < 3; i2++) {
            try {
                Boolean boolIsTrackingEnabled = GooglePlayServicesClient.getGooglePlayServicesInfo(context).isTrackingEnabled();
                this.c = boolIsTrackingEnabled;
                if (boolIsTrackingEnabled != null) {
                    return;
                }
            } catch (Exception unused2) {
            }
            Boolean boolIsPlayTrackingEnabled = Util.isPlayTrackingEnabled(context);
            this.c = boolIsPlayTrackingEnabled;
            if (boolIsPlayTrackingEnabled != null) {
                return;
            }
        }
    }
}
