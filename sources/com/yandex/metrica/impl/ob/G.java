package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import com.yandex.metrica.DoNotInline;
import com.yandex.metrica.impl.ob.H;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(28)
@DoNotInline
public final class G {
    public static final G a = new G();

    public static final class a<T, R> implements Zm<UsageStatsManager, H.a> {
        public final /* synthetic */ D a;

        public a(D d) {
            this.a = d;
        }

        @Override // com.yandex.metrica.impl.ob.Zm
        public H.a a(UsageStatsManager usageStatsManager) {
            D d = this.a;
            int appStandbyBucket = usageStatsManager.getAppStandbyBucket();
            d.getClass();
            if (U2.a(28)) {
                if (U2.a(30) && appStandbyBucket == 45) {
                    return H.a.RESTRICTED;
                }
                if (appStandbyBucket == 10) {
                    return H.a.ACTIVE;
                }
                if (appStandbyBucket == 20) {
                    return H.a.WORKING_SET;
                }
                if (appStandbyBucket == 30) {
                    return H.a.FREQUENT;
                }
                if (appStandbyBucket == 40) {
                    return H.a.RARE;
                }
            }
            return null;
        }
    }

    public static final class b<T, R> implements Zm<ActivityManager, Boolean> {
        public static final b a = new b();

        @Override // com.yandex.metrica.impl.ob.Zm
        public Boolean a(ActivityManager activityManager) {
            return Boolean.valueOf(activityManager.isBackgroundRestricted());
        }
    }

    private G() {
    }

    public static final H a(Context context, D d) {
        return new H((H.a) U2.a(new a(d), context, "usagestats", "getting app standby bucket", "usageStatsManager"), (Boolean) U2.a(b.a, context, "activity", "getting is background restricted", "activityManager"));
    }
}
