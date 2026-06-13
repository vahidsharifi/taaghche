package com.yandex.metrica.impl.ob;

import com.android.billingclient.api.SkuDetails;
import defpackage.iy3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0513l {
    public static final C0513l a = new C0513l();

    private C0513l() {
    }

    private final int b(SkuDetails skuDetails) {
        String freeTrialPeriod = skuDetails.getFreeTrialPeriod();
        defpackage.kb.e(freeTrialPeriod, "skuDetails.freeTrialPeriod");
        if (freeTrialPeriod.length() == 0) {
            return skuDetails.getIntroductoryPriceCycles();
        }
        return 1;
    }

    private final iy3 c(SkuDetails skuDetails) {
        String freeTrialPeriod = skuDetails.getFreeTrialPeriod();
        defpackage.kb.e(freeTrialPeriod, "skuDetails.freeTrialPeriod");
        return freeTrialPeriod.length() == 0 ? iy3.a(skuDetails.getIntroductoryPricePeriod()) : iy3.a(skuDetails.getFreeTrialPeriod());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.my3 a(com.android.billingclient.api.PurchaseHistoryRecord r22, com.android.billingclient.api.SkuDetails r23, com.android.billingclient.api.Purchase r24) {
        /*
            r21 = this;
            r0 = r21
            r1 = r23
            java.lang.String r2 = "purchasesHistoryRecord"
            r3 = r22
            defpackage.kb.f(r3, r2)
            java.lang.String r2 = "skuDetails"
            defpackage.kb.f(r1, r2)
            my3 r2 = new my3
            java.lang.String r4 = r23.getType()
            java.lang.String r5 = "skuDetails.type"
            defpackage.kb.e(r4, r5)
            int r5 = r4.hashCode()
            r6 = 3541555(0x360a33, float:4.962776E-39)
            if (r5 == r6) goto L35
            r6 = 100343516(0x5fb1edc, float:2.3615263E-35)
            if (r5 == r6) goto L2a
            goto L40
        L2a:
            java.lang.String r5 = "inapp"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L40
            py3 r4 = defpackage.py3.INAPP
            goto L42
        L35:
            java.lang.String r5 = "subs"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L40
            py3 r4 = defpackage.py3.SUBS
            goto L42
        L40:
            py3 r4 = defpackage.py3.UNKNOWN
        L42:
            java.lang.String r5 = r23.getSku()
            int r6 = r22.getQuantity()
            long r7 = r23.getPriceAmountMicros()
            java.lang.String r9 = r23.getPriceCurrencyCode()
            long r10 = r0.a(r1)
            iy3 r12 = r0.c(r1)
            int r13 = r0.b(r1)
            java.lang.String r1 = r23.getSubscriptionPeriod()
            iy3 r14 = defpackage.iy3.a(r1)
            java.lang.String r15 = r22.getSignature()
            java.lang.String r16 = r22.getPurchaseToken()
            long r17 = r22.getPurchaseTime()
            if (r24 == 0) goto L7b
            boolean r1 = r24.isAutoRenewing()
            r19 = r1
            goto L7e
        L7b:
            r1 = 0
            r19 = 0
        L7e:
            if (r24 == 0) goto L87
            java.lang.String r1 = r24.getOriginalJson()
            if (r1 == 0) goto L87
            goto L89
        L87:
            java.lang.String r1 = "{}"
        L89:
            r20 = r1
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r9, r10, r12, r13, r14, r15, r16, r17, r19, r20)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0513l.a(com.android.billingclient.api.PurchaseHistoryRecord, com.android.billingclient.api.SkuDetails, com.android.billingclient.api.Purchase):my3");
    }

    private final long a(SkuDetails skuDetails) {
        String freeTrialPeriod = skuDetails.getFreeTrialPeriod();
        defpackage.kb.e(freeTrialPeriod, "skuDetails.freeTrialPeriod");
        if (freeTrialPeriod.length() == 0) {
            return skuDetails.getIntroductoryPriceAmountMicros();
        }
        return 0L;
    }
}
