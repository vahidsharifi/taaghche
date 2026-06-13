package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public class jm1 extends ng2 {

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
    public final void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        kb.f(th, "cause");
        kb.f(th2, "exception");
        Integer num = a.a;
        if (num == null || num.intValue() >= 19) {
            return;
        }
        super.a(th, th2);
    }
}
