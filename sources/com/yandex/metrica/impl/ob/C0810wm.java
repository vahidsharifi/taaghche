package com.yandex.metrica.impl.ob;

import defpackage.qe2;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0810wm {
    private static final BigInteger a = BigInteger.valueOf(Long.MAX_VALUE);
    private static final BigInteger b = BigInteger.valueOf(Long.MIN_VALUE);

    public static final qe2 a(BigDecimal bigDecimal) {
        int i = -bigDecimal.scale();
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        defpackage.kb.e(bigIntegerUnscaledValue, "value.unscaledValue()");
        while (true) {
            if (bigIntegerUnscaledValue.compareTo(a) <= 0 && bigIntegerUnscaledValue.compareTo(b) >= 0) {
                return new qe2(Long.valueOf(bigIntegerUnscaledValue.longValue()), Integer.valueOf(i));
            }
            bigIntegerUnscaledValue = bigIntegerUnscaledValue.divide(BigInteger.TEN);
            defpackage.kb.e(bigIntegerUnscaledValue, "bigIntMantissa.divide(BigInteger.TEN)");
            i++;
        }
    }
}
