package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class du0 {
    public static final wg a;

    static {
        Long l = 10485760L;
        Integer num = 200;
        Integer num2 = 10000;
        Long l2 = 604800000L;
        Integer num3 = 81920;
        String strA = l == null ? " maxStorageSizeInBytes" : "";
        if (num == null) {
            strA = th3.a(strA, " loadBatchSize");
        }
        if (num2 == null) {
            strA = th3.a(strA, " criticalSectionEnterTimeoutMs");
        }
        if (l2 == null) {
            strA = th3.a(strA, " eventCleanUpAge");
        }
        if (num3 == null) {
            strA = th3.a(strA, " maxBlobByteSizePerRow");
        }
        if (!strA.isEmpty()) {
            throw new IllegalStateException(th3.a("Missing required properties:", strA));
        }
        a = new wg(l.longValue(), num.intValue(), num2.intValue(), l2.longValue(), num3.intValue());
    }

    public abstract int a();

    public abstract long b();

    public abstract int c();

    public abstract int d();

    public abstract long e();
}
