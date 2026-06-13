package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class km1 extends jm1 {

    public static final class a {
        public static final Integer a;

        static {
            Object obj;
            Integer num = null;
            try {
                obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Throwable unused) {
            }
            Integer num2 = obj instanceof Integer ? (Integer) obj : null;
            if (num2 != null) {
                if (num2.intValue() > 0) {
                    num = num2;
                }
            }
            a = num;
        }
    }

    @Override // defpackage.ng2
    public final ko2 b() {
        Integer num = a.a;
        return num == null || num.intValue() >= 24 ? new pg2() : new gx0();
    }
}
