package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.content.Context;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import com.yandex.metrica.DoNotInline;
import defpackage.bq0;
import defpackage.g50;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(23)
@DoNotInline
public final class C0888zk {
    public static final C0888zk a = new C0888zk();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zk$a */
    public static final class a<T, R> implements Zm<SubscriptionManager, List<? extends SubscriptionInfo>> {
        public static final a a = new a();

        @Override // com.yandex.metrica.impl.ob.Zm
        public List<? extends SubscriptionInfo> a(SubscriptionManager subscriptionManager) {
            return subscriptionManager.getActiveSubscriptionInfoList();
        }
    }

    private C0888zk() {
    }

    public static final List<C0833xk> a(Context context) {
        List<SubscriptionInfo> list = (List) U2.a(a.a, context, "telephony_subscription_service", "getting active subcription info list", "SubscriptionManager");
        if (list == null) {
            return bq0.a;
        }
        ArrayList arrayList = new ArrayList(g50.s(list, 10));
        for (SubscriptionInfo subscriptionInfo : list) {
            Integer numA = U2.a(29) ? Ak.a(subscriptionInfo) : Integer.valueOf(subscriptionInfo.getMcc());
            Integer numB = U2.a(29) ? Ak.b(subscriptionInfo) : Integer.valueOf(subscriptionInfo.getMnc());
            boolean z = subscriptionInfo.getDataRoaming() == 1;
            CharSequence carrierName = subscriptionInfo.getCarrierName();
            arrayList.add(new C0833xk(numA, numB, z, carrierName != null ? carrierName.toString() : null));
        }
        return arrayList;
    }
}
