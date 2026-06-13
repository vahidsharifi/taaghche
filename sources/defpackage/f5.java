package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.analytics.HitBuilders;
import com.google.android.gms.analytics.Tracker;
import com.google.android.gms.analytics.ecommerce.Promotion;

/* JADX INFO: loaded from: classes2.dex */
public final class f5 {
    public static f5 c;
    public Context a;
    public Tracker b;

    public f5(Context context) {
        this.a = context;
    }

    public static f5 a(Context context) {
        if (c == null) {
            c = new f5(context);
        }
        return c;
    }

    public final void b(String str, String str2, int i, String str3, String str4, String str5, String str6) {
        Tracker tracker;
        Promotion name = new Promotion().setId(str).setName(str2);
        StringBuilder sbE = v1.e(str3, "|");
        sbE.append(Integer.toString(i));
        HitBuilders.EventBuilder label = ((HitBuilders.EventBuilder) ((HitBuilders.EventBuilder) new HitBuilders.EventBuilder().addPromotion(name.setPosition(sbE.toString()))).setPromotionAction("click")).setCategory(str4).setAction(str5).setLabel(str6);
        synchronized (this) {
            if (this.b == null) {
                Tracker trackerNewTracker = GoogleAnalytics.getInstance(this.a).newTracker((String) null);
                this.b = trackerNewTracker;
                trackerNewTracker.enableAdvertisingIdCollection(true);
                int i2 = 0;
                this.b.enableAutoActivityTracking(false);
                this.b.enableExceptionReporting(true);
                try {
                    i2 = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                }
                this.b.setAppVersion(i2 + "");
                this.b.setSampleRate(100.0d);
            }
            tracker = this.b;
        }
        tracker.send(label.build());
        Integer.toString(i);
    }
}
