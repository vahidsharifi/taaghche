package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.telephony.SubscriptionInfo;
import com.yandex.metrica.DoNotInline;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(29)
@DoNotInline
public final class Ak {
    public static final Ak a = new Ak();

    private Ak() {
    }

    public static final Integer a(SubscriptionInfo subscriptionInfo) {
        return C0439i.b(subscriptionInfo.getMccString());
    }

    public static final Integer b(SubscriptionInfo subscriptionInfo) {
        return C0439i.b(subscriptionInfo.getMncString());
    }
}
